package F7;

import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.views.MenuItemC3531b0;
import com.apple.android.music.concerts.ConcertDetailsFragment;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import com.apple.android.music.replayinapp.MilestoneFullScreenFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import kotlin.Unit;
import p242la.C5382v0;
import p506z0.InterfaceC6995q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4010b;

    public /* synthetic */ n(Object obj, int i10) {
        this.f4009a = i10;
        this.f4010b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f4010b;
        switch (this.f4009a) {
            case 0:
                return BaseCollectionViewModel.actionButtonState_delegate$lambda$9((BaseCollectionViewModel) obj);
            case 1:
                String str = ((O4.E) obj).f14611e;
                if (str != null) {
                    return new Gj.n(str, Gj.q.IGNORE_CASE);
                }
                return null;
            case 2:
                return C4.f.h(Boolean.valueOf(((p079db.b) obj).f56693d));
            case 3:
                PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                ((PlaylistFragment) obj).onOptionsItemSelected(new MenuItemC3531b0(R.id.share_menu_item));
                return Unit.f62964a;
            case 4:
                int i10 = MainActivity.f40503n1;
                Context applicationContext = ((MainActivity) obj).getApplicationContext();
                kotlin.jvm.internal.l.f(applicationContext, "getApplicationContext(...)");
                return new com.apple.android.music.navigation.deeplink.z(applicationContext);
            case 5:
                int i11 = LibraryTabbedContentFragment.f44138W;
                LibraryTabbedContentFragment libraryTabbedContentFragment = (LibraryTabbedContentFragment) obj;
                if (F9.o.t()) {
                    libraryTabbedContentFragment.F();
                } else {
                    libraryTabbedContentFragment.Z0();
                }
                libraryTabbedContentFragment.u();
                return Unit.f62964a;
            case 6:
                int i12 = SocialProfileFragment.f50066g;
                ((SocialProfileFragment) obj).u1();
                return Unit.f62964a;
            case 7:
                ((ConcertDetailsFragment) obj).onOptionsItemSelected(new MenuItemC3531b0(R.id.action_overflow));
                return Unit.f62964a;
            case 8:
                ((p308oi.a) obj).invoke();
                return Unit.f62964a;
            case 9:
                p308oi.a<Unit> aVar2 = ((C5382v0) obj).f64199h;
                if (aVar2 != null) {
                    aVar2.invoke();
                }
                return Unit.f62964a;
            case 10:
                int i13 = MilestoneFullScreenFragment.f48385c;
                ((MilestoneFullScreenFragment) obj).onOptionsItemSelected(new MenuItemC3531b0(R.id.share));
                return Unit.f62964a;
            default:
                return Float.valueOf(((InterfaceC6995q0) obj).a());
        }
    }
}
