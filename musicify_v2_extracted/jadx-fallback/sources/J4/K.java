package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K implements C3.C1004w.a, com.airbnb.epoxy.e0, Ve.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8158b;

    public /* synthetic */ K(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f8157a = r2
            r0.f8158b = r1
            r0.<init>()
            return
    }

    @Override // com.airbnb.epoxy.e0
    public void i(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, android.view.View r3, int r4) {
            r0 = this;
            com.apple.android.music.q0 r1 = (com.apple.android.music.C4035q0) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f8158b
            com.apple.android.music.library2.LibraryMainContentEpoxyController r0 = (com.apple.android.music.library2.LibraryMainContentEpoxyController) r0
            com.apple.android.music.library2.LibraryMainContentEpoxyController.w(r0, r1, r2, r3, r4)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f8157a
            z3.F$c r2 = (z3.F.c) r2
            switch(r0) {
                case 0: goto L11;
                default: goto L7;
            }
        L7:
            java.lang.Object r1 = r1.f8158b
            J4.m4 r1 = (J4.m4) r1
            float r1 = r1.f8809n
            r2.onVolumeChanged(r1)
            return
        L11:
            java.lang.Object r1 = r1.f8158b
            J4.e1 r1 = (J4.C1391e1) r1
            z3.F$a r1 = r1.f8520z
            r2.onAvailableCommandsChanged(r1)
            return
    }

    @Override // Ve.g
    public void onSuccess(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f8158b
            Ba.d0 r0 = (Ba.d0) r0
            com.apple.android.music.concerts.ConcertHubViewModel.c(r0, r1)
            return
    }
}
