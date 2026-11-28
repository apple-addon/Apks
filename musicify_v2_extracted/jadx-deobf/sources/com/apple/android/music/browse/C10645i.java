package com.apple.android.music.browse;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl;
import kotlin.Unit;
import p108F.C1185L;
import p108F.C1197Y;
import p151H0.C1859o;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p887u0.C23394m;
import p984z0.C25550S0;
import p984z0.C25576d1;
import p984z0.InterfaceC25592j;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.browse.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10645i implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f39539a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f39540b;

    public /* synthetic */ C10645i(C10649m c10649m, int i10) {
        this.f39539a = 0;
        this.f39540b = c10649m;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f39539a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(7);
                ((C10649m) this.f39540b).m15255b((InterfaceC25604n) obj, iM16738m);
                return Unit.f64582a;
            case 1:
                return PlaybackStoreConfigurationImpl.populateHlsAssetUrls$lambda$1((PlaybackStoreConfigurationImpl) this.f39540b, (Throwable) obj, (InterfaceC4052G) obj2);
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                ((C23394m) this.f39540b).f78128e.mo31896o(fFloatValue);
                return Unit.f64582a;
            default:
                ((Integer) obj).getClass();
                boolean z10 = obj2 instanceof InterfaceC25592j;
                C1859o c1859o = (C1859o) this.f39540b;
                if (z10) {
                    InterfaceC25592j interfaceC25592j = (InterfaceC25592j) obj2;
                    C1185L<InterfaceC25592j> c1185lM2083a = c1859o.f6006h;
                    if (c1185lM2083a == null) {
                        c1185lM2083a = C1197Y.m2083a();
                        c1859o.f6006h = c1185lM2083a;
                    }
                    c1185lM2083a.m2054k(interfaceC25592j);
                    c1859o.f6004f.m403e(interfaceC25592j);
                }
                if (obj2 instanceof C25576d1) {
                    c1859o.m3084e((C25576d1) obj2);
                }
                if (obj2 instanceof C25550S0) {
                    ((C25550S0) obj2).m31708d();
                }
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C10645i(Object obj, int i10) {
        this.f39539a = i10;
        this.f39540b = obj;
    }
}
