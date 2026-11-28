package com.apple.android.music.browse;

import F.L;
import F.Y;
import Nj.G;
import com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl;
import kotlin.Unit;
import p506z0.C6964d1;
import p506z0.InterfaceC6980j;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f38373b;

    public /* synthetic */ i(m mVar, int i10) {
        this.f38372a = 0;
        this.f38373b = mVar;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f38372a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(7);
                ((m) this.f38373b).b((InterfaceC6988n) obj, iM);
                return Unit.f62964a;
            case 1:
                return PlaybackStoreConfigurationImpl.populateHlsAssetUrls$lambda$1((PlaybackStoreConfigurationImpl) this.f38373b, (Throwable) obj, (G) obj2);
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                ((p410u0.m) this.f38373b).f76382e.o(fFloatValue);
                return Unit.f62964a;
            default:
                ((Integer) obj).getClass();
                boolean z10 = obj2 instanceof InterfaceC6980j;
                H0.o oVar = (H0.o) this.f38373b;
                if (z10) {
                    InterfaceC6980j interfaceC6980j = (InterfaceC6980j) obj2;
                    L<InterfaceC6980j> lA = oVar.f5960h;
                    if (lA == null) {
                        lA = Y.a();
                        oVar.f5960h = lA;
                    }
                    lA.k(interfaceC6980j);
                    oVar.f5958f.e(interfaceC6980j);
                }
                if (obj2 instanceof C6964d1) {
                    oVar.e((C6964d1) obj2);
                }
                if (obj2 instanceof S0) {
                    ((S0) obj2).d();
                }
                return Unit.f62964a;
        }
    }

    public /* synthetic */ i(Object obj, int i10) {
        this.f38372a = i10;
        this.f38373b = obj;
    }
}
