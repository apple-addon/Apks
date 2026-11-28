package com.apple.android.music.collection.mediaapi.fragment;

import androidx.lifecycle.InterfaceC9141K;
import androidx.paging.AbstractC9299T;
import com.apple.android.music.collection.mediaapi.viewmodel.C11155i;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11154h;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.views.Loader;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10987i implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40335a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40336b;

    public /* synthetic */ C10987i(Object obj, int i10) {
        this.f40335a = i10;
        this.f40336b = obj;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        Object obj2 = this.f40336b;
        switch (this.f40335a) {
            case 0:
                C11155i it = (C11155i) obj;
                int i10 = AlbumFragment.f39787a0;
                C19981l.m26525g(it, "it");
                AlbumFragment albumFragment = (AlbumFragment) obj2;
                Loader loader = albumFragment.f39809l;
                if (loader == null) {
                    C19981l.m26531m("loaderView");
                    throw null;
                }
                if (loader.isShown()) {
                    Loader loader2 = albumFragment.f39809l;
                    if (loader2 == null) {
                        C19981l.m26531m("loaderView");
                        throw null;
                    }
                    loader2.m16160b();
                }
                EnumC11154h enumC11154hM15597a = it.m15597a();
                int i11 = enumC11154hM15597a == null ? -1 : AlbumFragment.C10770a.f39812a[enumC11154hM15597a.ordinal()];
                if (i11 != 1) {
                    if (i11 == 2) {
                        C0953M.m1666g(albumFragment).m6721f();
                    } else if (i11 == 3) {
                        albumFragment.showResponseErrorPage(true);
                    } else if (i11 != 4) {
                        Objects.toString(it.f40798a);
                    } else {
                        albumFragment.showContextualUpsell(albumFragment.m15451w1().getData());
                    }
                } else if (albumFragment.getActivity() != null) {
                    C11931r.m16059u0(albumFragment.getActivity());
                }
                albumFragment.invalidateOptionsMenu();
                return;
            default:
                PlaylistViewModel.liveSearchDataObserver$lambda$12((PlaylistViewModel) obj2, (AbstractC9299T) obj);
                return;
        }
    }
}
