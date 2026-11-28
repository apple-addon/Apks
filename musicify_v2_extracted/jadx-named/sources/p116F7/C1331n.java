package p116F7;

import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.views.MenuItemC12124b0;
import com.apple.android.music.concerts.ConcertDetailsFragment;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import com.apple.android.music.navigation.deeplink.C13418z;
import com.apple.android.music.replayinapp.MilestoneFullScreenFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20292v0;
import p048C4.C0558f;
import p118F9.C1369o;
import p149Gj.C1723n;
import p149Gj.EnumC1726q;
import p298O4.C4348E;
import p602db.C18076b;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25614q0;

/* JADX INFO: renamed from: F7.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1331n implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4022a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4023b;

    public /* synthetic */ C1331n(Object obj, int i10) {
        this.f4022a = i10;
        this.f4023b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f4023b;
        switch (this.f4022a) {
            case 0:
                return BaseCollectionViewModel.actionButtonState_delegate$lambda$9((BaseCollectionViewModel) obj);
            case 1:
                String str = ((C4348E) obj).f14797e;
                if (str != null) {
                    return new C1723n(str, EnumC1726q.IGNORE_CASE);
                }
                return null;
            case 2:
                return C0558f.m1093h(Boolean.valueOf(((C18076b) obj).f58199d));
            case 3:
                PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                ((PlaylistFragment) obj).onOptionsItemSelected(new MenuItemC12124b0(R.id.share_menu_item));
                return Unit.f64582a;
            case 4:
                int i10 = MainActivity.f41689n1;
                Context applicationContext = ((MainActivity) obj).getApplicationContext();
                C19981l.m26524f(applicationContext, "getApplicationContext(...)");
                return new C13418z(applicationContext);
            case 5:
                int i11 = LibraryTabbedContentFragment.f45366W;
                LibraryTabbedContentFragment libraryTabbedContentFragment = (LibraryTabbedContentFragment) obj;
                if (C1369o.m2323t()) {
                    libraryTabbedContentFragment.mo16542F();
                } else {
                    libraryTabbedContentFragment.m16570Z0();
                }
                libraryTabbedContentFragment.m16593u();
                return Unit.f64582a;
            case 6:
                int i12 = SocialProfileFragment.f51437g;
                ((SocialProfileFragment) obj).m19143u1();
                return Unit.f64582a;
            case 7:
                ((ConcertDetailsFragment) obj).onOptionsItemSelected(new MenuItemC12124b0(R.id.action_overflow));
                return Unit.f64582a;
            case 8:
                ((InterfaceC21222a) obj).invoke();
                return Unit.f64582a;
            case 9:
                InterfaceC21222a<Unit> interfaceC21222a = ((C20292v0) obj).f65837h;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                return Unit.f64582a;
            case 10:
                int i13 = MilestoneFullScreenFragment.f49743c;
                ((MilestoneFullScreenFragment) obj).onOptionsItemSelected(new MenuItemC12124b0(R.id.share));
                return Unit.f64582a;
            default:
                return Float.valueOf(((InterfaceC25614q0) obj).mo31756a());
        }
    }
}
