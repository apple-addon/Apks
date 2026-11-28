package p388Sa;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.AbstractC8989G;
import androidx.room.C9491j;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.profiles2.ArtistFragment;
import com.apple.android.music.profiles2.ArtistInfoFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.settings2.model.DownloadedMusicViewModel;
import com.apple.mediaservices.amsfacade.internal.AmsApiImpl;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import com.google.android.exoplayer2.util.Log;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20198U0;
import p262M9.C3671p;
import p803oi.InterfaceC21222a;
import p843r2.C22901b;
import p843r2.C22902c;
import p984z0.InterfaceC25614q0;

/* JADX INFO: renamed from: Sa.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5814s implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19557a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19558b;

    public /* synthetic */ C5814s(Object obj, int i10) {
        this.f19557a = i10;
        this.f19558b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Context context;
        Object obj = this.f19558b;
        switch (this.f19557a) {
            case 0:
                return DownloadedMusicViewModel.querySections$lambda$8((DownloadedMusicViewModel) obj);
            case 1:
                Log.m20250d("PlaylistMetalShader", "Generation loading message completed: " + ((String) obj));
                return Unit.f64582a;
            case 2:
                ((C9491j) obj).getClass();
                return Unit.f64582a;
            case 3:
                int i10 = InternalDebugSettingsFragment.f50743l0;
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) obj;
                AbstractC8989G childFragmentManager = internalDebugSettingsFragment.getChildFragmentManager();
                C19981l.m26524f(childFragmentManager, "getChildFragmentManager(...)");
                if (!childFragmentManager.m12166Q() && (context = internalDebugSettingsFragment.getContext()) != null) {
                    Boolean bool = Boolean.TRUE;
                    C3671p.m5687d(context, R.id.whatsnew_and_gdpr, C22902c.m29230a(new Pair("needs_privacy_acceptance", bool), new Pair("show_whats_new", bool), new Pair("debug_ui_mode", bool)), 4);
                }
                return Unit.f64582a;
            case 4:
                return AmsApiImpl.mediaTokenProvider_delegate$lambda$6((AmsApiImpl) obj);
            case 5:
                return HTTPResponse.metrics_delegate$lambda$10((HTTPResponse) obj);
            case 6:
                int i11 = ArtistFragment.f49161f;
                Context contextRequireContext = ((ArtistFragment) obj).requireContext();
                C19981l.m26524f(contextRequireContext, "requireContext(...)");
                return new C10746b(contextRequireContext, false, false, Boolean.FALSE);
            case 7:
                int i12 = ArtistInfoFragment.f49171b;
                Bundle arguments = ((ArtistInfoFragment) obj).getArguments();
                if (arguments != null) {
                    return (C20198U0) C22901b.m29227a(arguments, "artist_info_data", C20198U0.class);
                }
                return null;
            default:
                return Float.valueOf(((InterfaceC25614q0) obj).mo31756a());
        }
    }
}
