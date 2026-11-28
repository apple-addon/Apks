package p388Sa;

import androidx.room.C9491j;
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
import mc.C20618O;
import mc.C20640o;
import mc.InterfaceC20626a;
import p389Sb.C6138s1;
import p389Sb.InterfaceC6096m1;
import p418U.C6509L;
import p558b0.InterfaceC9700m1;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Sa.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5813r implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19555a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19556b;

    public /* synthetic */ C5813r(Object obj, int i10) {
        this.f19555a = i10;
        this.f19556b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f19556b;
        switch (this.f19555a) {
            case 0:
                return DownloadedMusicViewModel.querySections$lambda$7((DownloadedMusicViewModel) obj);
            case 1:
                ((C9491j) obj).getClass();
                return Unit.f64582a;
            case 2:
                ((InterfaceC9700m1) obj).onCancel();
                return Unit.f64582a;
            case 3:
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj;
                playlistEditFragment.m15517A1().redo();
                PlaylistEditFragment.m15514C1(playlistEditFragment, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.REDO, null, playlistEditFragment.getMetricPageId(), null, null, 492);
                return Unit.f64582a;
            case 4:
                C6138s1 c6138s1 = ((SocialEditProfileFragment) obj).f51404f;
                if (c6138s1 != null) {
                    InterfaceC6096m1.m8431a(c6138s1, null, 3);
                }
                return Unit.f64582a;
            case 5:
                return AmsApiImpl.iCloudCoordinator_delegate$lambda$5((AmsApiImpl) obj);
            case 6:
                return Boolean.valueOf(HTTPResponse.isStatusCodeServerError_delegate$lambda$9((HTTPResponse) obj));
            case 7:
                return ArtistFragment.m17632t1((ArtistFragment) obj);
            case 8:
                InterfaceC20626a interfaceC20626a = (InterfaceC20626a) obj;
                interfaceC20626a.getClass();
                if (interfaceC20626a instanceof C20640o) {
                    C20618O c20618o = C20618O.f66915a;
                    C20640o c20640o = (C20640o) interfaceC20626a;
                    Integer num = c20640o.f67059h;
                    C20618O.m27182k(c20618o, c20640o.f67055d, num != null ? num.intValue() : 0, false, 4);
                } else {
                    C20618O.m27182k(C20618O.f66915a, interfaceC20626a.mo27167a(), 0, false, 6);
                }
                return Unit.f64582a;
            case 9:
                return Float.valueOf((int) (((C6509L) obj).m8759j().mo8796c() & 4294967295L));
            default:
                return ReplayRoomFragment.shareAction$lambda$16((ReplayRoomFragment) obj);
        }
    }
}
