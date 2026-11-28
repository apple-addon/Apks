package com.apple.android.music.common.views;

import android.view.View;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class U implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f42480b;

    public /* synthetic */ U(ComponentCallbacksC2867o componentCallbacksC2867o, int i10) {
        this.f42479a = i10;
        this.f42480b = componentCallbacksC2867o;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f42480b;
        switch (this.f42479a) {
            case 0:
                EmojiSearchFragment emojiSearchFragment = (EmojiSearchFragment) componentCallbacksC2867o;
                String str = emojiSearchFragment.f42300c;
                if (!z10) {
                    ExtensionsKt.w(emojiSearchFragment);
                }
                break;
            default:
                if (!z10) {
                    int i10 = Search2ResultsPagerFragment.f48920u0;
                    break;
                } else {
                    Search2ResultsPagerFragment search2ResultsPagerFragment = (Search2ResultsPagerFragment) componentCallbacksC2867o;
                    CustomSearchView customSearchView = search2ResultsPagerFragment.f48923h0;
                    CharSequence query = customSearchView != null ? customSearchView.getQuery() : null;
                    Objects.toString(view);
                    Objects.toString(query);
                    CustomSearchView customSearchView2 = search2ResultsPagerFragment.f48923h0;
                    CharSequence query2 = customSearchView2 != null ? customSearchView2.getQuery() : null;
                    if (query2 == null || Gj.A.Q(query2)) {
                        Search2ResultsPageFragment search2ResultsPageFragmentJ1 = search2ResultsPagerFragment.J1();
                        if (search2ResultsPageFragmentJ1 != null) {
                            com.apple.android.music.metrics.b.v(search2ResultsPageFragmentJ1.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DELETE, "clearText", null);
                        }
                        SearchViewModel<Object> searchViewModel = search2ResultsPagerFragment.f2844c0;
                        if (searchViewModel != null) {
                            searchViewModel.setSearchCloseButtonClicked(Boolean.TRUE);
                        }
                    }
                    SearchViewModel<Object> searchViewModel2 = search2ResultsPagerFragment.f2844c0;
                    if (searchViewModel2 != null) {
                        searchViewModel2.setShowSearchKeyboardAutomatically(Boolean.TRUE);
                    }
                    ActivityC2871t activity = search2ResultsPagerFragment.getActivity();
                    if (activity != null && !activity.isFinishing()) {
                        E1.M.g(search2ResultsPagerFragment).f();
                        break;
                    }
                }
                break;
        }
    }
}
