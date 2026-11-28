package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class I implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f1026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f1027b;

    public I(java.util.ArrayList r1, p506z0.InterfaceC7000t0 r2) {
            r0 = this;
            r0.<init>()
            r0.f1026a = r1
            r0.f1027b = r2
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.A r11, p506z0.InterfaceC6988n r12, java.lang.Integer r13) {
            r10 = this;
            S.A r11 = (S.A) r11
            r7 = r12
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Number r13 = (java.lang.Number) r13
            int r12 = r13.intValue()
            java.lang.String r13 = "$this$AppleMaterialDropdownMenu"
            kotlin.jvm.internal.l.g(r11, r13)
            r11 = r12 & 17
            r12 = 16
            if (r11 != r12) goto L21
            boolean r11 = r7.j()
            if (r11 != 0) goto L1d
            goto L21
        L1d:
            r7.I()
            goto L83
        L21:
            java.util.ArrayList r11 = r10.f1026a
            java.util.Iterator r11 = r11.iterator()
        L27:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L83
            java.lang.Object r12 = r11.next()
            Ba.C$d r12 = (Ba.C.d) r12
            Ba.G r13 = new Ba.G
            r13.<init>(r12)
            r0 = 1941159963(0x73b3c01b, float:2.848259E31)
            r1 = 1
            H0.h r0 = H0.i.c(r0, r1, r13, r7)
            r13 = -1911751081(0xffffffff8e0cfe57, float:-1.7378792E-30)
            r7.P(r13)
            boolean r13 = r7.O(r12)
            z0.t0<java.lang.Boolean> r2 = r10.f1027b
            boolean r3 = r7.O(r2)
            r13 = r13 | r3
            java.lang.Object r3 = r7.A()
            if (r13 != 0) goto L5b
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r13) goto L64
        L5b:
            Ba.F r3 = new Ba.F
            r13 = 0
            r3.<init>(r12, r13, r2)
            r7.t(r3)
        L64:
            oi.a r3 = (p308oi.a) r3
            r7.J()
            Ba.H r13 = new Ba.H
            r13.<init>(r12)
            r12 = 1304280952(0x4dbdbf78, float:3.9793024E8)
            H0.h r12 = H0.i.c(r12, r1, r13, r7)
            r8 = 3078(0xc06, float:4.313E-42)
            r9 = 500(0x1f4, float:7.0E-43)
            r2 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r1 = r3
            r3 = r12
            p446w0.r.b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            goto L27
        L83:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
