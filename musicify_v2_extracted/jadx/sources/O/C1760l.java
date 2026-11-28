package O;

import Sa.EnumC2148w;
import T0.InterfaceC2347o;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.profiles2.ArtistFragment;
import com.apple.android.music.profiles2.ArtistInfoFragment;
import com.apple.android.music.replayinapp.ReplayRoomFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.settings2.model.DownloadedMusicViewModel;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import kotlin.Unit;
import p446w0.DialogC6473p2;
import p506z0.C7012z0;

/* JADX INFO: renamed from: O.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1760l implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14077b;

    public /* synthetic */ C1760l(Object obj, int i10) {
        this.f14076a = i10;
        this.f14077b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f14077b;
        switch (this.f14076a) {
            case 0:
                C1768p c1768p = (C1768p) obj;
                T value = c1768p.l.getValue();
                if (value != 0) {
                    return value;
                }
                C7012z0 c7012z0 = c1768p.f14169j;
                boolean zIsNaN = Float.isNaN(c7012z0.a());
                p506z0.C0 c10 = c1768p.f14166g;
                if (zIsNaN) {
                    return c10.getValue();
                }
                Object objB = c1768p.c().b(c7012z0.a());
                return objB == null ? c10.getValue() : objB;
            case 1:
                return DownloadedMusicViewModel.querySections$lambda$11((DownloadedMusicViewModel) obj);
            case 2:
                ((InterfaceC2347o) obj).x(true);
                return Unit.f62964a;
            case 3:
                return Long.valueOf(((p311p0.Z) obj).a());
            case 4:
                return ((LibraryMainContentEpoxyController) obj).createViewController();
            case 5:
                int i10 = InternalDebugSettingsFragment.f49374l0;
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) obj;
                InternalDebugSettingsViewModel internalDebugSettingsViewModelV1 = internalDebugSettingsFragment.v1();
                EnumC2148w enumC2148w = EnumC2148w.CHROMECAST_APP_ID;
                String string = internalDebugSettingsFragment.getString(R.string.qa_uat_cast_application_id);
                kotlin.jvm.internal.l.f(string, "getString(...)");
                p202ja.B b10 = p202ja.B.f60375a;
                internalDebugSettingsViewModelV1.showSelectionDialog(enumC2148w, (String) p202ja.B.b().d(p202ja.B.f60378d, string));
                return Unit.f62964a;
            case 6:
                int i11 = ArtistFragment.f47871f;
                Bundle bundle = new Bundle();
                DialogHostFragmentKt.b(bundle);
                M9.p.p(E1.M.g((ArtistFragment) obj), R.id.downloading_fragment, bundle, null, null, 12);
                return Unit.f62964a;
            case 7:
                int i12 = ArtistInfoFragment.f47881b;
                com.apple.android.music.metrics.c.i((ArtistInfoFragment) obj, null);
                return Unit.f62964a;
            case 8:
                return Artwork._init_$lambda$29((Artwork) obj);
            case 9:
                ((DialogC6473p2) obj).f79589d.invoke();
                return Unit.f62964a;
            default:
                return ReplayRoomFragment.rememberActionItems$lambda$8$lambda$7((ReplayRoomFragment) obj);
        }
    }
}
