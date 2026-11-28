package p216K3;

import androidx.media3.exoplayer.C9200c;
import p047C3.C0519d0;
import p048C4.C0558f;
import p331Pg.InterfaceC4661a;
import p331Pg.InterfaceC4662b;
import pg.C21658t;

/* JADX INFO: renamed from: K3.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC3187l implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10522a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f10523b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f10524c;

    public /* synthetic */ RunnableC3187l(Object obj, int i10, Object obj2) {
        this.f10522a = i10;
        this.f10523b = obj;
        this.f10524c = obj2;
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
        InterfaceC4661a.a<T> aVar;
        switch (this.f10522a) {
            case 0:
                C3192q c3192q = (C3192q) this.f10523b;
                c3192q.getClass();
                int i10 = C0519d0.f1713a;
                C9200c.b bVar = c3192q.f10538b;
                C9200c.this.f32213s.mo3912v((C0558f) this.f10524c);
                return;
            default:
                C21658t c21658t = (C21658t) this.f10523b;
                InterfaceC4662b<T> interfaceC4662b = (InterfaceC4662b) this.f10524c;
                if (c21658t.f70293b != C21658t.f70291d) {
                    throw new IllegalStateException("provide() can be called only once.");
                }
                synchronized (c21658t) {
                    aVar = c21658t.f70292a;
                    c21658t.f70292a = null;
                    c21658t.f70293b = interfaceC4662b;
                    break;
                }
                aVar.mo2679d(interfaceC4662b);
                return;
        }
    }
}
