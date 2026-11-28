package Sa;

import Nj.C1699g;
import Nj.C1708k0;
import android.content.Context;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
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
import p446w0.C6534y1;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Sa.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2142p implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19304b;

    public /* synthetic */ C2142p(Object obj, int i10) {
        this.f19303a = i10;
        this.f19304b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        boolean z10 = false;
        Object obj = this.f19304b;
        switch (this.f19303a) {
            case 0:
                return CrossfadeSettingsViewModel.getPreferenceItems$lambda$2((CrossfadeSettingsViewModel) obj);
            case 1:
                Wb.A a10 = (Wb.A) obj;
                Wb.C c10 = (Wb.C) a10.f24852i.getValue();
                if (c10 != null) {
                    if (a10.d() > a10.e() * a10.a(c10)) {
                        z10 = true;
                    }
                }
                return Boolean.valueOf(z10);
            case 2:
                int i10 = AlbumPageFragment.f39671k;
                ((InterfaceC7000t0) obj).setValue(Boolean.TRUE);
                return Unit.f62964a;
            case 3:
                int i11 = LibraryComposeContentFragment.f44381U;
                return Float.valueOf(((com.apple.android.music.library3.G) obj).f44339d / 100.0f);
            case 4:
                int i12 = InternalDebugSettingsFragment.f49374l0;
                Context context = ((InternalDebugSettingsFragment) obj).getContext();
                if (context != null) {
                    Context applicationContext = context.getApplicationContext();
                    C1708k0 c1708k0 = C1708k0.f13636a;
                    Xj.c cVar = Nj.Y.f13596a;
                    C1699g.c(c1708k0, Xj.b.f26480b, null, new Oa.a(applicationContext, null), 2);
                }
                return Unit.f62964a;
            case 5:
                ((SocialEditProfileFragment) obj).dismiss();
                return Unit.f62964a;
            case 6:
                E1.M.g((PrivacySetupStepFragment) obj).f();
                return Unit.f62964a;
            case 7:
                return AmsApiImpl.accountManager_delegate$lambda$2((AmsApiImpl) obj);
            case 8:
                return Boolean.valueOf(HTTPResponse.isStatusCodeSuccessful_delegate$lambda$7((HTTPResponse) obj));
            case 9:
                int i13 = ArtistFragment.f47871f;
                ((ArtistFragment) obj).z1("concertsBadge");
                return Unit.f62964a;
            case 10:
                p397t7.e eVar = (p397t7.e) obj;
                if (eVar.a() > 0.0f) {
                    if (((Number) eVar.f76120e.getValue()).floatValue() < eVar.f76121f.a() * eVar.a()) {
                        z10 = true;
                    }
                }
                return Boolean.valueOf(z10);
            case 11:
                ((p308oi.l) obj).invoke(new C6534y1(1));
                return Unit.f62964a;
            default:
                return ReplayRoomFragment.shareAction$lambda$16$lambda$15((ReplayRoomFragment) obj);
        }
    }
}
