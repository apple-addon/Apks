package p116F7;

import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.common.views.MenuItemC12124b0;
import com.apple.android.music.concerts.ConcertDetailsFragment;
import com.apple.android.music.data.emoji.p584db.EmojiDatabase_Impl;
import com.apple.android.music.foothill.impl.C12380b;
import com.apple.android.music.foothill.javanative.FPDIInterface;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20227d;
import org.bytedeco.javacpp.IntPointer;
import p048C4.C0558f;
import p089E1.C0953M;
import p152H1.C1865a;
import p262M9.C3671p;
import p293O.C4196a1;
import p386S8.EnumC5756e;
import p389Sb.EnumC5929P1;
import p398T0.C6228J;
import p398T0.EnumC6226H;
import p398T0.InterfaceC6227I;
import p602db.C18076b;
import p785o0.C20947q;
import p786o1.C21008k;
import p786o1.C21024s;
import p796ob.C21169b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p807p0.C21353p0;
import p984z0.InterfaceC25614q0;

/* JADX INFO: renamed from: F7.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1330m implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4020a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4021b;

    public /* synthetic */ C1330m(Object obj, int i10) {
        this.f4020a = i10;
        this.f4021b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f4021b;
        switch (this.f4020a) {
            case 0:
                return BaseCollectionViewModel._actionButtonState_delegate$lambda$8((BaseCollectionViewModel) obj);
            case 1:
                InterfaceC6227I interfaceC6227I = ((C4196a1) obj).f14114r0;
                if (!interfaceC6227I.mo6438g().f14548H) {
                    return null;
                }
                EnumC6226H enumC6226H = (EnumC6226H) interfaceC6227I.mo8507H();
                if (!enumC6226H.mo8506e()) {
                    return null;
                }
                if (enumC6226H.mo8505a()) {
                    return ((C6228J) interfaceC6227I).m8513u2(null);
                }
                C6228J c6228jMo8562f = C21008k.m27771h(interfaceC6227I).getFocusOwner().mo8562f();
                if (c6228jMo8562f != null) {
                    return c6228jMo8562f.m8513u2(C21008k.m27769f(interfaceC6227I));
                }
                return null;
            case 2:
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) obj;
                if (interfaceC21233l != null) {
                    interfaceC21233l.invoke(EnumC5929P1.Start);
                }
                return Unit.f64582a;
            case 3:
                return C0558f.m1093h(((C18076b) obj).f58197b);
            case 4:
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                return ((PlaylistEditFragment) obj).m15517A1().getFirstTrackArtwork().getValue();
            case 5:
                PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                ((PlaylistFragment) obj).m15538I1();
                return Unit.f64582a;
            case 6:
                return EmojiDatabase_Impl._emojiRecentlyUsedDao$lambda$3((EmojiDatabase_Impl) obj);
            case 7:
                return ListenNowEpoxyController.addSectionHeader$lambda$24((ListenNowEpoxyController) obj);
            case 8:
                int i10 = SDKLinkedAppsSettingsFragment.f50851b;
                ((SDKLinkedAppsSettingsFragment) obj).m19004s1().setEditMode(false);
                return Unit.f64582a;
            case 9:
                int i11 = SocialProfileFragment.f51437g;
                C3671p.m5699p(C0953M.m1666g((SocialProfileFragment) obj), R.id.social_edit_profile, null, null, null, 14);
                return Unit.f64582a;
            case 10:
                return UIKitNavigationView.Render$lambda$1$lambda$0((InterfaceC21222a) obj);
            case 11:
                int i12 = ConcertDetailsFragment.f43928g;
                ((ConcertDetailsFragment) obj).onOptionsItemSelected(new MenuItemC12124b0(R.id.share));
                return Unit.f64582a;
            case 12:
                ((C20227d) obj).f65537l.invoke();
                return Unit.f64582a;
            case 13:
                C20947q c20947q = (C20947q) obj;
                c20947q.f68108b0 = null;
                C21008k.m27770g(c20947q).m27572Q();
                C21008k.m27770g(c20947q).m27571P();
                C21024s.m27795a(c20947q);
                return Boolean.TRUE;
            case 14:
                C12380b c12380b = ((C21169b) obj).f68920a;
                EnumC5756e type = EnumC5756e.Daemon;
                C19981l.m26525g(type, "type");
                IntPointer intPointer = new IntPointer(1);
                IntPointer intPointer2 = new IntPointer(1);
                IntPointer intPointer3 = new IntPointer(1);
                C1865a.m3098n(FPDIInterface.f44337a.FPDIGetVersion(type.m8305a(), intPointer, intPointer2, intPointer3));
                intPointer.get();
                intPointer2.get();
                intPointer3.get();
                return Unit.f64582a;
            case 15:
                InterfaceC21222a<Unit> interfaceC21222a = ((C21353p0) obj).f69345g;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                return Unit.f64582a;
            default:
                return Float.valueOf(((InterfaceC25614q0) obj).mo31756a());
        }
    }
}
