package p494y8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p379s8.a f85100a;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f85101a = null;

        static {
                com.apple.android.music.download.g[] r0 = com.apple.android.music.download.g.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.download.g r1 = com.apple.android.music.download.g.SDCARD     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.download.g r1 = com.apple.android.music.download.g.APPSPACE     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                y8.b.a.f85101a = r0
                return
        }
    }

    public b(com.apple.android.music.download.controller.DownloadService r1, p379s8.a r2) {
            r0 = this;
            r0.<init>()
            r0.f85100a = r2
            return
    }

    public final long a() {
            r5 = this;
            com.apple.android.music.download.g r0 = p202ja.J.c()
            int[] r1 = y8.b.a.f85101a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L40
            r1 = 2
            if (r0 == r1) goto L29
            s8.a r5 = r5.f85100a
            if (r5 == 0) goto L23
            y8.a r5 = new y8.a
            java.lang.String r0 = "freeSpace() ERROR invalid storage space"
            r5.<init>(r0)
            r5.getMessage()
            p080dc.c.c(r5)
        L23:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            return r0
        L29:
            java.io.File r5 = android.os.Environment.getDataDirectory()
            android.os.StatFs r0 = new android.os.StatFs
            java.lang.String r5 = r5.getPath()
            r0.<init>(r5)
            long r1 = r0.getBlockSizeLong()
            long r3 = r0.getAvailableBlocksLong()
            long r3 = r3 * r1
            return r3
        L40:
            s8.j$a r5 = p379s8.j.e()     // Catch: java.lang.Exception -> L4b
            if (r5 == 0) goto L4b
            long r0 = r5.getFreeSpace()     // Catch: java.lang.Exception -> L4b
            return r0
        L4b:
            r0 = 0
            return r0
    }
}
