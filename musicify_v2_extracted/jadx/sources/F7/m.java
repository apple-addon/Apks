package F7;

import E1.M;
import O.C1738a1;
import Sb.P1;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.common.views.MenuItemC3531b0;
import com.apple.android.music.concerts.ConcertDetailsFragment;
import com.apple.android.music.data.emoji.db.EmojiDatabase_Impl;
import com.apple.android.music.foothill.javanative.FPDIInterface;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView;
import java.util.HashMap;
import kotlin.Unit;
import org.bytedeco.javacpp.IntPointer;
import p242la.C5328d;
import p291o1.C5571k;
import p291o1.C5583s;
import p311p0.p0;
import p506z0.InterfaceC6995q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4008b;

    public /* synthetic */ m(Object obj, int i10) {
        this.f4007a = i10;
        this.f4008b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f4008b;
        switch (this.f4007a) {
            case 0:
                return BaseCollectionViewModel._actionButtonState_delegate$lambda$8((BaseCollectionViewModel) obj);
            case 1:
                T0.I i10 = ((C1738a1) obj).f13938r0;
                if (!i10.g().f14366H) {
                    return null;
                }
                T0.H h3 = (T0.H) i10.H();
                if (!h3.e()) {
                    return null;
                }
                if (h3.a()) {
                    return ((T0.J) i10).u2(null);
                }
                T0.J jF = C5571k.h(i10).getFocusOwner().f();
                if (jF != null) {
                    return jF.u2(C5571k.f(i10));
                }
                return null;
            case 2:
                p308oi.l lVar = (p308oi.l) obj;
                if (lVar != null) {
                    lVar.invoke(P1.Start);
                }
                return Unit.f62964a;
            case 3:
                return C4.f.h(((p079db.b) obj).f56691b);
            case 4:
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                return ((PlaylistEditFragment) obj).A1().getFirstTrackArtwork().getValue();
            case 5:
                PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                ((PlaylistFragment) obj).I1();
                return Unit.f62964a;
            case 6:
                return EmojiDatabase_Impl._emojiRecentlyUsedDao$lambda$3((EmojiDatabase_Impl) obj);
            case 7:
                return ListenNowEpoxyController.addSectionHeader$lambda$24((ListenNowEpoxyController) obj);
            case 8:
                int i11 = SDKLinkedAppsSettingsFragment.f49481b;
                ((SDKLinkedAppsSettingsFragment) obj).s1().setEditMode(false);
                return Unit.f62964a;
            case 9:
                int i12 = SocialProfileFragment.f50066g;
                M9.p.p(M.g((SocialProfileFragment) obj), R.id.social_edit_profile, null, null, null, 14);
                return Unit.f62964a;
            case 10:
                return UIKitNavigationView.Render$lambda$1$lambda$0((p308oi.a) obj);
            case 11:
                int i13 = ConcertDetailsFragment.f42721g;
                ((ConcertDetailsFragment) obj).onOptionsItemSelected(new MenuItemC3531b0(R.id.share));
                return Unit.f62964a;
            case 12:
                ((C5328d) obj).l.invoke();
                return Unit.f62964a;
            case 13:
                p290o0.q qVar = (p290o0.q) obj;
                qVar.f66439b0 = null;
                C5571k.g(qVar).Q();
                C5571k.g(qVar).P();
                C5583s.a(qVar);
                return Boolean.TRUE;
            case 14:
                com.apple.android.music.foothill.impl.b bVar = ((p301ob.b) obj).f67245a;
                S8.e type = S8.e.Daemon;
                kotlin.jvm.internal.l.g(type, "type");
                IntPointer intPointer = new IntPointer(1);
                IntPointer intPointer2 = new IntPointer(1);
                IntPointer intPointer3 = new IntPointer(1);
                H1.a.n(FPDIInterface.f43123a.FPDIGetVersion(type.a(), intPointer, intPointer2, intPointer3));
                intPointer.get();
                intPointer2.get();
                intPointer3.get();
                return Unit.f62964a;
            case 15:
                p308oi.a<Unit> aVar2 = ((p0) obj).f67664g;
                if (aVar2 != null) {
                    aVar2.invoke();
                }
                return Unit.f62964a;
            default:
                return Float.valueOf(((InterfaceC6995q0) obj).a());
        }
    }
}
