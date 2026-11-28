package p430v2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p430v2.c.C0847c f77206a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p430v2.c.C0847c f77207b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p430v2.c.C0847c f77208c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p430v2.c.C0847c f77209d = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final v2.c.a f77210a = null;

        static {
                v2.c$a r0 = new v2.c$a
                r0.<init>()
                v2.c.a.f77210a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v2.c.a f77211a;

        public b(v2.c.a r1) {
                r0 = this;
                r0.<init>()
                r0.f77211a = r1
                return
        }

        public abstract boolean a();

        public final boolean b(int r7, java.lang.CharSequence r8) {
                r6 = this;
                r0 = 1
                if (r8 == 0) goto L42
                if (r7 < 0) goto L42
                int r1 = r8.length()
                int r1 = r1 - r7
                if (r1 < 0) goto L42
                v2.c$a r1 = r6.f77211a
                if (r1 != 0) goto L15
                boolean r6 = r6.a()
                return r6
            L15:
                r1 = 0
                r2 = 2
                r3 = r1
                r4 = r2
            L19:
                if (r3 >= r7) goto L37
                if (r4 != r2) goto L37
                char r4 = r8.charAt(r3)
                byte r4 = java.lang.Character.getDirectionality(r4)
                v2.c$c r5 = p430v2.c.f77206a
                if (r4 == 0) goto L34
                if (r4 == r0) goto L32
                if (r4 == r2) goto L32
                switch(r4) {
                    case 14: goto L34;
                    case 15: goto L34;
                    case 16: goto L32;
                    case 17: goto L32;
                    default: goto L30;
                }
            L30:
                r4 = r2
                goto L35
            L32:
                r4 = r1
                goto L35
            L34:
                r4 = r0
            L35:
                int r3 = r3 + r0
                goto L19
            L37:
                if (r4 == 0) goto L41
                if (r4 == r0) goto L40
                boolean r6 = r6.a()
                return r6
            L40:
                return r1
            L41:
                return r0
            L42:
                java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
                r6.<init>()
                throw r6
        }
    }

    /* JADX INFO: renamed from: v2.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0847c extends v2.c.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f77212b;

        public C0847c(v2.c.a r1, boolean r2) {
                r0 = this;
                r0.<init>(r1)
                r0.f77212b = r2
                return
        }

        @Override // v2.c.b
        public final boolean a() {
                r0 = this;
                boolean r0 = r0.f77212b
                return r0
        }
    }

    static {
            v2.c$c r0 = new v2.c$c
            r1 = 0
            r2 = 0
            r0.<init>(r1, r2)
            p430v2.c.f77206a = r0
            v2.c$c r0 = new v2.c$c
            r3 = 1
            r0.<init>(r1, r3)
            p430v2.c.f77207b = r0
            v2.c$c r0 = new v2.c$c
            v2.c$a r1 = v2.c.a.f77210a
            r0.<init>(r1, r2)
            p430v2.c.f77208c = r0
            v2.c$c r0 = new v2.c$c
            r0.<init>(r1, r3)
            p430v2.c.f77209d = r0
            return
    }
}
