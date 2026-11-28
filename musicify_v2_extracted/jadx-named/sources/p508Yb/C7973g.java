package p508Yb;

import com.apple.android.music.p586ui.modal.C15362A0;
import com.apple.android.music.p586ui.modal.C15364B0;
import com.apple.android.music.p586ui.modal.C15367D;
import com.apple.android.music.p586ui.modal.C15390O0;
import com.apple.android.music.p586ui.modal.C15400U;
import com.apple.android.music.p586ui.modal.C15402V;
import com.apple.android.music.p586ui.modal.C15412a;
import com.apple.android.music.p586ui.modal.C15423d1;
import com.apple.android.music.p586ui.modal.C15435h1;
import com.apple.android.music.p586ui.modal.C15438i1;
import com.apple.android.music.p586ui.modal.C15465s0;
import java.util.ArrayList;
import kotlin.Unit;
import p128Fj.C1464m;
import p279N5.C3863S;
import p279N5.C3864T;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5605l;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Yb.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7973g implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC7972f f27304a;

    public C7973g(AbstractC7972f abstractC7972f) {
        this.f27304a = abstractC7972f;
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
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar2);
            } else {
                interfaceC25604n2.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            AbstractC7972f abstractC7972f = this.f27304a;
            abstractC7972f.PageContent(interfaceC25604n2, 0);
            interfaceC25604n2.mo31810P(-677328615);
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31831u();
            C15390O0 showBottomSheet = abstractC7972f.getFragmentViewModel().getShowBottomSheet();
            interfaceC25604n2.mo31810P(1124955097);
            Object obj = InterfaceC25604n.a.f87992a;
            InterfaceC25604n interfaceC25604n3 = interfaceC25604n2;
            if (showBottomSheet != null) {
                if (showBottomSheet instanceof C15438i1) {
                    interfaceC25604n2.mo31810P(513972809);
                    C15438i1 c15438i1 = (C15438i1) showBottomSheet;
                    interfaceC25604n2.mo31810P(1124971838);
                    boolean zMo31797C = interfaceC25604n2.mo31797C(abstractC7972f);
                    Object objMo31795A = interfaceC25604n2.mo31795A();
                    if (zMo31797C || objMo31795A == obj) {
                        objMo31795A = new C3863S(abstractC7972f, 1);
                        interfaceC25604n2.mo31830t(objMo31795A);
                    }
                    interfaceC25604n2.mo31804J();
                    C15435h1.m19258a(0, c15438i1.f52124c, c15438i1.f52298f, (InterfaceC21222a) objMo31795A, interfaceC25604n2, c15438i1.f52126e);
                    interfaceC25604n2.mo31804J();
                    interfaceC25604n3 = interfaceC25604n2;
                } else {
                    interfaceC25604n2.mo31810P(514645354);
                    ArrayList arrayList = showBottomSheet instanceof C15423d1 ? ((C15423d1) showBottomSheet).f52256f : null;
                    interfaceC25604n2.mo31810P(1125010366);
                    boolean zMo31797C2 = interfaceC25604n2.mo31797C(abstractC7972f);
                    Object objMo31795A2 = interfaceC25604n2.mo31795A();
                    if (zMo31797C2 || objMo31795A2 == obj) {
                        objMo31795A2 = new C3864T(abstractC7972f, 1);
                        interfaceC25604n2.mo31830t(objMo31795A2);
                    }
                    interfaceC25604n2.mo31804J();
                    C15367D.m19247a(showBottomSheet.f52124c, showBottomSheet.f52122a, showBottomSheet.f52123b, showBottomSheet.f52125d, arrayList, showBottomSheet.f52126e, 0.0f, null, (InterfaceC21222a) objMo31795A2, interfaceC25604n2, 0);
                    InterfaceC25604n interfaceC25604n4 = interfaceC25604n2;
                    interfaceC25604n4.mo31804J();
                    interfaceC25604n3 = interfaceC25604n4;
                }
            }
            interfaceC25604n3.mo31804J();
            C15412a showAlertDialog = abstractC7972f.getFragmentViewModel().getShowAlertDialog();
            if (showAlertDialog != null) {
                if (showAlertDialog instanceof C15364B0) {
                    interfaceC25604n3.mo31810P(516079352);
                    C15364B0 c15364b0 = (C15364B0) showAlertDialog;
                    C15362A0.m19242a(c15364b0.f52214a, c15364b0.f52216c, interfaceC25604n3, 0);
                    interfaceC25604n3.mo31804J();
                } else if (showAlertDialog instanceof C15402V) {
                    interfaceC25604n3.mo31810P(516684162);
                    C15402V c15402v = (C15402V) showAlertDialog;
                    interfaceC25604n3.mo31810P(1125051333);
                    boolean zMo31797C3 = interfaceC25604n3.mo31797C(abstractC7972f);
                    Object objMo31795A3 = interfaceC25604n3.mo31795A();
                    if (zMo31797C3 || objMo31795A3 == obj) {
                        objMo31795A3 = new C1464m(abstractC7972f, 4);
                        interfaceC25604n3.mo31830t(objMo31795A3);
                    }
                    interfaceC25604n3.mo31804J();
                    C15400U.m19252a(c15402v, (InterfaceC21222a) objMo31795A3, interfaceC25604n3, 0);
                    interfaceC25604n3.mo31804J();
                } else {
                    interfaceC25604n3.mo31810P(517000238);
                    C15465s0.m19264a(showAlertDialog.f52214a, showAlertDialog.f52215b, showAlertDialog.f52216c, interfaceC25604n3, 0);
                    interfaceC25604n3.mo31804J();
                }
            }
        }
        return Unit.f64582a;
    }
}
