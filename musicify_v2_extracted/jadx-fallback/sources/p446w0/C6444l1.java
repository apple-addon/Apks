package p446w0;

/* JADX INFO: renamed from: w0.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6444l1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p446w0.H0 f79344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p466x0.P f79345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p466x0.M f79346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.List<p447w1.C6552g> f79347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p446w0.F0 f79348e;

    public C6444l1(p446w0.H0 r1, p466x0.P r2, p466x0.M r3, java.util.List<p447w1.C6552g> r4, p446w0.F0 r5) {
            r0 = this;
            r0.<init>()
            r0.f79344a = r1
            r0.f79345b = r2
            r0.f79346c = r3
            r0.f79347d = r4
            r0.f79348e = r5
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
            r25 = this;
            r0 = r25
            r1 = r26
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r27
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r3 = r2 & 3
            r4 = 0
            r5 = 2
            r6 = 1
            if (r3 == r5) goto L17
            r3 = r6
            goto L18
        L17:
            r3 = r4
        L18:
            r2 = r2 & r6
            boolean r2 = r1.s(r2, r3)
            if (r2 == 0) goto L87
            x0.P r2 = r0.f79345b
            long r2 = r2.f82556e
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            x0.M r3 = r0.f79346c
            java.util.Locale r3 = r3.f82546a
            w0.H0 r5 = r0.f79344a
            java.lang.String r2 = r5.a(r2, r3)
            if (r2 != 0) goto L35
            java.lang.String r2 = "-"
        L35:
            O0.i$a r3 = O0.i.a.f14365a
            S.T0 r5 = p446w0.C6416h1.f79178a
            O0.i r3 = S.O0.e(r3, r5)
            java.util.List<w1.g> r5 = r0.f79347d
            boolean r6 = r1.C(r5)
            java.lang.Object r7 = r1.A()
            if (r6 != 0) goto L4d
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r6) goto L57
        L4d:
            I.E0 r7 = new I.E0
            r6 = 10
            r7.<init>(r5, r6)
            r1.t(r7)
        L57:
            oi.l r7 = (p308oi.l) r7
            O0.i r3 = p447w1.v.b(r3, r4, r7)
            w0.F0 r0 = r0.f79348e
            r23 = 0
            r24 = 262136(0x3fff8, float:3.67331E-40)
            long r4 = r0.f78138e
            r21 = r1
            r0 = r2
            r1 = r3
            r2 = r4
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            goto L8c
        L87:
            r21 = r1
            r21.I()
        L8c:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
