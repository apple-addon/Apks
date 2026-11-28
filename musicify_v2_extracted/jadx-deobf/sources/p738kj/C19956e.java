package p738kj;

import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p085Dj.C0904a;
import p106Ei.InterfaceC1132b;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: kj.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19956e extends C0904a.b<InterfaceC1132b, InterfaceC1132b> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19964F<InterfaceC1132b> f64571a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<InterfaceC1132b, Boolean> f64572b;

    /* JADX WARN: Multi-variable type inference failed */
    public C19956e(C19964F<InterfaceC1132b> c19964f, InterfaceC21233l<? super InterfaceC1132b, Boolean> interfaceC21233l) {
        this.f64571a = c19964f;
        this.f64572b = interfaceC21233l;
    }

    @Override // p085Dj.C0904a.d
    /* JADX INFO: renamed from: a */
    public final Object mo1555a() {
        return this.f64571a.f64587a;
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
    @Override // p085Dj.C0904a.b, p085Dj.C0904a.d
    /* JADX INFO: renamed from: b */
    public final void mo1562b(Object obj) {
        ?? current = (InterfaceC1132b) obj;
        C19981l.m26525g(current, "current");
        C19964F<InterfaceC1132b> c19964f = this.f64571a;
        if (c19964f.f64587a == null && ((Boolean) this.f64572b.invoke(current)).booleanValue()) {
            c19964f.f64587a = current;
        }
    }

    @Override // p085Dj.C0904a.d
    /* JADX INFO: renamed from: c */
    public final boolean mo1556c(Object obj) {
        InterfaceC1132b current = (InterfaceC1132b) obj;
        C19981l.m26525g(current, "current");
        return this.f64571a.f64587a == null;
    }
}
