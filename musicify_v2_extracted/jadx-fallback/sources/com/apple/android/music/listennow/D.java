package com.apple.android.music.listennow;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class D implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f44836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f44837d;

    public /* synthetic */ D(java.lang.Object r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, int r4) {
            r0 = this;
            r0.f44834a = r4
            r0.f44837d = r1
            r0.f44835b = r2
            r0.f44836c = r3
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r4) {
            r3 = this;
            int r0 = r3.f44834a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            int r0 = r3.f44836c
            java.lang.Object r1 = r3.f44837d
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r1 = (com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController) r1
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.f44835b
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController.b(r1, r3, r0, r4)
            return
        L11:
            kotlin.jvm.internal.l.d(r4)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r3.f44835b
            int r1 = r3.f44836c
            java.lang.Object r3 = r3.f44837d
            com.apple.android.music.common.S0 r3 = (com.apple.android.music.common.S0) r3
            r2 = 0
            r3.j(r0, r4, r1, r2)
            return
    }
}
