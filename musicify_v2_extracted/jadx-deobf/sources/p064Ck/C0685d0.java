package p064Ck;

import ai.C8537n;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.activity.ConsumptionOnlyActivity;
import com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache_Impl;
import com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment;
import com.apple.android.music.profiles2.ArtistInfoFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.settings2.model.DownloadedMusicViewModel;
import kotlin.Unit;
import p087E.C0911a;
import p089E1.C0953M;
import p292Nj.C4101g;
import p293O.C4239p;
import p366R9.C5044a;
import p418U.C6509L;
import p418U.InterfaceC6537w;
import p712ja.C19422c;
import p794o9.C21140c;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Ck.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0685d0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2309a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2310b;

    public /* synthetic */ C0685d0(Object obj, int i10) {
        this.f2309a = i10;
        this.f2310b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00fd  */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        long jMo8796c;
        float fM6416e;
        boolean z10 = false;
        Object obj = this.f2310b;
        switch (this.f2309a) {
            case 0:
                InterfaceC6537w interfaceC6537wM8759j = ((C6509L) obj).m8759j();
                int i10 = C0705n0.a.f2383a[interfaceC6537wM8759j.mo8794a().ordinal()];
                if (i10 == 1) {
                    jMo8796c = interfaceC6537wM8759j.mo8796c() & 4294967295L;
                } else {
                    if (i10 != 2) {
                        throw new C8537n();
                    }
                    jMo8796c = interfaceC6537wM8759j.mo8796c() >> 32;
                }
                return Float.valueOf(((int) jMo8796c) * 0.05f);
            case 1:
                C4239p c4239p = (C4239p) obj;
                float fMo6361c = c4239p.m6414c().mo6361c(c4239p.f14346h.getValue());
                float fMo6361c2 = c4239p.m6414c().mo6361c(c4239p.f14347i.getValue()) - fMo6361c;
                float fAbs = Math.abs(fMo6361c2);
                if (Float.isNaN(fAbs) || fAbs <= 1.0E-6f) {
                    fM6416e = 1.0f;
                } else {
                    fM6416e = (c4239p.m6416e() - fMo6361c) / fMo6361c2;
                    if (fM6416e < 1.0E-6f) {
                        fM6416e = 0.0f;
                    } else if (fM6416e > 0.999999f) {
                        fM6416e = 1.0f;
                    }
                }
                return Float.valueOf(fM6416e);
            case 2:
                WhatsNewAndGDPRFragment whatsNewAndGDPRFragment = (WhatsNewAndGDPRFragment) obj;
                Bundle arguments = whatsNewAndGDPRFragment.getArguments();
                boolean z11 = arguments != null && arguments.getBoolean("debug_ui_mode", false);
                if (!z11) {
                    C19422c.m25784j(true);
                }
                Bundle arguments2 = whatsNewAndGDPRFragment.getArguments();
                if (!(arguments2 != null ? arguments2.getBoolean("needs_privacy_acceptance", false) : false) || z11) {
                    whatsNewAndGDPRFragment.dismissAllowingStateLoss();
                } else if (!whatsNewAndGDPRFragment.f46933a) {
                    whatsNewAndGDPRFragment.f46933a = true;
                    C4101g.m6221c(C0911a.m1575g(whatsNewAndGDPRFragment), null, null, new C5044a(whatsNewAndGDPRFragment, null), 3);
                }
                return Unit.f64582a;
            case 3:
                return DownloadedMusicViewModel.querySections$lambda$12((DownloadedMusicViewModel) obj);
            case 4:
                int i11 = AlbumPageFragment.f40849k;
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj;
                if (albumPageFragment.m15607y1().getClassicalHelper().mo26271d() && !albumPageFragment.m15607y1().isAddMusicMode().getValue().booleanValue()) {
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            case 5:
                ((InterfaceC21222a) obj).invoke();
                return Unit.f64582a;
            case 6:
                int i12 = InternalDebugSettingsFragment.f50743l0;
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) obj;
                Context context = internalDebugSettingsFragment.getContext();
                if (context != null) {
                    internalDebugSettingsFragment.startActivity(new Intent(context, (Class<?>) ConsumptionOnlyActivity.class));
                }
                return Unit.f64582a;
            case 7:
                ArtistInfoFragment artistInfoFragment = (ArtistInfoFragment) obj;
                if (artistInfoFragment.isAdded()) {
                    C0953M.m1666g(artistInfoFragment).m6721f();
                }
                return Unit.f64582a;
            default:
                return new C21140c((AudioAnalysisCache_Impl) obj);
        }
    }

    public /* synthetic */ C0685d0(String str, InterfaceC21222a interfaceC21222a) {
        this.f2309a = 5;
        this.f2310b = interfaceC21222a;
    }
}
