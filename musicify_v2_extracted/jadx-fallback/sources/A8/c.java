package A8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ak.G f366a = null;

    static {
            jk.y$a r0 = new jk.y$a
            r0.<init>()
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.SECONDS
            r2 = 30
            r0.a(r2, r1)
            r0.b(r2, r1)
            r2 = 15
            r0.c(r2, r1)
            I.k1 r1 = new I.k1
            ja.E0 r2 = p202ja.B.b()
            O2.e$a<java.lang.String> r3 = p202ja.B.f60388o
            java.lang.String r4 = "5"
            java.lang.Object r2 = r2.d(r3, r4)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Integer r2 = Gj.v.q(r2)
            r3 = 5
            if (r2 == 0) goto L30
            int r2 = r2.intValue()
            goto L31
        L30:
            r2 = r3
        L31:
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MINUTES
            r1.<init>(r2, r4)
            r0.f61524b = r1
            jk.y r6 = new jk.y
            r6.<init>(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            jk.u$a r2 = new jk.u$a
            r2.<init>()
            r4 = 0
            java.lang.String r5 = "https://is2-ssl.mzstatic.com"
            r2.d(r4, r5)
            jk.u r7 = r2.b()
            java.util.ArrayList r2 = r7.f61457f
            int r4 = r2.size()
            int r4 = r4 + (-1)
            java.lang.Object r2 = r2.get(r4)
            java.lang.String r4 = ""
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto Lb7
            java.util.concurrent.ExecutorService r10 = java.util.concurrent.Executors.newFixedThreadPool(r3)
            java.lang.String r2 = "executor == null"
            java.util.Objects.requireNonNull(r10, r2)
            Ak.c r2 = Ak.A.f573b
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r1)
            java.util.List r1 = r2.a(r10)
            r3.addAll(r1)
            java.util.List r2 = r2.b()
            int r4 = r2.size()
            java.util.ArrayList r5 = new java.util.ArrayList
            int r8 = r0.size()
            int r8 = r8 + 1
            int r8 = r8 + r4
            r5.<init>(r8)
            Ak.b r4 = new Ak.b
            r4.<init>()
            r5.add(r4)
            r5.addAll(r0)
            r5.addAll(r2)
            r0 = r5
            Ak.G r5 = new Ak.G
            java.util.List r8 = java.util.Collections.unmodifiableList(r0)
            java.util.List r9 = java.util.Collections.unmodifiableList(r3)
            r1.size()
            r5.<init>(r6, r7, r8, r9, r10)
            A8.c.f366a = r5
            return
        Lb7:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "baseUrl must end in /: "
            r1.<init>(r2)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public static Ak.InterfaceC0950d a(java.lang.String r5, java.lang.String r6) {
            Ak.G r0 = A8.c.f366a
            r0.getClass()
            java.lang.Class<A8.b> r1 = A8.b.class
            boolean r2 = r1.isInterface()
            if (r2 == 0) goto L6f
            java.util.ArrayDeque r2 = new java.util.ArrayDeque
            r3 = 1
            r2.<init>(r3)
            r2.add(r1)
        L16:
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L57
            java.lang.Object r3 = r2.removeFirst()
            java.lang.Class r3 = (java.lang.Class) r3
            java.lang.reflect.TypeVariable[] r4 = r3.getTypeParameters()
            int r4 = r4.length
            if (r4 == 0) goto L4f
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Type parameters are unsupported on "
            r5.<init>(r6)
            java.lang.String r6 = r3.getName()
            r5.append(r6)
            if (r3 == r1) goto L45
            java.lang.String r6 = " which is an interface of "
            r5.append(r6)
            java.lang.String r6 = r1.getName()
            r5.append(r6)
        L45:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        L4f:
            java.lang.Class[] r3 = r3.getInterfaces()
            java.util.Collections.addAll(r2, r3)
            goto L16
        L57:
            java.lang.ClassLoader r2 = r1.getClassLoader()
            java.lang.Class[] r1 = new java.lang.Class[]{r1}
            Ak.F r3 = new Ak.F
            r3.<init>(r0)
            java.lang.Object r0 = java.lang.reflect.Proxy.newProxyInstance(r2, r1, r3)
            A8.b r0 = (A8.b) r0
            Ak.d r5 = r0.a(r5, r6)
            return r5
        L6f:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "API declarations must be interfaces."
            r5.<init>(r6)
            throw r5
    }
}
