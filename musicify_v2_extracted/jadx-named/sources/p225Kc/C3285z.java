package p225Kc;

import com.bumptech.glide.load.data.InterfaceC16285d;
import p183Ic.InterfaceC2361f;
import p306Oc.InterfaceC4461r;

/* JADX INFO: renamed from: Kc.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3285z implements InterfaceC16285d.a<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4461r.a f11084a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3259A f11085b;

    public C3285z(C3259A c3259a, InterfaceC4461r.a aVar) {
        this.f11085b = c3259a;
        this.f11084a = aVar;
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
    @Override // com.bumptech.glide.load.data.InterfaceC16285d.a
    /* JADX INFO: renamed from: c */
    public final void mo5120c(Exception exc) {
        C3259A c3259a = this.f11085b;
        InterfaceC4461r.a<?> aVar = this.f11084a;
        InterfaceC4461r.a<?> aVar2 = c3259a.f10879f;
        if (aVar2 == null || aVar2 != aVar) {
            return;
        }
        C3259A c3259a2 = this.f11085b;
        InterfaceC4461r.a aVar3 = this.f11084a;
        RunnableC3269j runnableC3269j = c3259a2.f10875b;
        InterfaceC2361f interfaceC2361f = c3259a2.f10880g;
        InterfaceC16285d<Data> interfaceC16285d = aVar3.f15164c;
        runnableC3269j.mo5117g(interfaceC2361f, exc, interfaceC16285d, interfaceC16285d.mo3229d());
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
    @Override // com.bumptech.glide.load.data.InterfaceC16285d.a
    /* JADX INFO: renamed from: f */
    public final void mo5121f(Object obj) {
        C3259A c3259a = this.f11085b;
        InterfaceC4461r.a<?> aVar = this.f11084a;
        InterfaceC4461r.a<?> aVar2 = c3259a.f10879f;
        if (aVar2 == null || aVar2 != aVar) {
            return;
        }
        C3259A c3259a2 = this.f11085b;
        InterfaceC4461r.a aVar3 = this.f11084a;
        AbstractC3271l abstractC3271l = c3259a2.f10874a.f10920p;
        if (obj != null && abstractC3271l.mo5144c(aVar3.f15164c.mo3229d())) {
            c3259a2.f10878e = obj;
            c3259a2.f10875b.m5135u(RunnableC3269j.e.SWITCH_TO_SOURCE_SERVICE);
        } else {
            RunnableC3269j runnableC3269j = c3259a2.f10875b;
            InterfaceC2361f interfaceC2361f = aVar3.f15162a;
            InterfaceC16285d<Data> interfaceC16285d = aVar3.f15164c;
            runnableC3269j.mo5114a(interfaceC2361f, obj, interfaceC16285d, interfaceC16285d.mo3229d(), c3259a2.f10880g);
        }
    }
}
