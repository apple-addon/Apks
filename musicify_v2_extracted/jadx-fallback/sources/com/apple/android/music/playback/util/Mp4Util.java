package com.apple.android.music.playback.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class Mp4Util {
    static final int ATOM_TYPE_FREE = 0;
    static final int DRMI_FIRST_CHILD_OFFSET = 86;
    static final int DRMS_FIRST_CHILD_OFFSET = 36;
    static final int DRMT_FIRST_CHILD_OFFSET = 46;
    static final int P608_FIRST_CHILD_OFFSET = 16;

    static {
            java.lang.String r0 = "free"
            int r0 = com.google.android.exoplayer2.util.Util.getIntegerCodeForString(r0)
            com.apple.android.music.playback.util.Mp4Util.ATOM_TYPE_FREE = r0
            return
    }

    private Mp4Util() {
            r0 = this;
            r0.<init>()
            return
    }

    private static java.lang.String atomName(int r1) {
            r0 = 4
            byte[] r0 = new byte[r0]
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r0)
            r0.putInt(r1)
            java.lang.String r1 = new java.lang.String
            byte[] r0 = r0.array()
            r1.<init>(r0)
            return r1
    }

    public static boolean isDrmAtom(int r1) {
            r0 = 1685220723(0x64726d73, float:1.7887995E22)
            if (r1 == r0) goto L17
            r0 = 1685220713(0x64726d69, float:1.7887984E22)
            if (r1 == r0) goto L17
            r0 = 1685220724(0x64726d74, float:1.7887996E22)
            if (r1 == r0) goto L17
            r0 = 1882599480(0x70363038, float:2.2553826E29)
            if (r1 != r0) goto L15
            goto L17
        L15:
            r1 = 0
            return r1
        L17:
            r1 = 1
            return r1
    }

    public static boolean isMp4(java.io.File r7) {
            com.google.android.exoplayer2.upstream.FileDataSource r1 = new com.google.android.exoplayer2.upstream.FileDataSource
            r1.<init>()
            com.google.android.exoplayer2.upstream.DataSpec r0 = new com.google.android.exoplayer2.upstream.DataSpec
            android.net.Uri r2 = android.net.Uri.fromFile(r7)
            r0.<init>(r2)
            r6 = 0
            r1.open(r0)     // Catch: java.lang.Throwable -> L2a
            com.google.android.exoplayer2.extractor.DefaultExtractorInput r0 = new com.google.android.exoplayer2.extractor.DefaultExtractorInput     // Catch: java.lang.Throwable -> L2a
            long r4 = r7.length()     // Catch: java.lang.Throwable -> L2a
            r2 = 0
            r0.<init>(r1, r2, r4)     // Catch: java.lang.Throwable -> L2a
            com.google.android.exoplayer2.extractor.mp4.Mp4Extractor r7 = new com.google.android.exoplayer2.extractor.mp4.Mp4Extractor     // Catch: java.lang.Throwable -> L2a
            r7.<init>()     // Catch: java.lang.Throwable -> L2a
            boolean r7 = r7.sniff(r0)     // Catch: java.lang.Throwable -> L2a
            r1.close()     // Catch: java.lang.Throwable -> L2a
            return r7
        L2a:
            return r6
    }
}
