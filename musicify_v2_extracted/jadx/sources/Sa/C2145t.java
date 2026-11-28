package Sa;

import V0.C2558y;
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
import p291o1.C5567i;
import p291o1.C5583s;
import p331q0.C5775o;
import p331q0.C5777p;
import p331q0.C5780q0;
import p331q0.C5792x;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Sa.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2145t implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19313b;

    public /* synthetic */ C2145t(Object obj, int i10) {
        this.f19312a = i10;
        this.f19313b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f19313b;
        switch (this.f19312a) {
            case 0:
                return DownloadedMusicViewModel.querySections$lambda$10((DownloadedMusicViewModel) obj);
            case 1:
                int i10 = p033b9.Z.f35461c;
                Application application = ((p033b9.Z) obj).requireActivity().getApplication();
                kotlin.jvm.internal.l.e(application, "null cannot be cast to non-null type com.apple.android.music.AppleMusicApplication");
                return ((AppleMusicApplication) application).e();
            case 2:
                ((p308oi.a) obj).invoke();
                return Unit.f62964a;
            case 3:
                int i11 = LibraryComposeContentFragment.f44381U;
                return Boolean.valueOf(((LibraryState) ((InterfaceC7000t0) obj).getValue()) == LibraryState.LIBRARY_EDIT_PINS);
            case 4:
                int i12 = InternalDebugSettingsFragment.f49374l0;
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) obj;
                if (internalDebugSettingsFragment.getContext() != null) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse("music://itunes.apple.com/sonosAuth?callbackUrl=sonos-2"));
                    internalDebugSettingsFragment.startActivity(intent);
                }
                return Unit.f62964a;
            case 5:
                return UIAuthCoordinator.idMSBagService_delegate$lambda$0((UIAuthCoordinator) obj);
            case 6:
                int i13 = ArtistInfoFragment.f47881b;
                ArtistInfoFragment artistInfoFragment = (ArtistInfoFragment) obj;
                if (artistInfoFragment.isAdded()) {
                    E1.M.g(artistInfoFragment).f();
                }
                return Unit.f62964a;
            case 7:
                p331q0.I i14 = (p331q0.I) obj;
                long j10 = ((C2558y) C5567i.a(i14, C5792x.f69329a)).f23313a;
                if (((C5775o) C5567i.a(i14, C5777p.f69253a)).d()) {
                    return ((double) F3.m.D(j10)) > 0.5d ? C5780q0.f69257c : C5780q0.f69258d;
                }
                return C5780q0.f69259e;
            case 8:
                return Artwork.lazyJsonString_delegate$lambda$14((Artwork) obj);
            case 9:
                C5583s.a((p428v0.a) obj);
                return Unit.f62964a;
            default:
                return ReplayRoomFragment.rememberActionItems$lambda$8$lambda$6((ReplayRoomFragment) obj);
        }
    }
}
