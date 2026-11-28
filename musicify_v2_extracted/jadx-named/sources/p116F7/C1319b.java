package p116F7;

import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.collection2.viewmodel.AlbumViewModel;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.search.fragments.viewpager.C14719b;
import com.apple.android.music.search2.RecentlySearchedFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import mc.AbstractC20644s;
import p694ic.C19137a;
import p694ic.C19138b;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: F7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1319b implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4003a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4004b;

    public /* synthetic */ C1319b(Object obj, int i10) {
        this.f4003a = i10;
        this.f4004b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f4004b;
        switch (this.f4003a) {
            case 0:
                return AlbumViewModel.showCompleteAlbumRowVisible_delegate$lambda$1((AlbumViewModel) obj);
            case 1:
                Object obj2 = ((List) obj).get(2);
                C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlin.Int");
                return (Integer) obj2;
            case 2:
                int i10 = C14719b.f50351n0;
                C14719b c14719b = (C14719b) obj;
                ActivityC9033t activity = c14719b.getActivity();
                c14719b.getParentFragment();
                return new C19137a(activity);
            case 3:
                int i11 = RecentlySearchedFragment.f50420m0;
                RecentlySearchedFragment recentlySearchedFragment = (RecentlySearchedFragment) obj;
                ActivityC9033t activity2 = recentlySearchedFragment.getActivity();
                recentlySearchedFragment.getParentFragment();
                return new C19137a(activity2);
            case 4:
                int i12 = AccountSettingsFragment.f50618U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                accountSettingsFragment.m18984s1().setSignOutDialogOpen(false);
                accountSettingsFragment.m18984s1().signOut(new C1320c(accountSettingsFragment, 7));
                return Unit.f64582a;
            case 5:
                int i13 = SocialProfileFragment.f51437g;
                return new C19138b(new PageRenderEvent((SocialProfileFragment) obj));
            case 6:
                ((InterfaceC21222a) obj).invoke();
                return Unit.f64582a;
            case 7:
                return (ConfigurationStore) ((C20307b) obj).f65937c.getValue();
            default:
                AbstractC20644s abstractC20644s = (AbstractC20644s) obj;
                ActivityC9033t activity3 = abstractC20644s.getActivity();
                if (activity3 != null) {
                    activity3.setResult(0);
                }
                ActivityC9033t activity4 = abstractC20644s.getActivity();
                if (activity4 != null) {
                    activity4.finish();
                }
                return Unit.f64582a;
        }
    }
}
