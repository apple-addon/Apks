package Ck;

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
import p024b0.InterfaceC3024m1;
import p242la.L1;
import p446w0.C6534y1;
import p446w0.N4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class V implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2279b;

    public /* synthetic */ V(Object obj, int i10) {
        this.f2278a = i10;
        this.f2279b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        long jC;
        Object obj = this.f2279b;
        switch (this.f2278a) {
            case 0:
                V.E eI = ((V.Z) obj).i();
                int i10 = Y.a.f2291a[eI.a().ordinal()];
                if (i10 == 1) {
                    jC = eI.c() & 4294967295L;
                } else {
                    if (i10 != 2) {
                        throw new p020ai.n();
                    }
                    jC = eI.c() >> 32;
                }
                return Float.valueOf(((int) jC) * 0.05f);
            case 1:
                return "update(): PATCH rejected for " + ((Map) obj).keySet();
            case 2:
                ((InterfaceC3024m1) obj).a();
                return Unit.f62964a;
            case 3:
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj;
                playlistEditFragment.A1().undo();
                PlaylistEditFragment.C1(playlistEditFragment, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.UNDO, null, playlistEditFragment.getMetricPageId(), null, null, 492);
                return Unit.f62964a;
            case 4:
                ((SocialEditProfileFragment) obj).g1().loadEditProfile();
                return Unit.f62964a;
            case 5:
                return AmsApiImpl.uiAuthCoordinator_delegate$lambda$3((AmsApiImpl) obj);
            case 6:
                return Boolean.valueOf(HTTPResponse.isStatusCodeClientError_delegate$lambda$8((HTTPResponse) obj));
            case 7:
                ((p110f.j) obj).a("android.permission.ACCESS_COARSE_LOCATION", null);
                return Unit.f62964a;
            case 8:
                int i11 = ArtistFragment.f47871f;
                ArtistFragment artistFragment = (ArtistFragment) obj;
                return new L1(artistFragment.requireActivity(), artistFragment.getArguments());
            case 9:
                ((p308oi.l) obj).invoke(new C6534y1(0));
                return Unit.f62964a;
            case 10:
                ((N4) obj).dismiss();
                return Unit.f62964a;
            default:
                return ReplayRoomFragment.shareAction$lambda$14((ReplayRoomFragment) obj);
        }
    }
}
