package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L0 implements C3.C1004w.a, W0.i, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8169a;

    public /* synthetic */ L0(java.lang.Object r1) {
            r0 = this;
            r0.f8169a = r1
            r0.<init>()
            return
    }

    @Override // W0.i
    public double h(double r9) {
            r8 = this;
            java.lang.Object r8 = r8.f8169a
            W0.o r8 = (W0.o) r8
            W0.i r0 = r8.f24714n
            float r1 = r8.f24706e
            double r4 = (double) r1
            float r8 = r8.f24707f
            double r6 = (double) r8
            r2 = r9
            double r8 = p425ui.j.f(r2, r4, r6)
            double r8 = r0.h(r8)
            return r8
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f8169a
            J4.m4 r0 = (J4.m4) r0
            int r0 = r0.f8811p
            r1.onAudioSessionIdChanged(r0)
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            com.apple.android.music.n1 r1 = (com.apple.android.music.n1) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f8169a
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r0 = (com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController) r0
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController.a(r0, r1, r2, r3)
            return
    }
}
