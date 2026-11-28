package Qj;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Qj.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", f = "Delay.kt", l = {BR.isDescriptionVisible, BR.stationProviderName}, m = "invokeSuspend")
public final class C1841p extends p150gi.i implements p308oi.q<Nj.G, InterfaceC1833h<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.F f16155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.jvm.internal.E f16156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f16158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f16159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1840o f16160f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C1822a0 f16161g;

    /* JADX INFO: renamed from: Qj.p$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$1", f = "Delay.kt", l = {BR.isFloatingSearchBarHidden}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.l<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1833h<Object> f16163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<Object> f16164c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC1833h interfaceC1833h, Continuation continuation, kotlin.jvm.internal.F f10) {
            super(1, continuation);
            this.f16163b = interfaceC1833h;
            this.f16164c = f10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new a(this.f16163b, continuation, this.f16164c);
        }

        @Override // p308oi.l
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f16162a;
            kotlin.jvm.internal.F<Object> f10 = this.f16164c;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Uj.y yVar = Rj.u.f18532a;
                Object obj2 = f10.f62969a;
                if (obj2 == yVar) {
                    obj2 = null;
                }
                this.f16162a = 1;
                if (this.f16163b.emit(obj2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            f10.f62969a = null;
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: Qj.p$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2", f = "Delay.kt", l = {BR.isLive}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Pj.l<? extends Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public kotlin.jvm.internal.F f16165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f16166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f16167c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<Object> f16168d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1833h<Object> f16169e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC1833h interfaceC1833h, Continuation continuation, kotlin.jvm.internal.F f10) {
            super(2, continuation);
            this.f16168d = f10;
            this.f16169e = interfaceC1833h;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f16169e, continuation, this.f16168d);
            bVar.f16167c = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(Pj.l<? extends Object> lVar, Continuation<? super Unit> continuation) {
            return ((b) create(new Pj.l(lVar.f15546a), continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Type inference failed for: r5v4, types: [T, Uj.y] */
        /* JADX WARN: Type inference failed for: r6v3, types: [T, java.lang.Object] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.jvm.internal.F<Object> f10;
            kotlin.jvm.internal.F<Object> f11;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f16166b;
            if (i10 == 0) {
                p020ai.r.b(obj);
                ?? r10 = ((Pj.l) this.f16167c).f15546a;
                boolean z10 = r10 instanceof Pj.l.b;
                f10 = this.f16168d;
                if (!z10) {
                    f10.f62969a = r10;
                }
                if (z10) {
                    Throwable thA = Pj.l.a(r10);
                    if (thA != null) {
                        throw thA;
                    }
                    Object obj2 = f10.f62969a;
                    if (obj2 != null) {
                        if (obj2 == Rj.u.f18532a) {
                            obj2 = null;
                        }
                        this.f16167c = r10;
                        this.f16165a = f10;
                        this.f16166b = 1;
                        if (this.f16169e.emit(obj2, this) == aVar) {
                            return aVar;
                        }
                        f11 = f10;
                    }
                    f10.f62969a = Rj.u.f18534c;
                }
                return Unit.f62964a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f11 = this.f16165a;
            p020ai.r.b(obj);
            f10 = f11;
            f10.f62969a = Rj.u.f18534c;
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: Qj.p$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1", f = "Delay.kt", l = {BR.isActivated}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Pj.t<? super Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f16171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C1822a0 f16172c;

        /* JADX INFO: renamed from: Qj.p$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Pj.t<Object> f16173a;

            /* JADX INFO: renamed from: Qj.p$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1$1", f = "Delay.kt", l = {BR.isActivated}, m = "emit")
            public static final class C0177a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f16174a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ a<T> f16175b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public int f16176c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0177a(a<? super T> aVar, Continuation<? super C0177a> continuation) {
                    super(continuation);
                    this.f16175b = aVar;
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    this.f16174a = obj;
                    this.f16176c |= Integer.MIN_VALUE;
                    return this.f16175b.emit(null, this);
                }
            }

            public a(Pj.t<Object> tVar) {
                this.f16173a = tVar;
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
                C0177a c0177a;
                if (continuation instanceof C0177a) {
                    c0177a = (C0177a) continuation;
                    int i10 = c0177a.f16176c;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0177a.f16176c = i10 - Integer.MIN_VALUE;
                    } else {
                        c0177a = new C0177a(this, continuation);
                    }
                } else {
                    c0177a = new C0177a(this, continuation);
                }
                Object obj = c0177a.f16174a;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i11 = c0177a.f16176c;
                if (i11 == 0) {
                    p020ai.r.b(obj);
                    if (t9 == null) {
                        t9 = (T) Rj.u.f18532a;
                    }
                    c0177a.f16176c = 1;
                    if (this.f16173a.I(t9, c0177a) == aVar) {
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
        public c(C1822a0 c1822a0, Continuation continuation) {
            super(2, continuation);
            this.f16172c = c1822a0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f16172c, continuation);
            cVar.f16171b = obj;
            return cVar;
        }

        @Override // p308oi.p
        public final Object invoke(Pj.t<? super Object> tVar, Continuation<? super Unit> continuation) {
            return ((c) create(tVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f16170a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                a aVar2 = new a((Pj.t) this.f16171b);
                this.f16170a = 1;
                if (this.f16172c.collect(aVar2, this) == aVar) {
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
    public C1841p(C1840o c1840o, C1822a0 c1822a0, Continuation continuation) {
        super(3, continuation);
        this.f16160f = c1840o;
        this.f16161g = c1822a0;
    }

    @Override // p308oi.q
    public final Object invoke(Nj.G g10, InterfaceC1833h<Object> interfaceC1833h, Continuation<? super Unit> continuation) {
        C1841p c1841p = new C1841p(this.f16160f, this.f16161g, continuation);
        c1841p.f16158d = g10;
        c1841p.f16159e = interfaceC1833h;
        return c1841p.invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0067  */
    /* JADX WARN: Code duplicated, block: B:18:0x007d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0098 A[PHI: r2 r8 r9 r10
      0x0098: PHI (r2v4 kotlin.jvm.internal.E) = (r2v6 kotlin.jvm.internal.E), (r2v8 kotlin.jvm.internal.E), (r2v8 kotlin.jvm.internal.E) binds: [B:25:0x0096, B:15:0x0065, B:18:0x007d] A[DONT_GENERATE, DONT_INLINE]
      0x0098: PHI (r8v3 kotlin.jvm.internal.F) = (r8v12 kotlin.jvm.internal.F), (r8v13 kotlin.jvm.internal.F), (r8v13 kotlin.jvm.internal.F) binds: [B:25:0x0096, B:15:0x0065, B:18:0x007d] A[DONT_GENERATE, DONT_INLINE]
      0x0098: PHI (r9v3 Pj.v) = (r9v4 Pj.v), (r9v5 Pj.v), (r9v5 Pj.v) binds: [B:25:0x0096, B:15:0x0065, B:18:0x007d] A[DONT_GENERATE, DONT_INLINE]
      0x0098: PHI (r10v2 Qj.h) = (r10v3 Qj.h), (r10v4 Qj.h), (r10v4 Qj.h) binds: [B:25:0x0096, B:15:0x0065, B:18:0x007d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x009e  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ff  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Qj.C1841p.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
