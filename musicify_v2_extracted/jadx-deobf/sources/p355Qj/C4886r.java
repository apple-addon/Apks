package p355Qj;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import p292Nj.InterfaceC4052G;
import p334Pj.C4686l;
import p334Pj.C4692r;
import p334Pj.C4693s;
import p334Pj.InterfaceC4694t;
import p334Pj.InterfaceC4696v;
import p376Rj.C5498m;
import p376Rj.C5506u;
import p516Yj.C8022d;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Qj.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2", m24904f = "Delay.kt", m24905l = {C13449BR.spotlightTitle}, m24906m = "invokeSuspend")
public final class C4886r extends AbstractC18781i implements InterfaceC21238q<InterfaceC4052G, InterfaceC4866h<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public C19964F f16387a;

    /* JADX INFO: renamed from: b */
    public InterfaceC4696v f16388b;

    /* JADX INFO: renamed from: c */
    public int f16389c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f16390d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f16391e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4854b f16392f;

    /* JADX INFO: renamed from: Qj.r$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$1", m24904f = "Delay.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<C4686l<? extends Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f16393a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C19964F<Object> f16394b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC4696v<Unit> f16395c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C19964F<Object> c19964f, InterfaceC4696v<Unit> interfaceC4696v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f16394b = c19964f;
            this.f16395c = interfaceC4696v;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f16394b, this.f16395c, continuation);
            aVar.f16393a = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(C4686l<? extends Object> c4686l, Continuation<? super Unit> continuation) {
            return ((a) create(new C4686l(c4686l.f15739a), continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [T, Uj.y] */
        /* JADX WARN: Type inference failed for: r3v3, types: [T, java.lang.Object] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            ?? r10 = ((C4686l) this.f16393a).f15739a;
            boolean z10 = r10 instanceof C4686l.b;
            C19964F<Object> c19964f = this.f16394b;
            if (!z10) {
                c19964f.f64587a = r10;
            }
            if (z10) {
                Throwable thM6972a = C4686l.m6972a(r10);
                if (thM6972a != null) {
                    throw thM6972a;
                }
                this.f16395c.mo6949a(new C5498m());
                c19964f.f64587a = C5506u.f18775c;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Qj.r$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$2", m24904f = "Delay.kt", m24905l = {C13449BR.minLevelText}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<Unit, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f16396a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C19964F<Object> f16397b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC4866h<Object> f16398c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC4866h interfaceC4866h, Continuation continuation, C19964F c19964f) {
            super(2, continuation);
            this.f16397b = c19964f;
            this.f16398c = interfaceC4866h;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f16398c, continuation, this.f16397b);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
            return ((b) create(unit, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f16396a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C19964F<Object> c19964f = this.f16397b;
                Object obj2 = c19964f.f64587a;
                if (obj2 == null) {
                    return Unit.f64582a;
                }
                c19964f.f64587a = null;
                if (obj2 == C5506u.f18773a) {
                    obj2 = null;
                }
                this.f16396a = 1;
                if (this.f16398c.emit(obj2, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: Qj.r$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$values$1", m24904f = "Delay.kt", m24905l = {C13449BR.lineText}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4694t<? super Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f16399a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f16400b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C4854b f16401c;

        /* JADX INFO: renamed from: Qj.r$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4694t<Object> f16402a;

            /* JADX INFO: renamed from: Qj.r$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$values$1$1", m24904f = "Delay.kt", m24905l = {C13449BR.lineText}, m24906m = "emit")
            public static final class C26010a extends AbstractC18775c {

                /* JADX INFO: renamed from: a */
                public /* synthetic */ Object f16403a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ a<T> f16404b;

                /* JADX INFO: renamed from: c */
                public int f16405c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C26010a(a<? super T> aVar, Continuation<? super C26010a> continuation) {
                    super(continuation);
                    this.f16404b = aVar;
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    this.f16403a = obj;
                    this.f16405c |= Integer.MIN_VALUE;
                    return this.f16404b.emit(null, this);
                }
            }

            public a(InterfaceC4694t<Object> interfaceC4694t) {
                this.f16402a = interfaceC4694t;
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
                C26010a c26010a;
                if (continuation instanceof C26010a) {
                    c26010a = (C26010a) continuation;
                    int i10 = c26010a.f16405c;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c26010a.f16405c = i10 - Integer.MIN_VALUE;
                    } else {
                        c26010a = new C26010a(this, continuation);
                    }
                } else {
                    c26010a = new C26010a(this, continuation);
                }
                Object obj = c26010a.f16403a;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = c26010a.f16405c;
                if (i11 == 0) {
                    C8541r.m11034b(obj);
                    if (t9 == null) {
                        t9 = (T) C5506u.f18773a;
                    }
                    c26010a.f16405c = 1;
                    if (this.f16402a.mo6942I(t9, c26010a) == enumC18475a) {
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
        public c(C4854b c4854b, Continuation continuation) {
            super(2, continuation);
            this.f16401c = c4854b;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f16401c, continuation);
            cVar.f16400b = obj;
            return cVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4694t<? super Object> interfaceC4694t, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4694t, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f16399a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                a aVar = new a((InterfaceC4694t) this.f16400b);
                this.f16399a = 1;
                if (this.f16401c.collect(aVar, this) == enumC18475a) {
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
    public C4886r(C4854b c4854b, Continuation continuation) {
        super(3, continuation);
        this.f16392f = c4854b;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(InterfaceC4052G interfaceC4052G, InterfaceC4866h<Object> interfaceC4866h, Continuation<? super Unit> continuation) {
        C4886r c4886r = new C4886r(this.f16392f, continuation);
        c4886r.f16390d = interfaceC4052G;
        c4886r.f16391e = interfaceC4866h;
        return c4886r.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC4696v interfaceC4696v;
        C19964F c19964f;
        InterfaceC4866h interfaceC4866h;
        InterfaceC4696v interfaceC4696vM6983b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f16389c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f16390d;
            InterfaceC4866h interfaceC4866h2 = (InterfaceC4866h) this.f16391e;
            C4693s c4693sM6983b = C4692r.m6983b(interfaceC4052G, -1, new c(this.f16392f, null), 1);
            interfaceC4696v = c4693sM6983b;
            c19964f = new C19964F();
            interfaceC4866h = interfaceC4866h2;
            interfaceC4696vM6983b = C4692r.m6983b(interfaceC4052G, 0, new C4884q(2, null), 1);
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4696vM6983b = this.f16388b;
            c19964f = this.f16387a;
            interfaceC4696v = (InterfaceC4696v) this.f16391e;
            interfaceC4866h = (InterfaceC4866h) this.f16390d;
            C8541r.m11034b(obj);
        }
        while (c19964f.f64587a != C5506u.f18775c) {
            C8022d c8022d = new C8022d(getContext());
            c8022d.m10554h(interfaceC4696v.mo6935A(), new a(c19964f, interfaceC4696vM6983b, null));
            c8022d.m10554h(interfaceC4696vM6983b.mo6967y(), new b(interfaceC4866h, null, c19964f));
            this.f16390d = interfaceC4866h;
            this.f16391e = interfaceC4696v;
            this.f16387a = c19964f;
            this.f16388b = interfaceC4696vM6983b;
            this.f16389c = 1;
            if ((C8022d.f27822f.get(c8022d) instanceof C8022d.a ? c8022d.m10551e(this) : c8022d.m10552f(this)) == enumC18475a) {
                return enumC18475a;
            }
        }
        return Unit.f64582a;
    }
}
