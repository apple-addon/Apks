package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p130fj.q f85768a = null;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f85769a = null;

        static {
                vi.k$a[] r0 = vi.k.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                vi.k$a r1 = vi.k.a.EXTENSION_RECEIVER     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                vi.k$a r1 = vi.k.a.INSTANCE     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                vi.k$a r1 = vi.k.a.VALUE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                yi.m0.a.f85769a = r0
                return
        }
    }

    static {
            fj.q r0 = p130fj.n.f58189a
            p503yi.m0.f85768a = r0
            return
    }

    public static void a(Ei.InterfaceC1069b r4, java.lang.StringBuilder r5) {
            Ei.X r0 = p503yi.p0.g(r4)
            Ei.X r4 = r4.O()
            java.lang.String r1 = "."
            java.lang.String r2 = "getType(...)"
            if (r0 == 0) goto L1f
            uj.z r3 = r0.getType()
            kotlin.jvm.internal.l.f(r3, r2)
            java.lang.String r3 = d(r3)
            r5.append(r3)
            r5.append(r1)
        L1f:
            if (r0 == 0) goto L25
            if (r4 == 0) goto L25
            r0 = 1
            goto L26
        L25:
            r0 = 0
        L26:
            if (r0 == 0) goto L2d
            java.lang.String r3 = "("
            r5.append(r3)
        L2d:
            if (r4 == 0) goto L40
            uj.z r4 = r4.getType()
            kotlin.jvm.internal.l.f(r4, r2)
            java.lang.String r4 = d(r4)
            r5.append(r4)
            r5.append(r1)
        L40:
            if (r0 == 0) goto L47
            java.lang.String r4 = ")"
            r5.append(r4)
        L47:
            return
    }

    public static java.lang.String b(Ei.InterfaceC1088v r8) {
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r0 = "fun "
            r2.append(r0)
            a(r8, r2)
            dj.f r0 = r8.getName()
            java.lang.String r1 = "getName(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r1 = 1
            fj.q r3 = p503yi.m0.f85768a
            java.lang.String r0 = r3.P(r0, r1)
            r2.append(r0)
            java.util.List r0 = r8.g()
            java.lang.String r1 = "getValueParameters(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r1 = r0
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            yi.k r6 = p503yi.C6938k.f85753c
            java.lang.String r4 = "("
            java.lang.String r5 = ")"
            java.lang.String r3 = ", "
            r7 = 48
            p042bi.v.h0(r1, r2, r3, r4, r5, r6, r7)
            java.lang.String r0 = ": "
            r2.append(r0)
            uj.z r8 = r8.getReturnType()
            kotlin.jvm.internal.l.d(r8)
            java.lang.String r8 = d(r8)
            r2.append(r8)
            java.lang.String r8 = r2.toString()
            return r8
    }

    public static java.lang.String c(Ei.U r4) {
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            boolean r1 = r4.N()
            if (r1 == 0) goto L13
            java.lang.String r1 = "var "
            goto L15
        L13:
            java.lang.String r1 = "val "
        L15:
            r0.append(r1)
            a(r4, r0)
            dj.f r1 = r4.getName()
            java.lang.String r2 = "getName(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r2 = 1
            fj.q r3 = p503yi.m0.f85768a
            java.lang.String r1 = r3.P(r1, r2)
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            uj.z r4 = r4.getType()
            java.lang.String r1 = "getType(...)"
            kotlin.jvm.internal.l.f(r4, r1)
            java.lang.String r4 = d(r4)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
    }

    public static java.lang.String d(p426uj.AbstractC6333z r1) {
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r1, r0)
            fj.q r0 = p503yi.m0.f85768a
            java.lang.String r1 = r0.Y(r1)
            return r1
    }
}
