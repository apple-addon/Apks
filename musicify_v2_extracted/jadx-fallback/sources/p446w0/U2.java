package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U2 {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f78639a = null;

        static {
                y0.A[] r0 = p486y0.A.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                y0.A r1 = p486y0.A.DefaultSpatial     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                y0.A r1 = p486y0.A.FastSpatial     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                y0.A r1 = p486y0.A.SlowSpatial     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                y0.A r1 = p486y0.A.DefaultEffects     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                y0.A r1 = p486y0.A.FastEffects     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                y0.A r1 = p486y0.A.SlowEffects     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                w0.U2.a.f78639a = r0
                return
        }
    }

    public static final <T> I.E<T> a(p446w0.T2 r1, p486y0.A r2) {
            int[] r0 = w0.U2.a.f78639a
            int r2 = r2.ordinal()
            r2 = r0[r2]
            switch(r2) {
                case 1: goto L2a;
                case 2: goto L25;
                case 3: goto L20;
                case 4: goto L1b;
                case 5: goto L16;
                case 6: goto L11;
                default: goto Lb;
            }
        Lb:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L11:
            I.l0 r1 = r1.d()
            return r1
        L16:
            I.l0 r1 = r1.e()
            return r1
        L1b:
            I.l0 r1 = r1.b()
            return r1
        L20:
            I.l0 r1 = r1.c()
            return r1
        L25:
            I.l0 r1 = r1.a()
            return r1
        L2a:
            I.l0 r1 = r1.f()
            return r1
    }

    public static final I.E b(p486y0.A r1, p506z0.InterfaceC6988n r2) {
            z0.E1 r0 = p446w0.Z1.f78833a
            java.lang.Object r2 = r2.y(r0)
            w0.T2 r2 = (p446w0.T2) r2
            I.E r1 = a(r2, r1)
            return r1
    }
}
