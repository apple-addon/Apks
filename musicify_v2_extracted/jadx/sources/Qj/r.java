package Qj;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2", f = "Delay.kt", l = {BR.spotlightTitle}, m = "invokeSuspend")
public final class r extends p150gi.i implements p308oi.q<Nj.G, InterfaceC1833h<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.F f16187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Pj.v f16188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f16190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f16191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1823b f16192f;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$1", f = "Delay.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Pj.l<? extends Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f16193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<Object> f16194b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Pj.v<Unit> f16195c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(kotlin.jvm.internal.F<Object> f10, Pj.v<Unit> vVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f16194b = f10;
            this.f16195c = vVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f16194b, this.f16195c, continuation);
            aVar.f16193a = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(Pj.l<? extends Object> lVar, Continuation<? super Unit> continuation) {
            return ((a) create(new Pj.l(lVar.f15546a), continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [T, Uj.y] */
        /* JADX WARN: Type inference failed for: r3v3, types: [T, java.lang.Object] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            ?? r10 = ((Pj.l) this.f16193a).f15546a;
            boolean z10 = r10 instanceof Pj.l.b;
            kotlin.jvm.internal.F<Object> f10 = this.f16194b;
            if (!z10) {
                f10.f62969a = r10;
            }
            if (z10) {
                Throwable thA = Pj.l.a(r10);
                if (thA != null) {
                    throw thA;
                }
                this.f16195c.a(new Rj.m());
                f10.f62969a = Rj.u.f18534c;
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$2", f = "Delay.kt", l = {BR.minLevelText}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Unit, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<Object> f16197b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1833h<Object> f16198c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC1833h interfaceC1833h, Continuation continuation, kotlin.jvm.internal.F f10) {
            super(2, continuation);
            this.f16197b = f10;
            this.f16198c = interfaceC1833h;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f16198c, continuation, this.f16197b);
        }

        @Override // p308oi.p
        public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
            return ((b) create(unit, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f16196a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                kotlin.jvm.internal.F<Object> f10 = this.f16197b;
                Object obj2 = f10.f62969a;
                if (obj2 == null) {
                    return Unit.f62964a;
                }
                f10.f62969a = null;
                if (obj2 == Rj.u.f18532a) {
                    obj2 = null;
                }
                this.f16196a = 1;
                if (this.f16198c.emit(obj2, this) == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$values$1", f = "Delay.kt", l = {BR.lineText}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Pj.t<? super Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f16200b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C1823b f16201c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Pj.t<Object> f16202a;

            /* JADX INFO: renamed from: Qj.r$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$values$1$1", f = "Delay.kt", l = {BR.lineText}, m = "emit")
            public static final class C0178a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f16203a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ a<T> f16204b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public int f16205c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0178a(a<? super T> aVar, Continuation<? super C0178a> continuation) {
                    super(continuation);
                    this.f16204b = aVar;
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    this.f16203a = obj;
                    this.f16205c |= Integer.MIN_VALUE;
                    return this.f16204b.emit(null, this);
                }
            }

            public a(Pj.t<Object> tVar) {
                this.f16202a = tVar;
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
                C0178a c0178a;
                if (continuation instanceof C0178a) {
                    c0178a = (C0178a) continuation;
                    int i10 = c0178a.f16205c;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0178a.f16205c = i10 - Integer.MIN_VALUE;
                    } else {
                        c0178a = new C0178a(this, continuation);
                    }
                } else {
                    c0178a = new C0178a(this, continuation);
                }
                Object obj = c0178a.f16203a;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i11 = c0178a.f16205c;
                if (i11 == 0) {
                    p020ai.r.b(obj);
                    if (t9 == null) {
                        t9 = (T) Rj.u.f18532a;
                    }
                    c0178a.f16205c = 1;
                    if (this.f16202a.I(t9, c0178a) == aVar) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C1823b c1823b, Continuation continuation) {
            super(2, continuation);
            this.f16201c = c1823b;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f16201c, continuation);
            cVar.f16200b = obj;
            return cVar;
        }

        @Override // p308oi.p
        public final Object invoke(Pj.t<? super Object> tVar, Continuation<? super Unit> continuation) {
            return ((c) create(tVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f16199a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                a aVar2 = new a((Pj.t) this.f16200b);
                this.f16199a = 1;
                if (this.f16201c.collect(aVar2, this) == aVar) {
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
    public r(C1823b c1823b, Continuation continuation) {
        super(3, continuation);
        this.f16192f = c1823b;
    }

    @Override // p308oi.q
    public final Object invoke(Nj.G g10, InterfaceC1833h<Object> interfaceC1833h, Continuation<? super Unit> continuation) {
        r rVar = new r(this.f16192f, continuation);
        rVar.f16190d = g10;
        rVar.f16191e = interfaceC1833h;
        return rVar.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Pj.v vVar;
        kotlin.jvm.internal.F f10;
        InterfaceC1833h interfaceC1833h;
        Pj.v vVarB;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f16189c;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Nj.G g10 = (Nj.G) this.f16190d;
            InterfaceC1833h interfaceC1833h2 = (InterfaceC1833h) this.f16191e;
            Pj.s sVarB = Pj.r.b(g10, -1, new c(this.f16192f, null), 1);
            vVar = sVarB;
            f10 = new kotlin.jvm.internal.F();
            interfaceC1833h = interfaceC1833h2;
            vVarB = Pj.r.b(g10, 0, new C1842q(2, null), 1);
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vVarB = this.f16188b;
            f10 = this.f16187a;
            vVar = (Pj.v) this.f16191e;
            interfaceC1833h = (InterfaceC1833h) this.f16190d;
            p020ai.r.b(obj);
        }
        while (f10.f62969a != Rj.u.f18534c) {
            Yj.d dVar = new Yj.d(getContext());
            dVar.h(vVar.A(), new a(f10, vVarB, null));
            dVar.h(vVarB.y(), new b(interfaceC1833h, null, f10));
            this.f16190d = interfaceC1833h;
            this.f16191e = vVar;
            this.f16187a = f10;
            this.f16188b = vVarB;
            this.f16189c = 1;
            if ((Yj.d.f27435f.get(dVar) instanceof Yj.d.a ? dVar.e(this) : dVar.f(this)) == aVar) {
                return aVar;
            }
        }
        return Unit.f62964a;
    }
}
