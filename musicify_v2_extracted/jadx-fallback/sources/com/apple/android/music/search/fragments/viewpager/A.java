package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class A implements android.view.View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f48867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f48868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f48869d;

    public /* synthetic */ A(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f48866a = r2
            r0.f48868c = r3
            r0.f48869d = r4
            r0.f48867b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(android.view.View r4) {
            r3 = this;
            int r0 = r3.f48866a
            switch(r0) {
                case 0: goto L18;
                default: goto L5;
            }
        L5:
            kotlin.jvm.internal.l.d(r4)
            java.lang.Object r0 = r3.f48869d
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            int r1 = r3.f48867b
            java.lang.Object r3 = r3.f48868c
            com.apple.android.music.common.t0 r3 = (com.apple.android.music.common.C3492t0) r3
            r2 = 0
            boolean r3 = r3.q(r0, r4, r1, r2)
            return r3
        L18:
            java.lang.Object r0 = r3.f48869d
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r0 = (com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController) r0
            java.lang.Object r1 = r3.f48868c
            com.airbnb.epoxy.w r1 = (com.airbnb.epoxy.AbstractC3245w) r1
            int r3 = r3.f48867b
            boolean r3 = com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.a(r1, r0, r3, r4)
            return r3
    }
}
