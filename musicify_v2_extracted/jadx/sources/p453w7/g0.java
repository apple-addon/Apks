package p453w7;

import E1.M;
import J3.C1366x;
import K.C1565w;
import K.U;
import M0.q;
import N8.d;
import O0.c;
import O0.e;
import O0.h;
import O0.i;
import Rb.n;
import S.C2047a1;
import S.C2054d;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.D0;
import S.O0;
import S.Y0;
import S.r1;
import V0.C2558y;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.ui.modal.L;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.a;
import p036bc.g;
import p042bi.o;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p446w0.C1;
import p446w0.R1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g0 {
    public static final void a(final q dataList, final boolean z10, int i10, InterfaceC6988n interfaceC6988n, final int i11) {
        boolean z11;
        boolean z12;
        int i12;
        final int i13;
        float f10;
        d dVar;
        e.a aVar;
        i.a aVar2;
        boolean z13;
        boolean z14;
        final boolean z15 = z10;
        l.g(dataList, "dataList");
        C6994q c6994qI = interfaceC6988n.i(409716152);
        int i14 = i11 | (c6994qI.C(dataList) ? 4 : 2) | (c6994qI.c(z15) ? 32 : 16) | BR.showDescription;
        if ((i14 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            i13 = i10;
        } else {
            i.a aVar3 = i.a.f14365a;
            i iVarW = C2062f1.w(C2062f1.e(aVar3, 1.0f), null, 3);
            float f11 = L.f50721j;
            i iVarH = O0.h(iVarW, 0.0f, f11, 1);
            C2057e.l lVar = C2057e.f18733c;
            e.a aVar4 = c.a.f14350m;
            C2103z c2103zA = C2099x.a(lVar, aVar4, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarH, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar5 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar5);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar2 = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar2, c6994qI);
            c6994qI.P(-933994139);
            if (dataList.isEmpty()) {
                z11 = false;
                z12 = true;
                i12 = 3;
            } else {
                b(c6994qI, 0);
                d f26924a = ((N8.q) c6994qI.y(n.f17014i)).getF26924a();
                float f12 = 2;
                i iVarH2 = O0.h(C1565w.b(C2062f1.w(C2062f1.e(aVar3, 1.0f), null, 3), C2558y.b(((a) c6994qI.y(n.f17009d)).l, 0.05f), p003a0.h.a(L.f50720i)), 0.0f, f11 / f12, 1);
                e.a aVar6 = aVar4;
                C2103z c2103zA2 = C2099x.a(lVar, aVar6, c6994qI, 0);
                int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                J0 j0T2 = c6994qI.T();
                i iVarC2 = h.c(iVarH2, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar5);
                } else {
                    c6994qI.r();
                }
                H1.c(c2103zA2, cVar, c6994qI);
                H1.c(j0T2, eVar, c6994qI);
                C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC2, dVar2, c6994qI);
                c6994qI.P(-1337816077);
                Iterator it = dataList.iterator();
                int i15 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i16 = i15 + 1;
                    if (i15 < 0) {
                        o.z();
                        throw null;
                    }
                    final C6569f c6569f = (C6569f) next;
                    c6994qI.P(-1337814421);
                    if (i15 < 3) {
                        c6569f.getClass();
                        c6994qI.P(-841980192);
                        boolean zO = c6994qI.O(c6569f) | c6994qI.C(f26924a);
                        Object objA = c6994qI.A();
                        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                        if (zO || objA == c0912a) {
                            objA = new Y9.i(c6569f, f26924a);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        V.c(null, (p308oi.l) objA, c6994qI);
                        i iVarF = C2062f1.f(C2062f1.e(aVar3, 1.0f), 80);
                        c6994qI.P(-841959883);
                        boolean zO2 = ((i14 & 112) == 32) | c6994qI.O(c6569f);
                        Object objA2 = c6994qI.A();
                        if (zO2 || objA2 == c0912a) {
                            objA2 = new p308oi.a() { // from class: w7.d0
                                @Override // p308oi.a
                                public final Object invoke() {
                                    com.apple.android.music.collection.mediaapi.viewmodel.o oVar;
                                    if (z10 && (oVar = c6569f.f80480c) != null) {
                                        oVar.invoke();
                                    }
                                    return Unit.f62964a;
                                }
                            };
                            c6994qI.t(objA2);
                        }
                        c6994qI.Y(false);
                        i iVarC3 = U.c(iVarF, false, null, null, (p308oi.a) objA2, 15);
                        float f13 = L.f50721j;
                        float f14 = f13 / f12;
                        i iVarI = O0.i(iVarC3, f13, f14, 0, f14);
                        C2057e.k kVar = C2057e.f18731a;
                        e.b bVar2 = c.a.f14348j;
                        C2047a1 c2047a1A = Y0.a(kVar, bVar2, c6994qI, 0);
                        i.a aVar7 = aVar3;
                        int iHashCode3 = Long.hashCode(c6994qI.f86140T);
                        J0 j0T3 = c6994qI.T();
                        i iVarC4 = h.c(iVarI, c6994qI);
                        InterfaceC5563g.f66765I.getClass();
                        E.a aVar8 = InterfaceC5563g.a.f66767b;
                        c6994qI.G();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar8);
                        } else {
                            c6994qI.r();
                        }
                        InterfaceC5563g.a.c cVar2 = InterfaceC5563g.a.f66771f;
                        H1.c(c2047a1A, cVar2, c6994qI);
                        InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
                        H1.c(j0T3, eVar2, c6994qI);
                        Integer numValueOf2 = Integer.valueOf(iHashCode3);
                        InterfaceC5563g.a.b bVar3 = InterfaceC5563g.a.f66772g;
                        H1.a(c6994qI, numValueOf2, bVar3);
                        InterfaceC5563g.a.C0784a c0784a2 = InterfaceC5563g.a.f66773h;
                        H1.b(c6994qI, c0784a2);
                        InterfaceC5563g.a.d dVar3 = InterfaceC5563g.a.f66769d;
                        H1.c(iVarC4, dVar3, c6994qI);
                        int i17 = i15;
                        Z0.c cVarA = p411u1.c.a(i15 == 0 ? R.drawable.playlist_editing_anthem_playlistideas_art_first : R.drawable.playlist_editing_anthem_playlistideas_art, c6994qI, 0);
                        d dVar4 = f26924a;
                        f10 = f12;
                        i iVarA = S.J0.a(C2062f1.w(aVar7, null, 3), 1.0f, false);
                        e.b bVar4 = c.a.f14349k;
                        i iVarD1 = iVarA.d1(new r1());
                        E1 e10 = n.f17009d;
                        aVar = aVar6;
                        dVar = dVar4;
                        C6994q c6994q = c6994qI;
                        aVar2 = aVar7;
                        R1.b(cVarA, null, iVarD1, ((a) c6994qI.y(e10)).l, c6994q, 56, 0);
                        c6994qI = c6994q;
                        i iVarD2 = C2062f1.e(aVar2, 1.0f).d1(new r1());
                        C2103z c2103zA3 = C2099x.a(C2057e.f18733c, aVar, c6994qI, 0);
                        int iHashCode4 = Long.hashCode(c6994qI.f86140T);
                        J0 j0T4 = c6994qI.T();
                        i iVarC5 = h.c(iVarD2, c6994qI);
                        c6994qI.G();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar8);
                        } else {
                            c6994qI.r();
                        }
                        H1.c(c2103zA3, cVar2, c6994qI);
                        H1.c(j0T4, eVar2, c6994qI);
                        C1366x.f(iHashCode4, c6994qI, bVar3, c6994qI, c0784a2);
                        H1.c(iVarC5, dVar3, c6994qI);
                        c6994qI.P(142871887);
                        if (i17 > 0) {
                            z13 = false;
                            C1.a(O0.j(D0.c(C2062f1.v(C2062f1.e(aVar2, 1.0f), bVar2, 2), 0.0f, (-f13) / f10, 1), 12, 0.0f, 0.0f, 0.0f, 14), M.f(c6994qI, R.dimen.line_divider_stroke), 0L, c6994qI, 6, 4);
                        } else {
                            z13 = false;
                        }
                        c6994qI.Y(false);
                        c6994qI.P(142891438);
                        if (c6569f.f80478a != null) {
                            if (1.0f <= 0.0d) {
                                T.a.a("invalid weight; must be greater than zero");
                            }
                            float f15 = 12;
                            z14 = false;
                            S5.b(c6569f.f80478a, O0.j(C2062f1.v(C2062f1.e(new C2100x0(1.0f, true), 1.0f), bVar4, 2), f15, 0.0f, f15, 0.0f, 10), ((a) c6994qI.y(e10)).l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, ((g) c6994qI.y(n.f17010e)).f35713q.d(c6994qI), c6994qI, 0, 24576, 114680);
                            c6994qI = c6994qI;
                        } else {
                            z14 = false;
                        }
                        c6994qI.Y(z14);
                        c6994qI.Y(true);
                        c6994qI.Y(true);
                        c6994qI.Y(z14);
                    } else {
                        f10 = f12;
                        dVar = f26924a;
                        aVar = aVar6;
                        aVar2 = aVar3;
                        c6994qI.Y(false);
                    }
                    aVar3 = aVar2;
                    i15 = i16;
                    it = it;
                    f26924a = dVar;
                    aVar6 = aVar;
                    f12 = f10;
                }
                z15 = z10;
                z11 = false;
                i12 = 3;
                c6994qI.Y(false);
                z12 = true;
                c6994qI.Y(true);
            }
            c6994qI.Y(z11);
            c6994qI.Y(z12);
            i13 = i12;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(z15, i13, i11) { // from class: w7.e0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f80476b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ int f80477c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    boolean z16 = this.f80476b;
                    int i18 = this.f80477c;
                    g0.a(this.f80475a, z16, i18, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-860517522);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            d f26924a = ((N8.q) c6994qI.y(n.f17014i)).getF26924a();
            i.a aVar = i.a.f14365a;
            i iVarJ = O0.j(C2062f1.e(aVar, 1.0f), 0.0f, 0.0f, 0.0f, 10, 7);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, c.a.f14348j, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarJ, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(1);
            if (f26924a != null) {
                N8.c cVar = new N8.c();
                new ArrayList();
                cVar.f13212a = "NewPlaylistIdeas";
                cVar.f13213b = 0;
                cVar.f13214c = "Shelf";
                cVar.f13215d = null;
                cVar.f13216e = 0;
                cVar.f13217f = arrayList;
                cVar.f13218g = null;
                cVar.f13220i = null;
                cVar.f13221j = null;
                cVar.f13224n = null;
                cVar.f13225o = null;
                cVar.f13222k = arrayList2;
                cVar.f13226p = null;
                cVar.f13227q = null;
                cVar.f13228r = false;
                cVar.f13229s = false;
                cVar.l = null;
                cVar.f13223m = null;
                cVar.f13219h = null;
                cVar.f13230t = null;
                f26924a.k(cVar, null);
            }
            i iVarJ2 = O0.j(aVar, 0.0f, L.f50717f, 0.0f, 0.0f, 13);
            String string = context.getString(R.string.playlist_ideas_title);
            l.f(string, "getString(...)");
            S5.b(string, iVarJ2, ((a) c6994qI.y(n.f17009d)).f35617D, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(n.f17010e)).f35717u.d(c6994qI), c6994qI, 48, 0, 131064);
            c6994q = c6994qI;
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2054d(i10);
        }
    }
}
