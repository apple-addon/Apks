package Sa;

import Sb.C2279s1;
import Sb.InterfaceC2238m1;
import androidx.room.C2976j;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.profiles2.ArtistFragment;
import com.apple.android.music.replayinapp.ReplayRoomFragment;
import com.apple.android.music.settings2.model.DownloadedMusicViewModel;
import com.apple.android.music.social.fragments.SocialEditProfileFragment;
import com.apple.mediaservices.amsfacade.internal.AmsApiImpl;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import java.util.HashMap;
import kotlin.Unit;
import p024b0.InterfaceC3024m1;
import p263mc.C5496o;
import p263mc.InterfaceC5482a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19309b;

    public /* synthetic */ r(Object obj, int i10) {
        this.f19308a = i10;
        this.f19309b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f19309b;
        switch (this.f19308a) {
            case 0:
                return DownloadedMusicViewModel.querySections$lambda$7((DownloadedMusicViewModel) obj);
            case 1:
                ((C2976j) obj).getClass();
                return Unit.f62964a;
            case 2:
                ((InterfaceC3024m1) obj).onCancel();
                return Unit.f62964a;
            case 3:
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj;
                playlistEditFragment.A1().redo();
                PlaylistEditFragment.C1(playlistEditFragment, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.REDO, null, playlistEditFragment.getMetricPageId(), null, null, 492);
                return Unit.f62964a;
            case 4:
                C2279s1 c2279s1 = ((SocialEditProfileFragment) obj).f50033f;
                if (c2279s1 != null) {
                    InterfaceC2238m1.a(c2279s1, null, 3);
                }
                return Unit.f62964a;
            case 5:
                return AmsApiImpl.iCloudCoordinator_delegate$lambda$5((AmsApiImpl) obj);
            case 6:
                return Boolean.valueOf(HTTPResponse.isStatusCodeServerError_delegate$lambda$9((HTTPResponse) obj));
            case 7:
                return ArtistFragment.t1((ArtistFragment) obj);
            case 8:
                InterfaceC5482a interfaceC5482a = (InterfaceC5482a) obj;
                interfaceC5482a.getClass();
                if (interfaceC5482a instanceof C5496o) {
                    p263mc.O o10 = p263mc.O.f65263a;
                    C5496o c5496o = (C5496o) interfaceC5482a;
                    Integer num = c5496o.f65405h;
                    p263mc.O.k(o10, c5496o.f65401d, num != null ? num.intValue() : 0, false, 4);
                } else {
                    p263mc.O.k(p263mc.O.f65263a, interfaceC5482a.a(), 0, false, 6);
                }
                return Unit.f62964a;
            case 9:
                return Float.valueOf((int) (((U.L) obj).j().c() & 4294967295L));
            default:
                return ReplayRoomFragment.shareAction$lambda$16((ReplayRoomFragment) obj);
        }
    }
}
