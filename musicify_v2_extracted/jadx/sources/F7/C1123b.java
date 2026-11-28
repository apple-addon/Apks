package F7;

import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.collection2.viewmodel.AlbumViewModel;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.search.fragments.viewpager.C4063b;
import com.apple.android.music.search2.RecentlySearchedFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import java.util.List;
import kotlin.Unit;
import p263mc.AbstractC5499s;

/* JADX INFO: renamed from: F7.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1123b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3991b;

    public /* synthetic */ C1123b(Object obj, int i10) {
        this.f3990a = i10;
        this.f3991b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f3991b;
        switch (this.f3990a) {
            case 0:
                return AlbumViewModel.showCompleteAlbumRowVisible_delegate$lambda$1((AlbumViewModel) obj);
            case 1:
                Object obj2 = ((List) obj).get(2);
                kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type kotlin.Int");
                return (Integer) obj2;
            case 2:
                int i10 = C4063b.f48984n0;
                C4063b c4063b = (C4063b) obj;
                ActivityC2871t activity = c4063b.getActivity();
                c4063b.getParentFragment();
                return new p184ic.a(activity);
            case 3:
                int i11 = RecentlySearchedFragment.f49053m0;
                RecentlySearchedFragment recentlySearchedFragment = (RecentlySearchedFragment) obj;
                ActivityC2871t activity2 = recentlySearchedFragment.getActivity();
                recentlySearchedFragment.getParentFragment();
                return new p184ic.a(activity2);
            case 4:
                int i12 = AccountSettingsFragment.f49250U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                accountSettingsFragment.s1().setSignOutDialogOpen(false);
                accountSettingsFragment.s1().signOut(new C1124c(accountSettingsFragment, 7));
                return Unit.f62964a;
            case 5:
                int i13 = SocialProfileFragment.f50066g;
                return new p184ic.b(new PageRenderEvent((SocialProfileFragment) obj));
            case 6:
                ((p308oi.a) obj).invoke();
                return Unit.f62964a;
            case 7:
                return (ConfigurationStore) ((p243lb.b) obj).f64296c.getValue();
            default:
                AbstractC5499s abstractC5499s = (AbstractC5499s) obj;
                ActivityC2871t activity3 = abstractC5499s.getActivity();
                if (activity3 != null) {
                    activity3.setResult(0);
                }
                ActivityC2871t activity4 = abstractC5499s.getActivity();
                if (activity4 != null) {
                    activity4.finish();
                }
                return Unit.f62964a;
        }
    }
}
