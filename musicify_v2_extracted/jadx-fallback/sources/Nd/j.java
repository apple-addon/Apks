package Nd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Pd.b.a, com.airbnb.epoxy.e0, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f13403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f13404b;

    public /* synthetic */ j(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f13403a = r1
            r0.f13404b = r2
            r0.<init>()
            return
    }

    @Override // Pd.b.a
    public java.lang.Object d() {
            r1 = this;
            java.lang.Object r0 = r1.f13403a
            Nd.l r0 = (Nd.l) r0
            Od.d r0 = r0.f13410c
            java.lang.Object r1 = r1.f13404b
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            r0.E(r1)
            r1 = 0
            return r1
    }

    @Override // com.airbnb.epoxy.e0
    public void i(com.airbnb.epoxy.AbstractC3245w r7, java.lang.Object r8, android.view.View r9, int r10) {
            r6 = this;
            r2 = r7
            com.apple.android.music.n r2 = (com.apple.android.music.C3830n) r2
            r3 = r8
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            java.lang.Object r7 = r6.f13403a
            r1 = r7
            com.apple.android.music.library2.LibraryMainContentEpoxyController r1 = (com.apple.android.music.library2.LibraryMainContentEpoxyController) r1
            java.lang.Object r6 = r6.f13404b
            r0 = r6
            Q7.e r0 = (Q7.e) r0
            r4 = r9
            r5 = r10
            com.apple.android.music.library2.LibraryMainContentEpoxyController.n(r0, r1, r2, r3, r4, r5)
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3, int r4) {
            r1 = this;
            com.apple.android.music.o0 r2 = (com.apple.android.music.C3842o0) r2
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            java.lang.Object r0 = r1.f13403a
            com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController r0 = (com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController) r0
            java.lang.Object r1 = r1.f13404b
            com.apple.android.music.o0 r1 = (com.apple.android.music.C3842o0) r1
            com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController.b(r0, r1, r2, r3, r4)
            return
    }
}
