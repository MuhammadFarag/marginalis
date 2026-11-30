package dev.marginalis.plugin.ui.tab

class SplittingTheTabTest : MarginTabTestCase() {

    fun testAPinOnEitherHalfOfASplitSurvivesAReload() {
        tab.open()
        tab.openInASplit(pinned = true)

        tab.reloadPlugin()

        assertTrue(tab.isPinned)
    }
}
