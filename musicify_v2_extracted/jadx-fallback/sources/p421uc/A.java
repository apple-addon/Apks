package p421uc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class A implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.graphics.Bitmap f76536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f76537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f76538c;

    public A(android.graphics.Bitmap r2, int r3, java.lang.String r4) {
            r1 = this;
            float r0 = p302oc.b.f67331a
            r1.<init>()
            r1.f76536a = r2
            r1.f76537b = r3
            r1.f76538c = r4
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
            goto L3e
        L19:
            android.graphics.Bitmap r9 = r8.f76536a
            if (r9 == 0) goto L24
            X2.e r10 = new X2.e
            r10.<init>(r9)
        L22:
            r0 = r10
            goto L2c
        L24:
            X2.a r10 = new X2.a
            int r9 = r8.f76537b
            r10.<init>(r9)
            goto L22
        L2c:
            X2.s$a r9 = X2.s.a.f25535a
            float r10 = p302oc.b.f67322R
            X2.s r2 = p135g3.B.e(r9, r10)
            java.lang.String r1 = r8.f76538c
            r6 = 0
            r7 = 16
            r3 = 0
            r4 = 0
            X2.D.a(r0, r1, r2, r3, r4, r5, r6, r7)
        L3e:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
