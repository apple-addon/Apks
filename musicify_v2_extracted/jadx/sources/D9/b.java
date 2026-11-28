package D9;

import E1.M;
import android.view.View;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.common.views.EmojiSearchFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.material.search.SearchView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2800b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f2799a = i10;
        this.f2800b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f2800b;
        switch (this.f2799a) {
            case 0:
                c cVar = (c) obj;
                cVar.f2832d = true;
                BaseContentItem baseContentItem = cVar.f45402h;
                baseContentItem.getTitle();
                baseContentItem.getId();
                F9.o.a(baseContentItem, cVar.f2802j.get());
                break;
            case 1:
                ((MusicContentFragment) obj).p1();
                break;
            case 2:
                ExtensionsKt.w((EmojiSearchFragment) obj);
                break;
            case 3:
                ListenNowEpoxyController listenNowEpoxyController = (ListenNowEpoxyController) obj;
                listenNowEpoxyController.onShowLocationPicker.invoke();
                com.apple.android.music.metrics.b.v(listenNowEpoxyController.mCtx, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "ChooseLocation", null);
                break;
            case 4:
                BaseProfileEpoxyController.addLargeListD3BindingModel$lambda$28$lambda$27$lambda$26((BaseProfileEpoxyController) obj, view);
                break;
            case 5:
                Search2ResultsPagerFragment search2ResultsPagerFragment = (Search2ResultsPagerFragment) obj;
                CustomSearchView customSearchView = search2ResultsPagerFragment.f48923h0;
                if (customSearchView != null) {
                    customSearchView.clearFocus();
                }
                search2ResultsPagerFragment.f2844c0.setShowSearchKeyboardAutomatically(Boolean.FALSE);
                Search2ResultsPageFragment search2ResultsPageFragmentJ1 = search2ResultsPagerFragment.J1();
                if (search2ResultsPageFragmentJ1 != null) {
                    ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.CANCEL;
                    com.apple.android.music.metrics.b.t(search2ResultsPageFragmentJ1.requireContext(), ClickEvent.ClickTargetType.button, clickActionType, "cancel", null, null, null);
                }
                M.g(search2ResultsPagerFragment).f();
                break;
            default:
                int i10 = SearchView.f54946i0;
                SearchView searchView = (SearchView) obj;
                if (!searchView.f54968g0.equals(SearchView.c.HIDDEN) && !searchView.f54968g0.equals(SearchView.c.HIDING)) {
                    searchView.f54948L.j();
                    break;
                }
                break;
        }
    }
}
