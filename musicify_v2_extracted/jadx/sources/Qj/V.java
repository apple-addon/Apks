package Qj;

import Rj.C2043a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V implements InterfaceC1833h<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f16028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F f16029b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2", f = "Reduce.kt", l = {132}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public V f16030a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f16031b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f16032c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f16034e;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f16031b = obj;
            this.f16032c |= Integer.MIN_VALUE;
            return V.this.emit(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public V(p308oi.p pVar, kotlin.jvm.internal.F f10) {
        this.f16028a = (p150gi.i) pVar;
        this.f16029b = f10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [gi.i, oi.p] */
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
    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation<? super Unit> continuation) {
        a aVar;
        T t9;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f16032c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16032c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objInvoke = aVar.f16031b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f16032c;
        if (i11 == 0) {
            p020ai.r.b(objInvoke);
            aVar.f16030a = this;
            aVar.f16034e = obj;
            aVar.f16032c = 1;
            objInvoke = this.f16028a.invoke(obj, aVar);
            t9 = obj;
            if (objInvoke == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = aVar.f16034e;
            this = aVar.f16030a;
            p020ai.r.b(objInvoke);
            t9 = obj2;
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return Unit.f62964a;
        }
        this.f16029b.f62969a = t9;
        throw new C2043a(this);
    }
}
