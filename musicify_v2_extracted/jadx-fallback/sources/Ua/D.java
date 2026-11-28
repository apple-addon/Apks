package Ua;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class D implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22272a;

    public /* synthetic */ D(int r1) {
            r0 = this;
            r1 = 0
            r0.f22272a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ D(int r1, byte r2) {
            r0 = this;
            r0.f22272a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            int r0 = r0.f22272a
            switch(r0) {
                case 0: goto L1f;
                case 1: goto L10;
                default: goto L5;
            }
        L5:
            L0.w r1 = (L0.w) r1
            K1.f$b r2 = (K1.f.b) r2
            int r0 = r2.f9872a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L10:
            L0.w r1 = (L0.w) r1
            w0.n4 r2 = (p446w0.C6461n4) r2
            x0.v<w0.o4> r0 = r2.f79432d
            z0.C0 r0 = r0.f82715g
            java.lang.Object r0 = r0.getValue()
            w0.o4 r0 = (p446w0.EnumC6468o4) r0
            return r0
        L1f:
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            java.lang.Integer r2 = (java.lang.Integer) r2
            r2.getClass()
            r0 = 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            Ua.F.a(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
