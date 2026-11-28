package p449Vb;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment;
import com.apple.android.music.commerce.fragments.StorePageFragment;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.icloud2.fragment.AddNewMemberFragment;
import com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import com.apple.android.music.playback.player.cache.MediaAssetCacheManager;
import com.apple.android.music.radio3.RadioScheduleFragment;
import com.apple.android.music.radio3.RadioScheduleFragment.C14278d;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.android.music.utils.C15557f1;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p115F6.RunnableC1296f;
import p151H0.C1852h;
import p292Nj.C4130u0;
import p418U.InterfaceC6502E;
import p419U0.C6543c;
import p558b0.EnumC9597F0;
import p740l0.C20052b1;
import p740l0.C20082l1;
import p757m1.InterfaceC20458A;
import p795oa.C21145a;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Vb.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C7087B implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24017a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f24018b;

    public /* synthetic */ C7087B(Object obj, int i10) {
        this.f24017a = i10;
        this.f24018b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        int i10 = 3;
        Object obj2 = this.f24018b;
        switch (this.f24017a) {
            case 0:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30474n(semantics, 0);
                C24249H.m30468h((String) obj2, semantics);
                return Unit.f64582a;
            case 1:
                int i11 = AddNewMemberFragment.f44502g;
                C19981l.m26525g((FamilyMemberDetailsResponse) obj, "it");
                AddNewMemberFragment addNewMemberFragment = (AddNewMemberFragment) obj2;
                addNewMemberFragment.m14175t1().refreshFamilyMemberDetails();
                addNewMemberFragment.finish();
                return Unit.f64582a;
            case 2:
                IcloudMemberInviteOptionsFragment.EnumC12513a it = (IcloudMemberInviteOptionsFragment.EnumC12513a) obj;
                int i12 = IcloudMemberInviteOptionsFragment.f44656f;
                C19981l.m26525g(it, "it");
                ((InterfaceC25623t0) obj2).setValue(it);
                return Unit.f64582a;
            case 3:
                Integer num = (Integer) obj;
                AlbumFragment albumFragment = (AlbumFragment) obj2;
                View view = albumFragment.f39811y;
                if (view == null) {
                    C19981l.m26531m("classicalPrestoTooltipViewLayout");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = C15557f1.m19400d(albumFragment.requireContext()) + num.intValue();
                view.setLayoutParams(marginLayoutParams);
                return Unit.f64582a;
            case 4:
                ManageCollaboratorsFragment manageCollaboratorsFragment = (ManageCollaboratorsFragment) obj2;
                manageCollaboratorsFragment.m15497d1().queryPlaylistCollaborators(manageCollaboratorsFragment.m15497d1().isHost());
                return Unit.f64582a;
            case 5:
                C11590T0 viewModelResult = (C11590T0) obj;
                C19981l.m26525g(viewModelResult, "viewModelResult");
                EnumC11592U0 enumC11592U0 = viewModelResult.f41890a;
                Objects.toString(enumC11592U0);
                StorePageFragment storePageFragment = (StorePageFragment) obj2;
                if (enumC11592U0 == EnumC11592U0.SUCCESS) {
                    storePageFragment.mo15666D1((Response) viewModelResult.f41892c);
                } else {
                    storePageFragment.mo15665C1(viewModelResult.f41891b);
                }
                return Unit.f64582a;
            case 6:
                Throwable th2 = (Throwable) obj;
                LibraryRecyclerContentFragment libraryRecyclerContentFragment = (LibraryRecyclerContentFragment) obj2;
                libraryRecyclerContentFragment.f45340a0 = null;
                if (th2 == null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC1296f(libraryRecyclerContentFragment, i10));
                } else {
                    th2.toString();
                }
                return Unit.f64582a;
            case 7:
                return MediaAssetCacheManager._init_$lambda$0((MediaAssetCacheManager.UpdatedListener) obj2, (Throwable) obj);
            case 8:
                C20052b1 c20052b1 = (C20052b1) obj2;
                C20082l1 c20082l1 = c20052b1.f64775T;
                long jMo26999i = ((C6543c) obj).f22019a;
                InterfaceC20458A interfaceC20458AM26616b = c20082l1.m26616b();
                if (interfaceC20458AM26616b != null && interfaceC20458AM26616b.mo26998b()) {
                    jMo26999i = interfaceC20458AM26616b.mo26999i(jMo26999i);
                }
                int iM26618d = c20052b1.f64775T.m26618d(jMo26999i, true);
                if (iM26618d >= 0) {
                    c20052b1.f64774Q.m26631j(C4130u0.m6260d(iM26618d, iM26618d));
                }
                c20052b1.f64776U.m26984z(EnumC9597F0.Cursor, jMo26999i);
                return Unit.f64582a;
            default:
                InterfaceC6502E StackedListScreen = (InterfaceC6502E) obj;
                int i13 = RadioScheduleFragment.f49582d;
                C19981l.m26525g(StackedListScreen, "$this$StackedListScreen");
                InterfaceC6502E.m8744f(StackedListScreen, null, new C1852h(746048422, ((RadioScheduleFragment) obj2).new C14278d(), true), 3);
                InterfaceC6502E.m8744f(StackedListScreen, null, C21145a.f68785a, 3);
                return Unit.f64582a;
        }
    }
}
