package com.apple.android.music.common.views;

import android.view.View;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Objects;
import p089E1.C0953M;
import p149Gj.C1708A;

/* JADX INFO: renamed from: com.apple.android.music.common.views.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnFocusChangeListenerC12104U implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f43681a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacksC9028o f43682b;

    public /* synthetic */ ViewOnFocusChangeListenerC12104U(ComponentCallbacksC9028o componentCallbacksC9028o, int i10) {
        this.f43681a = i10;
        this.f43682b = componentCallbacksC9028o;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f43682b;
        switch (this.f43681a) {
            case 0:
                EmojiSearchFragment emojiSearchFragment = (EmojiSearchFragment) componentCallbacksC9028o;
                String str = emojiSearchFragment.f43498c;
                if (!z10) {
                    ExtensionsKt.m19317w(emojiSearchFragment);
                }
                break;
            default:
                if (!z10) {
                    int i10 = Search2ResultsPagerFragment.f50285u0;
                    break;
                } else {
                    Search2ResultsPagerFragment search2ResultsPagerFragment = (Search2ResultsPagerFragment) componentCallbacksC9028o;
                    CustomSearchView customSearchView = search2ResultsPagerFragment.f50288h0;
                    CharSequence query = customSearchView != null ? customSearchView.getQuery() : null;
                    Objects.toString(view);
                    Objects.toString(query);
                    CustomSearchView customSearchView2 = search2ResultsPagerFragment.f50288h0;
                    CharSequence query2 = customSearchView2 != null ? customSearchView2.getQuery() : null;
                    if (query2 == null || C1708A.m2860Q(query2)) {
                        Search2ResultsPageFragment search2ResultsPageFragmentM18904J1 = search2ResultsPagerFragment.m18904J1();
                        if (search2ResultsPageFragmentM18904J1 != null) {
                            EnumC13331b.m16923v(search2ResultsPageFragmentM18904J1.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DELETE, "clearText", null);
                        }
                        SearchViewModel<Object> searchViewModel = search2ResultsPagerFragment.f2846c0;
                        if (searchViewModel != null) {
                            searchViewModel.setSearchCloseButtonClicked(Boolean.TRUE);
                        }
                    }
                    SearchViewModel<Object> searchViewModel2 = search2ResultsPagerFragment.f2846c0;
                    if (searchViewModel2 != null) {
                        searchViewModel2.setShowSearchKeyboardAutomatically(Boolean.TRUE);
                    }
                    ActivityC9033t activity = search2ResultsPagerFragment.getActivity();
                    if (activity != null && !activity.isFinishing()) {
                        C0953M.m1666g(search2ResultsPagerFragment).m6721f();
                        break;
                    }
                }
                break;
        }
    }
}
