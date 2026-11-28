package com.apple.android.music.search.fragments.viewpager;

import android.view.View;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.search2.RecentlySearchedFragment;
import com.apple.android.music.settings.fragment.GiftCardRedeemDialog;
import com.apple.android.music.utils.ExtensionsKt;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f49013b;

    public /* synthetic */ k(ComponentCallbacksC2867o componentCallbacksC2867o, int i10) {
        this.f49012a = i10;
        this.f49013b = componentCallbacksC2867o;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f49013b;
        switch (this.f49012a) {
            case 0:
                int i10 = SearchActivityBaseFragment.f48948x;
                SearchActivityBaseFragment searchActivityBaseFragment = (SearchActivityBaseFragment) componentCallbacksC2867o;
                ViewPager2 viewPager2V1 = searchActivityBaseFragment.v1();
                if (viewPager2V1 == null) {
                    RecentlySearchedFragment recentlySearchedFragment = (RecentlySearchedFragment) (searchActivityBaseFragment.isAdded() ? searchActivityBaseFragment.getChildFragmentManager().E("SEARCH_RECENTLY_SEARCHED_FRAGMENT_TAG") : null);
                    if (recentlySearchedFragment != null) {
                        com.apple.android.music.metrics.b.t(recentlySearchedFragment.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.CANCEL, "cancel", null, null, null);
                    }
                } else if (viewPager2V1.getCurrentItem() == 0) {
                    C4063b c4063bT1 = searchActivityBaseFragment.t1();
                    if (c4063bT1 != null) {
                        com.apple.android.music.metrics.b.t(c4063bT1.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.CANCEL, "cancel", null, null, null);
                    }
                } else {
                    Search2LibraryFragment search2LibraryFragmentS1 = searchActivityBaseFragment.s1();
                    if (search2LibraryFragmentS1 != null) {
                        com.apple.android.music.metrics.b.t(search2LibraryFragmentS1.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.CANCEL, "cancel", null, null, null);
                    }
                }
                SearchViewModel<?> searchViewModel = searchActivityBaseFragment.f48957j;
                if (searchViewModel != null) {
                    searchViewModel.setCurrentQueryTerm(null);
                }
                searchActivityBaseFragment.dismissKeyboard();
                searchActivityBaseFragment.finish();
                break;
            default:
                GiftCardRedeemDialog giftCardRedeemDialog = (GiftCardRedeemDialog) componentCallbacksC2867o;
                giftCardRedeemDialog.dismiss();
                giftCardRedeemDialog.e1(false);
                ExtensionsKt.w(giftCardRedeemDialog);
                break;
        }
    }
}
