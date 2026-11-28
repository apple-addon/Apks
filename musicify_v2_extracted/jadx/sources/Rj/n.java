package Rj;

import Nj.G;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", f = "Combine.kt", l = {51, 73, 76}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Pj.h f18504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f18505b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f18506c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f18507d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f18508e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public /* synthetic */ Object f18509f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1832g<Object>[] f18510g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Object[]> f18511h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f18512j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1833h<Object> f18513k;

        /* JADX INFO: renamed from: Rj.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1", f = "Combine.kt", l = {28}, m = "invokeSuspend")
        public static final class C0191a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f18514a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1832g<Object>[] f18515b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ int f18516c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ AtomicInteger f18517d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ Pj.c f18518e;

            /* JADX INFO: renamed from: Rj.n$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0192a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Pj.c f18519a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ int f18520b;

                /* JADX INFO: renamed from: Rj.n$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1", f = "Combine.kt", l = {29, 30}, m = "emit")
                public static final class C0193a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ Object f18521a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ C0192a<T> f18522b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public int f18523c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C0193a(C0192a<? super T> c0192a, Continuation<? super C0193a> continuation) {
                        super(continuation);
                        this.f18522b = c0192a;
                    }

                    @Override // p150gi.a
                    public final Object invokeSuspend(Object obj) {
                        this.f18521a = obj;
                        this.f18523c |= Integer.MIN_VALUE;
                        return this.f18522b.emit(null, this);
                    }
                }

                public C0192a(Pj.c cVar, int i10) {
                    this.f18519a = cVar;
                    this.f18520b = i10;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
                
                    if (p221k8.V.f(r0) == r1) goto L21;
                 */
                @Override // Qj.InterfaceC1833h
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(T r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof Rj.n.a.C0191a.C0192a.C0193a
                        if (r0 == 0) goto L13
                        r0 = r7
                        Rj.n$a$a$a$a r0 = (Rj.n.a.C0191a.C0192a.C0193a) r0
                        int r1 = r0.f18523c
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f18523c = r1
                        goto L18
                    L13:
                        Rj.n$a$a$a$a r0 = new Rj.n$a$a$a$a
                        r0.<init>(r5, r7)
                    L18:
                        java.lang.Object r7 = r0.f18521a
                        fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                        int r2 = r0.f18523c
                        r3 = 2
                        r4 = 1
                        if (r2 == 0) goto L36
                        if (r2 == r4) goto L32
                        if (r2 != r3) goto L2a
                        p020ai.r.b(r7)
                        goto L54
                    L2a:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L32:
                        p020ai.r.b(r7)
                        goto L4b
                    L36:
                        p020ai.r.b(r7)
                        bi.A r7 = new bi.A
                        int r2 = r5.f18520b
                        r7.<init>(r2, r6)
                        r0.f18523c = r4
                        Pj.c r5 = r5.f18519a
                        java.lang.Object r5 = r5.I(r7, r0)
                        if (r5 != r1) goto L4b
                        goto L53
                    L4b:
                        r0.f18523c = r3
                        java.lang.Object r5 = p221k8.V.f(r0)
                        if (r5 != r1) goto L54
                    L53:
                        return r1
                    L54:
                        kotlin.Unit r5 = kotlin.Unit.f62964a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: Rj.n.a.C0191a.C0192a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0191a(InterfaceC1832g[] interfaceC1832gArr, int i10, AtomicInteger atomicInteger, Pj.c cVar, Continuation continuation) {
                super(2, continuation);
                this.f18515b = interfaceC1832gArr;
                this.f18516c = i10;
                this.f18517d = atomicInteger;
                this.f18518e = cVar;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0191a(this.f18515b, this.f18516c, this.f18517d, this.f18518e, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((C0191a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f18514a;
                AtomicInteger atomicInteger = this.f18517d;
                Pj.c cVar = this.f18518e;
                try {
                    if (i10 == 0) {
                        p020ai.r.b(obj);
                        InterfaceC1832g<Object>[] interfaceC1832gArr = this.f18515b;
                        int i11 = this.f18516c;
                        InterfaceC1832g<Object> interfaceC1832g = interfaceC1832gArr[i11];
                        C0192a c0192a = new C0192a(cVar, i11);
                        this.f18514a = 1;
                        if (interfaceC1832g.collect(c0192a, this) == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p020ai.r.b(obj);
                    }
                    if (atomicInteger.decrementAndGet() == 0) {
                        cVar.H(null);
                    }
                    return Unit.f62964a;
                } catch (Throwable th2) {
                    if (atomicInteger.decrementAndGet() == 0) {
                        cVar.H(null);
                    }
                    throw th2;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC1833h interfaceC1833h, Continuation continuation, p308oi.a aVar, p308oi.q qVar, InterfaceC1832g[] interfaceC1832gArr) {
            super(2, continuation);
            this.f18510g = interfaceC1832gArr;
            this.f18511h = aVar;
            this.f18512j = (p150gi.i) qVar;
            this.f18513k = interfaceC1833h;
        }

        /* JADX WARN: Type inference failed for: r4v0, types: [gi.i, oi.q] */
        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            ?? r10 = this.f18512j;
            a aVar = new a(this.f18513k, continuation, this.f18511h, r10, this.f18510g);
            aVar.f18509f = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00af  */
        /* JADX WARN: Code duplicated, block: B:32:0x00b5  */
        /* JADX WARN: Code duplicated, block: B:34:0x00c4 A[DONT_INVERT, EDGE_INSN: B:34:0x00c4->B:20:0x0085 BREAK  A[LOOP:0: B:27:0x00a5->B:45:?]] */
        /* JADX WARN: Code duplicated, block: B:35:0x00c6  */
        /* JADX WARN: Code duplicated, block: B:37:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:40:0x00e7  */
        /* JADX WARN: Code duplicated, block: B:44:0x00c4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:27:0x00a5->B:45:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r13v2, types: [gi.i, oi.q] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00e4 -> B:20:0x0085). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00fc -> B:20:0x0085). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:34:0x00c4
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 255
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: Rj.n.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final Object a(InterfaceC1833h interfaceC1833h, Continuation continuation, p308oi.a aVar, p308oi.q qVar, InterfaceC1832g[] interfaceC1832gArr) {
        a aVar2 = new a(interfaceC1833h, null, aVar, qVar, interfaceC1832gArr);
        p pVar = new p(continuation, continuation.getContext());
        Object objL = H1.a.l(pVar, true, pVar, aVar2);
        return objL == p129fi.a.COROUTINE_SUSPENDED ? objL : Unit.f62964a;
    }
}
