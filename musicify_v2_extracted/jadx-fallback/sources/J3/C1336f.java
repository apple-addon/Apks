package J3;

/* JADX INFO: renamed from: J3.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1336f implements C3.C1004w.a, W0.i, com.airbnb.epoxy.AbstractC3245w.b, Ve.InterfaceC2603f {
    public static p020ai.h a(java.lang.String r0) {
            p234l1.a.c(r0)
            ai.h r0 = new ai.h
            r0.<init>()
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w.b
    public int b(int r1, int r2, int r3) {
            r0 = this;
            int r0 = com.apple.android.music.library2.LibraryMainContentEpoxyController.x(r1, r2, r3)
            return r0
    }

    @Override // W0.i
    public double h(double r1) {
            r0 = this;
            float[] r0 = W0.e.f24662a
            W0.p r0 = W0.e.f24665d
            double r0 = W0.e.c(r0, r1)
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(java.lang.Exception r1) {
            r0 = this;
            com.apple.android.music.concerts.ConcertHubViewModel.f(r1)
            return
    }
}
