package I;

import kotlin.Unit;

/* JADX INFO: renamed from: I.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1256o0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.p f6813b;

    public /* synthetic */ C1256o0(int i10, p308oi.p pVar) {
        this.f6812a = i10;
        this.f6813b = pVar;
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
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f6812a) {
            case 0:
                C1247k c1247k = (C1247k) obj;
                T value = c1247k.f6784e.getValue();
                T0 t9 = i1.f6768a;
                this.f6813b.invoke(value, t9.f6680b.invoke(c1247k.f6785f));
                break;
            default:
                p173i1.x xVar = (p173i1.x) obj;
                this.f6813b.invoke(xVar, new U0.c(Oc.c.m(xVar, false)));
                xVar.a();
                break;
        }
        return Unit.f62964a;
    }
}
