package app.absentmotion.ui.home

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BackupNamesTest {
    @Test fun onlyTheAppsOwnWeeklyBackupsMayBeReplaced() {
        assertTrue(isWeeklyBackupName("AlyaMotion-weekly-2026-10-22-1030.absbackup"))
        assertTrue(isWeeklyBackupName("AlyaMotion-weekly-2026-10-22-1030 (1).absbackup"))
        assertTrue(isWeeklyBackupName("AbsentMotion-weekly-2026-10-22-1030.absbackup"))
        assertTrue(isWeeklyBackupName("AbsentMotion-weekly-2026-10-22-1030 (1).absbackup"))
        assertFalse(isWeeklyBackupName("AlyaMotion-weekly-2026-10-22-1030.absbackup copy.zip"))
        assertFalse(isWeeklyBackupName("AlyaMotion-backup-2026-10-22-1030.absbackup"))
        assertFalse(isWeeklyBackupName("AlyaMotion 20261022_101010.mp4"))
        assertFalse(isWeeklyBackupName("holiday.mp4"))
        assertFalse(isWeeklyBackupName(""))
        assertFalse(isWeeklyBackupName(null))
    }
}
