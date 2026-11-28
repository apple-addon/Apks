package p520Z2;

import ai.C8537n;
import android.os.Build;
import android.os.Bundle;
import android.util.SizeF;
import bi.C10075n;
import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import p035Bd.C0354c;
import p106Ei.C1151k0;
import p151H0.C1853i;
import p170I.C2083V0;
import p170I.C2085W0;
import p292Nj.C4060K;
import p295O1.C4294h;
import p377S.C5578c;
import p377S.C5581d;
import p480X2.C7599b;
import p480X2.C7607j;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import vi.InterfaceC23818g;

/* JADX INFO: renamed from: Z2.j1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8129j1 {

    /* JADX INFO: renamed from: Z2.j1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a extends C19980k implements InterfaceC21222a<C8084S> {

        /* JADX INFO: renamed from: a */
        public static final a f28180a = new a(0, C8084S.class, "<init>", "<init>()V", 0);

        @Override // p803oi.InterfaceC21222a
        public final C8084S invoke() {
            return new C8084S();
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
    /* JADX INFO: renamed from: a */
    public static final void m10655a(final int i10, final long j10, final InterfaceC8132k1 interfaceC8132k1, final InterfaceC21237p interfaceC21237p, InterfaceC25604n interfaceC25604n) {
        List listM568l;
        ?? r10;
        ?? M568l;
        InterfaceC8132k1 interfaceC8132k2 = interfaceC8132k1;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(361732211);
        InterfaceC21237p interfaceC21237p2 = interfaceC21237p;
        int i11 = (c25613qMo31819i.mo31797C(interfaceC21237p2) ? 256 : 128) | i10 | (c25613qMo31819i.mo31809O(interfaceC8132k2) ? 4 : 2) | (c25613qMo31819i.mo31816f(j10) ? 32 : 16);
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            if (interfaceC8132k2 instanceof InterfaceC8132k1.c) {
                listM568l = C0354c.m568l(new C4294h(j10));
            } else if (interfaceC8132k2 instanceof InterfaceC8132k1.a) {
                if (Build.VERSION.SDK_INT >= 31) {
                    c25613qMo31819i.mo31810P(291633998);
                    Bundle bundle = (Bundle) c25613qMo31819i.mo31835y(C8055D.f28018a);
                    boolean z10 = (i11 & 112) == 32;
                    Object objMo31795A = c25613qMo31819i.mo31795A();
                    if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = new InterfaceC21222a() { // from class: Z2.f1
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                return new C4294h(j10);
                            }
                        };
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
                    ArrayList<SizeF> parcelableArrayList = bundle.getParcelableArrayList("appWidgetSizes");
                    if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
                        int i12 = bundle.getInt("appWidgetMinHeight", 0);
                        int i13 = bundle.getInt("appWidgetMaxHeight", 0);
                        int i14 = bundle.getInt("appWidgetMinWidth", 0);
                        int i15 = bundle.getInt("appWidgetMaxWidth", 0);
                        M568l = (i12 == 0 || i13 == 0 || i14 == 0 || i15 == 0) ? C0354c.m568l(interfaceC21222a.invoke()) : C10076o.m14390t(new C4294h(C1151k0.m1879b(i14, i13)), new C4294h(C1151k0.m1879b(i15, i12)));
                    } else {
                        M568l = new ArrayList(C10077p.m14397A(parcelableArrayList, 10));
                        for (SizeF sizeF : parcelableArrayList) {
                            M568l.add(new C4294h(C1151k0.m1879b(sizeF.getWidth(), sizeF.getHeight())));
                        }
                    }
                    c25613qMo31819i.m31917Y(false);
                    r10 = M568l;
                } else {
                    c25613qMo31819i.mo31810P(291738344);
                    Bundle bundle2 = (Bundle) c25613qMo31819i.mo31835y(C8055D.f28018a);
                    int i16 = bundle2.getInt("appWidgetMinHeight", 0);
                    int i17 = bundle2.getInt("appWidgetMaxWidth", 0);
                    C4294h c4294h = (i16 == 0 || i17 == 0) ? null : new C4294h(C1151k0.m1879b(i17, i16));
                    int i18 = bundle2.getInt("appWidgetMaxHeight", 0);
                    int i19 = bundle2.getInt("appWidgetMinWidth", 0);
                    List listM14356P = C10075n.m14356P(new C4294h[]{c4294h, (i18 == 0 || i19 == 0) ? null : new C4294h(C1151k0.m1879b(i19, i18))});
                    if (listM14356P.isEmpty()) {
                        listM14356P = C0354c.m568l(new C4294h(j10));
                    }
                    c25613qMo31819i.m31917Y(false);
                    r10 = listM14356P;
                }
                listM568l = (Collection) r10;
            } else {
                if (!(interfaceC8132k2 instanceof InterfaceC8132k1.b)) {
                    throw new C8537n();
                }
                if (Build.VERSION.SDK_INT < 31) {
                    c25613qMo31819i.mo31810P(292075221);
                    ((InterfaceC8132k1.b) interfaceC8132k1).getClass();
                    C10083v.m14418E0(null, C13017o.m16731f(new C2083V0(4), new C2085W0(2)));
                    throw null;
                }
                c25613qMo31819i.mo31810P(292006649);
                c25613qMo31819i.m31917Y(false);
                ((InterfaceC8132k1.b) interfaceC8132k2).getClass();
                listM568l = null;
            }
            List listM14438U = C10083v.m14438U(listM568l);
            ArrayList arrayList = new ArrayList(C10077p.m14397A(listM14438U, 10));
            Iterator it = listM14438U.iterator();
            while (it.hasNext()) {
                m10656b(((i11 << 3) & 112) | (i11 & 896), ((C4294h) it.next()).f14582a, interfaceC8132k2, interfaceC21237p2, c25613qMo31819i);
                arrayList.add(Unit.f64582a);
                interfaceC8132k2 = interfaceC8132k1;
                interfaceC21237p2 = interfaceC21237p;
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, j10, interfaceC8132k1, interfaceC21237p) { // from class: Z2.g1

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC8132k1 f28150a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ long f28151b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21237p f28152c;

                {
                    this.f28150a = interfaceC8132k1;
                    this.f28151b = j10;
                    this.f28152c = interfaceC21237p;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21237p interfaceC21237p3 = this.f28152c;
                    InterfaceC8132k1 interfaceC8132k3 = this.f28150a;
                    C8129j1.m10655a(iM16738m, this.f28151b, interfaceC8132k3, interfaceC21237p3, (InterfaceC25604n) obj);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m10656b(final int i10, final long j10, final InterfaceC8132k1 interfaceC8132k1, final InterfaceC21237p interfaceC21237p, InterfaceC25604n interfaceC25604n) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-771692794);
        int i11 = (c25613qMo31819i.mo31816f(j10) ? 4 : 2) | i10;
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c25613qMo31819i.mo31809O(interfaceC8132k1) : c25613qMo31819i.mo31797C(interfaceC8132k1) ? 32 : 16;
        }
        if (((i11 | (c25613qMo31819i.mo31797C(interfaceC21237p) ? 256 : 128)) & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C25520F.m31681a(C7607j.f25861a.mo31680b(new C4294h(j10)), C1853i.m3073c(-367769018, true, new InterfaceC21237p() { // from class: Z2.h1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                    if ((((Integer) obj2).intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                    } else {
                        Object objMo31795A = interfaceC25604n2.mo31795A();
                        if (objMo31795A == InterfaceC25604n.a.f87992a) {
                            objMo31795A = C8129j1.a.f28180a;
                            interfaceC25604n2.mo31830t(objMo31795A);
                        }
                        InterfaceC21222a interfaceC21222a = (InterfaceC21222a) ((InterfaceC23818g) objMo31795A);
                        interfaceC25604n2.mo31836z(-683746039);
                        interfaceC25604n2.mo31836z(-548224868);
                        if (!(interfaceC25604n2.mo31821k() instanceof C7599b)) {
                            C4060K.m6155g();
                            throw null;
                        }
                        interfaceC25604n2.mo31822l();
                        if (interfaceC25604n2.mo31817g()) {
                            interfaceC25604n2.mo31802H(interfaceC21222a);
                        } else {
                            interfaceC25604n2.mo31828r();
                        }
                        C25528H1.m31692c(new C4294h(j10), new C5578c(2), interfaceC25604n2);
                        C25528H1.m31692c(interfaceC8132k1, new C5581d(1, (byte) 0), interfaceC25604n2);
                        interfaceC21237p.invoke(interfaceC25604n2, 0);
                        interfaceC25604n2.mo31831u();
                        interfaceC25604n2.mo31808N();
                        interfaceC25604n2.mo31808N();
                    }
                    return Unit.f64582a;
                }
            }, c25613qMo31819i), c25613qMo31819i, 56);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Z2.i1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC21237p interfaceC21237p2 = interfaceC21237p;
                    C8129j1.m10656b(iM16738m, j10, interfaceC8132k1, interfaceC21237p2, (InterfaceC25604n) obj);
                    return Unit.f64582a;
                }
            };
        }
    }
}
