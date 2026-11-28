package p064Ck;

import ai.C8537n;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.profiles2.ArtistFragment;
import com.apple.android.music.replayinapp.ReplayRoomFragment;
import com.apple.android.music.social.fragments.SocialEditProfileFragment;
import com.apple.mediaservices.amsfacade.internal.AmsApiImpl;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import la.C20173L1;
import p437V.C6924Z;
import p437V.InterfaceC6904E;
import p558b0.InterfaceC9700m1;
import p628f.C18351j;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p920w0.C24230y1;
import p920w0.InterfaceC23960N4;

/* JADX INFO: renamed from: Ck.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0673V implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2277a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2278b;

    public /* synthetic */ C0673V(Object obj, int i10) {
        this.f2277a = i10;
        this.f2278b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        long jMo9282c;
        Object obj = this.f2278b;
        switch (this.f2277a) {
            case 0:
                InterfaceC6904E interfaceC6904EM9318i = ((C6924Z) obj).m9318i();
                int i10 = C0676Y.a.f2290a[interfaceC6904EM9318i.mo9280a().ordinal()];
                if (i10 == 1) {
                    jMo9282c = interfaceC6904EM9318i.mo9282c() & 4294967295L;
                } else {
                    if (i10 != 2) {
                        throw new C8537n();
                    }
                    jMo9282c = interfaceC6904EM9318i.mo9282c() >> 32;
                }
                return Float.valueOf(((int) jMo9282c) * 0.05f);
            case 1:
                return "update(): PATCH rejected for " + ((Map) obj).keySet();
            case 2:
                ((InterfaceC9700m1) obj).mo14030a();
                return Unit.f64582a;
            case 3:
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj;
                playlistEditFragment.m15517A1().undo();
                PlaylistEditFragment.m15514C1(playlistEditFragment, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.UNDO, null, playlistEditFragment.getMetricPageId(), null, null, 492);
                return Unit.f64582a;
            case 4:
                ((SocialEditProfileFragment) obj).m19136g1().loadEditProfile();
                return Unit.f64582a;
            case 5:
                return AmsApiImpl.uiAuthCoordinator_delegate$lambda$3((AmsApiImpl) obj);
            case 6:
                return Boolean.valueOf(HTTPResponse.isStatusCodeClientError_delegate$lambda$8((HTTPResponse) obj));
            case 7:
                ((C18351j) obj).mo12333a("android.permission.ACCESS_COARSE_LOCATION", null);
                return Unit.f64582a;
            case 8:
                int i11 = ArtistFragment.f49161f;
                ArtistFragment artistFragment = (ArtistFragment) obj;
                return new C20173L1(artistFragment.requireActivity(), artistFragment.getArguments());
            case 9:
                ((InterfaceC21233l) obj).invoke(new C24230y1(0));
                return Unit.f64582a;
            case 10:
                ((InterfaceC23960N4) obj).dismiss();
                return Unit.f64582a;
            default:
                return ReplayRoomFragment.shareAction$lambda$14((ReplayRoomFragment) obj);
        }
    }
}
