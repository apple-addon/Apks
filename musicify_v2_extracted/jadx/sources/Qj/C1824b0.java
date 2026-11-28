package Qj;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Qj.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1824b0 implements InterfaceC1832g<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g f16069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f16070b;

    /* JADX INFO: renamed from: Qj.b0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1833h f16071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f16072b;

        /* JADX INFO: renamed from: Qj.b0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2", f = "Transform.kt", l = {50, 51}, m = "emit")
        public static final class C0175a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f16073a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f16074b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public Object f16076d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public InterfaceC1833h f16077e;

            public C0175a(Continuation continuation) {
                super(continuation);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f16073a = obj;
                this.f16074b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC1833h interfaceC1833h, p308oi.p pVar) {
            this.f16071a = interfaceC1833h;
            this.f16072b = (p150gi.i) pVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
        
            if (r5.emit(r6, r0) == r1) goto L22;
         */
        /* JADX WARN: Type inference failed for: r5v1, types: [gi.i, oi.p] */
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
        public final java.lang.Object emit(T r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof Qj.C1824b0.a.C0175a
                if (r0 == 0) goto L13
                r0 = r7
                Qj.b0$a$a r0 = (Qj.C1824b0.a.C0175a) r0
                int r1 = r0.f16074b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f16074b = r1
                goto L18
            L13:
                Qj.b0$a$a r0 = new Qj.b0$a$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.f16073a
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f16074b
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L3a
                if (r2 == r4) goto L32
                if (r2 != r3) goto L2a
                p020ai.r.b(r7)
                goto L5d
            L2a:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L32:
                Qj.h r5 = r0.f16077e
                java.lang.Object r6 = r0.f16076d
                p020ai.r.b(r7)
                goto L4f
            L3a:
                p020ai.r.b(r7)
                r0.f16076d = r6
                Qj.h r7 = r5.f16071a
                r0.f16077e = r7
                r0.f16074b = r4
                gi.i r5 = r5.f16072b
                java.lang.Object r5 = r5.invoke(r6, r0)
                if (r5 != r1) goto L4e
                goto L5c
            L4e:
                r5 = r7
            L4f:
                r7 = 0
                r0.f16076d = r7
                r0.f16077e = r7
                r0.f16074b = r3
                java.lang.Object r5 = r5.emit(r6, r0)
                if (r5 != r1) goto L5d
            L5c:
                return r1
            L5d:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: Qj.C1824b0.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1824b0(InterfaceC1832g interfaceC1832g, p308oi.p pVar) {
        this.f16069a = interfaceC1832g;
        this.f16070b = (p150gi.i) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.p] */
    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super Object> interfaceC1833h, Continuation continuation) {
        Object objCollect = this.f16069a.collect(new a(interfaceC1833h, this.f16070b), continuation);
        return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
    }
}
