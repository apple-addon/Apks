package p361R4;

import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.p586ui.modal.C15382K0;
import com.apple.android.music.profiles2.ArtistViewModel;
import com.apple.android.music.settings.fragment.GiftCardRedeemDialog;
import com.apple.android.music.settings2.model.AbstractC15100b;
import com.apple.android.music.social.fragments.SocialProfileRoomFragment;
import com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse;
import com.apple.android.music.widget.charts.C15643a;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState;
import com.google.gson.Gson;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20227d;
import p066D0.C0744n;
import p137G7.C1573a;
import p293O.C4239p;
import p295O1.C4296j;
import p295O1.InterfaceC4289c;
import p298O4.C4350G;
import p379S1.InterfaceC5685I;
import p602db.C18081g;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p837qi.C22829a;
import p984z0.C25549S;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: R4.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5012i implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17092a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f17093b;

    public /* synthetic */ C5012i(Object obj, int i10) {
        this.f17092a = i10;
        this.f17093b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        WindowManager.LayoutParams attributes;
        Object obj2 = this.f17093b;
        switch (this.f17092a) {
            case 0:
                C4350G destination = (C4350G) obj;
                C19981l.m26525g(destination, "destination");
                return Boolean.valueOf(!((C5016m) obj2).f17114l.containsKey(Integer.valueOf(destination.f14820b.f17135e)));
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((AbstractC15100b.b.e) ((AbstractC15100b.b) obj2)).f51348f.invoke(bool);
                return Unit.f64582a;
            case 2:
                InterfaceC4289c offset = (InterfaceC4289c) obj;
                C19981l.m26525g(offset, "$this$offset");
                return new C4296j((((long) C22829a.m29134b(((C4239p) obj2).m6416e())) << 32) | (((long) 0) & 4294967295L));
            case 3:
                String str = (String) obj2;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    interfaceC21052cMo24558J0.mo13839H0();
                    return Integer.valueOf(C0744n.m1356g(_connection));
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            case 4:
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                ((PlaylistEditCoverFragment) obj2).onBackPressed();
                return Unit.f64582a;
            case 5:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                HashMap<String, String> map2 = PlaylistEditFragment.f40032e;
                ((InterfaceC25623t0) obj2).setValue(bool2);
                return Unit.f64582a;
            case 6:
                return MusicContentFragment$initializePlayerUI$1.onChanged$lambda$0((MusicContentFragment) obj2, (Integer) obj);
            case 7:
                C1573a.a aVar = (C1573a.a) obj;
                String str2 = aVar.f5109a;
                if (((RedeemCodeResponse) new Gson().fromJson(aVar.f5110b, RedeemCodeResponse.class)).getCustomizedThankYouPageURL() != null) {
                    ((GiftCardRedeemDialog) obj2).m18963d1().postRedeemCodeDetails();
                }
                return Unit.f64582a;
            case 8:
                C18081g person = (C18081g) obj;
                C19981l.m26525g(person, "person");
                int i10 = SocialProfileRoomFragment.f51451c;
                ((SocialProfileRoomFragment) obj2).m19145t1().toggleFollow(person);
                return Unit.f64582a;
            case 9:
                C25549S DisposableEffect = (C25549S) obj;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                ViewParent parent = ((View) obj2).getParent();
                Integer numValueOf = null;
                InterfaceC5685I interfaceC5685I = parent instanceof InterfaceC5685I ? (InterfaceC5685I) parent : null;
                Window window = interfaceC5685I != null ? interfaceC5685I.getWindow() : null;
                if (window != null && (attributes = window.getAttributes()) != null) {
                    numValueOf = Integer.valueOf(attributes.softInputMode);
                }
                if (window != null) {
                    window.setSoftInputMode(48);
                }
                return new C15382K0(numValueOf, window);
            case 10:
                return ModalBottomSheetState.Modal.startClosing$lambda$1((ModalBottomSheetState.Modal) obj2, (Throwable) obj);
            case 11:
                MediaEntity entity = (MediaEntity) obj;
                C19981l.m26525g(entity, "entity");
                ((C20227d) obj2).f65536k.invoke(entity);
                return Unit.f64582a;
            case 12:
                return ArtistViewModel.schedulePageRefresh$lambda$10((ArtistViewModel) obj2, (Throwable) obj);
            default:
                String it = (String) obj;
                C19981l.m26525g(it, "it");
                ((C15643a) obj2).m19508g1().onSearchQueryChange(it);
                return Unit.f64582a;
        }
    }
}
