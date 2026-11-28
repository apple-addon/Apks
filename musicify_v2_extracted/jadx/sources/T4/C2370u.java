package T4;

import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: T4.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.FlowExtKt$simpleRunningReduce$1", f = "FlowExt.kt", l = {68}, m = "invokeSuspend")
public final class C2370u extends p150gi.i implements p308oi.p<InterfaceC1833h<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f21092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g<Object> f21093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f21094d;

    /* JADX INFO: renamed from: T4.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<Object> f21095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f21096b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1833h<T> f21097c;

        /* JADX INFO: renamed from: T4.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.paging.FlowExtKt$simpleRunningReduce$1$1", f = "FlowExt.kt", l = {73, 76}, m = "emit")
        public static final class C0217a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public a f21098a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public kotlin.jvm.internal.F f21099b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ Object f21100c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ a<T> f21101d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f21102e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0217a(a<? super T> aVar, Continuation<? super C0217a> continuation) {
                super(continuation);
                this.f21101d = aVar;
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f21100c = obj;
                this.f21102e |= Integer.MIN_VALUE;
                return this.f21101d.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(kotlin.jvm.internal.F<Object> f10, p308oi.q<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> qVar, InterfaceC1833h<? super T> interfaceC1833h) {
            this.f21095a = f10;
            this.f21096b = (p150gi.i) qVar;
            this.f21097c = interfaceC1833h;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0070, code lost:
        
            if (r8.emit(r7, r0) == r1) goto L26;
         */
        /* JADX WARN: Type inference failed for: r4v1, types: [gi.i, oi.q] */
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
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof T4.C2370u.a.C0217a
                if (r0 == 0) goto L13
                r0 = r9
                T4.u$a$a r0 = (T4.C2370u.a.C0217a) r0
                int r1 = r0.f21102e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f21102e = r1
                goto L18
            L13:
                T4.u$a$a r0 = new T4.u$a$a
                r0.<init>(r7, r9)
            L18:
                java.lang.Object r9 = r0.f21100c
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f21102e
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L3a
                if (r2 == r4) goto L32
                if (r2 != r3) goto L2a
                p020ai.r.b(r9)
                goto L73
            L2a:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L32:
                kotlin.jvm.internal.F r7 = r0.f21099b
                T4.u$a r8 = r0.f21098a
                p020ai.r.b(r9)
                goto L59
            L3a:
                p020ai.r.b(r9)
                kotlin.jvm.internal.F<java.lang.Object> r9 = r7.f21095a
                T r2 = r9.f62969a
                java.lang.Object r5 = T4.C2373x.f21134a
                if (r2 != r5) goto L46
                goto L5d
            L46:
                r0.f21098a = r7
                r0.f21099b = r9
                r0.f21102e = r4
                gi.i r4 = r7.f21096b
                java.lang.Object r8 = r4.invoke(r2, r8, r0)
                if (r8 != r1) goto L55
                goto L72
            L55:
                r6 = r8
                r8 = r7
                r7 = r9
                r9 = r6
            L59:
                r6 = r9
                r9 = r7
                r7 = r8
                r8 = r6
            L5d:
                r9.f62969a = r8
                Qj.h<T> r8 = r7.f21097c
                kotlin.jvm.internal.F<java.lang.Object> r7 = r7.f21095a
                T r7 = r7.f62969a
                r9 = 0
                r0.f21098a = r9
                r0.f21099b = r9
                r0.f21102e = r3
                java.lang.Object r7 = r8.emit(r7, r0)
                if (r7 != r1) goto L73
            L72:
                return r1
            L73:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: T4.C2370u.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2370u(InterfaceC1832g<Object> interfaceC1832g, p308oi.q<Object, Object, ? super Continuation<Object>, ? extends Object> qVar, Continuation<? super C2370u> continuation) {
        super(2, continuation);
        this.f21093c = interfaceC1832g;
        this.f21094d = (p150gi.i) qVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.q] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2370u c2370u = new C2370u(this.f21093c, this.f21094d, continuation);
        c2370u.f21092b = obj;
        return c2370u;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC1833h<Object> interfaceC1833h, Continuation<? super Unit> continuation) {
        return ((C2370u) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [gi.i, oi.q] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f21091a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            InterfaceC1833h interfaceC1833h = (InterfaceC1833h) this.f21092b;
            kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
            f10.f62969a = C2373x.f21134a;
            a aVar2 = new a(f10, this.f21094d, interfaceC1833h);
            this.f21091a = 1;
            if (this.f21093c.collect(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
