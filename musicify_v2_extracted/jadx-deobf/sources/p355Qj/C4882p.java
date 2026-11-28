package p355Qj;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19963E;
import kotlin.jvm.internal.C19964F;
import p292Nj.InterfaceC4052G;
import p334Pj.C4686l;
import p334Pj.InterfaceC4694t;
import p376Rj.C5506u;
import p436Uj.C6898y;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Qj.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", m24904f = "Delay.kt", m24905l = {C13449BR.isDescriptionVisible, C13449BR.stationProviderName}, m24906m = "invokeSuspend")
public final class C4882p extends AbstractC18781i implements InterfaceC21238q<InterfaceC4052G, InterfaceC4866h<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public C19964F f16355a;

    /* JADX INFO: renamed from: b */
    public C19963E f16356b;

    /* JADX INFO: renamed from: c */
    public int f16357c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f16358d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f16359e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4880o f16360f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C4853a0 f16361g;

    /* JADX INFO: renamed from: Qj.p$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$1", m24904f = "Delay.kt", m24905l = {C13449BR.isFloatingSearchBarHidden}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f16362a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4866h<Object> f16363b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C19964F<Object> f16364c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC4866h interfaceC4866h, Continuation continuation, C19964F c19964f) {
            super(1, continuation);
            this.f16363b = interfaceC4866h;
            this.f16364c = c19964f;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new a(this.f16363b, continuation, this.f16364c);
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f16362a;
            C19964F<Object> c19964f = this.f16364c;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C6898y c6898y = C5506u.f18773a;
                Object obj2 = c19964f.f64587a;
                if (obj2 == c6898y) {
                    obj2 = null;
                }
                this.f16362a = 1;
                if (this.f16363b.emit(obj2, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            c19964f.f64587a = null;
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Qj.p$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2", m24904f = "Delay.kt", m24905l = {C13449BR.isLive}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<C4686l<? extends Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public C19964F f16365a;

        /* JADX INFO: renamed from: b */
        public int f16366b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f16367c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C19964F<Object> f16368d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC4866h<Object> f16369e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC4866h interfaceC4866h, Continuation continuation, C19964F c19964f) {
            super(2, continuation);
            this.f16368d = c19964f;
            this.f16369e = interfaceC4866h;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f16369e, continuation, this.f16368d);
            bVar.f16367c = obj;
            return bVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(C4686l<? extends Object> c4686l, Continuation<? super Unit> continuation) {
            return ((b) create(new C4686l(c4686l.f15739a), continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Type inference failed for: r5v4, types: [T, Uj.y] */
        /* JADX WARN: Type inference failed for: r6v3, types: [T, java.lang.Object] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C19964F<Object> c19964f;
            C19964F<Object> c19964f2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f16366b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                ?? r10 = ((C4686l) this.f16367c).f15739a;
                boolean z10 = r10 instanceof C4686l.b;
                c19964f = this.f16368d;
                if (!z10) {
                    c19964f.f64587a = r10;
                }
                if (z10) {
                    Throwable thM6972a = C4686l.m6972a(r10);
                    if (thM6972a != null) {
                        throw thM6972a;
                    }
                    Object obj2 = c19964f.f64587a;
                    if (obj2 != null) {
                        if (obj2 == C5506u.f18773a) {
                            obj2 = null;
                        }
                        this.f16367c = r10;
                        this.f16365a = c19964f;
                        this.f16366b = 1;
                        if (this.f16369e.emit(obj2, this) == enumC18475a) {
                            return enumC18475a;
                        }
                        c19964f2 = c19964f;
                    }
                    c19964f.f64587a = C5506u.f18775c;
                }
                return Unit.f64582a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19964f2 = this.f16365a;
            C8541r.m11034b(obj);
            c19964f = c19964f2;
            c19964f.f64587a = C5506u.f18775c;
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Qj.p$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1", m24904f = "Delay.kt", m24905l = {C13449BR.isActivated}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4694t<? super Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f16370a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f16371b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C4853a0 f16372c;

        /* JADX INFO: renamed from: Qj.p$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4694t<Object> f16373a;

            /* JADX INFO: renamed from: Qj.p$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1$1", m24904f = "Delay.kt", m24905l = {C13449BR.isActivated}, m24906m = "emit")
            public static final class C26009a extends AbstractC18775c {

                /* JADX INFO: renamed from: a */
                public /* synthetic */ Object f16374a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ a<T> f16375b;

                /* JADX INFO: renamed from: c */
                public int f16376c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C26009a(a<? super T> aVar, Continuation<? super C26009a> continuation) {
                    super(continuation);
                    this.f16375b = aVar;
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    this.f16374a = obj;
                    this.f16376c |= Integer.MIN_VALUE;
                    return this.f16375b.emit(null, this);
                }
            }

            public a(InterfaceC4694t<Object> interfaceC4694t) {
                this.f16373a = interfaceC4694t;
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
            @Override // p355Qj.InterfaceC4866h
            public final Object emit(T t9, Continuation<? super Unit> continuation) {
                C26009a c26009a;
                if (continuation instanceof C26009a) {
                    c26009a = (C26009a) continuation;
                    int i10 = c26009a.f16376c;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c26009a.f16376c = i10 - Integer.MIN_VALUE;
                    } else {
                        c26009a = new C26009a(this, continuation);
                    }
                } else {
                    c26009a = new C26009a(this, continuation);
                }
                Object obj = c26009a.f16374a;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = c26009a.f16376c;
                if (i11 == 0) {
                    C8541r.m11034b(obj);
                    if (t9 == null) {
                        t9 = (T) C5506u.f18773a;
                    }
                    c26009a.f16376c = 1;
                    if (this.f16373a.mo6942I(t9, c26009a) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C4853a0 c4853a0, Continuation continuation) {
            super(2, continuation);
            this.f16372c = c4853a0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f16372c, continuation);
            cVar.f16371b = obj;
            return cVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4694t<? super Object> interfaceC4694t, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4694t, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f16370a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                a aVar = new a((InterfaceC4694t) this.f16371b);
                this.f16370a = 1;
                if (this.f16372c.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4882p(C4880o c4880o, C4853a0 c4853a0, Continuation continuation) {
        super(3, continuation);
        this.f16360f = c4880o;
        this.f16361g = c4853a0;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(InterfaceC4052G interfaceC4052G, InterfaceC4866h<Object> interfaceC4866h, Continuation<? super Unit> continuation) {
        C4882p c4882p = new C4882p(this.f16360f, this.f16361g, continuation);
        c4882p.f16358d = interfaceC4052G;
        c4882p.f16359e = interfaceC4866h;
        return c4882p.invokeSuspend(Unit.f64582a);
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
    @Override // gi.AbstractC18773a
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p355Qj.C4882p.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
