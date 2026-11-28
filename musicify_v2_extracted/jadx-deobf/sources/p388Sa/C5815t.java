package p388Sa;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.profiles2.ArtistInfoFragment;
import com.apple.android.music.replayinapp.ReplayRoomFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.settings2.model.DownloadedMusicViewModel;
import com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p112F3.C1255m;
import p438V0.C7017y;
import p567b9.AbstractC9873Z;
import p786o1.C21004i;
import p786o1.C21024s;
import p803oi.InterfaceC21222a;
import p822q0.C21745I;
import p822q0.C21817o;
import p822q0.C21819p;
import p822q0.C21822q0;
import p822q0.C21835x;
import p905v0.C23611a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Sa.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5815t implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19559a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19560b;

    public /* synthetic */ C5815t(Object obj, int i10) {
        this.f19559a = i10;
        this.f19560b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f19560b;
        switch (this.f19559a) {
            case 0:
                return DownloadedMusicViewModel.querySections$lambda$10((DownloadedMusicViewModel) obj);
            case 1:
                int i10 = AbstractC9873Z.f36008c;
                Application application = ((AbstractC9873Z) obj).requireActivity().getApplication();
                C19981l.m26523e(application, "null cannot be cast to non-null type com.apple.android.music.AppleMusicApplication");
                return ((AppleMusicApplication) application).m15187e();
            case 2:
                ((InterfaceC21222a) obj).invoke();
                return Unit.f64582a;
            case 3:
                int i11 = LibraryComposeContentFragment.f45610U;
                return Boolean.valueOf(((LibraryState) ((InterfaceC25623t0) obj).getValue()) == LibraryState.LIBRARY_EDIT_PINS);
            case 4:
                int i12 = InternalDebugSettingsFragment.f50743l0;
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) obj;
                if (internalDebugSettingsFragment.getContext() != null) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse("music://itunes.apple.com/sonosAuth?callbackUrl=sonos-2"));
                    internalDebugSettingsFragment.startActivity(intent);
                }
                return Unit.f64582a;
            case 5:
                return UIAuthCoordinator.idMSBagService_delegate$lambda$0((UIAuthCoordinator) obj);
            case 6:
                int i13 = ArtistInfoFragment.f49171b;
                ArtistInfoFragment artistInfoFragment = (ArtistInfoFragment) obj;
                if (artistInfoFragment.isAdded()) {
                    C0953M.m1666g(artistInfoFragment).m6721f();
                }
                return Unit.f64582a;
            case 7:
                C21745I c21745i = (C21745I) obj;
                long j10 = ((C7017y) C21004i.m27763a(c21745i, C21835x.f71034a)).f23614a;
                if (((C21817o) C21004i.m27763a(c21745i, C21819p.f70954a)).m28497d()) {
                    return ((double) C1255m.m2179D(j10)) > 0.5d ? C21822q0.f70958c : C21822q0.f70959d;
                }
                return C21822q0.f70960e;
            case 8:
                return Artwork.lazyJsonString_delegate$lambda$14((Artwork) obj);
            case 9:
                C21024s.m27795a((C23611a) obj);
                return Unit.f64582a;
            default:
                return ReplayRoomFragment.rememberActionItems$lambda$8$lambda$6((ReplayRoomFragment) obj);
        }
    }
}
