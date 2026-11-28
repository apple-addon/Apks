package p170I;

import kotlin.Unit;
import p306Oc.C4446c;
import p419U0.C6543c;
import p683i1.C19081x;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: I.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2135o0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6877a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21237p f6878b;

    public /* synthetic */ C2135o0(int i10, InterfaceC21237p interfaceC21237p) {
        this.f6877a = i10;
        this.f6878b = interfaceC21237p;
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
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f6877a) {
            case 0:
                C2122k c2122k = (C2122k) obj;
                T value = c2122k.f6849e.getValue();
                C2079T0 c2079t0 = C2118i1.f6833a;
                this.f6878b.invoke(value, c2079t0.f6745b.invoke(c2122k.f6850f));
                break;
            default:
                C19081x c19081x = (C19081x) obj;
                this.f6878b.invoke(c19081x, new C6543c(C4446c.m6775m(c19081x, false)));
                c19081x.m25297a();
                break;
        }
        return Unit.f64582a;
    }
}
