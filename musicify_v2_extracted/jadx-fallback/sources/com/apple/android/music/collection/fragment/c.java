package com.apple.android.music.collection.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38433b;

    public /* synthetic */ c(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f38432a = r2
            r0.f38433b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r3) {
            r2 = this;
            java.lang.Object r0 = r2.f38433b
            int r2 = r2.f38432a
            switch(r2) {
                case 0: goto L1c;
                case 1: goto Ld;
                default: goto L7;
            }
        L7:
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = (com.apple.android.music.collection.mediaapi.controller.PlaylistPageController) r0
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.n(r0, r3)
            return
        Ld:
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r0 = (com.apple.android.music.library.fragments.LibraryDetailsPageFragment) r0
            h9.c r2 = r0.f43801V
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r0.f43810e0
            com.apple.android.music.model.CollectionItemView r0 = r0.getSeeMoreCollectionItemView()
            r1 = -1
            r2.z(r1, r3, r0)
            return
        L1c:
            java.lang.String r2 = com.apple.android.music.collection.fragment.DialogHostFragment.f38410d
            com.apple.android.music.collection.fragment.DialogHostFragment r0 = (com.apple.android.music.collection.fragment.DialogHostFragment) r0
            androidx.fragment.app.G r2 = r0.getChildFragmentManager()
            java.lang.String r3 = r0.f38415a
            androidx.fragment.app.o r2 = r2.E(r3)
            boolean r3 = r2 instanceof com.apple.android.music.common.BaseActivityFragment
            if (r3 == 0) goto L31
            com.apple.android.music.common.BaseActivityFragment r2 = (com.apple.android.music.common.BaseActivityFragment) r2
            goto L32
        L31:
            r2 = 0
        L32:
            if (r2 == 0) goto L42
            r2.toString()
            com.apple.android.music.common.views.b0 r3 = new com.apple.android.music.common.views.b0
            r0 = 2131363698(0x7f0a0772, float:1.8347212E38)
            r3.<init>(r0)
            r2.onOptionsItemSelected(r3)
        L42:
            return
    }
}
