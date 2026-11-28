package Rj;

import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.I;
import Nj.InterfaceC1721r0;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k<T, R> extends i<T, R> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p150gi.i f18481e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3", f = "Merge.kt", l = {23}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f18482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f18483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ k<T, R> f18484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1833h<R> f18485d;

        /* JADX INFO: renamed from: Rj.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0189a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ F<InterfaceC1721r0> f18486a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ G f18487b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ k<T, R> f18488c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1833h<R> f18489d;

            /* JADX INFO: renamed from: Rj.k$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2", f = "Merge.kt", l = {30}, m = "invokeSuspend")
            public static final class C0190a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f18490a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ k<T, R> f18491b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ InterfaceC1833h<R> f18492c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ T f18493d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0190a(k<T, R> kVar, InterfaceC1833h<? super R> interfaceC1833h, T t9, Continuation<? super C0190a> continuation) {
                    super(2, continuation);
                    this.f18491b = kVar;
                    this.f18492c = interfaceC1833h;
                    this.f18493d = t9;
                }

                @Override // p150gi.a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0190a(this.f18491b, this.f18492c, this.f18493d, continuation);
                }

                @Override // p308oi.p
                public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                    return ((C0190a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
                }

                /* JADX WARN: Type inference failed for: r4v2, types: [gi.i, oi.q] */
                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i10 = this.f18490a;
                    if (i10 == 0) {
                        p020ai.r.b(obj);
                        ?? r10 = this.f18491b.f18481e;
                        this.f18490a = 1;
                        if (r10.invoke(this.f18492c, this.f18493d, this) == aVar) {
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

            /* JADX INFO: renamed from: Rj.k$a$a$b */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1", f = "Merge.kt", l = {26}, m = "emit")
            public static final class b extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public C0189a f18494a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public Object f18495b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public InterfaceC1721r0 f18496c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public /* synthetic */ Object f18497d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ C0189a<T> f18498e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public int f18499f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(C0189a<? super T> c0189a, Continuation<? super b> continuation) {
                    super(continuation);
                    this.f18498e = c0189a;
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    this.f18497d = obj;
                    this.f18499f |= Integer.MIN_VALUE;
                    return this.f18498e.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C0189a(F<InterfaceC1721r0> f10, G g10, k<T, R> kVar, InterfaceC1833h<? super R> interfaceC1833h) {
                this.f18486a = f10;
                this.f18487b = g10;
                this.f18488c = kVar;
                this.f18489d = interfaceC1833h;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // Qj.InterfaceC1833h
            public final Object emit(T t9, Continuation<? super Unit> continuation) {
                b bVar;
                if (continuation instanceof b) {
                    bVar = (b) continuation;
                    int i10 = bVar.f18499f;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        bVar.f18499f = i10 - Integer.MIN_VALUE;
                    } else {
                        bVar = new b(this, continuation);
                    }
                } else {
                    bVar = new b(this, continuation);
                }
                Object obj = bVar.f18497d;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i11 = bVar.f18499f;
                if (i11 == 0) {
                    p020ai.r.b(obj);
                    InterfaceC1721r0 interfaceC1721r0 = this.f18486a.f62969a;
                    if (interfaceC1721r0 != null) {
                        interfaceC1721r0.a(new m());
                        bVar.f18494a = this;
                        bVar.f18495b = t9;
                        bVar.f18496c = interfaceC1721r0;
                        bVar.f18499f = 1;
                        if (interfaceC1721r0.L(bVar) == aVar) {
                            return aVar;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    t9 = (T) bVar.f18495b;
                    this = bVar.f18494a;
                    p020ai.r.b(obj);
                }
                this.f18486a.f62969a = (T) C1699g.c(this.f18487b, null, I.UNDISPATCHED, new C0190a(this.f18488c, this.f18489d, t9, null), 1);
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(k<T, R> kVar, InterfaceC1833h<? super R> interfaceC1833h, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f18484c = kVar;
            this.f18485d = interfaceC1833h;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f18484c, this.f18485d, continuation);
            aVar.f18483b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to Rj.k$a for r7v4 'this'  kotlin.coroutines.Continuation
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f18482a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r8)
                goto L35
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                p020ai.r.b(r8)
                java.lang.Object r8 = r7.f18483b
                Nj.G r8 = (Nj.G) r8
                kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
                r1.<init>()
                Rj.k<T, R> r3 = r7.f18484c
                Qj.g<S> r4 = r3.f18480d
                Rj.k$a$a r5 = new Rj.k$a$a
                Qj.h<R> r6 = r7.f18485d
                r5.<init>(r1, r8, r3, r6)
                r7.f18482a = r2
                java.lang.Object r7 = r4.collect(r5, r7)
                if (r7 != r0) goto L35
                return r0
            L35:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: Rj.k.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(p308oi.q<? super InterfaceC1833h<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> qVar, InterfaceC1832g<? extends T> interfaceC1832g, p108ei.e eVar, int i10, Pj.a aVar) {
        super(i10, aVar, interfaceC1832g, eVar);
        this.f18481e = (p150gi.i) qVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.q] */
    @Override // Rj.g
    public final g<R> g(p108ei.e eVar, int i10, Pj.a aVar) {
        return new k(this.f18481e, this.f18480d, eVar, i10, aVar);
    }

    @Override // Rj.i
    public final Object k(InterfaceC1833h<? super R> interfaceC1833h, Continuation<? super Unit> continuation) {
        Object objE = H.e(new a(this, interfaceC1833h, null), continuation);
        return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
    }
}
