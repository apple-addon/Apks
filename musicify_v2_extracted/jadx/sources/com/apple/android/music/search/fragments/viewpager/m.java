package com.apple.android.music.search.fragments.viewpager;

import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.figarometrics.events.ClickEvent;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f49017b;

    public /* synthetic */ m(Object obj, int i10) {
        this.f49016a = i10;
        this.f49017b = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        switch (this.f49016a) {
            case 0:
                SearchActivityBaseFragment searchActivityBaseFragment = (SearchActivityBaseFragment) this.f49017b;
                if (!z10) {
                    CustomSearchView customSearchView = searchActivityBaseFragment.f48950b;
                    if ((customSearchView != null ? customSearchView.getQuery() : null) != null) {
                        CustomSearchView customSearchView2 = searchActivityBaseFragment.f48950b;
                        if (String.valueOf(customSearchView2 != null ? customSearchView2.getQuery() : null).length() != 0) {
                        }
                    }
                    if (!searchActivityBaseFragment.isAddMusicMode()) {
                        searchActivityBaseFragment.w1();
                    }
                } else {
                    if (!searchActivityBaseFragment.f48956h) {
                        com.apple.android.music.metrics.b.v(view.getContext(), ClickEvent.ClickTargetType.section, ClickEvent.ClickActionType.ACTIVATE, "searchField", null);
                    }
                    searchActivityBaseFragment.f48956h = false;
                }
                break;
            default:
                ((NewPlaylistPageController) this.f49017b).isEditTextFocused = z10;
                break;
        }
    }
}
