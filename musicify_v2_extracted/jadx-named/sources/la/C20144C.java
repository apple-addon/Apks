package la;

import android.content.res.Resources;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bb.C9908b;
import ci.C10359b;
import com.apple.android.music.R;
import com.apple.android.music.p586ui.modal.C15404W;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0280C;
import p035Bd.C0354c;
import p048C4.C0558f;
import p064Ck.C0656D;
import p212K.C2995b;
import p419U0.C6544d;
import p731k8.C19775b1;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: la.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20144C implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20227d f65115a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f65116b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<C6544d> f65117c;

    public C20144C(C20227d c20227d, String str, InterfaceC25623t0<C6544d> interfaceC25623t0) {
        this.f65115a = c20227d;
        this.f65116b = str;
        this.f65117c = interfaceC25623t0;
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
            C0280C c0280c = C0280C.f970a;
            interfaceC25604n2.mo31810P(1327459479);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C15404W(this.f65117c, 1);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
            interfaceC25604n2.mo31804J();
            float f10 = C20162I.f65191a;
            interfaceC25604n2.mo31810P(929153768);
            C20227d c20227d = this.f65115a;
            InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j(c20227d, interfaceC25604n2);
            Resources resources = (Resources) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30410c);
            boolean z10 = this.f65116b != null;
            interfaceC25604n2.mo31810P(534050202);
            boolean zMo31809O = interfaceC25604n2.mo31809O(resources) | interfaceC25604n2.mo31813c(z10);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O || objMo31795A2 == c26305a) {
                C10359b c10359bM565i = C0354c.m565i();
                if (z10) {
                    String string = resources.getString(R.string.open_in_apple_classical);
                    C19981l.m26524f(string, "getString(...)");
                    c10359bM565i.add(new C0280C.d(string, R.drawable.ic_navbar_classical, null, new C19775b1(interfaceC21233l, 1), new C0656D(interfaceC25623t0M1095j, 6), 4));
                }
                String string2 = resources.getString(R.string.share);
                C19981l.m26524f(string2, "getString(...)");
                c10359bM565i.add(new C0280C.d(string2, R.drawable.ic_actionsheet_share, null, null, new C2995b(interfaceC25623t0M1095j, 4), 12));
                objMo31795A2 = C0354c.m560d(c10359bM565i);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            List<C0280C.d> list = (List) objMo31795A2;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(1327465313);
            boolean zMo31809O2 = interfaceC25604n2.mo31809O(c20227d);
            Object objMo31795A3 = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C9908b(c20227d, 4);
                interfaceC25604n2.mo31830t(objMo31795A3);
            }
            interfaceC25604n2.mo31804J();
            c0280c.m527a(list, (InterfaceC21222a) objMo31795A3, null, null, interfaceC25604n2, 24576, 12);
        }
        return Unit.f64582a;
    }
}
