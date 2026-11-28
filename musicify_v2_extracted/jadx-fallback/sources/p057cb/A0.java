package p057cb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class A0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36659a;

    public /* synthetic */ A0(int r1) {
            r0 = this;
            r1 = 0
            r0.f36659a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ A0(int r1, byte r2) {
            r0 = this;
            r0.f36659a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            int r0 = r0.f36659a
            switch(r0) {
                case 0: goto L1b;
                case 1: goto L10;
                default: goto L5;
            }
        L5:
            L0.w r1 = (L0.w) r1
            D1.n r2 = (D1.n) r2
            int r0 = r2.f2513a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L10:
            java.lang.Integer r1 = (java.lang.Integer) r1
            r1.intValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r2.intValue()
            return r2
        L1b:
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            java.lang.Integer r2 = (java.lang.Integer) r2
            r2.getClass()
            r0 = 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            p057cb.L0.c(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
