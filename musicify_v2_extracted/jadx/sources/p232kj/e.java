package p232kj;

import Dj.a;
import Ei.InterfaceC1069b;
import kotlin.jvm.internal.F;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends a.b<InterfaceC1069b, InterfaceC1069b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F<InterfaceC1069b> f62953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l<InterfaceC1069b, Boolean> f62954b;

    /* JADX WARN: Multi-variable type inference failed */
    public e(F<InterfaceC1069b> f10, l<? super InterfaceC1069b, Boolean> lVar) {
        this.f62953a = f10;
        this.f62954b = lVar;
    }

    @Override // Dj.a.d
    public final Object a() {
        return this.f62953a.f62969a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [Ei.b, T, java.lang.Object] */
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
    @Override // Dj.a.b, Dj.a.d
    public final void b(Object obj) {
        ?? current = (InterfaceC1069b) obj;
        kotlin.jvm.internal.l.g(current, "current");
        F<InterfaceC1069b> f10 = this.f62953a;
        if (f10.f62969a == null && ((Boolean) this.f62954b.invoke(current)).booleanValue()) {
            f10.f62969a = current;
        }
    }

    @Override // Dj.a.d
    public final boolean c(Object obj) {
        InterfaceC1069b current = (InterfaceC1069b) obj;
        kotlin.jvm.internal.l.g(current, "current");
        return this.f62953a.f62969a == null;
    }
}
