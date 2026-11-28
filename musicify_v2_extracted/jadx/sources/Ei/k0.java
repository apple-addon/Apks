package Ei;

import I.B0;
import Nj.C1699g;
import Nj.G;
import Re.M3;
import S.T0;
import S.w1;
import S.x1;
import S1.C2115j;
import Sb.C2298v;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.ui.modal.EnumC4126u0;
import com.apple.android.music.ui.modal.H0;
import com.apple.android.music.ui.modal.I0;
import com.apple.android.music.ui.modal.L0;
import com.apple.android.music.ui.modal.N0;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import com.google.android.gms.internal.measurement.P2;
import com.google.android.gms.internal.measurement.W5;
import com.google.android.gms.internal.measurement.X5;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.Unit;
import p263mc.C5496o;
import p263mc.InterfaceC5482a;
import p263mc.InterfaceC5503w;
import p312p1.C5675o0;
import p506z0.C6967e1;
import p506z0.C6994q;
import p506z0.C7012z0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k0 implements Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3440a;

    public /* synthetic */ k0(int i10) {
        this.f3440a = i10;
    }

    public static final long b(float f10, float f11) {
        return (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    public static final void c(final p308oi.a onDismiss, final p308oi.a aVar, long j10, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        int i12;
        long j11;
        int i13;
        p482xh.Q q2;
        int i14;
        final InterfaceC7000t0 interfaceC7000t0;
        boolean z10;
        final long j12;
        kotlin.jvm.internal.l.g(onDismiss, "onDismiss");
        C6994q c6994qI = interfaceC6988n.i(-1370040395);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(onDismiss) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(aVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(hVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            j12 = j10;
        } else {
            c6994qI.z0();
            int i15 = i10 & 1;
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (i15 == 0 || c6994qI.g0()) {
                i12 = i11 & (-897);
                j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35659q;
            } else {
                c6994qI.I();
                i12 = i11 & (-897);
                j11 = j10;
            }
            c6994qI.Z();
            Object objA = c6994qI.A();
            if (objA == c0912a) {
                p506z0.S s10 = p506z0.V.f85954a;
                objA = B0.f(c6994qI.p(), c6994qI);
            }
            final Nj.G g10 = (Nj.G) objA;
            C2298v.f20504a.getClass();
            T0 t0G = C2298v.g(false, c6994qI, 54, 0);
            WeakHashMap<View, w1> weakHashMap = w1.f18866x;
            float fA = x1.b(w1.a.c(c6994qI).f18871e, c6994qI).a();
            Configuration configuration = (Configuration) c6994qI.y(AndroidCompositionLocals_androidKt.f29971a);
            c6994qI.P(-394046585);
            boolean zO = c6994qI.O(configuration);
            final float f10 = t0G.f18671c;
            boolean zD = zO | c6994qI.d(f10) | c6994qI.d(fA);
            Object objA2 = c6994qI.A();
            if (zD || objA2 == c0912a) {
                O1.f fVar = new O1.f(((configuration.screenHeightDp - f10) - fA) - N0.f50742a);
                c6994qI.t(fVar);
                objA2 = fVar;
            }
            float f11 = ((O1.f) objA2).f14397a;
            c6994qI.Y(false);
            EnumC4126u0 enumC4126u0 = EnumC4126u0.COLLAPSED;
            c6994qI.P(-394037519);
            boolean zD2 = c6994qI.d(f10);
            Object objA3 = c6994qI.A();
            if (zD2 || objA3 == c0912a) {
                objA3 = new p308oi.l() { // from class: com.apple.android.music.ui.modal.E0
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        p482xh.W rememberBottomSheetState = (p482xh.W) obj;
                        kotlin.jvm.internal.l.g(rememberBottomSheetState, "$this$rememberBottomSheetState");
                        rememberBottomSheetState.a(EnumC4126u0.COLLAPSED, rememberBottomSheetState.f83986a);
                        rememberBottomSheetState.a(EnumC4126u0.EXPANDED, rememberBottomSheetState.f83987b.A1(f10));
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            p482xh.Q qK = O2.j.k(enumC4126u0, (p308oi.l) objA3, null, null, c6994qI, 60);
            c6994qI.P(-394031869);
            Object objA4 = c6994qI.A();
            if (objA4 == c0912a) {
                objA4 = C4.f.h(Boolean.FALSE);
                c6994qI.t(objA4);
            }
            InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objA4;
            Object objD = J3.C.d(-394029981, c6994qI, false);
            if (objD == c0912a) {
                objD = C4.f.h(Boolean.FALSE);
                c6994qI.t(objD);
            }
            InterfaceC7000t0 interfaceC7000t2 = (InterfaceC7000t0) objD;
            c6994qI.Y(false);
            Object objB = qK.b();
            c6994qI.P(-394019867);
            int i16 = i12 & 14;
            int i17 = i12 & 112;
            boolean zO2 = c6994qI.O(qK) | (i16 == 4) | (i17 == 32);
            Object objA5 = c6994qI.A();
            if (zO2 || objA5 == c0912a) {
                i13 = i17;
                q2 = qK;
                i14 = 32;
                interfaceC7000t0 = interfaceC7000t2;
                z10 = false;
                H0 h3 = new H0(q2, interfaceC7000t1, onDismiss, aVar, interfaceC7000t0, null);
                c6994qI.t(h3);
                objA5 = h3;
            } else {
                i13 = i17;
                q2 = qK;
                interfaceC7000t0 = interfaceC7000t2;
                i14 = 32;
                z10 = false;
            }
            c6994qI.Y(z10);
            p506z0.V.g(objB, (p308oi.p) objA5, c6994qI);
            Unit unit = Unit.f62964a;
            c6994qI.P(-394010916);
            boolean zO3 = c6994qI.O(q2);
            Object objA6 = c6994qI.A();
            if (zO3 || objA6 == c0912a) {
                objA6 = new I0(q2, null);
                c6994qI.t(objA6);
            }
            c6994qI.Y(z10);
            p506z0.V.g(unit, (p308oi.p) objA6, c6994qI);
            c6994qI.P(-394006818);
            boolean zC = c6994qI.C(g10) | c6994qI.O(q2) | (i16 == 4 ? true : z10) | (i13 == i14 ? true : z10);
            Object objA7 = c6994qI.A();
            if (zC || objA7 == c0912a) {
                final p482xh.Q q10 = q2;
                p308oi.l lVar = new p308oi.l() { // from class: com.apple.android.music.ui.modal.F0
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        C1699g.c(g10, null, null, new M0(q10, zBooleanValue, onDismiss, aVar, interfaceC7000t0, null), 3);
                        return Unit.f62964a;
                    }
                };
                q2 = q10;
                c6994qI.t(lVar);
                objA7 = lVar;
            }
            p308oi.l lVar2 = (p308oi.l) objA7;
            c6994qI.Y(z10);
            c6994qI.P(-394000580);
            boolean zO4 = c6994qI.O(lVar2);
            Object objA8 = c6994qI.A();
            if (zO4 || objA8 == c0912a) {
                objA8 = new Aa.f(lVar2, 10);
                c6994qI.t(objA8);
            }
            p308oi.a aVar2 = (p308oi.a) objA8;
            c6994qI.Y(z10);
            c6994qI.P(-393998499);
            boolean zO5 = c6994qI.O(lVar2);
            Object objA9 = c6994qI.A();
            if (zO5 || objA9 == c0912a) {
                objA9 = new Ba.A(lVar2, 7);
                c6994qI.t(objA9);
            }
            c6994qI.Y(z10);
            C2115j.a(aVar2, new S1.H(false, false, null, false, false, 39), H0.i.c(-1772340020, true, new L0(aVar2, q2, j11, hVar, f11, (p308oi.a) objA9), c6994qI), c6994qI, BR.textColorOverride);
            j12 = j11;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.ui.modal.G0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    H0.h hVar2 = hVar;
                    Ei.k0.c(onDismiss, aVar, j12, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final float d(long j10, long j11) {
        return Math.min(Float.intBitsToFloat((int) (j11 >> 32)) / Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)) / Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    public static boolean e(Bundle bundle, Bundle bundle2) {
        if (bundle == bundle2) {
            return true;
        }
        if (bundle == null) {
            bundle2.getClass();
            return bundle2.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1) == -1;
        }
        if (bundle2 == null) {
            return bundle.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1) == -1;
        }
        bundle2.getClass();
        return bundle.getInt("android.media.browse.extra.PAGE", -1) == bundle2.getInt("android.media.browse.extra.PAGE", -1) && bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1) == bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1);
    }

    public static final S f(p426uj.H h3, InterfaceC1076i interfaceC1076i, int i10) {
        if (interfaceC1076i == null || wj.l.f(interfaceC1076i)) {
            return null;
        }
        int size = interfaceC1076i.n().size() + i10;
        if (interfaceC1076i.A()) {
            List<p426uj.d0> listSubList = h3.y().subList(i10, size);
            InterfaceC1078k interfaceC1078kD = interfaceC1076i.d();
            return new S(interfaceC1076i, listSubList, f(h3, interfaceC1078kD instanceof InterfaceC1076i ? (InterfaceC1076i) interfaceC1078kD : null, size));
        }
        if (size != h3.y().size()) {
            p151gj.h.o(interfaceC1076i);
        }
        return new S(interfaceC1076i, h3.y().subList(i10, h3.y().size()), null);
    }

    public static final List g(InterfaceC1076i interfaceC1076i) {
        List<g0> parameters;
        Object next;
        p426uj.Y yI;
        kotlin.jvm.internal.l.g(interfaceC1076i, "<this>");
        List<g0> listN = interfaceC1076i.n();
        kotlin.jvm.internal.l.f(listN, "getDeclaredTypeParameters(...)");
        if (!interfaceC1076i.A() && !(interfaceC1076i.d() instanceof InterfaceC1068a)) {
            return listN;
        }
        int i10 = p232kj.d.f62951a;
        p232kj.b bVar = p232kj.b.f62950a;
        List listM = Fj.t.M(new Fj.f(new Fj.e(new Fj.w(Fj.t.A(Fj.p.x(bVar, interfaceC1076i), 1), h0.f3437a), true, i0.f3438a), j0.f3439a, Fj.s.f4504a));
        Iterator it = Fj.t.A(Fj.p.x(bVar, interfaceC1076i), 1).iterator();
        do {
            parameters = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(next instanceof InterfaceC1072e));
        InterfaceC1072e interfaceC1072e = (InterfaceC1072e) next;
        if (interfaceC1072e != null && (yI = interfaceC1072e.i()) != null) {
            parameters = yI.getParameters();
        }
        if (parameters == null) {
            parameters = p042bi.x.f36258a;
        }
        if (listM.isEmpty() && parameters.isEmpty()) {
            List<g0> listN2 = interfaceC1076i.n();
            kotlin.jvm.internal.l.f(listN2, "getDeclaredTypeParameters(...)");
            return listN2;
        }
        ArrayList<g0> arrayListU0 = p042bi.v.u0(parameters, listM);
        ArrayList arrayList = new ArrayList(p042bi.p.A(arrayListU0, 10));
        for (g0 g0Var : arrayListU0) {
            kotlin.jvm.internal.l.d(g0Var);
            arrayList.add(new C1070c(g0Var, interfaceC1076i, listN.size()));
        }
        return p042bi.v.u0(arrayList, listN);
    }

    public static final String h(p252m1.Z z10) {
        Object objD = z10.d();
        U1.o oVar = objD instanceof U1.o ? (U1.o) objD : null;
        if (oVar != null) {
            return oVar.a();
        }
        return null;
    }

    public static final p410u0.m i(final boolean z10, p308oi.a aVar, InterfaceC6988n interfaceC6988n) {
        float f10 = p410u0.b.f76340a;
        float f11 = p410u0.b.f76341b;
        if (O1.f.a(f10, 0) <= 0) {
            throw new IllegalArgumentException("The refresh trigger must be greater than zero!");
        }
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            p506z0.S s10 = p506z0.V.f85954a;
            Object c6967e1 = new C6967e1(interfaceC6988n.p());
            interfaceC6988n.t(c6967e1);
            objA = c6967e1;
        }
        Nj.G g10 = (Nj.G) objA;
        InterfaceC7000t0 interfaceC7000t0J = C4.f.j(aVar, interfaceC6988n);
        final kotlin.jvm.internal.C c10 = new kotlin.jvm.internal.C();
        final kotlin.jvm.internal.C c11 = new kotlin.jvm.internal.C();
        O1.c cVar = (O1.c) interfaceC6988n.y(C5675o0.f67966h);
        c10.f62966a = cVar.A1(f10);
        c11.f62966a = cVar.A1(f11);
        boolean zO = interfaceC6988n.O(g10);
        Object objA2 = interfaceC6988n.A();
        if (zO || objA2 == obj) {
            objA2 = new p410u0.m(g10, interfaceC7000t0J, c11.f62966a, c10.f62966a);
            interfaceC6988n.t(objA2);
        }
        final p410u0.m mVar = (p410u0.m) objA2;
        boolean zC = interfaceC6988n.C(mVar) | interfaceC6988n.c(z10) | interfaceC6988n.d(c10.f62966a) | interfaceC6988n.d(c11.f62966a);
        Object objA3 = interfaceC6988n.A();
        if (zC || objA3 == obj) {
            objA3 = new p308oi.a() { // from class: u0.n
                @Override // p308oi.a
                public final Object invoke() {
                    m mVar2 = mVar;
                    boolean zB = mVar2.b();
                    G g11 = mVar2.f76378a;
                    C7012z0 c7012z0 = mVar2.f76385h;
                    boolean z11 = z10;
                    if (zB != z11) {
                        mVar2.f76381d.setValue(Boolean.valueOf(z11));
                        mVar2.f76383f.o(0.0f);
                        C1699g.c(g11, null, null, new l(mVar2, z11 ? c7012z0.a() : 0.0f, null), 3);
                    }
                    mVar2.f76384g.o(c10.f62966a);
                    float f12 = c11.f62966a;
                    if (c7012z0.a() != f12) {
                        c7012z0.o(f12);
                        if (mVar2.b()) {
                            C1699g.c(g11, null, null, new l(mVar2, f12, null), 3);
                        }
                    }
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(objA3);
        }
        p506z0.S s11 = p506z0.V.f85954a;
        interfaceC6988n.D((p308oi.a) objA3);
        return mVar;
    }

    public static final p383sc.k j(InterfaceC5482a interfaceC5482a) {
        Integer num;
        kotlin.jvm.internal.l.g(interfaceC5482a, "<this>");
        String title = interfaceC5482a.getTitle();
        Integer numValueOf = null;
        p263mc.x xVar = interfaceC5482a instanceof p263mc.x ? (p263mc.x) interfaceC5482a : null;
        String subtitle = xVar != null ? xVar.getSubtitle() : null;
        InterfaceC5503w interfaceC5503w = interfaceC5482a instanceof InterfaceC5503w ? (InterfaceC5503w) interfaceC5482a : null;
        String caption = interfaceC5503w != null ? interfaceC5503w.getCaption() : null;
        String artworkUrl = interfaceC5482a.getArtworkUrl();
        C5496o c5496o = interfaceC5482a instanceof C5496o ? (C5496o) interfaceC5482a : null;
        Integer numValueOf2 = (c5496o == null || (num = c5496o.f65405h) == null) ? null : Integer.valueOf(num.intValue() + 1);
        boolean z10 = interfaceC5482a instanceof p263mc.F;
        p263mc.F f10 = z10 ? (p263mc.F) interfaceC5482a : null;
        if (f10 != null) {
            Integer num2 = f10.f65221h;
            if (num2 != null && num2.intValue() == 1) {
                numValueOf = Integer.valueOf(R.drawable.library_pins_play);
            } else if (num2 != null && num2.intValue() == 2) {
                numValueOf = Integer.valueOf(R.drawable.library_pins_shuffle);
            }
        }
        return new p383sc.k(title, subtitle, caption, artworkUrl, numValueOf2, numValueOf, interfaceC5482a.isExplicit(), z10 && ((p263mc.F) interfaceC5482a).f65217d.getContentType() == 6, p322pc.I.c(interfaceC5482a.a()));
    }

    public static final ArrayList k(int i10, List list) {
        List listG0 = p042bi.v.G0(list, i10);
        ArrayList arrayList = new ArrayList(p042bi.p.A(listG0, 10));
        Iterator it = listG0.iterator();
        while (it.hasNext()) {
            arrayList.add(j((InterfaceC5482a) it.next()));
        }
        return arrayList;
    }

    public static String l(Je.K k10) {
        StringBuilder sb2 = new StringBuilder(k10.f());
        for (int i10 = 0; i10 < k10.f(); i10++) {
            byte bD = k10.d(i10);
            if (bD == 34) {
                sb2.append("\\\"");
            } else if (bD == 39) {
                sb2.append("\\'");
            } else if (bD != 92) {
                switch (bD) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (bD < 32 || bD > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bD >>> 6) & 3) + 48));
                            sb2.append((char) (((bD >>> 3) & 7) + 48));
                            sb2.append((char) ((bD & 7) + 48));
                        } else {
                            sb2.append((char) bD);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    public static /* synthetic */ AbstractMap.SimpleImmutableEntry m(P2 p8, M3 m10) {
        Objects.requireNonNull(p8);
        Objects.requireNonNull(m10);
        return new AbstractMap.SimpleImmutableEntry(p8, m10);
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f3440a) {
            case 4:
                return Boolean.valueOf(((W5) X5.f53657b.get()).a());
            default:
                return Long.valueOf(((L4) I4.f53457b.get()).m());
        }
    }
}
