package Qd;

import Bh.c;
import O0.i;
import Ph.d;
import Qd.b;
import Qj.q0;
import Re.Q;
import V0.C2541g;
import V0.C2542h;
import V0.C2549o;
import V0.C2550p;
import V0.C2558y;
import android.graphics.BitmapShader;
import android.graphics.RadialGradient;
import android.os.SystemClock;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.api.ModelDiscoveryApi;
import com.google.android.gms.internal.measurement.C4607g5;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.InterfaceC4628j5;
import com.google.android.gms.internal.measurement.L4;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p173i1.C5045b;
import p173i1.r;
import p308oi.p;
import p446w0.C6519w0;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.P0;
import p506z0.S0;
import p506z0.T;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements a, Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ModelDiscoveryApi f15820b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15821a;

    public /* synthetic */ b(int i10) {
        this.f15821a = i10;
    }

    public static BitmapShader c(C2541g c2541g) {
        return new BitmapShader(C2542h.a(c2541g), C2550p.a(0), C2550p.a(0));
    }

    public static final void d(final long j10, final X x10, final p pVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(-684938728);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.f(j10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(x10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(pVar) ? 256 : 128;
        }
        if (c6994qI.s(i11 & 1, (i11 & BR.forceLyricsButtonEnabled) != 146)) {
            T t9 = S5.f78580a;
            F.b(new P0[]{C6519w0.f79895a.b(new C2558y(j10)), t9.b(((X) c6994qI.y(t9)).d(x10))}, pVar, c6994qI, ((i11 >> 3) & 112) | 8);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: x0.n0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    b.d(j10, x10, pVar, (InterfaceC6988n) obj, o.m(i10 | 1));
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final RadialGradient e(float f10, long j10, ArrayList arrayList, List list) {
        C2549o.c(arrayList, list);
        return new RadialGradient(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), f10, C2549o.a(list), C2549o.b(arrayList, list), C2550p.a(0));
    }

    public static void f(Nh.a aVar, Yh.a aVar2, Ah.b bVar, d dVar) {
        int iAddAndGet = 1;
        while (true) {
            boolean z10 = dVar.f15481g;
            Object objPoll = aVar.poll();
            boolean z11 = objPoll == null;
            if (!dVar.f15480f) {
                if (z10 && z11) {
                    aVar2.b();
                    break;
                }
                if (z11) {
                    iAddAndGet = dVar.f15476b.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    long j10 = dVar.f15477c.get();
                    if (j10 == 0) {
                        aVar.clear();
                        if (bVar != null) {
                            bVar.dispose();
                        }
                        aVar2.onError(new c("Could not emit value due to lack of requests"));
                        return;
                    }
                    dVar.r(aVar2, objPoll);
                    if (j10 != Long.MAX_VALUE) {
                        dVar.f15477c.addAndGet(-1L);
                    }
                }
            } else {
                aVar.clear();
                break;
            }
        }
        if (bVar != null) {
            bVar.dispose();
        }
    }

    public static final ModelDiscoveryApi g() {
        synchronized (G.f62970a.b(p243lb.b.class)) {
            try {
                if (f15820b == null) {
                    f15820b = new ModelDiscoveryApi();
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ModelDiscoveryApi modelDiscoveryApi = f15820b;
        if (modelDiscoveryApi != null) {
            return modelDiscoveryApi;
        }
        l.m("sModelDiscoveryInstance");
        throw null;
    }

    public static i h(i iVar, C5045b c5045b) {
        return iVar.d1(new r(c5045b));
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f15821a) {
            case 2:
                return Boolean.valueOf(((InterfaceC4628j5) C4607g5.f53762b.get()).a());
            default:
                return ((L4) I4.f53457b.get()).a0();
        }
    }

    @Override // Qd.a
    public long b() {
        return SystemClock.elapsedRealtime();
    }

    public b() {
        this.f15821a = 1;
        q0.b(0, 0, null, 7);
    }
}
