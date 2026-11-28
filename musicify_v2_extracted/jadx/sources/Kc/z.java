package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z implements com.bumptech.glide.load.data.d.a<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Oc.r.a f10959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A f10960b;

    public z(A a10, Oc.r.a aVar) {
        this.f10960b = a10;
        this.f10959a = aVar;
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
    @Override // com.bumptech.glide.load.data.d.a
    public final void c(Exception exc) {
        A a10 = this.f10960b;
        Oc.r.a<?> aVar = this.f10959a;
        Oc.r.a<?> aVar2 = a10.f10757f;
        if (aVar2 == null || aVar2 != aVar) {
            return;
        }
        A a11 = this.f10960b;
        Oc.r.a aVar3 = this.f10959a;
        j jVar = a11.f10753b;
        Ic.f fVar = a11.f10758g;
        com.bumptech.glide.load.data.d<Data> dVar = aVar3.f14975c;
        jVar.g(fVar, exc, dVar, dVar.d());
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
    @Override // com.bumptech.glide.load.data.d.a
    public final void f(Object obj) {
        A a10 = this.f10960b;
        Oc.r.a<?> aVar = this.f10959a;
        Oc.r.a<?> aVar2 = a10.f10757f;
        if (aVar2 == null || aVar2 != aVar) {
            return;
        }
        A a11 = this.f10960b;
        Oc.r.a aVar3 = this.f10959a;
        l lVar = a11.f10752a.f10797p;
        if (obj != null && lVar.c(aVar3.f14975c.d())) {
            a11.f10756e = obj;
            a11.f10753b.u(j.e.SWITCH_TO_SOURCE_SERVICE);
        } else {
            j jVar = a11.f10753b;
            Ic.f fVar = aVar3.f14973a;
            com.bumptech.glide.load.data.d<Data> dVar = aVar3.f14975c;
            jVar.a(fVar, obj, dVar, dVar.d(), a11.f10758g);
        }
    }
}
