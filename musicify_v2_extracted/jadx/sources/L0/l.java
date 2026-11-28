package L0;

import F.K;
import F.W;
import I.d1;
import com.apple.android.music.playback.BR;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.P0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u f11338e = new u(new h(0), new d1(1));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<Object, Map<String, List<Object>>> f11339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K<Object, n> f11340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n f11341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f11342d;

    public l() {
        this(0);
    }

    @Override // L0.f
    public final void e(final Object obj, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        int i12 = 0;
        C6994q c6994qI = interfaceC6988n.i(533563200);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(obj) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(hVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(this) ? 256 : 128;
        }
        if (c6994qI.s(1 & i11, (i11 & BR.forceLyricsButtonEnabled) != 146)) {
            c6994qI.E(obj);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                g gVar = this.f11342d;
                if (!((Boolean) gVar.invoke(obj)).booleanValue()) {
                    throw new IllegalArgumentException(("Type of the key " + obj + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
                }
                Map<String, List<Object>> map = this.f11339a.get(obj);
                E1 e10 = q.f11351a;
                r rVar = new r(new o(map, gVar));
                c6994qI.t(rVar);
                objA = rVar;
            }
            r rVar2 = (r) objA;
            F.b(new P0[]{q.f11351a.b(rVar2), l5.a.f63429a.b(rVar2)}, hVar, c6994qI, (i11 & 112) | 8);
            Unit unit = Unit.f62964a;
            boolean zC = c6994qI.C(this) | c6994qI.C(obj) | c6994qI.C(rVar2);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                objA2 = new i(this, obj, rVar2, i12);
                c6994qI.t(objA2);
            }
            V.c(unit, (p308oi.l) objA2, c6994qI);
            c6994qI.x();
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: L0.j
                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    H0.h hVar2 = hVar;
                    this.f11331a.e(obj, hVar2, (InterfaceC6988n) obj2, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public l(Map<Object, Map<String, List<Object>>> map) {
        this.f11339a = map;
        this.f11340b = W.b();
        this.f11342d = new g(this, 0);
    }

    public /* synthetic */ l(int i10) {
        this(new LinkedHashMap());
    }
}
