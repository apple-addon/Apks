package Qj;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Qj.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1829e<T> implements InterfaceC1832g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1832g<T> f16093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<T, Object> f16094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.p<Object, Object, Boolean> f16095c;

    /* JADX INFO: renamed from: Qj.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1829e<T> f16096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<Object> f16097b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1833h<T> f16098c;

        /* JADX INFO: renamed from: Qj.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "kotlinx.coroutines.flow.DistinctFlowImpl$collect$2", f = "Distinct.kt", l = {73}, m = "emit")
        public static final class C0176a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f16099a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ a<T> f16100b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f16101c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0176a(a<? super T> aVar, Continuation<? super C0176a> continuation) {
                super(continuation);
                this.f16100b = aVar;
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f16099a = obj;
                this.f16101c |= Integer.MIN_VALUE;
                return this.f16100b.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(C1829e<T> c1829e, kotlin.jvm.internal.F<Object> f10, InterfaceC1833h<? super T> interfaceC1833h) {
            this.f16096a = c1829e;
            this.f16097b = f10;
            this.f16098c = interfaceC1833h;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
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
        public final Object emit(T t9, Continuation<? super Unit> continuation) {
            C0176a c0176a;
            if (continuation instanceof C0176a) {
                c0176a = (C0176a) continuation;
                int i10 = c0176a.f16101c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0176a.f16101c = i10 - Integer.MIN_VALUE;
                } else {
                    c0176a = new C0176a(this, continuation);
                }
            } else {
                c0176a = new C0176a(this, continuation);
            }
            Object obj = c0176a.f16099a;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = c0176a.f16101c;
            if (i11 == 0) {
                p020ai.r.b(obj);
                C1829e<T> c1829e = this.f16096a;
                T t10 = (T) c1829e.f16094b.invoke(t9);
                kotlin.jvm.internal.F<Object> f10 = this.f16097b;
                Object obj2 = f10.f62969a;
                if (obj2 != Rj.u.f18532a && c1829e.f16095c.invoke(obj2, t10).booleanValue()) {
                    return Unit.f62964a;
                }
                f10.f62969a = t10;
                c0176a.f16101c = 1;
                if (this.f16098c.emit(t9, c0176a) == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1829e(InterfaceC1832g<? extends T> interfaceC1832g, p308oi.l<? super T, ? extends Object> lVar, p308oi.p<Object, Object, Boolean> pVar) {
        this.f16093a = interfaceC1832g;
        this.f16094b = lVar;
        this.f16095c = pVar;
    }

    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super T> interfaceC1833h, Continuation<? super Unit> continuation) {
        kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
        f10.f62969a = (T) Rj.u.f18532a;
        Object objCollect = this.f16093a.collect(new a(this, f10, interfaceC1833h), continuation);
        return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
    }
}
