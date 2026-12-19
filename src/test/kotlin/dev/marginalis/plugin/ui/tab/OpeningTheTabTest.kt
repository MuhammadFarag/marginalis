package dev.marginalis.plugin.ui.tab


class OpeningTheTabTest : MarginTabTestCase() {

    fun testAReloadedPluginBringsThePinnedTabBackBehindTheFileYouAreReading() {
        sample()
        tab.pin()
        tab.openFileInFront(SAMPLE)

        tab.reloadPlugin()

        assertTrue(tab.isOpen)
        assertTrue(tab.isPinned)
        assertFalse(tab.isInFront)
        assertEquals("Sample.kt", tab.editors.selectedFiles.single().name)
        assertEquals(listOf("Margin", "Sample.kt"), tab.openTabs())
    }

    fun testAReloadedPluginBringsAnUnpinnedTabBackUnpinned() {
        tab.reloadPlugin()

        assertTrue(tab.isOpen)
        assertFalse(tab.isPinned)
        assertTrue(tab.isInFront)
    }

    fun testUpdatingThePluginWhileTheTabIsClosedTakesThreadPanelsAndTheTabOutOfTheIde() {
        sample()
        val thread = agent.addOnLine(5, "body" to "Still open in the editor")
        user.open(thread)
        tab.close()

        val failure = tab.unloadPluginForUpdate()

        assertNull(failure)
        assertEquals(emptyList<Any>(), user.panels())
    }

    fun testAReloadedPluginBringsBackEveryProjectsTab() {
        withTwin { _, there ->
            there.pin()

            tab.reloadPlugin()
            there.openOnStartup()

            assertEquals(listOf(tab.file), tab.marginTabs())
            assertEquals(listOf(there.file), there.marginTabs())
            assertTrue(there.isPinned)
        }
    }

    fun testAClosedTabStaysClosedWhenTheProjectOpensAgain() {
        tab.close()

        tab.openOnStartup()

        assertFalse(tab.isOpen)
    }
}
