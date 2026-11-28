package p920w0;

import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p118F9.C1356b;
import p151H0.C1852h;
import p151H0.C1853i;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p337Q1.C4719a;
import p377S.C5605l;
import p408Ta.C6392V;
import p484X6.C7682g;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p808p1.InterfaceC21446g;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.T4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24001T4 {

    /* JADX INFO: renamed from: w0.T4$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f80407a;

        static {
            int[] iArr = new int[EnumC23967O4.values().length];
            try {
                iArr[EnumC23967O4.Indefinite.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC23967O4.Long.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC23967O4.Short.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f80407a = iArr;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    public static final void m30336a(InterfaceC23960N4 interfaceC23960N4, InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, int i10) {
        C1852h c1852h = C24201u0.f81607a;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-977568115);
        int i11 = (i10 & 6) == 0 ? (c25613qMo31819i.mo31809O(interfaceC23960N4) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 256 : 128;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            String strM491l = C0236h.m491l(c25613qMo31819i, R.string.m3c_snackbar_pane_title);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C23901F1();
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C23901F1 c23901f1 = (C23901F1) objMo31795A;
            boolean zM26521c = C19981l.m26521c(interfaceC23960N4, c23901f1.f79930a);
            ArrayList arrayList = c23901f1.f79931b;
            if (zM26521c) {
                c25613qMo31819i.mo31810P(1443908949);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(1154891761);
                c23901f1.f79930a = interfaceC23960N4;
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    arrayList2.add(((C23894E1) arrayList.get(i12)).f79865a);
                }
                ArrayList arrayListM14428O0 = C10083v.m14428O0(arrayList2);
                if (!arrayListM14428O0.contains(interfaceC23960N4)) {
                    arrayListM14428O0.add(interfaceC23960N4);
                }
                arrayList.clear();
                ArrayList arrayListM7007a = C4719a.m7007a(arrayListM14428O0);
                int size2 = arrayListM7007a.size();
                for (int i13 = 0; i13 < size2; i13++) {
                    InterfaceC23960N4 interfaceC23960N5 = (InterfaceC23960N4) arrayListM7007a.get(i13);
                    arrayList.add(new C23894E1(interfaceC23960N5, C1853i.m3073c(-1952400805, true, new C23987R4(interfaceC23960N5, interfaceC23960N4, c23901f1, strM491l), c25613qMo31819i)));
                }
                c25613qMo31819i.m31917Y(false);
            }
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iM31805K = c25613qMo31819i.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            if (c25613qMo31819i.f88052S || !C19981l.m26521c(c25613qMo31819i.mo31795A(), Integer.valueOf(iM31805K))) {
                C1356b.m2281b(iM31805K, c25613qMo31819i, iM31805K, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C25550S0 c25550s0Mo31833w = c25613qMo31819i.mo31833w();
            if (c25550s0Mo31833w == null) {
                throw new IllegalStateException("no recompose scope found");
            }
            c25613qMo31819i.mo31825o(c25550s0Mo31833w);
            c23901f1.f79932c = c25550s0Mo31833w;
            c25613qMo31819i.mo31810P(-1888182177);
            int size3 = arrayList.size();
            for (int i14 = 0; i14 < size3; i14++) {
                C23894E1 c23894e1 = (C23894E1) arrayList.get(i14);
                InterfaceC23960N4 interfaceC23960N6 = c23894e1.f79865a;
                c25613qMo31819i.mo31800F(1325010085, interfaceC23960N6);
                c23894e1.f79866b.invoke(C1853i.m3073c(-1893791890, true, new C7682g(interfaceC23960N6), c25613qMo31819i), c25613qMo31819i, 6);
                c25613qMo31819i.m31917Y(false);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6392V(interfaceC23960N4, interfaceC4280i, i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30337b(final C24022W4 c24022w4, InterfaceC4280i interfaceC4280i, C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1077081618);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(c24022w4) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        int i14 = i12 | C13449BR.showDescription;
        if (c25613qMo31819i.mo31829s(i14 & 1, (i14 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            if (i13 != 0) {
                interfaceC4280i = InterfaceC4280i.a.f14547a;
            }
            c1852h = C24201u0.f81607a;
            InterfaceC23960N4 interfaceC23960N4 = (InterfaceC23960N4) c24022w4.f80519b.getValue();
            InterfaceC21446g interfaceC21446g = (InterfaceC21446g) c25613qMo31819i.mo31835y(C21471o0.f69644a);
            boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC23960N4) | c25613qMo31819i.mo31797C(interfaceC21446g);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C23994S4(interfaceC23960N4, interfaceC21446g, null);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C25555V.m31754g(interfaceC23960N4, (InterfaceC21237p) objMo31795A, c25613qMo31819i);
            m30336a((InterfaceC23960N4) c24022w4.f80519b.getValue(), interfaceC4280i, c25613qMo31819i, i14 & 1008);
        } else {
            c25613qMo31819i.mo31803I();
        }
        final InterfaceC4280i interfaceC4280i2 = interfaceC4280i;
        final C1852h c1852h2 = c1852h;
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.P4
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h3 = c1852h2;
                    C24001T4.m30337b(c24022w4, interfaceC4280i2, c1852h3, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }
}
