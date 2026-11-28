package p388Sa;

import android.content.Context;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.library3.C12889G;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.profiles2.ArtistFragment;
import com.apple.android.music.replayinapp.ReplayRoomFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.settings2.model.CrossfadeSettingsViewModel;
import com.apple.android.music.social.fragments.SocialEditProfileFragment;
import com.apple.android.music.social.fragments.onboarding.PrivacySetupStepFragment;
import com.apple.mediaservices.amsfacade.internal.AmsApiImpl;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import kotlin.Unit;
import p089E1.C0953M;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.C4110k0;
import p304Oa.C4424a;
import p469Wb.C7435A;
import p469Wb.EnumC7437C;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p880t7.C23295e;
import p920w0.C24230y1;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Sa.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5811p implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19550a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19551b;

    public /* synthetic */ C5811p(Object obj, int i10) {
        this.f19550a = i10;
        this.f19551b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        boolean z10 = false;
        Object obj = this.f19551b;
        switch (this.f19550a) {
            case 0:
                return CrossfadeSettingsViewModel.getPreferenceItems$lambda$2((CrossfadeSettingsViewModel) obj);
            case 1:
                C7435A c7435a = (C7435A) obj;
                EnumC7437C enumC7437C = (EnumC7437C) c7435a.f25186i.getValue();
                if (enumC7437C != null) {
                    if (c7435a.m9883d() > c7435a.m9884e() * c7435a.m9880a(enumC7437C)) {
                        z10 = true;
                    }
                }
                return Boolean.valueOf(z10);
            case 2:
                int i10 = AlbumPageFragment.f40849k;
                ((InterfaceC25623t0) obj).setValue(Boolean.TRUE);
                return Unit.f64582a;
            case 3:
                int i11 = LibraryComposeContentFragment.f45610U;
                return Float.valueOf(((C12889G) obj).f45568d / 100.0f);
            case 4:
                int i12 = InternalDebugSettingsFragment.f50743l0;
                Context context = ((InternalDebugSettingsFragment) obj).getContext();
                if (context != null) {
                    Context applicationContext = context.getApplicationContext();
                    C4110k0 c4110k0 = C4110k0.f13810a;
                    C7858c c7858c = C4087Y.f13770a;
                    C4101g.m6221c(c4110k0, ExecutorC7857b.f26834b, null, new C4424a(applicationContext, null), 2);
                }
                return Unit.f64582a;
            case 5:
                ((SocialEditProfileFragment) obj).dismiss();
                return Unit.f64582a;
            case 6:
                C0953M.m1666g((PrivacySetupStepFragment) obj).m6721f();
                return Unit.f64582a;
            case 7:
                return AmsApiImpl.accountManager_delegate$lambda$2((AmsApiImpl) obj);
            case 8:
                return Boolean.valueOf(HTTPResponse.isStatusCodeSuccessful_delegate$lambda$7((HTTPResponse) obj));
            case 9:
                int i13 = ArtistFragment.f49161f;
                ((ArtistFragment) obj).m17639z1("concertsBadge");
                return Unit.f64582a;
            case 10:
                C23295e c23295e = (C23295e) obj;
                if (c23295e.m29605a() > 0.0f) {
                    if (((Number) c23295e.f77865e.getValue()).floatValue() < c23295e.f77866f.m29603a() * c23295e.m29605a()) {
                        z10 = true;
                    }
                }
                return Boolean.valueOf(z10);
            case 11:
                ((InterfaceC21233l) obj).invoke(new C24230y1(1));
                return Unit.f64582a;
            default:
                return ReplayRoomFragment.shareAction$lambda$16$lambda$15((ReplayRoomFragment) obj);
        }
    }
}
