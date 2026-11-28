package Mc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12428c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f12429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.app.ActivityManager f12430b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Mc.e.b f12431c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f12432d;

        public a(android.content.Context r3) {
                r2 = this;
                r2.<init>()
                r0 = 1
                float r0 = (float) r0
                r2.f12432d = r0
                r2.f12429a = r3
                java.lang.String r0 = "activity"
                java.lang.Object r0 = r3.getSystemService(r0)
                android.app.ActivityManager r0 = (android.app.ActivityManager) r0
                r2.f12430b = r0
                Mc.e$b r1 = new Mc.e$b
                android.content.res.Resources r3 = r3.getResources()
                android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
                r1.<init>(r3)
                r2.f12431c = r1
                boolean r3 = r0.isLowRamDevice()
                if (r3 == 0) goto L2b
                r3 = 0
                r2.f12432d = r3
            L2b:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.util.DisplayMetrics f12433a;

        public b(android.util.DisplayMetrics r1) {
                r0 = this;
                r0.<init>()
                r0.f12433a = r1
                return
        }
    }

    public e(Mc.e.a r10) {
            r9 = this;
            r9.<init>()
            android.content.Context r0 = r10.f12429a
            android.app.ActivityManager r1 = r10.f12430b
            boolean r2 = r1.isLowRamDevice()
            if (r2 == 0) goto L10
            r2 = 2097152(0x200000, float:2.938736E-39)
            goto L12
        L10:
            r2 = 4194304(0x400000, float:5.877472E-39)
        L12:
            r9.f12428c = r2
            int r3 = r1.getMemoryClass()
            r4 = 1048576(0x100000, float:1.469368E-39)
            int r3 = r3 * r4
            boolean r4 = r1.isLowRamDevice()
            float r3 = (float) r3
            if (r4 == 0) goto L26
            r4 = 1051260355(0x3ea8f5c3, float:0.33)
            goto L29
        L26:
            r4 = 1053609165(0x3ecccccd, float:0.4)
        L29:
            float r3 = r3 * r4
            int r3 = java.lang.Math.round(r3)
            Mc.e$b r4 = r10.f12431c
            android.util.DisplayMetrics r4 = r4.f12433a
            int r5 = r4.widthPixels
            int r4 = r4.heightPixels
            int r5 = r5 * r4
            int r5 = r5 * 4
            float r4 = (float) r5
            float r10 = r10.f12432d
            float r5 = r4 * r10
            int r5 = java.lang.Math.round(r5)
            r6 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 * r6
            int r4 = java.lang.Math.round(r4)
            int r7 = r3 - r2
            int r8 = r4 + r5
            if (r8 > r7) goto L54
            r9.f12427b = r4
            r9.f12426a = r5
            goto L66
        L54:
            float r4 = (float) r7
            float r5 = r10 + r6
            float r4 = r4 / r5
            float r6 = r6 * r4
            int r5 = java.lang.Math.round(r6)
            r9.f12427b = r5
            float r4 = r4 * r10
            int r10 = java.lang.Math.round(r4)
            r9.f12426a = r10
        L66:
            java.lang.String r10 = "MemorySizeCalculator"
            r4 = 3
            boolean r10 = android.util.Log.isLoggable(r10, r4)
            if (r10 == 0) goto L89
            int r10 = r9.f12427b
            long r4 = (long) r10
            android.text.format.Formatter.formatFileSize(r0, r4)
            int r9 = r9.f12426a
            long r9 = (long) r9
            android.text.format.Formatter.formatFileSize(r0, r9)
            long r9 = (long) r2
            android.text.format.Formatter.formatFileSize(r0, r9)
            long r9 = (long) r3
            android.text.format.Formatter.formatFileSize(r0, r9)
            r1.getMemoryClass()
            r1.isLowRamDevice()
        L89:
            return
    }
}
