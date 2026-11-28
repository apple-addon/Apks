package p495y9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f85114c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f85115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jk.y f85116b;

    static {
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<y9.k> r1 = p495y9.k.class
            vi.d r0 = r0.b(r1)
            r0.i()
            return
    }

    public k() {
            r6 = this;
            r3 = 0
            r4 = 0
            r1 = 0
            r2 = 0
            r5 = 255(0xff, float:3.57E-43)
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public k(java.lang.String r15, boolean r16, p455w9.C6592b r17, jk.C5164c r18, int r19) {
            r14 = this;
            r0 = r19
            r1 = r0 & 1
            if (r1 == 0) goto L9
            java.lang.String r1 = "https://amp-api.music.apple.com/"
            goto La
        L9:
            r1 = r15
        La:
            java.util.concurrent.ExecutorService r2 = java.util.concurrent.Executors.newSingleThreadExecutor()
            r3 = r0 & 4
            if (r3 == 0) goto L14
            r3 = 0
            goto L16
        L14:
            r3 = r16
        L16:
            r4 = r0 & 8
            r5 = 0
            if (r4 == 0) goto L1d
            r4 = r5
            goto L1f
        L1d:
            r4 = r17
        L1f:
            r6 = r0 & 16
            if (r6 == 0) goto L25
            r6 = r5
            goto L27
        L25:
            r6 = r18
        L27:
            r7 = r0 & 32
            if (r7 == 0) goto L2e
            r10 = 10
            goto L30
        L2e:
            r10 = 60
        L30:
            r7 = r0 & 64
            r12 = 30
            if (r7 == 0) goto L39
            r8 = 10
            goto L3a
        L39:
            r8 = r12
        L3a:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L40
            r12 = 10
        L40:
            java.lang.String r0 = "executorService"
            kotlin.jvm.internal.l.g(r2, r0)
            r14.<init>()
            r14.f85115a = r1
            jk.y$a r0 = new jk.y$a
            r0.<init>()
            y9.d r1 = new y9.d
            r1.<init>()
            java.util.ArrayList r2 = r0.f61525c
            r2.add(r1)
            y9.a r1 = new y9.a
            r1.<init>()
            java.util.ArrayList r7 = r0.f61526d
            r7.add(r1)
            y9.c r1 = new y9.c
            r1.<init>()
            r2.add(r1)
            I.k1 r1 = new I.k1
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MINUTES
            r7 = 5
            r1.<init>(r7, r2)
            r0.f61524b = r1
            if (r4 != 0) goto L7c
            w9.b r4 = new w9.b
            r4.<init>()
        L7c:
            r0.f61532j = r4
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.SECONDS
            r0.a(r10, r1)
            r0.b(r8, r1)
            r0.c(r12, r1)
            if (r6 == 0) goto L8d
            r0.f61533k = r6
        L8d:
            if (r3 == 0) goto Lb4
            H1.n.e()
            boolean r1 = Pb.f.a()
            if (r1 == 0) goto Lb4
            java.net.Proxy r1 = new java.net.Proxy
            java.net.Proxy$Type r2 = java.net.Proxy.Type.HTTP
            java.net.InetSocketAddress r3 = new java.net.InetSocketAddress
            java.lang.String r4 = "10.0.2.2"
            r6 = 8888(0x22b8, float:1.2455E-41)
            r3.<init>(r4, r6)
            r1.<init>(r2, r3)
            java.net.Proxy r2 = r0.f61534m
            boolean r2 = kotlin.jvm.internal.l.c(r1, r2)
            if (r2 != 0) goto Lb2
            r0.f61522C = r5
        Lb2:
            r0.f61534m = r1
        Lb4:
            jk.y r1 = new jk.y
            r1.<init>(r0)
            r14.f85116b = r1
            return
    }

    public final java.lang.Object a(java.lang.String r3, java.lang.String r4, boolean r5, java.util.LinkedHashMap r6, java.util.Map r7, jk.C r8, p150gi.c r9) {
            r2 = this;
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r9 = com.apple.android.music.library3.W.c(r9)
            r1 = 1
            r0.<init>(r1, r9)
            r0.s()
            if (r5 == 0) goto L10
            goto L1b
        L10:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r9 = r2.f85115a
            java.lang.String r3 = J3.B.a(r5, r9, r3)
        L1b:
            java.lang.String r5 = "<this>"
            kotlin.jvm.internal.l.g(r3, r5)
            r5 = 0
            jk.u$a r9 = new jk.u$a     // Catch: java.lang.IllegalArgumentException -> L2e
            r9.<init>()     // Catch: java.lang.IllegalArgumentException -> L2e
            r9.d(r5, r3)     // Catch: java.lang.IllegalArgumentException -> L2e
            jk.u r3 = r9.b()     // Catch: java.lang.IllegalArgumentException -> L2e
            goto L2f
        L2e:
            r3 = r5
        L2f:
            if (r3 == 0) goto L35
            jk.u$a r5 = r3.f()
        L35:
            if (r7 == 0) goto L5d
            java.util.Set r3 = r7.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L3f:
            boolean r7 = r3.hasNext()
            if (r7 == 0) goto L5d
            java.lang.Object r7 = r3.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r9 = r7.getKey()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r7 = r7.getValue()
            java.lang.String r7 = (java.lang.String) r7
            if (r5 == 0) goto L3f
            r5.a(r9, r7)
            goto L3f
        L5d:
            if (r5 == 0) goto Lb3
            jk.u r3 = r5.b()
            jk.A$a r5 = new jk.A$a
            r5.<init>()
            r5.f61284a = r3
            r5.f(r4, r8)
            java.util.Set r3 = r6.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L75:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L91
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r6 = r4.getKey()
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r4 = r4.getValue()
            java.lang.String r4 = (java.lang.String) r4
            r5.a(r6, r4)
            goto L75
        L91:
            jk.A r3 = r5.b()
            jk.y r2 = r2.f85116b
            nk.e r2 = r2.a(r3)
            Vi.K r3 = new Vi.K
            r4 = 2
            r3.<init>(r2, r4)
            r0.u(r3)
            G5.m r3 = new G5.m
            r3.<init>(r0)
            r2.z0(r3)
            java.lang.Object r2 = r0.r()
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            return r2
        Lb3:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Invalid URL"
            r2.<init>(r3)
            throw r2
    }
}
