package p388Sa;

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
import kotlin.jvm.internal.C19981l;
import p170I.C2098c;
import p295O1.C4292f;
import p418U.C6509L;
import p469Wb.C7435A;
import p469Wb.EnumC7437C;
import p712ja.C19367B;
import p803oi.InterfaceC21222a;
import p880t7.C23292b;
import p880t7.C23295e;
import p880t7.EnumC23291a;
import p902ui.C23539j;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Sa.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5810o implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19548a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19549b;

    public /* synthetic */ C5810o(Object obj, int i10) {
        this.f19548a = i10;
        this.f19549b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002d  */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        float fM29859g;
        boolean z10 = true;
        Object obj = this.f19549b;
        switch (this.f19548a) {
            case 0:
                return CrossfadeSettingsViewModel.getPreferenceItems$lambda$1((CrossfadeSettingsViewModel) obj);
            case 1:
                return (C4292f) ((C2098c) obj).m3481d();
            case 2:
                EnumC7437C.a aVar = EnumC7437C.Companion;
                float fMo31756a = ((C7435A) obj).f25182e.mo31756a();
                aVar.getClass();
                return EnumC7437C.a.m9888a(fMo31756a);
            case 3:
                int i10 = FamilySetupFragment.f44613e;
                ((FamilySetupFragment) obj).m16383y1();
                return Unit.f64582a;
            case 4:
                C6509L c6509l = (C6509L) obj;
                if (c6509l.m8757h() <= 0 && c6509l.m8758i() <= 0) {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case 5:
                int i11 = AlbumPageFragment.f40849k;
                ((InterfaceC25623t0) obj).setValue(Boolean.TRUE);
                return Unit.f64582a;
            case 6:
                return Boolean.valueOf(LibraryComposeContentFragment.m16645u1((LibraryComposeContentFragment) obj));
            case 7:
                ((FullScreenVideoViewModel) obj).setShowBottomSheet(false);
                return Unit.f64582a;
            case 8:
                int i12 = InternalDebugSettingsFragment.f50743l0;
                InternalDebugSettingsViewModel internalDebugSettingsViewModelM19002v1 = ((InternalDebugSettingsFragment) obj).m19002v1();
                EnumC5818w enumC5818w = EnumC5818w.APNS_ENVIRONMENT;
                C19367B c19367b = C19367B.f61946a;
                internalDebugSettingsViewModelM19002v1.showSelectionDialog(enumC5818w, (String) C19367B.m25674b().m25679d(C19367B.f61951f, C19367B.f61952g));
                return Unit.f64582a;
            case 9:
                ((SocialEditProfileFragment) obj).m19136g1().getPickedImageUri().setValue(Uri.EMPTY);
                return Unit.f64582a;
            case 10:
                return Boolean.valueOf(HTTPResponse.isStatusCodeRedirect_delegate$lambda$6((HTTPResponse) obj));
            default:
                C23295e c23295e = (C23295e) obj;
                float fFloatValue = ((Number) c23295e.f77865e.getValue()).floatValue();
                float fM29605a = c23295e.m29605a();
                EnumC23291a band = c23295e.f77866f;
                C19981l.m26525g(band, "band");
                float fM29859g2 = 0.0f;
                z10 = fFloatValue < 0.0f;
                if (z10) {
                    fM29859g = 0.0f;
                } else {
                    float fM29604e = band.m29604e();
                    float fM29603a = band.m29603a();
                    if (fM29605a == 0.0f) {
                        fM29859g = 0.0f;
                    } else {
                        float f10 = fM29604e * fM29605a;
                        fM29859g = C23539j.m29859g((fFloatValue - f10) / ((fM29603a * fM29605a) - f10), 0.0f, 1.0f);
                    }
                }
                if (z10) {
                    float f11 = -fFloatValue;
                    if (fM29605a < 1.0f) {
                        fM29605a = 1.0f;
                    }
                    fM29859g2 = C23539j.m29859g(f11 / fM29605a, 0.0f, 1.0f);
                }
                return new C23292b(fFloatValue * (z10 ? 0.95f : 0.25f), (fM29859g2 * 0.050000012f) + 1.0f, 1.0f - fM29859g, fM29859g);
        }
    }
}
