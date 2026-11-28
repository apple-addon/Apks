package p446w0;

import F9.b;
import H0.h;
import O0.c;
import O0.i;
import S.C2076l;
import Ta.V;
import X6.g;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.v;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p312p1.C5675o0;
import p312p1.InterfaceC5658g;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T4 {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f78624a;

        static {
            int[] iArr = new int[O4.values().length];
            try {
                iArr[O4.Indefinite.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[O4.Long.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[O4.Short.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f78624a = iArr;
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
    public static final void a(N4 n10, i iVar, InterfaceC6988n interfaceC6988n, int i10) {
        h hVar = C6505u0.f79792a;
        C6994q c6994qI = interfaceC6988n.i(-977568115);
        int i11 = (i10 & 6) == 0 ? (c6994qI.O(n10) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(iVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(hVar) ? 256 : 128;
        }
        if (c6994qI.s(i11 & 1, (i11 & BR.forceLyricsButtonEnabled) != 146)) {
            String strL = B3.h.l(c6994qI, R.string.m3c_snackbar_pane_title);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new F1();
                c6994qI.t(objA);
            }
            F1 f10 = (F1) objA;
            boolean zC = l.c(n10, f10.f78157a);
            ArrayList arrayList = f10.f78158b;
            if (zC) {
                c6994qI.P(1443908949);
                c6994qI.Y(false);
            } else {
                c6994qI.P(1154891761);
                f10.f78157a = n10;
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    arrayList2.add(((E1) arrayList.get(i12)).f78096a);
                }
                ArrayList arrayListO0 = v.O0(arrayList2);
                if (!arrayListO0.contains(n10)) {
                    arrayListO0.add(n10);
                }
                arrayList.clear();
                ArrayList arrayListA = Q1.a.a(arrayListO0);
                int size2 = arrayListA.size();
                for (int i13 = 0; i13 < size2; i13++) {
                    N4 n11 = (N4) arrayListA.get(i13);
                    arrayList.add(new E1(n11, H0.i.c(-1952400805, true, new R4(n11, n10, f10, strL), c6994qI)));
                }
                c6994qI.Y(false);
            }
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iK = c6994qI.K();
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (c6994qI.f86139S || !l.c(c6994qI.A(), Integer.valueOf(iK))) {
                b.b(iK, c6994qI, iK, bVar);
            }
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            S0 s0W = c6994qI.w();
            if (s0W == null) {
                throw new IllegalStateException("no recompose scope found");
            }
            c6994qI.o(s0W);
            f10.f78159c = s0W;
            c6994qI.P(-1888182177);
            int size3 = arrayList.size();
            for (int i14 = 0; i14 < size3; i14++) {
                E1 e10 = (E1) arrayList.get(i14);
                N4 n12 = e10.f78096a;
                c6994qI.F(1325010085, n12);
                e10.f78097b.invoke(H0.i.c(-1893791890, true, new g(n12), c6994qI), c6994qI, 6);
                c6994qI.Y(false);
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new V(n10, iVar, i10);
        }
    }

    public static final void b(final W4 w10, i iVar, h hVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        C6994q c6994qI = interfaceC6988n.i(-1077081618);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(w10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(iVar) ? 32 : 16;
        }
        int i14 = i12 | BR.showDescription;
        if (c6994qI.s(i14 & 1, (i14 & BR.forceLyricsButtonEnabled) != 146)) {
            if (i13 != 0) {
                iVar = i.a.f14365a;
            }
            hVar = C6505u0.f79792a;
            N4 n10 = (N4) w10.f78732b.getValue();
            InterfaceC5658g interfaceC5658g = (InterfaceC5658g) c6994qI.y(C5675o0.f67959a);
            boolean zO = c6994qI.O(n10) | c6994qI.C(interfaceC5658g);
            Object objA = c6994qI.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new S4(n10, interfaceC5658g, null);
                c6994qI.t(objA);
            }
            p506z0.V.g(n10, (p) objA, c6994qI);
            a((N4) w10.f78732b.getValue(), iVar, c6994qI, i14 & 1008);
        } else {
            c6994qI.I();
        }
        final i iVar2 = iVar;
        final h hVar2 = hVar;
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.P4
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar3 = hVar2;
                    T4.b(w10, iVar2, hVar3, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
