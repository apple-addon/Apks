package Z2;

/* JADX INFO: renamed from: Z2.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2744b implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27723a;

    public /* synthetic */ C2744b() {
            r1 = this;
            r0 = 0
            r1.f27723a = r0
            r1.<init>()
            return
    }

    public /* synthetic */ C2744b(int r1) {
            r0 = this;
            r1 = 1
            r0.f27723a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            int r0 = r0.f27723a
            switch(r0) {
                case 0: goto L17;
                default: goto L5;
            }
        L5:
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            java.lang.Integer r2 = (java.lang.Integer) r2
            r2.getClass()
            r0 = 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            p263mc.L.a(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L17:
            Z2.L r1 = (Z2.L) r1
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r0 = r2.intValue()
            r1.f27659e = r0
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
