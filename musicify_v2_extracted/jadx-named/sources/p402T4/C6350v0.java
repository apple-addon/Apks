package p402T4;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: T4.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.SingleRunner$runInIsolation$2", m24904f = "SingleRunner.kt", m24905l = {53, 59, 61, 61}, m24906m = "invokeSuspend")
public final class C6350v0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f21385a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f21386b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6342r0 f21387c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f21388d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC18781i f21389e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C6350v0(C6342r0 c6342r0, int i10, InterfaceC21233l<? super Continuation<? super Unit>, ? extends Object> interfaceC21233l, Continuation<? super C6350v0> continuation) {
        super(2, continuation);
        this.f21387c = c6342r0;
        this.f21388d = i10;
        this.f21389e = (AbstractC18781i) interfaceC21233l;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.l] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C6350v0 c6350v0 = new C6350v0(this.f21387c, this.f21388d, this.f21389e, continuation);
        c6350v0.f21386b = obj;
        return c6350v0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C6350v0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0083, code lost:
    
        if (r8 == r0) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [Nj.r0] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v7, types: [Nj.r0] */
    /* JADX WARN: Type inference failed for: r3v1, types: [T4.r0$b] */
    /* JADX WARN: Type inference failed for: r8v0, types: [T4.v0, gi.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [T4.v0, gi.c] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v12, types: [gi.i, oi.l] */
    /* JADX WARN: Type inference failed for: r9v14, types: [T4.r0$b] */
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
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC4124r0 interfaceC4124r0;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r10 = this.f21385a;
        int i10 = 4;
        C6342r0 c6342r0 = this.f21387c;
        try {
            if (r10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC18310e.a aVar = ((InterfaceC4052G) this.f21386b).getCoroutineContext().get(InterfaceC4124r0.a.f13827a);
                if (aVar == null) {
                    throw new IllegalStateException("Internal error. coroutineScope should've created a job.");
                }
                InterfaceC4124r0 interfaceC4124r1 = (InterfaceC4124r0) aVar;
                C6342r0.b bVar = c6342r0.f21325a;
                this.f21386b = interfaceC4124r1;
                this.f21385a = 1;
                Object objM8644b = bVar.m8644b(this.f21388d, interfaceC4124r1, this);
                if (objM8644b != enumC18475a) {
                    interfaceC4124r0 = interfaceC4124r1;
                    obj = objM8644b;
                }
                return enumC18475a;
            }
            if (r10 == 1) {
                InterfaceC4124r0 interfaceC4124r2 = (InterfaceC4124r0) this.f21386b;
                C8541r.m11034b(obj);
                interfaceC4124r0 = interfaceC4124r2;
            } else if (r10 == 2) {
                InterfaceC4124r0 interfaceC4124r3 = (InterfaceC4124r0) this.f21386b;
                C8541r.m11034b(obj);
                r10 = interfaceC4124r3;
                ?? r11 = c6342r0.f21325a;
                i10 = 0;
                this.f21386b = null;
                this.f21385a = 3;
                this = r11.m8643a(r10, this);
            } else {
                if (r10 != 3) {
                    if (r10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th2 = (Throwable) this.f21386b;
                    C8541r.m11034b(obj);
                    throw th2;
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
            if (((Boolean) obj).booleanValue()) {
                ?? r12 = this.f21389e;
                this.f21386b = interfaceC4124r0;
                this.f21385a = 2;
                r10 = interfaceC4124r0;
                if (r12.invoke(this) != enumC18475a) {
                    ?? r13 = c6342r0.f21325a;
                    i10 = 0;
                    this.f21386b = null;
                    this.f21385a = 3;
                    this = r13.m8643a(r10, this);
                }
                return enumC18475a;
            }
            return Unit.f64582a;
        } catch (Throwable th3) {
            ?? r14 = c6342r0.f21325a;
            this.f21386b = th3;
            this.f21385a = i10;
            if (r14.m8643a(r10, this) != enumC18475a) {
                throw th3;
            }
        }
    }
}
