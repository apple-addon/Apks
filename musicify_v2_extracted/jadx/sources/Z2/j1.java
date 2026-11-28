package Z2;

import S.C2051c;
import S.C2054d;
import X2.C2700b;
import android.os.Build;
import android.os.Bundle;
import android.util.SizeF;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j1 {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a extends C5267k implements p308oi.a<S> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f27788a = new a(0, S.class, "<init>", "<init>()V", 0);

        @Override // p308oi.a
        public final S invoke() {
            return new S();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v45 */
    public static final void a(final int i10, final long j10, final k1 k1Var, final p308oi.p pVar, InterfaceC6988n interfaceC6988n) {
        List listL;
        ?? r10;
        ?? L5;
        k1 k1Var2 = k1Var;
        C6994q c6994qI = interfaceC6988n.i(361732211);
        p308oi.p pVar2 = pVar;
        int i11 = (c6994qI.C(pVar2) ? 256 : 128) | i10 | (c6994qI.O(k1Var2) ? 4 : 2) | (c6994qI.f(j10) ? 32 : 16);
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            if (k1Var2 instanceof k1.c) {
                listL = Bd.c.l(new O1.h(j10));
            } else if (k1Var2 instanceof k1.a) {
                if (Build.VERSION.SDK_INT >= 31) {
                    c6994qI.P(291633998);
                    Bundle bundle = (Bundle) c6994qI.y(D.f27626a);
                    boolean z10 = (i11 & 112) == 32;
                    Object objA = c6994qI.A();
                    if (z10 || objA == InterfaceC6988n.a.f86081a) {
                        objA = new p308oi.a() { // from class: Z2.f1
                            @Override // p308oi.a
                            public final Object invoke() {
                                return new O1.h(j10);
                            }
                        };
                        c6994qI.t(objA);
                    }
                    p308oi.a aVar = (p308oi.a) objA;
                    ArrayList<SizeF> parcelableArrayList = bundle.getParcelableArrayList("appWidgetSizes");
                    if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
                        int i12 = bundle.getInt("appWidgetMinHeight", 0);
                        int i13 = bundle.getInt("appWidgetMaxHeight", 0);
                        int i14 = bundle.getInt("appWidgetMinWidth", 0);
                        int i15 = bundle.getInt("appWidgetMaxWidth", 0);
                        L5 = (i12 == 0 || i13 == 0 || i14 == 0 || i15 == 0) ? Bd.c.l(aVar.invoke()) : p042bi.o.t(new O1.h(Ei.k0.b(i14, i13)), new O1.h(Ei.k0.b(i15, i12)));
                    } else {
                        L5 = new ArrayList(p042bi.p.A(parcelableArrayList, 10));
                        for (SizeF sizeF : parcelableArrayList) {
                            L5.add(new O1.h(Ei.k0.b(sizeF.getWidth(), sizeF.getHeight())));
                        }
                    }
                    c6994qI.Y(false);
                    r10 = L5;
                } else {
                    c6994qI.P(291738344);
                    Bundle bundle2 = (Bundle) c6994qI.y(D.f27626a);
                    int i16 = bundle2.getInt("appWidgetMinHeight", 0);
                    int i17 = bundle2.getInt("appWidgetMaxWidth", 0);
                    O1.h hVar = (i16 == 0 || i17 == 0) ? null : new O1.h(Ei.k0.b(i17, i16));
                    int i18 = bundle2.getInt("appWidgetMaxHeight", 0);
                    int i19 = bundle2.getInt("appWidgetMinWidth", 0);
                    List listP = p042bi.n.P(new O1.h[]{hVar, (i18 == 0 || i19 == 0) ? null : new O1.h(Ei.k0.b(i19, i18))});
                    if (listP.isEmpty()) {
                        listP = Bd.c.l(new O1.h(j10));
                    }
                    c6994qI.Y(false);
                    r10 = listP;
                }
                listL = (Collection) r10;
            } else {
                if (!(k1Var2 instanceof k1.b)) {
                    throw new p020ai.n();
                }
                if (Build.VERSION.SDK_INT < 31) {
                    c6994qI.P(292075221);
                    ((k1.b) k1Var).getClass();
                    p042bi.v.E0(null, com.apple.android.music.library3.librarypin.o.f(new I.V0(4), new I.W0(2)));
                    throw null;
                }
                c6994qI.P(292006649);
                c6994qI.Y(false);
                ((k1.b) k1Var2).getClass();
                listL = null;
            }
            List listU = p042bi.v.U(listL);
            ArrayList arrayList = new ArrayList(p042bi.p.A(listU, 10));
            Iterator it = listU.iterator();
            while (it.hasNext()) {
                b(((i11 << 3) & 112) | (i11 & 896), ((O1.h) it.next()).f14399a, k1Var2, pVar2, c6994qI);
                arrayList.add(Unit.f62964a);
                k1Var2 = k1Var;
                pVar2 = pVar;
            }
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(i10, j10, k1Var, pVar) { // from class: Z2.g1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ k1 f27758a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ long f27759b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p308oi.p f27760c;

                {
                    this.f27758a = k1Var;
                    this.f27759b = j10;
                    this.f27760c = pVar;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    p308oi.p pVar3 = this.f27760c;
                    k1 k1Var3 = this.f27758a;
                    j1.a(iM, this.f27759b, k1Var3, pVar3, (InterfaceC6988n) obj);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final int i10, final long j10, final k1 k1Var, final p308oi.p pVar, InterfaceC6988n interfaceC6988n) {
        C6994q c6994qI = interfaceC6988n.i(-771692794);
        int i11 = (c6994qI.f(j10) ? 4 : 2) | i10;
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c6994qI.O(k1Var) : c6994qI.C(k1Var) ? 32 : 16;
        }
        if (((i11 | (c6994qI.C(pVar) ? 256 : 128)) & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            p506z0.F.a(X2.j.f25516a.b(new O1.h(j10)), H0.i.c(-367769018, true, new p308oi.p() { // from class: Z2.h1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                    if ((((Integer) obj2).intValue() & 3) == 2 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                    } else {
                        Object objA = interfaceC6988n2.A();
                        if (objA == InterfaceC6988n.a.f86081a) {
                            objA = j1.a.f27788a;
                            interfaceC6988n2.t(objA);
                        }
                        p308oi.a aVar = (p308oi.a) ((p445vi.g) objA);
                        interfaceC6988n2.z(-683746039);
                        interfaceC6988n2.z(-548224868);
                        if (!(interfaceC6988n2.k() instanceof C2700b)) {
                            Nj.K.g();
                            throw null;
                        }
                        interfaceC6988n2.l();
                        if (interfaceC6988n2.g()) {
                            interfaceC6988n2.H(aVar);
                        } else {
                            interfaceC6988n2.r();
                        }
                        H1.c(new O1.h(j10), new C2051c(2), interfaceC6988n2);
                        H1.c(k1Var, new C2054d(1, (byte) 0), interfaceC6988n2);
                        pVar.invoke(interfaceC6988n2, 0);
                        interfaceC6988n2.u();
                        interfaceC6988n2.N();
                        interfaceC6988n2.N();
                    }
                    return Unit.f62964a;
                }
            }, c6994qI), c6994qI, 56);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Z2.i1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    p308oi.p pVar2 = pVar;
                    j1.b(iM, j10, k1Var, pVar2, (InterfaceC6988n) obj);
                    return Unit.f62964a;
                }
            };
        }
    }
}
