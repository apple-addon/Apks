package p355Qj;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import p376Rj.C5506u;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Qj.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4860e<T> implements InterfaceC4864g<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4864g<T> f16292a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<T, Object> f16293b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21237p<Object, Object, Boolean> f16294c;

    /* JADX INFO: renamed from: Qj.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4860e<T> f16295a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C19964F<Object> f16296b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC4866h<T> f16297c;

        /* JADX INFO: renamed from: Qj.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.DistinctFlowImpl$collect$2", m24904f = "Distinct.kt", m24905l = {73}, m24906m = "emit")
        public static final class C26008a extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ Object f16298a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ a<T> f16299b;

            /* JADX INFO: renamed from: c */
            public int f16300c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C26008a(a<? super T> aVar, Continuation<? super C26008a> continuation) {
                super(continuation);
                this.f16299b = aVar;
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f16298a = obj;
                this.f16300c |= Integer.MIN_VALUE;
                return this.f16299b.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(C4860e<T> c4860e, C19964F<Object> c19964f, InterfaceC4866h<? super T> interfaceC4866h) {
            this.f16295a = c4860e;
            this.f16296b = c19964f;
            this.f16297c = interfaceC4866h;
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
            C26008a c26008a;
            if (continuation instanceof C26008a) {
                c26008a = (C26008a) continuation;
                int i10 = c26008a.f16300c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c26008a.f16300c = i10 - Integer.MIN_VALUE;
                } else {
                    c26008a = new C26008a(this, continuation);
                }
            } else {
                c26008a = new C26008a(this, continuation);
            }
            Object obj = c26008a.f16298a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c26008a.f16300c;
            if (i11 == 0) {
                C8541r.m11034b(obj);
                C4860e<T> c4860e = this.f16295a;
                T t10 = (T) c4860e.f16293b.invoke(t9);
                C19964F<Object> c19964f = this.f16296b;
                Object obj2 = c19964f.f64587a;
                if (obj2 != C5506u.f18773a && c4860e.f16294c.invoke(obj2, t10).booleanValue()) {
                    return Unit.f64582a;
                }
                c19964f.f64587a = t10;
                c26008a.f16300c = 1;
                if (this.f16297c.emit(t9, c26008a) == enumC18475a) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public C4860e(InterfaceC4864g<? extends T> interfaceC4864g, InterfaceC21233l<? super T, ? extends Object> interfaceC21233l, InterfaceC21237p<Object, Object, Boolean> interfaceC21237p) {
        this.f16292a = interfaceC4864g;
        this.f16293b = interfaceC21233l;
        this.f16294c = interfaceC21237p;
    }

    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super T> interfaceC4866h, Continuation<? super Unit> continuation) {
        C19964F c19964f = new C19964F();
        c19964f.f64587a = (T) C5506u.f18773a;
        Object objCollect = this.f16292a.collect(new a(this, c19964f, interfaceC4866h), continuation);
        return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
    }
}
