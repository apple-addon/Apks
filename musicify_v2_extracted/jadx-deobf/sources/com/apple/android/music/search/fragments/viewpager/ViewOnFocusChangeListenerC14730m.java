package com.apple.android.music.search.fragments.viewpager;

import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ViewOnFocusChangeListenerC14730m implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f50383a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f50384b;

    public /* synthetic */ ViewOnFocusChangeListenerC14730m(Object obj, int i10) {
        this.f50383a = i10;
        this.f50384b = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        switch (this.f50383a) {
            case 0:
                SearchActivityBaseFragment searchActivityBaseFragment = (SearchActivityBaseFragment) this.f50384b;
                if (!z10) {
                    CustomSearchView customSearchView = searchActivityBaseFragment.f50316b;
                    if ((customSearchView != null ? customSearchView.getQuery() : null) != null) {
                        CustomSearchView customSearchView2 = searchActivityBaseFragment.f50316b;
                        if (String.valueOf(customSearchView2 != null ? customSearchView2.getQuery() : null).length() != 0) {
                        }
                    }
                    if (!searchActivityBaseFragment.isAddMusicMode()) {
                        searchActivityBaseFragment.m18912w1();
                    }
                } else {
                    if (!searchActivityBaseFragment.f50322h) {
                        EnumC13331b.m16923v(view.getContext(), ClickEvent.ClickTargetType.section, ClickEvent.ClickActionType.ACTIVATE, "searchField", null);
                    }
                    searchActivityBaseFragment.f50322h = false;
                }
                break;
            default:
                ((NewPlaylistPageController) this.f50384b).isEditTextFocused = z10;
                break;
        }
    }
}
