package p488Xb;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p377S.InterfaceC5635v;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;
import p985z1.C25659Q;
import p985z1.C25661T;
import p985z1.C25662U;
import p985z1.C25665X;

/* JADX INFO: renamed from: Xb.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7791o implements InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f26635a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25665X f26636b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f26637c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21233l<C25659Q, String> f26638d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1852h f26639e;

    public C7791o(String str, C25665X c25665x, int i10, InterfaceC21233l interfaceC21233l, C1852h c1852h) {
        this.f26635a = str;
        this.f26636b = c25665x;
        this.f26637c = i10;
        this.f26638d = interfaceC21233l;
        this.f26639e = c1852h;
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
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5635v BoxWithConstraints = interfaceC5635v;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
            long jMo8235c = BoxWithConstraints.mo8235c();
            interfaceC25604n2.mo31810P(759608427);
            boolean zMo31809O = interfaceC25604n2.mo31809O(this.f26635a) | interfaceC25604n2.mo31809O(this.f26636b) | interfaceC25604n2.mo31816f(jMo8235c) | interfaceC25604n2.mo31815e(this.f26637c) | interfaceC25604n2.mo31815e(2);
            InterfaceC21233l<C25659Q, String> interfaceC21233l = this.f26638d;
            boolean zMo31809O2 = zMo31809O | interfaceC25604n2.mo31809O(interfaceC21233l) | interfaceC25604n2.mo31809O(c25661tM31983a);
            String strMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || strMo31795A == InterfaceC25604n.a.f87992a) {
                strMo31795A = interfaceC21233l.invoke(C25661T.m31981a(c25661tM31983a, this.f26635a, this.f26636b, this.f26637c, BoxWithConstraints.mo8235c(), 968));
                interfaceC25604n2.mo31830t(strMo31795A);
            }
            interfaceC25604n2.mo31804J();
            this.f26639e.invoke((String) strMo31795A, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
