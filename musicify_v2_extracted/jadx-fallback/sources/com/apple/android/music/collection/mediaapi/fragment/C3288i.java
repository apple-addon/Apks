package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3288i implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39159b;

    public /* synthetic */ C3288i(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f39158a = r2
            r0.f39159b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r4) {
            r3 = this;
            java.lang.Object r0 = r3.f39159b
            int r3 = r3.f39158a
            switch(r3) {
                case 0: goto Lf;
                default: goto L7;
            }
        L7:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel) r0
            androidx.paging.T r4 = (androidx.paging.T) r4
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.d(r0, r4)
            return
        Lf:
            com.apple.android.music.collection.mediaapi.viewmodel.i r4 = (com.apple.android.music.collection.mediaapi.viewmodel.i) r4
            int r3 = com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.f38618a0
            java.lang.String r3 = "it"
            kotlin.jvm.internal.l.g(r4, r3)
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r0 = (com.apple.android.music.collection.mediaapi.fragment.AlbumFragment) r0
            com.apple.android.music.common.views.Loader r3 = r0.l
            r1 = 0
            java.lang.String r2 = "loaderView"
            if (r3 == 0) goto L7e
            boolean r3 = r3.isShown()
            if (r3 == 0) goto L33
            com.apple.android.music.common.views.Loader r3 = r0.l
            if (r3 == 0) goto L2f
            r3.b()
            goto L33
        L2f:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L33:
            com.apple.android.music.collection.mediaapi.viewmodel.h r3 = r4.a()
            if (r3 != 0) goto L3b
            r3 = -1
            goto L43
        L3b:
            int[] r1 = com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.a.f38642a
            int r3 = r3.ordinal()
            r3 = r1[r3]
        L43:
            r1 = 1
            if (r3 == r1) goto L6d
            r2 = 2
            if (r3 == r2) goto L65
            r2 = 3
            if (r3 == r2) goto L61
            r1 = 4
            if (r3 == r1) goto L55
            com.apple.android.music.collection.mediaapi.viewmodel.h r3 = r4.f39620a
            java.util.Objects.toString(r3)
            goto L7a
        L55:
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r3 = r0.w1()
            com.apple.android.music.mediaapi.models.Album r3 = r3.getData()
            r0.showContextualUpsell(r3)
            goto L7a
        L61:
            r0.showResponseErrorPage(r1)
            goto L7a
        L65:
            O4.w r3 = E1.M.g(r0)
            r3.f()
            goto L7a
        L6d:
            androidx.fragment.app.t r3 = r0.getActivity()
            if (r3 == 0) goto L7a
            androidx.fragment.app.t r3 = r0.getActivity()
            com.apple.android.music.common.r.u0(r3)
        L7a:
            r0.invalidateOptionsMenu()
            return
        L7e:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }
}
