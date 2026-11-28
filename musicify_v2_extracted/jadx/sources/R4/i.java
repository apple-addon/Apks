package R4;

import O.C1768p;
import O4.G;
import S1.I;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.profiles2.ArtistViewModel;
import com.apple.android.music.settings.fragment.GiftCardRedeemDialog;
import com.apple.android.music.social.fragments.SocialProfileRoomFragment;
import com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse;
import com.apple.android.music.ui.modal.K0;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState;
import com.google.gson.Gson;
import java.util.HashMap;
import kotlin.Unit;
import p242la.C5328d;
import p506z0.InterfaceC7000t0;
import p506z0.S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16879b;

    public /* synthetic */ i(Object obj, int i10) {
        this.f16878a = i10;
        this.f16879b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        WindowManager.LayoutParams attributes;
        Object obj2 = this.f16879b;
        switch (this.f16878a) {
            case 0:
                G destination = (G) obj;
                kotlin.jvm.internal.l.g(destination, "destination");
                return Boolean.valueOf(!((m) obj2).l.containsKey(Integer.valueOf(destination.f14633b.f16919e)));
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((com.apple.android.music.settings2.model.b.AbstractC0601b.e) ((com.apple.android.music.settings2.model.b.AbstractC0601b) obj2)).f49977f.invoke(bool);
                return Unit.f62964a;
            case 2:
                O1.c offset = (O1.c) obj;
                kotlin.jvm.internal.l.g(offset, "$this$offset");
                return new O1.j((((long) p347qi.a.b(((C1768p) obj2).e())) << 32) | (((long) 0) & 4294967295L));
            case 3:
                String str = (String) obj2;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?");
                try {
                    cVarJ0.J(1, str);
                    cVarJ0.H0();
                    return Integer.valueOf(D0.n.g(_connection));
                } finally {
                    cVarJ0.close();
                }
            case 4:
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                ((PlaylistEditCoverFragment) obj2).onBackPressed();
                return Unit.f62964a;
            case 5:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                HashMap<String, String> map2 = PlaylistEditFragment.f38861e;
                ((InterfaceC7000t0) obj2).setValue(bool2);
                return Unit.f62964a;
            case 6:
                return MusicContentFragment$initializePlayerUI$1.onChanged$lambda$0((MusicContentFragment) obj2, (Integer) obj);
            case 7:
                G7.a.C0056a c0056a = (G7.a.C0056a) obj;
                String str2 = c0056a.f5071a;
                if (((RedeemCodeResponse) new Gson().fromJson(c0056a.f5072b, RedeemCodeResponse.class)).getCustomizedThankYouPageURL() != null) {
                    ((GiftCardRedeemDialog) obj2).d1().postRedeemCodeDetails();
                }
                return Unit.f62964a;
            case 8:
                p079db.g person = (p079db.g) obj;
                kotlin.jvm.internal.l.g(person, "person");
                int i10 = SocialProfileRoomFragment.f50080c;
                ((SocialProfileRoomFragment) obj2).t1().toggleFollow(person);
                return Unit.f62964a;
            case 9:
                S DisposableEffect = (S) obj;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                ViewParent parent = ((View) obj2).getParent();
                Integer numValueOf = null;
                I i11 = parent instanceof I ? (I) parent : null;
                Window window = i11 != null ? i11.getWindow() : null;
                if (window != null && (attributes = window.getAttributes()) != null) {
                    numValueOf = Integer.valueOf(attributes.softInputMode);
                }
                if (window != null) {
                    window.setSoftInputMode(48);
                }
                return new K0(numValueOf, window);
            case 10:
                return ModalBottomSheetState.Modal.startClosing$lambda$1((ModalBottomSheetState.Modal) obj2, (Throwable) obj);
            case 11:
                MediaEntity entity = (MediaEntity) obj;
                kotlin.jvm.internal.l.g(entity, "entity");
                ((C5328d) obj2).f63902k.invoke(entity);
                return Unit.f62964a;
            case 12:
                return ArtistViewModel.schedulePageRefresh$lambda$10((ArtistViewModel) obj2, (Throwable) obj);
            default:
                String it = (String) obj;
                kotlin.jvm.internal.l.g(it, "it");
                ((com.apple.android.music.widget.charts.a) obj2).g1().onSearchQueryChange(it);
                return Unit.f62964a;
        }
    }
}
