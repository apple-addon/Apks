package p011a9;

import Gj.f;
import H0.h;
import O0.c;
import O0.i;
import O2.j;
import Rb.n;
import S.C2062f1;
import S.C2076l;
import S.O0;
import S.T0;
import Sb.C2298v;
import Sb.E1;
import U.C2403c;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p252m1.InterfaceC5434a0;
import p268mh.C5525w;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p506z0.C6994q;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class m {
    public static final void a(final String title, i.a aVar, boolean z10, final i iVar, final h hVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        boolean z11;
        int i12;
        final i.a aVar2;
        final boolean z12;
        l.g(title, "title");
        C6994q c6994qI = interfaceC6988n.i(769464672);
        int i13 = i10 | (c6994qI.O(title) ? 4 : 2);
        int i14 = i13 | 48;
        int i15 = i11 & 4;
        if (i15 != 0) {
            i12 = i13 | BR.textColorOverride;
            z11 = z10;
        } else {
            z11 = z10;
            i12 = i14 | (c6994qI.c(z11) ? 256 : 128);
        }
        int i16 = i12 | (c6994qI.O(iVar) ? 2048 : 1024) | 24576;
        if ((74899 & i16) == 74898 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = aVar;
            z12 = z11;
        } else {
            i.a aVar3 = i.a.f14365a;
            if (i15 != 0) {
                z11 = false;
            }
            i iVarD = C2062f1.d(aVar3, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarD, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            C5525w c5525wM = f.m(c6994qI);
            i iVarK = f.k(aVar3, c5525wM, 0.0f, 6);
            C2298v.f20504a.getClass();
            T0 t0J = j.j(C2298v.e(false, 0.0f, c6994qI, BR.showMoreOptionsButton, 2), O0.a(((p036bc.l) c6994qI.y(n.f17008c)).f35817b, 2), c6994qI);
            c6994qI.P(904113605);
            boolean z13 = ((i16 & 14) == 4) | ((i16 & 7168) == 2048);
            Object objA = c6994qI.A();
            if (z13 || objA == InterfaceC6988n.a.f86081a) {
                objA = new j(title, hVar, iVar, 0);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            aVar2 = aVar3;
            boolean z14 = z11;
            C2403c.a(iVarK, null, t0J, null, null, null, false, null, (p308oi.l) objA, c6994qI, 0, 506);
            c6994qI.P(904134820);
            if (z14) {
                E1.a(null, c6994qI, 0, 1);
            }
            c6994qI.Y(false);
            F.a(n.f17007b.b(c5525wM), b.f28864a, c6994qI, 56);
            c6994qI.Y(true);
            z12 = z14;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(title, aVar2, z12, iVar, hVar, i10, i11) { // from class: a9.k

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f28891a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ i.a f28892b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f28893c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ i f28894d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ h f28895e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ int f28896f;

                {
                    this.f28896f = i11;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(196609);
                    h hVar2 = this.f28895e;
                    int i17 = this.f28896f;
                    m.a(this.f28891a, this.f28892b, this.f28893c, this.f28894d, hVar2, (InterfaceC6988n) obj, iM, i17);
                    return Unit.f62964a;
                }
            };
        }
    }
}
