package Yb;

import Fj.m;
import N5.S;
import N5.T;
import Nj.K;
import S.C2076l;
import com.apple.android.music.ui.modal.A0;
import com.apple.android.music.ui.modal.B0;
import com.apple.android.music.ui.modal.C4086a;
import com.apple.android.music.ui.modal.C4122s0;
import com.apple.android.music.ui.modal.D;
import com.apple.android.music.ui.modal.O0;
import com.apple.android.music.ui.modal.U;
import com.apple.android.music.ui.modal.V;
import com.apple.android.music.ui.modal.d1;
import com.apple.android.music.ui.modal.h1;
import com.apple.android.music.ui.modal.i1;
import java.util.ArrayList;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f26938a;

    public g(f fVar) {
        this.f26938a = fVar;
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
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(aVar, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            f fVar = this.f26938a;
            fVar.PageContent(interfaceC6988n2, 0);
            interfaceC6988n2.P(-677328615);
            interfaceC6988n2.J();
            interfaceC6988n2.u();
            O0 showBottomSheet = fVar.getFragmentViewModel().getShowBottomSheet();
            interfaceC6988n2.P(1124955097);
            Object obj = InterfaceC6988n.a.f86081a;
            InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
            if (showBottomSheet != null) {
                if (showBottomSheet instanceof i1) {
                    interfaceC6988n2.P(513972809);
                    i1 i1Var = (i1) showBottomSheet;
                    interfaceC6988n2.P(1124971838);
                    boolean zC = interfaceC6988n2.C(fVar);
                    Object objA = interfaceC6988n2.A();
                    if (zC || objA == obj) {
                        objA = new S(fVar, 1);
                        interfaceC6988n2.t(objA);
                    }
                    interfaceC6988n2.J();
                    h1.a(0, i1Var.f50749c, i1Var.f50922f, (p308oi.a) objA, interfaceC6988n2, i1Var.f50751e);
                    interfaceC6988n2.J();
                    interfaceC6988n3 = interfaceC6988n2;
                } else {
                    interfaceC6988n2.P(514645354);
                    ArrayList arrayList = showBottomSheet instanceof d1 ? ((d1) showBottomSheet).f50880f : null;
                    interfaceC6988n2.P(1125010366);
                    boolean zC2 = interfaceC6988n2.C(fVar);
                    Object objA2 = interfaceC6988n2.A();
                    if (zC2 || objA2 == obj) {
                        objA2 = new T(fVar, 1);
                        interfaceC6988n2.t(objA2);
                    }
                    interfaceC6988n2.J();
                    D.a(showBottomSheet.f50749c, showBottomSheet.f50747a, showBottomSheet.f50748b, showBottomSheet.f50750d, arrayList, showBottomSheet.f50751e, 0.0f, null, (p308oi.a) objA2, interfaceC6988n2, 0);
                    InterfaceC6988n interfaceC6988n4 = interfaceC6988n2;
                    interfaceC6988n4.J();
                    interfaceC6988n3 = interfaceC6988n4;
                }
            }
            interfaceC6988n3.J();
            C4086a showAlertDialog = fVar.getFragmentViewModel().getShowAlertDialog();
            if (showAlertDialog != null) {
                if (showAlertDialog instanceof B0) {
                    interfaceC6988n3.P(516079352);
                    B0 b10 = (B0) showAlertDialog;
                    A0.a(b10.f50838a, b10.f50840c, interfaceC6988n3, 0);
                    interfaceC6988n3.J();
                } else if (showAlertDialog instanceof V) {
                    interfaceC6988n3.P(516684162);
                    V v9 = (V) showAlertDialog;
                    interfaceC6988n3.P(1125051333);
                    boolean zC3 = interfaceC6988n3.C(fVar);
                    Object objA3 = interfaceC6988n3.A();
                    if (zC3 || objA3 == obj) {
                        objA3 = new m(fVar, 4);
                        interfaceC6988n3.t(objA3);
                    }
                    interfaceC6988n3.J();
                    U.a(v9, (p308oi.a) objA3, interfaceC6988n3, 0);
                    interfaceC6988n3.J();
                } else {
                    interfaceC6988n3.P(517000238);
                    C4122s0.a(showAlertDialog.f50838a, showAlertDialog.f50839b, showAlertDialog.f50840c, interfaceC6988n3, 0);
                    interfaceC6988n3.J();
                }
            }
        }
        return Unit.f62964a;
    }
}
