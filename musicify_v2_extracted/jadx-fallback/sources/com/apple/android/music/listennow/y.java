package com.apple.android.music.listennow;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f45284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f45285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f45286d;

    public /* synthetic */ y(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f45283a = r2
            r0.f45285c = r3
            r0.f45286d = r4
            r0.f45284b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r4) {
            r3 = this;
            int r0 = r3.f45283a
            switch(r0) {
                case 0: goto L13;
                default: goto L5;
            }
        L5:
            int r0 = r3.f45284b
            java.lang.Object r1 = r3.f45285c
            com.apple.android.music.mediaapi.models.Search2Hint r1 = (com.apple.android.music.mediaapi.models.Search2Hint) r1
            java.lang.Object r3 = r3.f45286d
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r3 = (com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController) r3
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController.b(r1, r3, r0, r4)
            return
        L13:
            kotlin.jvm.internal.l.d(r4)
            java.lang.Object r0 = r3.f45285c
            com.apple.android.music.common.S0 r0 = (com.apple.android.music.common.S0) r0
            java.lang.Object r1 = r3.f45286d
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            int r3 = r3.f45284b
            r2 = 0
            r0.j(r1, r4, r3, r2)
            return
    }
}
