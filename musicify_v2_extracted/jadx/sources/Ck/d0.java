package Ck;

import Nj.C1699g;
import O.C1768p;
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
import p202ja.C5107c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2311b;

    public /* synthetic */ d0(Object obj, int i10) {
        this.f2310a = i10;
        this.f2311b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00fd  */
    @Override // p308oi.a
    public final Object invoke() {
        long jC;
        float fE;
        boolean z10 = false;
        Object obj = this.f2311b;
        switch (this.f2310a) {
            case 0:
                U.w wVarJ = ((U.L) obj).j();
                int i10 = n0.a.f2384a[wVarJ.a().ordinal()];
                if (i10 == 1) {
                    jC = wVarJ.c() & 4294967295L;
                } else {
                    if (i10 != 2) {
                        throw new p020ai.n();
                    }
                    jC = wVarJ.c() >> 32;
                }
                return Float.valueOf(((int) jC) * 0.05f);
            case 1:
                C1768p c1768p = (C1768p) obj;
                float fC = c1768p.c().c(c1768p.f14167h.getValue());
                float fC2 = c1768p.c().c(c1768p.f14168i.getValue()) - fC;
                float fAbs = Math.abs(fC2);
                if (Float.isNaN(fAbs) || fAbs <= 1.0E-6f) {
                    fE = 1.0f;
                } else {
                    fE = (c1768p.e() - fC) / fC2;
                    if (fE < 1.0E-6f) {
                        fE = 0.0f;
                    } else if (fE > 0.999999f) {
                        fE = 1.0f;
                    }
                }
                return Float.valueOf(fE);
            case 2:
                WhatsNewAndGDPRFragment whatsNewAndGDPRFragment = (WhatsNewAndGDPRFragment) obj;
                Bundle arguments = whatsNewAndGDPRFragment.getArguments();
                boolean z11 = arguments != null && arguments.getBoolean("debug_ui_mode", false);
                if (!z11) {
                    C5107c.j(true);
                }
                Bundle arguments2 = whatsNewAndGDPRFragment.getArguments();
                if (!(arguments2 != null ? arguments2.getBoolean("needs_privacy_acceptance", false) : false) || z11) {
                    whatsNewAndGDPRFragment.dismissAllowingStateLoss();
                } else if (!whatsNewAndGDPRFragment.f45683a) {
                    whatsNewAndGDPRFragment.f45683a = true;
                    C1699g.c(E.a.g(whatsNewAndGDPRFragment), null, null, new R9.a(whatsNewAndGDPRFragment, null), 3);
                }
                return Unit.f62964a;
            case 3:
                return DownloadedMusicViewModel.querySections$lambda$12((DownloadedMusicViewModel) obj);
            case 4:
                int i11 = AlbumPageFragment.f39671k;
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj;
                if (albumPageFragment.y1().getClassicalHelper().d() && !albumPageFragment.y1().isAddMusicMode().getValue().booleanValue()) {
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            case 5:
                ((p308oi.a) obj).invoke();
                return Unit.f62964a;
            case 6:
                int i12 = InternalDebugSettingsFragment.f49374l0;
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) obj;
                Context context = internalDebugSettingsFragment.getContext();
                if (context != null) {
                    internalDebugSettingsFragment.startActivity(new Intent(context, (Class<?>) ConsumptionOnlyActivity.class));
                }
                return Unit.f62964a;
            case 7:
                ArtistInfoFragment artistInfoFragment = (ArtistInfoFragment) obj;
                if (artistInfoFragment.isAdded()) {
                    E1.M.g(artistInfoFragment).f();
                }
                return Unit.f62964a;
            default:
                return new p299o9.c((AudioAnalysisCache_Impl) obj);
        }
    }

    public /* synthetic */ d0(String str, p308oi.a aVar) {
        this.f2310a = 5;
        this.f2311b = aVar;
    }
}
