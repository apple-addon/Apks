package p355Qj;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Qj.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4855b0 implements InterfaceC4864g<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4864g f16268a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC18781i f16269b;

    /* JADX INFO: renamed from: Qj.b0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4866h f16270a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC18781i f16271b;

        /* JADX INFO: renamed from: Qj.b0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2", m24904f = "Transform.kt", m24905l = {50, 51}, m24906m = "emit")
        public static final class C26007a extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ Object f16272a;

            /* JADX INFO: renamed from: b */
            public int f16273b;

            /* JADX INFO: renamed from: d */
            public Object f16275d;

            /* JADX INFO: renamed from: e */
            public InterfaceC4866h f16276e;

            public C26007a(Continuation continuation) {
                super(continuation);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f16272a = obj;
                this.f16273b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC4866h interfaceC4866h, InterfaceC21237p interfaceC21237p) {
            this.f16270a = interfaceC4866h;
            this.f16271b = (AbstractC18781i) interfaceC21237p;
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
        @Override // p355Qj.InterfaceC4866h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t9, Continuation<? super Unit> continuation) {
            C26007a c26007a;
            InterfaceC4866h interfaceC4866h;
            if (continuation instanceof C26007a) {
                c26007a = (C26007a) continuation;
                int i10 = c26007a.f16273b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c26007a.f16273b = i10 - Integer.MIN_VALUE;
                } else {
                    c26007a = new C26007a(continuation);
                }
            } else {
                c26007a = new C26007a(continuation);
            }
            Object obj = c26007a.f16272a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c26007a.f16273b;
            if (i11 != 0) {
                if (i11 == 1) {
                    interfaceC4866h = c26007a.f16276e;
                    t9 = (T) c26007a.f16275d;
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
            c26007a.f16275d = t9;
            InterfaceC4866h interfaceC4866h2 = this.f16270a;
            c26007a.f16276e = interfaceC4866h2;
            c26007a.f16273b = 1;
            if (this.f16271b.invoke(t9, c26007a) != enumC18475a) {
                interfaceC4866h = interfaceC4866h2;
            }
            return enumC18475a;
            c26007a.f16275d = null;
            c26007a.f16276e = null;
            c26007a.f16273b = 2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4855b0(InterfaceC4864g interfaceC4864g, InterfaceC21237p interfaceC21237p) {
        this.f16268a = interfaceC4864g;
        this.f16269b = (AbstractC18781i) interfaceC21237p;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.p] */
    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super Object> interfaceC4866h, Continuation continuation) {
        Object objCollect = this.f16268a.collect(new a(interfaceC4866h, this.f16269b), continuation);
        return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
    }
}
