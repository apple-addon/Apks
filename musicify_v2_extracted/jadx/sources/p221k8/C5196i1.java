package p221k8;

import Ba.d0;
import C4.f;
import Ck.I;
import H0.i;
import O1.q;
import Rb.n;
import Sb.C2308w2;
import W.K;
import androidx.lifecycle.C;
import com.apple.android.music.R;
import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p024b0.Y0;
import p025b1.d;
import p110f.j;
import p171i.e;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p333q3.c;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: renamed from: k8.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5196i1 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(ConcertHubLocationPickerFragment.c cVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(1351411845);
        int i11 = (c6994qI.C(cVar) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            C c10 = (C) c6994qI.y(c.f69365a);
            c6994qI.P(-789623647);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = f.h(Boolean.FALSE);
                c6994qI.t(objA);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            c6994qI.Y(false);
            c6994qI.P(-789620938);
            int i12 = i11 & 14;
            boolean zC = (i12 == 4) | c6994qI.C(c10);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                objA2 = new I(c10, 5, cVar);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            V.c(c10, (l) objA2, c6994qI);
            e eVar = new e();
            c6994qI.P(-789605149);
            boolean z10 = i12 == 4;
            Object objA3 = c6994qI.A();
            if (z10 || objA3 == c0912a) {
                objA3 = new d0(cVar, interfaceC7000t0);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            j jVarG = K.g(eVar, (l) objA3, c6994qI);
            d dVarB = p411u1.f.b(R.drawable.concerts_bubbletip_button_locationfill, c6994qI, 54);
            c6994qI.P(-789595233);
            boolean zC2 = c6994qI.C(jVarG);
            Object objA4 = c6994qI.A();
            if (zC2 || objA4 == c0912a) {
                objA4 = new Ck.V(jVarG, 7);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            C5220q1.a(null, dVarB, (a) objA4, false, true, false, c6994qI, 221190, 8);
            if (((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
                c6994qI.P(-789588011);
                Object objA5 = c6994qI.A();
                if (objA5 == c0912a) {
                    objA5 = new C5187f1(interfaceC7000t0, 0);
                    c6994qI.t(objA5);
                }
                c6994qI.Y(false);
                C5205l1.a((a) objA5, c6994qI, 6);
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new Y0(cVar, i10);
        }
    }

    public static final void b(p200j8.C c10, final l<? super p200j8.C, Unit> lVar, InterfaceC6988n interfaceC6988n, final int i10) {
        final p200j8.C c11;
        C6994q c6994qI = interfaceC6988n.i(535597175);
        int i11 = (c6994qI.O(c10) ? 4 : 2) | i10 | (c6994qI.C(lVar) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c11 = c10;
        } else {
            d dVarB = p411u1.f.b(R.drawable.concerts_bubbletip_button_locationfill, c6994qI, 54);
            c6994qI.P(1889012855);
            boolean z10 = (i11 & 112) == 32;
            int i12 = i11 & 14;
            boolean z11 = z10 | (i12 == 4);
            Object objA = c6994qI.A();
            if (z11 || objA == InterfaceC6988n.a.f86081a) {
                objA = new R5.a(lVar, 2, c10);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            c11 = c10;
            C5220q1.a(c11, dVarB, (a) objA, false, true, true, c6994qI, i12 | 221184, 8);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(lVar, i10) { // from class: k8.e1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ l f62350b;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    C5196i1.b(this.f62349a, this.f62350b, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(l onUpdateSelection, p200j8.C c10, ConcertHubLocationPickerFragment.c cVar, InterfaceC6988n interfaceC6988n, int i10) {
        kotlin.jvm.internal.l.g(onUpdateSelection, "onUpdateSelection");
        C6994q c6994qI = interfaceC6988n.i(-526006555);
        if ((((c6994qI.C(onUpdateSelection) ? 4 : 2) | i10 | (c6994qI.O(c10) ? 32 : 16) | (c6994qI.C(cVar) ? 256 : 128)) & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            C5243y1.a(q.s(c6994qI, R.string.nearby_location), null, null, i.c(-184401326, true, new C5193h1(cVar, c10, onUpdateSelection), c6994qI), ((p036bc.f) c6994qI.y(n.f17011f)).f35686k, c6994qI, 3072, 6);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2308w2(onUpdateSelection, c10, cVar, i10);
        }
    }
}
