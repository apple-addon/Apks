package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel;
import com.apple.android.music.common.views.Loader;
import java.util.Objects;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3288i implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39159b;

    public /* synthetic */ C3288i(Object obj, int i10) {
        this.f39158a = i10;
        this.f39159b = obj;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        Object obj2 = this.f39159b;
        switch (this.f39158a) {
            case 0:
                com.apple.android.music.collection.mediaapi.viewmodel.i it = (com.apple.android.music.collection.mediaapi.viewmodel.i) obj;
                int i10 = AlbumFragment.f38618a0;
                kotlin.jvm.internal.l.g(it, "it");
                AlbumFragment albumFragment = (AlbumFragment) obj2;
                Loader loader = albumFragment.l;
                if (loader == null) {
                    kotlin.jvm.internal.l.m("loaderView");
                    throw null;
                }
                if (loader.isShown()) {
                    Loader loader2 = albumFragment.l;
                    if (loader2 == null) {
                        kotlin.jvm.internal.l.m("loaderView");
                        throw null;
                    }
                    loader2.b();
                }
                com.apple.android.music.collection.mediaapi.viewmodel.h hVarA = it.a();
                int i11 = hVarA == null ? -1 : AlbumFragment.a.f38642a[hVarA.ordinal()];
                if (i11 != 1) {
                    if (i11 == 2) {
                        E1.M.g(albumFragment).f();
                    } else if (i11 == 3) {
                        albumFragment.showResponseErrorPage(true);
                    } else if (i11 != 4) {
                        Objects.toString(it.f39620a);
                    } else {
                        albumFragment.showContextualUpsell(albumFragment.w1().getData());
                    }
                } else if (albumFragment.getActivity() != null) {
                    com.apple.android.music.common.r.u0(albumFragment.getActivity());
                }
                albumFragment.invalidateOptionsMenu();
                return;
            default:
                PlaylistViewModel.liveSearchDataObserver$lambda$12((PlaylistViewModel) obj2, (androidx.paging.T) obj);
                return;
        }
    }
}
