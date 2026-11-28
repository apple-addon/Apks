package p291o1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f66662a = null;

        static {
                o1.E$d[] r0 = o1.E.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                o1.E$d r1 = o1.E.d.LookaheadMeasuring     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                o1.E$d r1 = o1.E.d.LookaheadLayingOut     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                o1.E$d r1 = o1.E.d.Measuring     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                o1.E$d r1 = o1.E.d.LayingOut     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                o1.E$d r1 = o1.E.d.Idle     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                o1.X.a.f66662a = r0
                return
        }
    }

    public static final java.util.ArrayList a(p252m1.InterfaceC5474v r5) {
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.node.MeasureScopeWithLayoutNode"
            kotlin.jvm.internal.l.e(r5, r0)
            o1.W r5 = (p291o1.W) r5
            o1.E r5 = r5.T1()
            boolean r0 = b(r5)
            java.util.List r5 = r5.B()
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = r5
            B0.c$a r2 = (B0.c.a) r2
            B0.c<T> r3 = r2.f758a
            int r3 = r3.f757c
            r1.<init>(r3)
            int r5 = r5.size()
            r3 = 0
        L24:
            if (r3 >= r5) goto L3d
            java.lang.Object r4 = r2.get(r3)
            o1.E r4 = (p291o1.E) r4
            if (r0 == 0) goto L33
            java.util.List r4 = r4.y()
            goto L37
        L33:
            java.util.List r4 = r4.z()
        L37:
            r1.add(r4)
            int r3 = r3 + 1
            goto L24
        L3d:
            return r1
    }

    public static final boolean b(p291o1.E r3) {
            o1.J r0 = r3.f66496j0
            o1.E$d r0 = r0.f66532d
            int[] r1 = o1.X.a.f66662a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L36
            r2 = 2
            if (r0 == r2) goto L36
            r1 = 3
            if (r0 == r1) goto L34
            r1 = 4
            if (r0 == r1) goto L34
            r1 = 5
            if (r0 != r1) goto L2e
            o1.E r3 = r3.H()
            if (r3 == 0) goto L26
            boolean r3 = b(r3)
            return r3
        L26:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "no parent for idle node"
            r3.<init>(r0)
            throw r3
        L2e:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L34:
            r3 = 0
            return r3
        L36:
            return r1
    }
}
