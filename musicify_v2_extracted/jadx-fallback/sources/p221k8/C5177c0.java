package p221k8;

/* JADX INFO: renamed from: k8.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5177c0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<p200j8.x> f62326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6472p1 f62327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N8.q f62328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f62329d;

    public C5177c0(p506z0.InterfaceC7000t0 r1, p446w0.C6472p1 r2, N8.q r3, android.content.Context r4) {
            r0 = this;
            r0.<init>()
            r0.f62326a = r1
            r0.f62327b = r2
            r0.f62328c = r3
            r0.f62329d = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r20, java.lang.Integer r21) {
            r19 = this;
            r0 = r19
            r5 = r20
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            r1 = r21
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r8 = 3
            r1 = r1 & r8
            r9 = 2
            if (r1 != r9) goto L1f
            boolean r1 = r5.j()
            if (r1 != 0) goto L1a
            goto L1f
        L1a:
            r5.I()
            goto Lfb
        L1f:
            hi.a r1 = p200j8.y.a()
            java.util.Iterator r10 = r1.iterator()
        L27:
            boolean r1 = r10.hasNext()
            if (r1 == 0) goto Lfb
            java.lang.Object r1 = r10.next()
            j8.y r1 = (p200j8.y) r1
            r2 = 2129169727(0x7ee88d3f, float:1.5455714E38)
            r5.P(r2)
            boolean r2 = r5.O(r1)
            java.lang.Object r3 = r5.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != 0) goto L47
            if (r3 != r4) goto L84
        L47:
            java.lang.String r2 = "type"
            kotlin.jvm.internal.l.g(r1, r2)
            int[] r2 = j8.z.a.f60358a
            int r3 = r1.ordinal()
            r2 = r2[r3]
            r3 = 1
            if (r2 == r3) goto L7c
            if (r2 == r9) goto L77
            if (r2 == r8) goto L72
            r3 = 4
            if (r2 == r3) goto L6d
            r3 = 5
            if (r2 != r3) goto L67
            j8.x r2 = p200j8.z.c()
        L65:
            r3 = r2
            goto L81
        L67:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L6d:
            j8.x r2 = p200j8.z.b()
            goto L65
        L72:
            j8.x r2 = p200j8.z.d()
            goto L65
        L77:
            j8.x r2 = p200j8.z.f()
            goto L65
        L7c:
            j8.x r2 = p200j8.z.e()
            goto L65
        L81:
            r5.t(r3)
        L84:
            r15 = r3
            j8.x r15 = (p200j8.x) r15
            r5.J()
            kotlin.Pair<java.lang.Long, java.lang.Long> r2 = r15.f60354a
            z0.t0<j8.x> r12 = r0.f62326a
            java.lang.Object r3 = r12.getValue()
            j8.x r3 = (p200j8.x) r3
            if (r3 == 0) goto L99
            kotlin.Pair<java.lang.Long, java.lang.Long> r3 = r3.f60354a
            goto L9a
        L99:
            r3 = 0
        L9a:
            boolean r13 = r2.equals(r3)
            int r2 = r1.e()
            java.lang.String r2 = O1.q.s(r5, r2)
            r3 = 2129180556(0x7ee8b78c, float:1.5466696E38)
            r5.P(r3)
            boolean r3 = r5.O(r12)
            boolean r6 = r5.c(r13)
            r3 = r3 | r6
            w0.p1 r14 = r0.f62327b
            boolean r6 = r5.O(r14)
            r3 = r3 | r6
            boolean r6 = r5.O(r15)
            r3 = r3 | r6
            N8.q r6 = r0.f62328c
            boolean r7 = r5.C(r6)
            r3 = r3 | r7
            android.content.Context r7 = r0.f62329d
            boolean r11 = r5.C(r7)
            r3 = r3 | r11
            boolean r11 = r5.O(r1)
            r3 = r3 | r11
            java.lang.Object r11 = r5.A()
            if (r3 != 0) goto Ldc
            if (r11 != r4) goto Lea
        Ldc:
            k8.b0 r11 = new k8.b0
            r18 = r1
            r16 = r6
            r17 = r7
            r11.<init>(r12, r13, r14, r15, r16, r17, r18)
            r5.t(r11)
        Lea:
            r3 = r11
            oi.a r3 = (p308oi.a) r3
            r5.J()
            r4 = 0
            r6 = 0
            r7 = 8
            r1 = r2
            r2 = r13
            p221k8.C5230u0.a(r1, r2, r3, r4, r5, r6, r7)
            goto L27
        Lfb:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
