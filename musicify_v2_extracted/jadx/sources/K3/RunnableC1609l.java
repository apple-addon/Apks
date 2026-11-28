package K3;

import C3.d0;

/* JADX INFO: renamed from: K3.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1609l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10405c;

    public /* synthetic */ RunnableC1609l(Object obj, int i10, Object obj2) {
        this.f10403a = i10;
        this.f10404b = obj;
        this.f10405c = obj2;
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
    @Override // java.lang.Runnable
    public final void run() {
        Pg.a.InterfaceC0161a<T> interfaceC0161a;
        switch (this.f10403a) {
            case 0:
                C1614q c1614q = (C1614q) this.f10404b;
                c1614q.getClass();
                int i10 = d0.f1720a;
                androidx.media3.exoplayer.c.b bVar = c1614q.f10419b;
                androidx.media3.exoplayer.c.this.f31743s.v((C4.f) this.f10405c);
                return;
            default:
                p326pg.t tVar = (p326pg.t) this.f10404b;
                Pg.b<T> bVar2 = (Pg.b) this.f10405c;
                if (tVar.f68602b != p326pg.t.f68600d) {
                    throw new IllegalStateException("provide() can be called only once.");
                }
                synchronized (tVar) {
                    interfaceC0161a = tVar.f68601a;
                    tVar.f68601a = null;
                    tVar.f68602b = bVar2;
                    break;
                }
                interfaceC0161a.d(bVar2);
                return;
        }
    }
}
