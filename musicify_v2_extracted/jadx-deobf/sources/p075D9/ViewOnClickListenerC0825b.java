package p075D9;

import android.view.View;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.common.views.EmojiSearchFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.material.search.SearchView;
import p089E1.C0953M;
import p118F9.C1369o;

/* JADX INFO: renamed from: D9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC0825b implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2801a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2802b;

    public /* synthetic */ ViewOnClickListenerC0825b(Object obj, int i10) {
        this.f2801a = i10;
        this.f2802b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f2802b;
        switch (this.f2801a) {
            case 0:
                C0826c c0826c = (C0826c) obj;
                c0826c.f2834d = true;
                BaseContentItem baseContentItem = c0826c.f46643h;
                baseContentItem.getTitle();
                baseContentItem.getId();
                C1369o.m2304a(baseContentItem, c0826c.f2804j.get());
                break;
            case 1:
                ((MusicContentFragment) obj).m16028p1();
                break;
            case 2:
                ExtensionsKt.m19317w((EmojiSearchFragment) obj);
                break;
            case 3:
                ListenNowEpoxyController listenNowEpoxyController = (ListenNowEpoxyController) obj;
                listenNowEpoxyController.onShowLocationPicker.invoke();
                EnumC13331b.m16923v(listenNowEpoxyController.mCtx, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "ChooseLocation", null);
                break;
            case 4:
                BaseProfileEpoxyController.addLargeListD3BindingModel$lambda$28$lambda$27$lambda$26((BaseProfileEpoxyController) obj, view);
                break;
            case 5:
                Search2ResultsPagerFragment search2ResultsPagerFragment = (Search2ResultsPagerFragment) obj;
                CustomSearchView customSearchView = search2ResultsPagerFragment.f50288h0;
                if (customSearchView != null) {
                    customSearchView.clearFocus();
                }
                search2ResultsPagerFragment.f2846c0.setShowSearchKeyboardAutomatically(Boolean.FALSE);
                Search2ResultsPageFragment search2ResultsPageFragmentM18904J1 = search2ResultsPagerFragment.m18904J1();
                if (search2ResultsPageFragmentM18904J1 != null) {
                    ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.CANCEL;
                    EnumC13331b.m16921t(search2ResultsPageFragmentM18904J1.requireContext(), ClickEvent.ClickTargetType.button, clickActionType, "cancel", null, null, null);
                }
                C0953M.m1666g(search2ResultsPagerFragment).m6721f();
                break;
            default:
                int i10 = SearchView.f56408i0;
                SearchView searchView = (SearchView) obj;
                if (!searchView.f56430g0.equals(SearchView.EnumC17643c.HIDDEN) && !searchView.f56430g0.equals(SearchView.EnumC17643c.HIDING)) {
                    searchView.f56410L.m22473j();
                    break;
                }
                break;
        }
    }
}
