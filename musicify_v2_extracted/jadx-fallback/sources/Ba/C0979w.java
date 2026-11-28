package Ba;

/* JADX INFO: renamed from: Ba.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C0979w implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p025b1.d f1202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f1203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f1204c;

    public C0979w(p025b1.d r1, p308oi.a r2, p506z0.InterfaceC7000t0 r3) {
            r0 = this;
            r0.<init>()
            r0.f1202a = r1
            r0.f1203b = r2
            r0.f1204c = r3
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r7 = this;
            r5 = r8
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            r8 = r8 & 3
            r9 = 2
            if (r8 != r9) goto L19
            boolean r8 = r5.j()
            if (r8 != 0) goto L15
            goto L19
        L15:
            r5.I()
            goto L4f
        L19:
            Ba.C r0 = Ba.C.f988a
            z0.E1 r8 = Rb.n.f17008c
            java.lang.Object r9 = r5.y(r8)
            bc.l r9 = (p036bc.l) r9
            float r9 = r9.f35835u
            S.T0 r2 = new S.T0
            r2.<init>(r9, r9, r9, r9)
            Ba.j0 r9 = Ba.j0.f1143a
            O0.i$a r9 = O0.i.a.f14365a
            java.lang.Object r8 = r5.y(r8)
            bc.l r8 = (p036bc.l) r8
            float r8 = r8.f35834t
            O0.i r8 = S.C2062f1.n(r9, r8)
            z0.t0 r9 = r7.f1204c
            java.lang.Object r9 = r9.getValue()
            Ba.l0 r9 = (Ba.l0) r9
            O0.i r1 = Ba.j0.d(r8, r9)
            b1.d r3 = r7.f1202a
            oi.a<kotlin.Unit> r4 = r7.f1203b
            r6 = 24576(0x6000, float:3.4438E-41)
            r0.c(r1, r2, r3, r4, r5, r6)
        L4f:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
