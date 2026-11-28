package Aj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class C implements p309oj.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f500b;

    public C(int r2) {
            r1 = this;
            switch(r2) {
                case 2: goto L1f;
                case 3: goto L3;
                case 4: goto L16;
                default: goto L3;
            }
        L3:
            r1.<init>()
            java.util.concurrent.ConcurrentHashMap r2 = new java.util.concurrent.ConcurrentHashMap
            r2.<init>()
            r1.f499a = r2
            java.util.concurrent.atomic.AtomicInteger r2 = new java.util.concurrent.atomic.AtomicInteger
            r0 = 0
            r2.<init>(r0)
            r1.f500b = r2
            return
        L16:
            r1.<init>()
            r2 = 2
            int[] r2 = new int[r2]
            r1.f500b = r2
            return
        L1f:
            r1.<init>()
            Zj.c r2 = Zj.d.a()
            r1.f499a = r2
            Nj.s r2 = new Nj.s
            r2.<init>()
            r1.f500b = r2
            return
    }

    public C(p426uj.AbstractC6333z r1, p309oj.f r2) {
            r0 = this;
            if (r1 == 0) goto Le
            r0.<init>()
            r0.f499a = r1
            if (r2 == 0) goto La
            goto Lb
        La:
            r2 = r0
        Lb:
            r0.f500b = r2
            return
        Le:
            r0 = 0
            c(r0)
            r0 = 0
            throw r0
    }

    public static /* synthetic */ void c(int r7) {
            r0 = 2
            r1 = 1
            if (r7 == r1) goto L9
            if (r7 == r0) goto L9
            java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto Lb
        L9:
            java.lang.String r2 = "@NotNull method %s.%s must not return null"
        Lb:
            if (r7 == r1) goto L11
            if (r7 == r0) goto L11
            r3 = 3
            goto L12
        L11:
            r3 = r0
        L12:
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.String r4 = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue"
            r5 = 0
            if (r7 == r1) goto L20
            if (r7 == r0) goto L20
            java.lang.String r6 = "receiverType"
            r3[r5] = r6
            goto L22
        L20:
            r3[r5] = r4
        L22:
            if (r7 == r1) goto L2e
            if (r7 == r0) goto L29
            r3[r1] = r4
            goto L32
        L29:
            java.lang.String r4 = "getOriginal"
            r3[r1] = r4
            goto L32
        L2e:
            java.lang.String r4 = "getType"
            r3[r1] = r4
        L32:
            if (r7 == r1) goto L3a
            if (r7 == r0) goto L3a
            java.lang.String r4 = "<init>"
            r3[r0] = r4
        L3a:
            java.lang.String r2 = java.lang.String.format(r2, r3)
            if (r7 == r1) goto L48
            if (r7 == r0) goto L48
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            r7.<init>(r2)
            goto L4d
        L48:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r2)
        L4d:
            throw r7
    }

    public abstract java.lang.Object d(p150gi.c r1);

    public abstract int[] e(int r1);

    public int[] f(int r2, int r3) {
            r1 = this;
            if (r2 < 0) goto L12
            if (r3 < 0) goto L12
            if (r2 != r3) goto L7
            goto L12
        L7:
            r0 = 0
            java.lang.Object r1 = r1.f500b
            int[] r1 = (int[]) r1
            r1[r0] = r2
            r2 = 1
            r1[r2] = r3
            return r1
        L12:
            r1 = 0
            return r1
    }

    public java.lang.String g() {
            r0 = this;
            java.lang.Object r0 = r0.f499a
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L7
            return r0
        L7:
            java.lang.String r0 = "text"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @Override // p309oj.f
    public p426uj.AbstractC6333z getType() {
            r0 = this;
            java.lang.Object r0 = r0.f499a
            uj.z r0 = (p426uj.AbstractC6333z) r0
            if (r0 == 0) goto L7
            return r0
        L7:
            r0 = 1
            c(r0)
            r0 = 0
            throw r0
    }

    public abstract int[] h(int r1);

    public java.lang.Object i(p150gi.c r8) {
            r7 = this;
            boolean r0 = r8 instanceof K2.c0
            if (r0 == 0) goto L13
            r0 = r8
            K2.c0 r0 = (K2.c0) r0
            int r1 = r0.f9979e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9979e = r1
            goto L18
        L13:
            K2.c0 r0 = new K2.c0
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f9977c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f9979e
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L43
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            Zj.a r7 = r0.f9976b
            Aj.C r0 = r0.f9975a
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L2f
            goto L88
        L2f:
            r8 = move-exception
            goto L95
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            Zj.a r7 = r0.f9976b
            Aj.C r2 = r0.f9975a
            p020ai.r.b(r8)
            r8 = r7
            r7 = r2
            goto L64
        L43:
            p020ai.r.b(r8)
            java.lang.Object r8 = r7.f500b
            Nj.s r8 = (Nj.C1722s) r8
            boolean r8 = r8.z()
            if (r8 == 0) goto L53
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L53:
            r0.f9975a = r7
            java.lang.Object r8 = r7.f499a
            Zj.c r8 = (Zj.c) r8
            r0.f9976b = r8
            r0.f9979e = r4
            java.lang.Object r2 = r8.a(r0)
            if (r2 != r1) goto L64
            goto L85
        L64:
            java.lang.Object r2 = r7.f500b     // Catch: java.lang.Throwable -> L74
            Nj.s r2 = (Nj.C1722s) r2     // Catch: java.lang.Throwable -> L74
            boolean r2 = r2.z()     // Catch: java.lang.Throwable -> L74
            if (r2 == 0) goto L79
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L74
            r8.b(r5)
            return r7
        L74:
            r7 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
            goto L95
        L79:
            r0.f9975a = r7     // Catch: java.lang.Throwable -> L74
            r0.f9976b = r8     // Catch: java.lang.Throwable -> L74
            r0.f9979e = r3     // Catch: java.lang.Throwable -> L74
            java.lang.Object r0 = r7.d(r0)     // Catch: java.lang.Throwable -> L74
            if (r0 != r1) goto L86
        L85:
            return r1
        L86:
            r0 = r7
            r7 = r8
        L88:
            java.lang.Object r8 = r0.f500b     // Catch: java.lang.Throwable -> L2f
            Nj.s r8 = (Nj.C1722s) r8     // Catch: java.lang.Throwable -> L2f
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2f
            r8.m0(r0)     // Catch: java.lang.Throwable -> L2f
            r7.b(r5)
            return r0
        L95:
            r7.b(r5)
            throw r8
    }
}
