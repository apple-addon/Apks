package com.apple.android.music.listennow;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class B implements android.view.View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f44829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f44830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f44831d;

    public /* synthetic */ B(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f44828a = r2
            r0.f44830c = r3
            r0.f44831d = r4
            r0.f44829b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(android.view.View r4) {
            r3 = this;
            int r0 = r3.f44828a
            switch(r0) {
                case 0: goto L14;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f44831d
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r0 = (com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController) r0
            java.lang.Object r1 = r3.f44830c
            com.airbnb.epoxy.w r1 = (com.airbnb.epoxy.AbstractC3245w) r1
            int r3 = r3.f44829b
            boolean r3 = com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController.c(r1, r0, r3, r4)
            return r3
        L14:
            kotlin.jvm.internal.l.d(r4)
            java.lang.Object r0 = r3.f44831d
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            int r1 = r3.f44829b
            java.lang.Object r3 = r3.f44830c
            com.apple.android.music.common.S0 r3 = (com.apple.android.music.common.S0) r3
            r2 = 0
            boolean r3 = r3.q(r0, r4, r1, r2)
            return r3
    }
}
