package Sa;

import I.C1231c;
import android.net.Uri;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.icloud2.fragment.FamilySetupFragment;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.player2.FullScreenVideoViewModel;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.settings2.model.CrossfadeSettingsViewModel;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.android.music.social.fragments.SocialEditProfileFragment;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Sa.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2141o implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19302b;

    public /* synthetic */ C2141o(Object obj, int i10) {
        this.f19301a = i10;
        this.f19302b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002d  */
    @Override // p308oi.a
    public final Object invoke() {
        float fG;
        boolean z10 = true;
        Object obj = this.f19302b;
        switch (this.f19301a) {
            case 0:
                return CrossfadeSettingsViewModel.getPreferenceItems$lambda$1((CrossfadeSettingsViewModel) obj);
            case 1:
                return (O1.f) ((C1231c) obj).d();
            case 2:
                Wb.C.a aVar = Wb.C.Companion;
                float fA = ((Wb.A) obj).f24848e.a();
                aVar.getClass();
                return Wb.C.a.a(fA);
            case 3:
                int i10 = FamilySetupFragment.f43395e;
                ((FamilySetupFragment) obj).y1();
                return Unit.f62964a;
            case 4:
                U.L l = (U.L) obj;
                if (l.h() <= 0 && l.i() <= 0) {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case 5:
                int i11 = AlbumPageFragment.f39671k;
                ((InterfaceC7000t0) obj).setValue(Boolean.TRUE);
                return Unit.f62964a;
            case 6:
                return Boolean.valueOf(LibraryComposeContentFragment.u1((LibraryComposeContentFragment) obj));
            case 7:
                ((FullScreenVideoViewModel) obj).setShowBottomSheet(false);
                return Unit.f62964a;
            case 8:
                int i12 = InternalDebugSettingsFragment.f49374l0;
                InternalDebugSettingsViewModel internalDebugSettingsViewModelV1 = ((InternalDebugSettingsFragment) obj).v1();
                EnumC2148w enumC2148w = EnumC2148w.APNS_ENVIRONMENT;
                p202ja.B b10 = p202ja.B.f60375a;
                internalDebugSettingsViewModelV1.showSelectionDialog(enumC2148w, (String) p202ja.B.b().d(p202ja.B.f60380f, p202ja.B.f60381g));
                return Unit.f62964a;
            case 9:
                ((SocialEditProfileFragment) obj).g1().getPickedImageUri().setValue(Uri.EMPTY);
                return Unit.f62964a;
            case 10:
                return Boolean.valueOf(HTTPResponse.isStatusCodeRedirect_delegate$lambda$6((HTTPResponse) obj));
            default:
                p397t7.e eVar = (p397t7.e) obj;
                float fFloatValue = ((Number) eVar.f76120e.getValue()).floatValue();
                float fA2 = eVar.a();
                p397t7.a band = eVar.f76121f;
                kotlin.jvm.internal.l.g(band, "band");
                float fG2 = 0.0f;
                z10 = fFloatValue < 0.0f;
                if (z10) {
                    fG = 0.0f;
                } else {
                    float fE = band.e();
                    float fA3 = band.a();
                    if (fA2 == 0.0f) {
                        fG = 0.0f;
                    } else {
                        float f10 = fE * fA2;
                        fG = p425ui.j.g((fFloatValue - f10) / ((fA3 * fA2) - f10), 0.0f, 1.0f);
                    }
                }
                if (z10) {
                    float f11 = -fFloatValue;
                    if (fA2 < 1.0f) {
                        fA2 = 1.0f;
                    }
                    fG2 = p425ui.j.g(f11 / fA2, 0.0f, 1.0f);
                }
                return new p397t7.b(fFloatValue * (z10 ? 0.95f : 0.25f), (fG2 * 0.050000012f) + 1.0f, 1.0f - fG, fG);
        }
    }
}
