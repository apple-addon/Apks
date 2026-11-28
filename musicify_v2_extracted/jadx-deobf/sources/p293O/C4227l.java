package p293O;

import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.profiles2.ArtistFragment;
import com.apple.android.music.profiles2.ArtistInfoFragment;
import com.apple.android.music.replayinapp.ReplayRoomFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.settings2.model.DownloadedMusicViewModel;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p262M9.C3671p;
import p388Sa.EnumC5818w;
import p398T0.InterfaceC6251o;
import p712ja.C19367B;
import p803oi.InterfaceC21222a;
import p807p0.InterfaceC21321Z;
import p920w0.DialogC24168p2;
import p984z0.C25512C0;
import p984z0.C25641z0;

/* JADX INFO: renamed from: O.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4227l implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14254a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14255b;

    public /* synthetic */ C4227l(Object obj, int i10) {
        this.f14254a = i10;
        this.f14255b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f14255b;
        switch (this.f14254a) {
            case 0:
                C4239p c4239p = (C4239p) obj;
                T value = c4239p.f14350l.getValue();
                if (value != 0) {
                    return value;
                }
                C25641z0 c25641z0 = c4239p.f14348j;
                boolean zIsNaN = Float.isNaN(c25641z0.mo31756a());
                C25512C0 c25512c0 = c4239p.f14345g;
                if (zIsNaN) {
                    return c25512c0.getValue();
                }
                Object objMo6360b = c4239p.m6414c().mo6360b(c25641z0.mo31756a());
                return objMo6360b == null ? c25512c0.getValue() : objMo6360b;
            case 1:
                return DownloadedMusicViewModel.querySections$lambda$11((DownloadedMusicViewModel) obj);
            case 2:
                ((InterfaceC6251o) obj).mo8556x(true);
                return Unit.f64582a;
            case 3:
                return Long.valueOf(((InterfaceC21321Z) obj).m28073a());
            case 4:
                return ((LibraryMainContentEpoxyController) obj).createViewController();
            case 5:
                int i10 = InternalDebugSettingsFragment.f50743l0;
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) obj;
                InternalDebugSettingsViewModel internalDebugSettingsViewModelM19002v1 = internalDebugSettingsFragment.m19002v1();
                EnumC5818w enumC5818w = EnumC5818w.CHROMECAST_APP_ID;
                String string = internalDebugSettingsFragment.getString(R.string.qa_uat_cast_application_id);
                C19981l.m26524f(string, "getString(...)");
                C19367B c19367b = C19367B.f61946a;
                internalDebugSettingsViewModelM19002v1.showSelectionDialog(enumC5818w, (String) C19367B.m25674b().m25679d(C19367B.f61949d, string));
                return Unit.f64582a;
            case 6:
                int i11 = ArtistFragment.f49161f;
                Bundle bundle = new Bundle();
                DialogHostFragmentKt.m15259b(bundle);
                C3671p.m5699p(C0953M.m1666g((ArtistFragment) obj), R.id.downloading_fragment, bundle, null, null, 12);
                return Unit.f64582a;
            case 7:
                int i12 = ArtistInfoFragment.f49171b;
                C13332c.m16938i((ArtistInfoFragment) obj, null);
                return Unit.f64582a;
            case 8:
                return Artwork._init_$lambda$29((Artwork) obj);
            case 9:
                ((DialogC24168p2) obj).f81400d.invoke();
                return Unit.f64582a;
            default:
                return ReplayRoomFragment.rememberActionItems$lambda$8$lambda$7((ReplayRoomFragment) obj);
        }
    }
}
