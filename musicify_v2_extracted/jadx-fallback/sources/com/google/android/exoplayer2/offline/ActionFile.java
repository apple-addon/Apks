package com.google.android.exoplayer2.offline;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.Deprecated
final class ActionFile {
    private static final int VERSION = 0;
    private final com.google.android.exoplayer2.util.AtomicFile atomicFile;

    public ActionFile(java.io.File r2) {
            r1 = this;
            r1.<init>()
            com.google.android.exoplayer2.util.AtomicFile r0 = new com.google.android.exoplayer2.util.AtomicFile
            r0.<init>(r2)
            r1.atomicFile = r0
            return
    }

    private static java.lang.String generateDownloadId(android.net.Uri r0, java.lang.String r1) {
            if (r1 == 0) goto L3
            return r1
        L3:
            java.lang.String r0 = r0.toString()
            return r0
    }

    private static com.google.android.exoplayer2.offline.DownloadRequest readDownloadRequest(java.io.DataInputStream r12) throws java.io.IOException {
            java.lang.String r2 = r12.readUTF()
            int r0 = r12.readInt()
            java.lang.String r1 = r12.readUTF()
            android.net.Uri r3 = android.net.Uri.parse(r1)
            boolean r1 = r12.readBoolean()
            int r4 = r12.readInt()
            r5 = 0
            if (r4 == 0) goto L22
            byte[] r4 = new byte[r4]
            r12.readFully(r4)
            r6 = r4
            goto L23
        L22:
            r6 = r5
        L23:
            r4 = 0
            r7 = 1
            if (r0 != 0) goto L32
            java.lang.String r8 = "progressive"
            boolean r8 = r8.equals(r2)
            if (r8 == 0) goto L32
            r9 = r4
            r8 = r7
            goto L34
        L32:
            r8 = r4
            r9 = r8
        L34:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            if (r8 != 0) goto L4c
            int r8 = r12.readInt()
            r10 = r9
        L40:
            if (r10 >= r8) goto L4c
            com.google.android.exoplayer2.offline.StreamKey r11 = readKey(r2, r0, r12)
            r4.add(r11)
            int r10 = r10 + 1
            goto L40
        L4c:
            r8 = 2
            if (r0 >= r8) goto L68
            java.lang.String r8 = "dash"
            boolean r8 = r8.equals(r2)
            if (r8 != 0) goto L69
            java.lang.String r8 = "hls"
            boolean r8 = r8.equals(r2)
            if (r8 != 0) goto L69
            java.lang.String r8 = "ss"
            boolean r8 = r8.equals(r2)
            if (r8 == 0) goto L68
            goto L69
        L68:
            r7 = r9
        L69:
            if (r7 != 0) goto L75
            boolean r7 = r12.readBoolean()
            if (r7 == 0) goto L75
            java.lang.String r5 = r12.readUTF()
        L75:
            r7 = 3
            if (r0 >= r7) goto L7d
            java.lang.String r12 = generateDownloadId(r3, r5)
            goto L81
        L7d:
            java.lang.String r12 = r12.readUTF()
        L81:
            if (r1 != 0) goto L8a
            com.google.android.exoplayer2.offline.DownloadRequest r0 = new com.google.android.exoplayer2.offline.DownloadRequest
            r1 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
        L8a:
            com.google.android.exoplayer2.offline.DownloadRequest$UnsupportedRequestException r12 = new com.google.android.exoplayer2.offline.DownloadRequest$UnsupportedRequestException
            r12.<init>()
            throw r12
    }

    private static com.google.android.exoplayer2.offline.StreamKey readKey(java.lang.String r2, int r3, java.io.DataInputStream r4) throws java.io.IOException {
            java.lang.String r0 = "hls"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L10
            java.lang.String r0 = "ss"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L1c
        L10:
            if (r3 != 0) goto L1c
            int r2 = r4.readInt()
            int r3 = r4.readInt()
            r4 = 0
            goto L2c
        L1c:
            int r2 = r4.readInt()
            int r3 = r4.readInt()
            int r4 = r4.readInt()
            r1 = r4
            r4 = r2
            r2 = r3
            r3 = r1
        L2c:
            com.google.android.exoplayer2.offline.StreamKey r0 = new com.google.android.exoplayer2.offline.StreamKey
            r0.<init>(r4, r2, r3)
            return r0
    }

    public void delete() {
            r0 = this;
            com.google.android.exoplayer2.util.AtomicFile r0 = r0.atomicFile
            r0.delete()
            return
    }

    public boolean exists() {
            r0 = this;
            com.google.android.exoplayer2.util.AtomicFile r0 = r0.atomicFile
            boolean r0 = r0.exists()
            return r0
    }

    public com.google.android.exoplayer2.offline.DownloadRequest[] load() throws java.io.IOException {
            r6 = this;
            java.lang.String r0 = "Unsupported action file version: "
            boolean r1 = r6.exists()
            r2 = 0
            if (r1 != 0) goto Lc
            com.google.android.exoplayer2.offline.DownloadRequest[] r6 = new com.google.android.exoplayer2.offline.DownloadRequest[r2]
            return r6
        Lc:
            r1 = 0
            com.google.android.exoplayer2.util.AtomicFile r6 = r6.atomicFile     // Catch: java.lang.Throwable -> L32
            java.io.InputStream r1 = r6.openRead()     // Catch: java.lang.Throwable -> L32
            java.io.DataInputStream r6 = new java.io.DataInputStream     // Catch: java.lang.Throwable -> L32
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L32
            int r3 = r6.readInt()     // Catch: java.lang.Throwable -> L32
            if (r3 > 0) goto L43
            int r0 = r6.readInt()     // Catch: java.lang.Throwable -> L32
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L32
            r3.<init>()     // Catch: java.lang.Throwable -> L32
            r4 = r2
        L28:
            if (r4 >= r0) goto L37
            com.google.android.exoplayer2.offline.DownloadRequest r5 = readDownloadRequest(r6)     // Catch: java.lang.Throwable -> L32 com.google.android.exoplayer2.offline.DownloadRequest.UnsupportedRequestException -> L34
            r3.add(r5)     // Catch: java.lang.Throwable -> L32 com.google.android.exoplayer2.offline.DownloadRequest.UnsupportedRequestException -> L34
            goto L34
        L32:
            r6 = move-exception
            goto L55
        L34:
            int r4 = r4 + 1
            goto L28
        L37:
            com.google.android.exoplayer2.offline.DownloadRequest[] r6 = new com.google.android.exoplayer2.offline.DownloadRequest[r2]     // Catch: java.lang.Throwable -> L32
            java.lang.Object[] r6 = r3.toArray(r6)     // Catch: java.lang.Throwable -> L32
            com.google.android.exoplayer2.offline.DownloadRequest[] r6 = (com.google.android.exoplayer2.offline.DownloadRequest[]) r6     // Catch: java.lang.Throwable -> L32
            com.google.android.exoplayer2.util.Util.closeQuietly(r1)
            return r6
        L43:
            java.io.IOException r6 = new java.io.IOException     // Catch: java.lang.Throwable -> L32
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L32
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L32
            r2.append(r3)     // Catch: java.lang.Throwable -> L32
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L32
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L32
            throw r6     // Catch: java.lang.Throwable -> L32
        L55:
            com.google.android.exoplayer2.util.Util.closeQuietly(r1)
            throw r6
    }
}
