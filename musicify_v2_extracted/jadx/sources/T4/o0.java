package T4;

import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import com.apple.android.music.library3.Q0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1", f = "SimpleChannelFlow.kt", l = {49}, m = "invokeSuspend")
    public static final class a<T> extends p150gi.i implements p308oi.p<InterfaceC1833h<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f21037a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f21038b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f21039c;

        /* JADX INFO: renamed from: T4.o0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1$1", f = "SimpleChannelFlow.kt", l = {67, 68}, m = "invokeSuspend")
        public static final class C0214a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Pj.j f21040a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f21041b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ Object f21042c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1833h<T> f21043d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ p150gi.i f21044e;

            /* JADX INFO: renamed from: T4.o0$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1$1$producer$1", f = "SimpleChannelFlow.kt", l = {55}, m = "invokeSuspend")
            public static final class C0215a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f21045a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ Pj.c f21046b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p150gi.i f21047c;

                /* JADX INFO: renamed from: T4.o0$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1$1$producer$1$1", f = "SimpleChannelFlow.kt", l = {60}, m = "invokeSuspend")
                public static final class C0216a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public int f21048a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public /* synthetic */ Object f21049b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ Pj.c f21050c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ p150gi.i f21051d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C0216a(Pj.c cVar, p308oi.p pVar, Continuation continuation) {
                        super(2, continuation);
                        this.f21050c = cVar;
                        this.f21051d = (p150gi.i) pVar;
                    }

                    /* JADX WARN: Type inference failed for: r2v1, types: [gi.i, oi.p] */
                    @Override // p150gi.a
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0216a c0216a = new C0216a(this.f21050c, this.f21051d, continuation);
                        c0216a.f21049b = obj;
                        return c0216a;
                    }

                    @Override // p308oi.p
                    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                        return ((C0216a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
                    }

                    /* JADX WARN: Type inference failed for: r5v3, types: [gi.i, oi.p] */
                    @Override // p150gi.a
                    public final Object invokeSuspend(Object obj) {
                        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                        int i10 = this.f21048a;
                        if (i10 == 0) {
                            p020ai.r.b(obj);
                            q0 q0Var = new q0((Nj.G) this.f21049b, this.f21050c);
                            this.f21048a = 1;
                            if (this.f21051d.invoke(q0Var, this) == aVar) {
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

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0215a(Pj.c cVar, p308oi.p pVar, Continuation continuation) {
                    super(2, continuation);
                    this.f21046b = cVar;
                    this.f21047c = (p150gi.i) pVar;
                }

                /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
                @Override // p150gi.a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0215a(this.f21046b, this.f21047c, continuation);
                }

                @Override // p308oi.p
                public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                    return ((C0215a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
                }

                /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i10 = this.f21045a;
                    Pj.c cVar = this.f21046b;
                    try {
                        if (i10 == 0) {
                            p020ai.r.b(obj);
                            C0216a c0216a = new C0216a(cVar, this.f21047c, null);
                            this.f21045a = 1;
                            if (Nj.H.e(c0216a, this) == aVar) {
                                return aVar;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            p020ai.r.b(obj);
                        }
                        cVar.H(null);
                    } catch (Throwable th2) {
                        cVar.h(th2, false);
                    }
                    return Unit.f62964a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0214a(InterfaceC1833h<? super T> interfaceC1833h, p308oi.p<? super p0<T>, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super C0214a> continuation) {
                super(2, continuation);
                this.f21043d = interfaceC1833h;
                this.f21044e = (p150gi.i) pVar;
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.p] */
            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0214a c0214a = new C0214a(this.f21043d, this.f21044e, continuation);
                c0214a.f21042c = obj;
                return c0214a;
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((C0214a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0072 -> B:7:0x0016). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to T4.o0$a$a for r8v3 'this'  kotlin.coroutines.Continuation
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    r8 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r8.f21041b
                    r2 = 0
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L2b
                    if (r1 == r4) goto L21
                    if (r1 != r3) goto L19
                    Pj.j r1 = r8.f21040a
                    java.lang.Object r5 = r8.f21042c
                    Nj.r0 r5 = (Nj.InterfaceC1721r0) r5
                    p020ai.r.b(r9)
                L16:
                    r9 = r5
                    r5 = r1
                    goto L49
                L19:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L21:
                    Pj.j r1 = r8.f21040a
                    java.lang.Object r5 = r8.f21042c
                    Nj.r0 r5 = (Nj.InterfaceC1721r0) r5
                    p020ai.r.b(r9)
                    goto L5a
                L2b:
                    p020ai.r.b(r9)
                    java.lang.Object r9 = r8.f21042c
                    Nj.G r9 = (Nj.G) r9
                    r1 = 0
                    r5 = 6
                    Pj.c r1 = Pj.k.a(r1, r5, r2)
                    T4.o0$a$a$a r5 = new T4.o0$a$a$a
                    gi.i r6 = r8.f21044e
                    r5.<init>(r1, r6, r2)
                    r6 = 3
                    Nj.J0 r9 = Nj.C1699g.c(r9, r2, r2, r5, r6)
                    Pj.c$a r5 = new Pj.c$a
                    r5.<init>()
                L49:
                    r8.f21042c = r9
                    r8.f21040a = r5
                    r8.f21041b = r4
                    java.lang.Object r1 = r5.a(r8)
                    if (r1 != r0) goto L56
                    goto L74
                L56:
                    r7 = r5
                    r5 = r9
                    r9 = r1
                    r1 = r7
                L5a:
                    java.lang.Boolean r9 = (java.lang.Boolean) r9
                    boolean r9 = r9.booleanValue()
                    if (r9 == 0) goto L75
                    java.lang.Object r9 = r1.next()
                    r8.f21042c = r5
                    r8.f21040a = r1
                    r8.f21041b = r3
                    Qj.h<T> r6 = r8.f21043d
                    java.lang.Object r9 = r6.emit(r9, r8)
                    if (r9 != r0) goto L16
                L74:
                    return r0
                L75:
                    r5.a(r2)
                    kotlin.Unit r8 = kotlin.Unit.f62964a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: T4.o0.a.C0214a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(p308oi.p<? super p0<T>, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f21039c = (p150gi.i) pVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f21039c, continuation);
            aVar.f21038b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((a) create((InterfaceC1833h) obj, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Type inference failed for: r3v0, types: [gi.i, oi.p] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f21037a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                C0214a c0214a = new C0214a((InterfaceC1833h) this.f21038b, this.f21039c, null);
                this.f21037a = 1;
                if (Nj.H.e(c0214a, this) == aVar) {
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

    public static final <T> InterfaceC1832g<T> a(p308oi.p<? super p0<T>, ? super Continuation<? super Unit>, ? extends Object> pVar) {
        return Q0.g(new Qj.m0(new a(pVar, null)), -2);
    }
}
