package D5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements D5.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.HashSet f2660c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f2661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f2662b;

    /* JADX INFO: renamed from: D5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0027a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final java.util.HashSet f2663a = null;

        static {
                java.util.HashSet r0 = new java.util.HashSet
                D5.i r1 = D5.h.b.f2669a
                java.lang.String[] r1 = r1.a()
                java.util.List r1 = java.util.Arrays.asList(r1)
                r0.<init>(r1)
                D5.a.C0027a.f2663a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends D5.a {
        @Override // D5.a
        public final boolean c() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends D5.a {
        @Override // D5.a
        public final boolean c() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends D5.a {
        @Override // D5.a
        public final boolean c() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends D5.a {
        @Override // D5.a
        public final boolean c() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends D5.a {
        @Override // D5.a
        public final boolean c() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends D5.a {
        @Override // D5.a
        public final boolean c() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h extends D5.a {
        @Override // D5.a
        public final boolean c() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class i extends D5.a {
        @Override // D5.a
        public final boolean c() {
                r1 = this;
                int r1 = android.os.Build.VERSION.SDK_INT
                r0 = 33
                if (r1 < r0) goto L8
                r1 = 1
                return r1
            L8:
                r1 = 0
                return r1
        }
    }

    static {
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            D5.a.f2660c = r0
            return
    }

    public a(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f2661a = r1
            r0.f2662b = r2
            java.util.HashSet r1 = D5.a.f2660c
            r1.add(r0)
            return
    }

    @Override // D5.d
    public final boolean a() {
            r1 = this;
            boolean r0 = r1.c()
            if (r0 != 0) goto Lf
            boolean r1 = r1.d()
            if (r1 == 0) goto Ld
            goto Lf
        Ld:
            r1 = 0
            return r1
        Lf:
            r1 = 1
            return r1
    }

    @Override // D5.d
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f2661a
            return r0
    }

    public abstract boolean c();

    public boolean d() {
            r3 = this;
            java.util.HashSet r0 = D5.a.C0027a.f2663a
            java.lang.String r3 = r3.f2662b
            boolean r1 = r0.contains(r3)
            if (r1 != 0) goto L2b
            java.lang.String r1 = android.os.Build.TYPE
            java.lang.String r2 = "eng"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L1c
            java.lang.String r2 = "userdebug"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L29
        L1c:
            java.lang.String r1 = ":dev"
            java.lang.String r3 = r3.concat(r1)
            boolean r3 = r0.contains(r3)
            if (r3 == 0) goto L29
            goto L2b
        L29:
            r3 = 0
            return r3
        L2b:
            r3 = 1
            return r3
    }
}
