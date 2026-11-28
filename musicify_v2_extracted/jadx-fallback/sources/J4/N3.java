package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N3 implements C3.InterfaceC0997o, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8204b;

    public /* synthetic */ N3(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f8203a = r1
            r0.f8204b = r2
            r0.<init>()
            return
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r3) {
            r2 = this;
            J4.n4 r3 = (J4.n4) r3
            java.lang.Object r0 = r2.f8203a
            J4.i4 r0 = (J4.i4) r0
            java.lang.ref.WeakReference<J4.G2> r1 = r0.f8625g
            java.lang.Object r1 = r1.get()
            J4.G2 r1 = (J4.G2) r1
            r1.getClass()
            java.lang.Object r2 = r2.f8204b
            android.view.Surface r2 = (android.view.Surface) r2
            if (r2 != 0) goto L1e
            r2 = 0
            r3.f0(r2)
            r0.f8630m = r2
            return
        L1e:
            J4.i4$g r1 = new J4.i4$g
            r1.<init>(r2)
            r0.f8630m = r1
            r3.f0(r1)
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3, int r4) {
            r1 = this;
            com.apple.android.music.l0 r2 = (com.apple.android.music.C3616l0) r2
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            java.lang.Object r0 = r1.f8204b
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            java.lang.Object r1 = r1.f8203a
            com.apple.android.music.common.S0 r1 = (com.apple.android.music.common.S0) r1
            com.apple.android.music.applecurator.AppleCuratorEpoxyController.c(r1, r0, r2, r3, r4)
            return
    }
}
