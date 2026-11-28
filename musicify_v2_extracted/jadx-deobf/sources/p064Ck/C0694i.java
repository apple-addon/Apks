package p064Ck;

import ai.C8541r;
import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p335Q.C4699a;
import p335Q.C4700b;
import p335Q.C4701c;
import p335Q.InterfaceC4709k;
import p419U0.C6543c;
import p683i1.C19081x;
import p683i1.InterfaceC19043E;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ck.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0694i implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f2336a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC0682c f2337b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21237p<C19081x, C6543c, Unit> f2338c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21233l<C6543c, Unit> f2339d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f2340e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC4052G f2341f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC4709k f2342g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC25623t0<C4700b> f2343h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ InterfaceC21222a<Unit> f2344i;

    /* JADX INFO: renamed from: Ck.i$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "sh.calvin.reorderable.DraggableKt$draggable$3$2$1$1$1$1$1", m24904f = "draggable.kt", m24905l = {60}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f2345a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4709k f2346b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C4700b f2347c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC4709k interfaceC4709k, C4700b c4700b, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f2346b = interfaceC4709k;
            this.f2347c = c4700b;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f2346b, this.f2347c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f2345a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4709k interfaceC4709k = this.f2346b;
                if (interfaceC4709k != null) {
                    this.f2345a = 1;
                    if (interfaceC4709k.mo6986b(this.f2347c, this) == enumC18475a) {
                        return enumC18475a;
                    }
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

    /* JADX INFO: renamed from: Ck.i$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "sh.calvin.reorderable.DraggableKt$draggable$3$2$1$1$2$1$1", m24904f = "draggable.kt", m24905l = {69}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f2348a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4709k f2349b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C4700b f2350c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC4709k interfaceC4709k, C4700b c4700b, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f2349b = interfaceC4709k;
            this.f2350c = c4700b;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f2349b, this.f2350c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f2348a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4709k interfaceC4709k = this.f2349b;
                if (interfaceC4709k != null) {
                    C4701c c4701c = new C4701c(this.f2350c);
                    this.f2348a = 1;
                    if (interfaceC4709k.mo6986b(c4701c, this) == enumC18475a) {
                        return enumC18475a;
                    }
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

    /* JADX INFO: renamed from: Ck.i$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "sh.calvin.reorderable.DraggableKt$draggable$3$2$1$1$3$1$1", m24904f = "draggable.kt", m24905l = {82}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f2351a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4709k f2352b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C4700b f2353c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC4709k interfaceC4709k, C4700b c4700b, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f2352b = interfaceC4709k;
            this.f2353c = c4700b;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f2352b, this.f2353c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f2351a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4709k interfaceC4709k = this.f2352b;
                if (interfaceC4709k != null) {
                    C4699a c4699a = new C4699a(this.f2353c);
                    this.f2351a = 1;
                    if (interfaceC4709k.mo6986b(c4699a, this) == enumC18475a) {
                        return enumC18475a;
                    }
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

    /* JADX WARN: Multi-variable type inference failed */
    public C0694i(boolean z10, InterfaceC0682c interfaceC0682c, InterfaceC21237p<? super C19081x, ? super C6543c, Unit> interfaceC21237p, InterfaceC21233l<? super C6543c, Unit> interfaceC21233l, InterfaceC25623t0<Boolean> interfaceC25623t0, InterfaceC4052G interfaceC4052G, InterfaceC4709k interfaceC4709k, InterfaceC25623t0<C4700b> interfaceC25623t1, InterfaceC21222a<Unit> interfaceC21222a) {
        this.f2336a = z10;
        this.f2337b = interfaceC0682c;
        this.f2338c = interfaceC21237p;
        this.f2339d = interfaceC21233l;
        this.f2340e = interfaceC25623t0;
        this.f2341f = interfaceC4052G;
        this.f2342g = interfaceC4709k;
        this.f2343h = interfaceC25623t1;
        this.f2344i = interfaceC21222a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [Ck.f] */
    /* JADX WARN: Type inference failed for: r2v2, types: [Ck.h] */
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
    @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
    public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
        if (!this.f2336a) {
            return Unit.f64582a;
        }
        final InterfaceC21233l<C6543c, Unit> interfaceC21233l = this.f2339d;
        final InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f2340e;
        final InterfaceC4052G interfaceC4052G = this.f2341f;
        final InterfaceC4709k interfaceC4709k = this.f2342g;
        final InterfaceC25623t0<C4700b> interfaceC25623t1 = this.f2343h;
        ?? r10 = new InterfaceC21233l() { // from class: Ck.f
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                interfaceC25623t0.setValue(Boolean.TRUE);
                C4700b c4700b = new C4700b();
                C4101g.m6221c(interfaceC4052G, null, null, new C0694i.a(interfaceC4709k, c4700b, null), 3);
                interfaceC25623t1.setValue(c4700b);
                interfaceC21233l.invoke((C6543c) obj);
                return Unit.f64582a;
            }
        };
        final InterfaceC21222a<Unit> interfaceC21222a = this.f2344i;
        Object objMo1284a = this.f2337b.mo1284a(interfaceC19043E, r10, new C0690g(interfaceC4052G, interfaceC4709k, interfaceC21222a, interfaceC25623t1, interfaceC25623t0), new InterfaceC21222a() { // from class: Ck.h
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                C4700b c4700b = (C4700b) interfaceC25623t1.getValue();
                if (c4700b != null) {
                    C4101g.m6221c(interfaceC4052G, null, null, new C0694i.c(interfaceC4709k, c4700b, null), 3);
                }
                InterfaceC25623t0 interfaceC25623t2 = interfaceC25623t0;
                if (((Boolean) interfaceC25623t2.getValue()).booleanValue()) {
                    interfaceC21222a.invoke();
                }
                interfaceC25623t2.setValue(Boolean.FALSE);
                return Unit.f64582a;
            }
        }, this.f2338c, continuation);
        return objMo1284a == EnumC18475a.COROUTINE_SUSPENDED ? objMo1284a : Unit.f64582a;
    }
}
