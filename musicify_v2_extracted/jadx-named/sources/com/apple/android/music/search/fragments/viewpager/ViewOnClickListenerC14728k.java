package com.apple.android.music.search.fragments.viewpager;

import android.view.View;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.search2.RecentlySearchedFragment;
import com.apple.android.music.settings.fragment.GiftCardRedeemDialog;
import com.apple.android.music.utils.ExtensionsKt;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ViewOnClickListenerC14728k implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f50379a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacksC9028o f50380b;

    public /* synthetic */ ViewOnClickListenerC14728k(ComponentCallbacksC9028o componentCallbacksC9028o, int i10) {
        this.f50379a = i10;
        this.f50380b = componentCallbacksC9028o;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f50380b;
        switch (this.f50379a) {
            case 0:
                int i10 = SearchActivityBaseFragment.f50314x;
                SearchActivityBaseFragment searchActivityBaseFragment = (SearchActivityBaseFragment) componentCallbacksC9028o;
                ViewPager2 viewPager2M18911v1 = searchActivityBaseFragment.m18911v1();
                if (viewPager2M18911v1 == null) {
                    RecentlySearchedFragment recentlySearchedFragment = (RecentlySearchedFragment) (searchActivityBaseFragment.isAdded() ? searchActivityBaseFragment.getChildFragmentManager().m12158E("SEARCH_RECENTLY_SEARCHED_FRAGMENT_TAG") : null);
                    if (recentlySearchedFragment != null) {
                        EnumC13331b.m16921t(recentlySearchedFragment.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.CANCEL, "cancel", null, null, null);
                    }
                } else if (viewPager2M18911v1.getCurrentItem() == 0) {
                    C14719b c14719bM18909t1 = searchActivityBaseFragment.m18909t1();
                    if (c14719bM18909t1 != null) {
                        EnumC13331b.m16921t(c14719bM18909t1.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.CANCEL, "cancel", null, null, null);
                    }
                } else {
                    Search2LibraryFragment search2LibraryFragmentM18908s1 = searchActivityBaseFragment.m18908s1();
                    if (search2LibraryFragmentM18908s1 != null) {
                        EnumC13331b.m16921t(search2LibraryFragmentM18908s1.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.CANCEL, "cancel", null, null, null);
                    }
                }
                SearchViewModel<?> searchViewModel = searchActivityBaseFragment.f50323j;
                if (searchViewModel != null) {
                    searchViewModel.setCurrentQueryTerm(null);
                }
                searchActivityBaseFragment.dismissKeyboard();
                searchActivityBaseFragment.finish();
                break;
            default:
                GiftCardRedeemDialog giftCardRedeemDialog = (GiftCardRedeemDialog) componentCallbacksC9028o;
                giftCardRedeemDialog.dismiss();
                giftCardRedeemDialog.m18964e1(false);
                ExtensionsKt.m19317w(giftCardRedeemDialog);
                break;
        }
    }
}
