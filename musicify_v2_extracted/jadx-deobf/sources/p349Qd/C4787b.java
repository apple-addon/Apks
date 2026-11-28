package p349Qd;

import android.graphics.BitmapShader;
import android.graphics.RadialGradient;
import android.os.SystemClock;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.api.ModelDiscoveryApi;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17165g5;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17186j5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import p017Ah.InterfaceC0136b;
import p039Bh.C0405c;
import p290Nh.C4001a;
import p294O0.InterfaceC4280i;
import p332Ph.AbstractC4666d;
import p349Qd.C4787b;
import p355Qj.C4885q0;
import p371Re.InterfaceC5193Q;
import p438V0.C6992g;
import p438V0.C6994h;
import p438V0.C7007o;
import p438V0.C7008p;
import p438V0.C7017y;
import p514Yh.C7995a;
import p683i1.C19059b;
import p683i1.C19075r;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p920w0.C24215w0;
import p984z0.C25520F;
import p984z0.C25545P0;
import p984z0.C25550S0;
import p984z0.C25551T;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: Qd.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4787b implements InterfaceC4786a, InterfaceC5193Q {

    /* JADX INFO: renamed from: b */
    public static ModelDiscoveryApi f16016b;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16017a;

    public /* synthetic */ C4787b(int i10) {
        this.f16017a = i10;
    }

    /* JADX INFO: renamed from: c */
    public static BitmapShader m7059c(C6992g c6992g) {
        return new BitmapShader(C6994h.m9432a(c6992g), C7008p.m9455a(0), C7008p.m9455a(0));
    }

    /* JADX INFO: renamed from: d */
    public static final void m7060d(final long j10, final C25665X c25665x, final InterfaceC21237p interfaceC21237p, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-684938728);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31816f(j10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c25665x) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21237p) ? 256 : 128;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            C25551T c25551t = C23995S5.f80362a;
            C25520F.m31682b(new C25545P0[]{C24215w0.f81714a.mo31680b(new C7017y(j10)), c25551t.mo31680b(((C25665X) c25613qMo31819i.mo31835y(c25551t)).m31998d(c25665x))}, interfaceC21237p, c25613qMo31819i, ((i11 >> 3) & 112) | 8);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: x0.n0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    C4787b.m7060d(j10, c25665x, interfaceC21237p, (InterfaceC25604n) obj, C13017o.m16738m(i10 | 1));
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final RadialGradient m7061e(float f10, long j10, ArrayList arrayList, List list) {
        C7007o.m9454c(arrayList, list);
        return new RadialGradient(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), f10, C7007o.m9452a(list), C7007o.m9453b(arrayList, list), C7008p.m9455a(0));
    }

    /* JADX INFO: renamed from: f */
    public static void m7062f(C4001a c4001a, C7995a c7995a, InterfaceC0136b interfaceC0136b, AbstractC4666d abstractC4666d) {
        int iAddAndGet = 1;
        while (true) {
            boolean z10 = abstractC4666d.f15673g;
            Object objPoll = c4001a.poll();
            boolean z11 = objPoll == null;
            if (!abstractC4666d.f15672f) {
                if (z10 && z11) {
                    c7995a.mo3780b();
                    break;
                }
                if (z11) {
                    iAddAndGet = abstractC4666d.f15668b.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    long j10 = abstractC4666d.f15669c.get();
                    if (j10 == 0) {
                        c4001a.clear();
                        if (interfaceC0136b != null) {
                            interfaceC0136b.dispose();
                        }
                        c7995a.onError(new C0405c("Could not emit value due to lack of requests"));
                        return;
                    }
                    abstractC4666d.mo3786r(c7995a, objPoll);
                    if (j10 != Long.MAX_VALUE) {
                        abstractC4666d.f15669c.addAndGet(-1L);
                    }
                }
            } else {
                c4001a.clear();
                break;
            }
        }
        if (interfaceC0136b != null) {
            interfaceC0136b.dispose();
        }
    }

    /* JADX INFO: renamed from: g */
    public static final ModelDiscoveryApi m7063g() {
        synchronized (C19965G.f64588a.mo26494b(C20307b.class)) {
            try {
                if (f16016b == null) {
                    f16016b = new ModelDiscoveryApi();
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ModelDiscoveryApi modelDiscoveryApi = f16016b;
        if (modelDiscoveryApi != null) {
            return modelDiscoveryApi;
        }
        C19981l.m26531m("sModelDiscoveryInstance");
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public static InterfaceC4280i m7064h(InterfaceC4280i interfaceC4280i, C19059b c19059b) {
        return interfaceC4280i.mo6436d1(new C19075r(c19059b));
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f16017a) {
            case 2:
                return Boolean.valueOf(((InterfaceC17186j5) C17165g5.f55206b.get()).mo21534a());
            default:
                return ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20914a0();
        }
    }

    @Override // p349Qd.InterfaceC4786a
    /* JADX INFO: renamed from: b */
    public long mo501b() {
        return SystemClock.elapsedRealtime();
    }

    public C4787b() {
        this.f16017a = 1;
        C4885q0.m7125b(0, 0, null, 7);
    }
}
