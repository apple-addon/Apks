package Sa;

import android.content.Context;
import android.os.Bundle;
import androidx.room.C2976j;
import com.apple.android.music.R;
import com.apple.android.music.profiles2.ArtistFragment;
import com.apple.android.music.profiles2.ArtistInfoFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.settings2.model.DownloadedMusicViewModel;
import com.apple.mediaservices.amsfacade.internal.AmsApiImpl;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import com.google.android.exoplayer2.util.Log;
import kotlin.Pair;
import kotlin.Unit;
import p242la.U0;
import p506z0.InterfaceC6995q0;

/* JADX INFO: renamed from: Sa.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2144s implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19311b;

    public /* synthetic */ C2144s(Object obj, int i10) {
        this.f19310a = i10;
        this.f19311b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Context context;
        Object obj = this.f19311b;
        switch (this.f19310a) {
            case 0:
                return DownloadedMusicViewModel.querySections$lambda$8((DownloadedMusicViewModel) obj);
            case 1:
                Log.d("PlaylistMetalShader", "Generation loading message completed: " + ((String) obj));
                return Unit.f62964a;
            case 2:
                ((C2976j) obj).getClass();
                return Unit.f62964a;
            case 3:
                int i10 = InternalDebugSettingsFragment.f49374l0;
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) obj;
                androidx.fragment.app.G childFragmentManager = internalDebugSettingsFragment.getChildFragmentManager();
                kotlin.jvm.internal.l.f(childFragmentManager, "getChildFragmentManager(...)");
                if (!childFragmentManager.Q() && (context = internalDebugSettingsFragment.getContext()) != null) {
                    Boolean bool = Boolean.TRUE;
                    M9.p.d(context, R.id.whatsnew_and_gdpr, p352r2.c.a(new Pair("needs_privacy_acceptance", bool), new Pair("show_whats_new", bool), new Pair("debug_ui_mode", bool)), 4);
                }
                return Unit.f62964a;
            case 4:
                return AmsApiImpl.mediaTokenProvider_delegate$lambda$6((AmsApiImpl) obj);
            case 5:
                return HTTPResponse.metrics_delegate$lambda$10((HTTPResponse) obj);
            case 6:
                int i11 = ArtistFragment.f47871f;
                Context contextRequireContext = ((ArtistFragment) obj).requireContext();
                kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
                return new com.apple.android.music.collection.mediaapi.controller.b(contextRequireContext, false, false, Boolean.FALSE);
            case 7:
                int i12 = ArtistInfoFragment.f47881b;
                Bundle arguments = ((ArtistInfoFragment) obj).getArguments();
                if (arguments != null) {
                    return (U0) p352r2.b.a(arguments, "artist_info_data", U0.class);
                }
                return null;
            default:
                return Float.valueOf(((InterfaceC6995q0) obj).a());
        }
    }
}
