package p402T4;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: T4.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.FlowExtKt$simpleRunningReduce$1", m24904f = "FlowExt.kt", m24905l = {68}, m24906m = "invokeSuspend")
public final class C6347u extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f21356a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f21357b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4864g<Object> f21358c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC18781i f21359d;

    /* JADX INFO: renamed from: T4.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19964F<Object> f21360a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC18781i f21361b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC4866h<T> f21362c;

        /* JADX INFO: renamed from: T4.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.paging.FlowExtKt$simpleRunningReduce$1$1", m24904f = "FlowExt.kt", m24905l = {73, 76}, m24906m = "emit")
        public static final class C26034a extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public a f21363a;

            /* JADX INFO: renamed from: b */
            public C19964F f21364b;

            /* JADX INFO: renamed from: c */
            public /* synthetic */ Object f21365c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ a<T> f21366d;

            /* JADX INFO: renamed from: e */
            public int f21367e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C26034a(a<? super T> aVar, Continuation<? super C26034a> continuation) {
                super(continuation);
                this.f21366d = aVar;
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f21365c = obj;
                this.f21367e |= Integer.MIN_VALUE;
                return this.f21366d.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(C19964F<Object> c19964f, InterfaceC21238q<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> interfaceC21238q, InterfaceC4866h<? super T> interfaceC4866h) {
            this.f21360a = c19964f;
            this.f21361b = (AbstractC18781i) interfaceC21238q;
            this.f21362c = interfaceC4866h;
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
        @Override // p355Qj.InterfaceC4866h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t9, Continuation<? super Unit> continuation) {
            C26034a c26034a;
            C19964F<Object> c19964f;
            a<T> aVar;
            C19964F<Object> c19964f2;
            if (continuation instanceof C26034a) {
                c26034a = (C26034a) continuation;
                int i10 = c26034a.f21367e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c26034a.f21367e = i10 - Integer.MIN_VALUE;
                } else {
                    c26034a = new C26034a(this, continuation);
                }
            } else {
                c26034a = new C26034a(this, continuation);
            }
            Object obj = c26034a.f21365c;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c26034a.f21367e;
            if (i11 != 0) {
                if (i11 == 1) {
                    c19964f2 = c26034a.f21364b;
                    aVar = c26034a.f21363a;
                    C8541r.m11034b(obj);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            c19964f = this.f21360a;
            Object obj2 = c19964f.f64587a;
            if (obj2 == C6353x.f21399a) {
                c19964f.f64587a = t9;
                InterfaceC4866h<T> interfaceC4866h = this.f21362c;
                T t10 = this.f21360a.f64587a;
                c26034a.f21363a = null;
                c26034a.f21364b = null;
                c26034a.f21367e = 2;
            } else {
                c26034a.f21363a = this;
                c26034a.f21364b = c19964f;
                c26034a.f21367e = 1;
                Object objInvoke = this.f21361b.invoke(obj2, t9, c26034a);
                if (objInvoke != enumC18475a) {
                    aVar = this;
                    c19964f2 = c19964f;
                    obj = objInvoke;
                }
            }
            return enumC18475a;
            Object obj3 = obj;
            c19964f = c19964f2;
            this = aVar;
            t9 = (T) obj3;
            c19964f.f64587a = t9;
            InterfaceC4866h<T> interfaceC4866h2 = this.f21362c;
            T t11 = this.f21360a.f64587a;
            c26034a.f21363a = null;
            c26034a.f21364b = null;
            c26034a.f21367e = 2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C6347u(InterfaceC4864g<Object> interfaceC4864g, InterfaceC21238q<Object, Object, ? super Continuation<Object>, ? extends Object> interfaceC21238q, Continuation<? super C6347u> continuation) {
        super(2, continuation);
        this.f21358c = interfaceC4864g;
        this.f21359d = (AbstractC18781i) interfaceC21238q;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.q] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C6347u c6347u = new C6347u(this.f21358c, this.f21359d, continuation);
        c6347u.f21357b = obj;
        return c6347u;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4866h<Object> interfaceC4866h, Continuation<? super Unit> continuation) {
        return ((C6347u) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [gi.i, oi.q] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f21356a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4866h interfaceC4866h = (InterfaceC4866h) this.f21357b;
            C19964F c19964f = new C19964F();
            c19964f.f64587a = C6353x.f21399a;
            a aVar = new a(c19964f, this.f21359d, interfaceC4866h);
            this.f21356a = 1;
            if (this.f21358c.collect(aVar, this) == enumC18475a) {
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
