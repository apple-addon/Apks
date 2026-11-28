package Zi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p021aj.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Zi.a f28593f = null;

    /* JADX INFO: renamed from: Zi.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0326a {
        public static Zi.a a(java.io.InputStream r3) {
                java.io.DataInputStream r0 = new java.io.DataInputStream
                r0.<init>(r3)
                ui.f r3 = new ui.f
                int r1 = r0.readInt()
                r2 = 1
                r3.<init>(r2, r1, r2)
                java.util.ArrayList r1 = new java.util.ArrayList
                r2 = 10
                int r2 = p042bi.p.A(r3, r2)
                r1.<init>(r2)
                java.util.Iterator r3 = r3.iterator()
            L1e:
                r2 = r3
                ui.e r2 = (p425ui.e) r2
                boolean r2 = r2.f76981c
                if (r2 == 0) goto L37
                r2 = r3
                bi.D r2 = (p042bi.D) r2
                r2.a()
                int r2 = r0.readInt()
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                r1.add(r2)
                goto L1e
            L37:
                int[] r3 = p042bi.v.L0(r1)
                int r0 = r3.length
                int[] r3 = java.util.Arrays.copyOf(r3, r0)
                Zi.a r0 = new Zi.a
                r0.<init>(r3)
                return r0
        }
    }

    static {
            Zi.a r0 = new Zi.a
            r1 = 1
            r2 = 0
            r3 = 7
            int[] r1 = new int[]{r1, r2, r3}
            r0.<init>(r1)
            Zi.a.f28593f = r0
            Zi.a r0 = new Zi.a
            int[] r1 = new int[r2]
            r0.<init>(r1)
            return
    }

    public a(int... r2) {
            r1 = this;
            java.lang.String r0 = "numbers"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.length
            int[] r2 = java.util.Arrays.copyOf(r2, r0)
            r1.<init>(r2)
            return
    }
}
