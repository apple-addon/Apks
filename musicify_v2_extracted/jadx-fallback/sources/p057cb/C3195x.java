package p057cb;

/* JADX INFO: renamed from: cb.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3195x implements p308oi.q<p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, ? extends kotlin.Unit>, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f37164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q.k f37165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f37166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6510u5 f37167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f37168e;

    public C3195x(java.lang.String r1, Q.k r2, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r3, p446w0.C6510u5 r4, java.lang.String r5) {
            r0 = this;
            r0.<init>()
            r0.f37164a = r1
            r0.f37165b = r2
            r0.f37166c = r3
            r0.f37167d = r4
            r0.f37168e = r5
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, ? extends kotlin.Unit> r23, p506z0.InterfaceC6988n r24, java.lang.Integer r25) {
            r22 = this;
            r0 = r22
            r2 = r23
            oi.p r2 = (p308oi.p) r2
            r1 = r24
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r3 = r25
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r4 = "innerTextField"
            kotlin.jvm.internal.l.g(r2, r4)
            r4 = r3 & 6
            if (r4 != 0) goto L25
            boolean r4 = r1.C(r2)
            if (r4 == 0) goto L23
            r4 = 4
            goto L24
        L23:
            r4 = 2
        L24:
            r3 = r3 | r4
        L25:
            r4 = r3 & 19
            r5 = 18
            if (r4 != r5) goto L36
            boolean r4 = r1.j()
            if (r4 != 0) goto L32
            goto L36
        L32:
            r1.I()
            goto L84
        L36:
            w0.B5 r4 = p446w0.B5.f78004a
            A.c r5 = E1.Z.a.f3106a
            cb.w r6 = new cb.w
            java.lang.String r7 = r0.f37168e
            r8 = 0
            r6.<init>(r7, r8)
            r7 = 998269331(0x3b806193, float:0.0039178818)
            r8 = 1
            H0.h r8 = H0.i.c(r7, r8, r6, r1)
            float r6 = p057cb.C3199z.f37192d
            float r7 = p057cb.C3199z.f37193e
            float r9 = p057cb.C3199z.f37194f
            S.T0 r15 = new S.T0
            r15.<init>(r6, r7, r6, r9)
            int r3 = r3 << 3
            r3 = r3 & 112(0x70, float:1.57E-43)
            r6 = 12807552(0xc36d80, float:1.7947203E-38)
            r18 = r3 | r6
            w0.u5 r14 = r0.f37167d
            r19 = 100663296(0x6000000, float:2.4074124E-35)
            r20 = 161600(0x27740, float:2.2645E-40)
            r17 = r1
            java.lang.String r1 = r0.f37164a
            r3 = 1
            r6 = r4
            r4 = 1
            r7 = r6
            Q.k r6 = r0.f37165b
            r9 = r7
            r7 = 0
            r10 = r9
            r9 = 0
            r11 = r10
            r10 = 0
            r12 = r11
            r11 = 0
            oi.p<z0.n, java.lang.Integer, kotlin.Unit> r0 = r0.f37166c
            r13 = 0
            r16 = 0
            r21 = r12
            r12 = r0
            r0 = r21
            r0.b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
        L84:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
