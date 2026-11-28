package com.google.android.exoplayer2.offline;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ActionFileUpgradeUtil {

    /* JADX INFO: compiled from: MusicApp */
    public interface DownloadIdProvider {
        java.lang.String getId(com.google.android.exoplayer2.offline.DownloadRequest r1);
    }

    private ActionFileUpgradeUtil() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void mergeRequest(com.google.android.exoplayer2.offline.DownloadRequest r11, com.google.android.exoplayer2.offline.DefaultDownloadIndex r12, boolean r13, long r14) throws java.io.IOException {
            java.lang.String r0 = r11.f52530id
            com.google.android.exoplayer2.offline.Download r0 = r12.getDownload(r0)
            if (r0 == 0) goto Lf
            int r13 = r0.stopReason
            com.google.android.exoplayer2.offline.Download r11 = com.google.android.exoplayer2.offline.DownloadManager.mergeRequest(r0, r11, r13, r14)
            goto L23
        Lf:
            com.google.android.exoplayer2.offline.Download r0 = new com.google.android.exoplayer2.offline.Download
            if (r13 == 0) goto L16
            r13 = 3
        L14:
            r2 = r13
            goto L18
        L16:
            r13 = 0
            goto L14
        L18:
            r9 = 0
            r10 = 0
            r7 = -1
            r5 = r14
            r1 = r11
            r3 = r14
            r0.<init>(r1, r2, r3, r5, r7, r9, r10)
            r11 = r0
        L23:
            r12.putDownload(r11)
            return
    }

    public static void upgradeAndDelete(java.io.File r7, com.google.android.exoplayer2.offline.ActionFileUpgradeUtil.DownloadIdProvider r8, com.google.android.exoplayer2.offline.DefaultDownloadIndex r9, boolean r10, boolean r11) throws java.io.IOException {
            com.google.android.exoplayer2.offline.ActionFile r0 = new com.google.android.exoplayer2.offline.ActionFile
            r0.<init>(r7)
            boolean r7 = r0.exists()
            if (r7 == 0) goto L36
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L24
            com.google.android.exoplayer2.offline.DownloadRequest[] r7 = r0.load()     // Catch: java.lang.Throwable -> L24
            int r3 = r7.length     // Catch: java.lang.Throwable -> L24
            r4 = 0
        L15:
            if (r4 >= r3) goto L2c
            r5 = r7[r4]     // Catch: java.lang.Throwable -> L24
            if (r8 == 0) goto L26
            java.lang.String r6 = r8.getId(r5)     // Catch: java.lang.Throwable -> L24
            com.google.android.exoplayer2.offline.DownloadRequest r5 = r5.copyWithId(r6)     // Catch: java.lang.Throwable -> L24
            goto L26
        L24:
            r7 = move-exception
            goto L30
        L26:
            mergeRequest(r5, r9, r11, r1)     // Catch: java.lang.Throwable -> L24
            int r4 = r4 + 1
            goto L15
        L2c:
            r0.delete()
            return
        L30:
            if (r10 == 0) goto L35
            r0.delete()
        L35:
            throw r7
        L36:
            return
    }
}
