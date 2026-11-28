package K;

import Nj.C1699g;
import Sb.G2;
import com.apple.android.music.playback.controller.MediaPlayerController;
import java.util.Iterator;
import kotlin.Unit;
import p132g0.C4984b;
import p446w0.i6;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: K.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1567x implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9826c;

    public /* synthetic */ C1567x(Object obj, int i10, Object obj2) {
        this.f9824a = i10;
        this.f9825b = obj;
        this.f9826c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f9824a) {
            case 0:
                C1569y c1569y = (C1569y) this.f9825b;
                V0.f0 f0Var = c1569y.f9840T;
                p291o1.H h3 = (p291o1.H) this.f9826c;
                c1569y.f9845Y = f0Var.a(h3.f66522a.c(), h3.getLayoutDirection(), h3);
                return Unit.f62964a;
            case 1:
                Y9.f fVar = (Y9.f) this.f9825b;
                String str = fVar.f26820a;
                Iterator it = fVar.f26822c.iterator();
                while (it.hasNext()) {
                    ((p308oi.l) this.f9826c).invoke((MediaPlayerController.Listener) it.next());
                }
                return Unit.f62964a;
            case 2:
                ((p308oi.l) this.f9825b).invoke((String) ((InterfaceC7000t0) this.f9826c).getValue());
                return Unit.f62964a;
            case 3:
                C4984b c4984b = (C4984b) this.f9825b;
                Y9.i iVar = c4984b.f58398g;
                G2 g10 = new G2(c4984b, 3, (p172i0.h) this.f9826c);
                kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
                c4984b.f58396e.c("positioner", iVar, new L1.i(f10, 4, g10));
                T t9 = f10.f62969a;
                if (t9 != 0) {
                    return (U0.d) t9;
                }
                kotlin.jvm.internal.l.m("result");
                throw null;
            case 4:
                N8.d dVar = (N8.d) this.f9825b;
                if (dVar != null) {
                    dVar.j((String) this.f9826c);
                }
                return Unit.f62964a;
            default:
                C1699g.c((Nj.G) this.f9825b, null, null, new p466x0.F((i6) this.f9826c, null), 3);
                return Boolean.TRUE;
        }
    }
}
