package p242la;

/* JADX INFO: renamed from: la.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5351k1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p025b1.d f64036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f64037b;

    public C5351k1(p025b1.d r1, p308oi.a<kotlin.Unit> r2) {
            r0 = this;
            r0.<init>()
            r0.f64036a = r1
            r0.f64037b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r8 = this;
            r5 = r9
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r10 = (java.lang.Number) r10
            int r9 = r10.intValue()
            r9 = r9 & 3
            r10 = 2
            if (r9 != r10) goto L19
            boolean r9 = r5.j()
            if (r9 != 0) goto L15
            goto L19
        L15:
            r5.I()
            goto L4b
        L19:
            b1.d r9 = r8.f64036a
            if (r9 == 0) goto L35
            r9 = 450273741(0x1ad6a1cd, float:8.876973E-23)
            r5.P(r9)
            Ba.C r0 = Ba.C.f988a
            r6 = 24576(0x6000, float:3.4438E-41)
            r7 = 3
            r1 = 0
            r2 = 0
            b1.d r3 = r8.f64036a
            oi.a<kotlin.Unit> r4 = r8.f64037b
            r0.a(r1, r2, r3, r4, r5, r6, r7)
            r5.J()
            goto L4b
        L35:
            r9 = 450444613(0x1ad93d45, float:8.984808E-23)
            r5.P(r9)
            Ba.C r0 = Ba.C.f988a
            r6 = 24576(0x6000, float:3.4438E-41)
            r7 = 7
            r1 = 0
            r2 = 0
            r3 = 0
            oi.a<kotlin.Unit> r4 = r8.f64037b
            r0.a(r1, r2, r3, r4, r5, r6, r7)
            r5.J()
        L4b:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
