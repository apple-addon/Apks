package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f49045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f49046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f49047d;

    public /* synthetic */ z(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f49044a = r2
            r0.f49046c = r3
            r0.f49047d = r4
            r0.f49045b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r4) {
            r3 = this;
            int r0 = r3.f49044a
            switch(r0) {
                case 0: goto L17;
                default: goto L5;
            }
        L5:
            kotlin.jvm.internal.l.d(r4)
            java.lang.Object r0 = r3.f49047d
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            int r1 = r3.f49045b
            java.lang.Object r3 = r3.f49046c
            com.apple.android.music.common.t0 r3 = (com.apple.android.music.common.C3492t0) r3
            r2 = 0
            r3.j(r0, r4, r1, r2)
            return
        L17:
            java.lang.Object r0 = r3.f49047d
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r0 = (com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController) r0
            java.lang.Object r1 = r3.f49046c
            com.airbnb.epoxy.w r1 = (com.airbnb.epoxy.AbstractC3245w) r1
            int r3 = r3.f49045b
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.d(r1, r0, r3, r4)
            return
    }
}
