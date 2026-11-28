package Ck;

import Nj.C1699g;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Ck.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1024i implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f2337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1018c f2338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p173i1.x, U0.c, Unit> f2339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<U0.c, Unit> f2340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f2341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Nj.G f2342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Q.k f2343g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Q.b> f2344h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f2345i;

    /* JADX INFO: renamed from: Ck.i$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "sh.calvin.reorderable.DraggableKt$draggable$3$2$1$1$1$1$1", f = "draggable.kt", l = {60}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2346a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Q.k f2347b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q.b f2348c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Q.k kVar, Q.b bVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f2347b = kVar;
            this.f2348c = bVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f2347b, this.f2348c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f2346a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Q.k kVar = this.f2347b;
                if (kVar != null) {
                    this.f2346a = 1;
                    if (kVar.b(this.f2348c, this) == aVar) {
                        return aVar;
                    }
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

    /* JADX INFO: renamed from: Ck.i$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "sh.calvin.reorderable.DraggableKt$draggable$3$2$1$1$2$1$1", f = "draggable.kt", l = {69}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Q.k f2350b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q.b f2351c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Q.k kVar, Q.b bVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f2350b = kVar;
            this.f2351c = bVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f2350b, this.f2351c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f2349a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Q.k kVar = this.f2350b;
                if (kVar != null) {
                    Q.c cVar = new Q.c(this.f2351c);
                    this.f2349a = 1;
                    if (kVar.b(cVar, this) == aVar) {
                        return aVar;
                    }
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

    /* JADX INFO: renamed from: Ck.i$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "sh.calvin.reorderable.DraggableKt$draggable$3$2$1$1$3$1$1", f = "draggable.kt", l = {82}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Q.k f2353b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q.b f2354c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Q.k kVar, Q.b bVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f2353b = kVar;
            this.f2354c = bVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f2353b, this.f2354c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f2352a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Q.k kVar = this.f2353b;
                if (kVar != null) {
                    Q.a aVar2 = new Q.a(this.f2354c);
                    this.f2352a = 1;
                    if (kVar.b(aVar2, this) == aVar) {
                        return aVar;
                    }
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

    /* JADX WARN: Multi-variable type inference failed */
    public C1024i(boolean z10, InterfaceC1018c interfaceC1018c, p308oi.p<? super p173i1.x, ? super U0.c, Unit> pVar, p308oi.l<? super U0.c, Unit> lVar, InterfaceC7000t0<Boolean> interfaceC7000t0, Nj.G g10, Q.k kVar, InterfaceC7000t0<Q.b> interfaceC7000t1, p308oi.a<Unit> aVar) {
        this.f2337a = z10;
        this.f2338b = interfaceC1018c;
        this.f2339c = pVar;
        this.f2340d = lVar;
        this.f2341e = interfaceC7000t0;
        this.f2342f = g10;
        this.f2343g = kVar;
        this.f2344h = interfaceC7000t1;
        this.f2345i = aVar;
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
    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(p173i1.E e10, Continuation<? super Unit> continuation) {
        if (!this.f2337a) {
            return Unit.f62964a;
        }
        final p308oi.l<U0.c, Unit> lVar = this.f2340d;
        final InterfaceC7000t0<Boolean> interfaceC7000t0 = this.f2341e;
        final Nj.G g10 = this.f2342f;
        final Q.k kVar = this.f2343g;
        final InterfaceC7000t0<Q.b> interfaceC7000t1 = this.f2344h;
        ?? r10 = new p308oi.l() { // from class: Ck.f
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                interfaceC7000t0.setValue(Boolean.TRUE);
                Q.b bVar = new Q.b();
                C1699g.c(g10, null, null, new C1024i.a(kVar, bVar, null), 3);
                interfaceC7000t1.setValue(bVar);
                lVar.invoke((U0.c) obj);
                return Unit.f62964a;
            }
        };
        final p308oi.a<Unit> aVar = this.f2345i;
        Object objA = this.f2338b.a(e10, r10, new C1022g(g10, kVar, aVar, interfaceC7000t1, interfaceC7000t0), new p308oi.a() { // from class: Ck.h
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p308oi.a
            public final Object invoke() {
                Q.b bVar = (Q.b) interfaceC7000t1.getValue();
                if (bVar != null) {
                    C1699g.c(g10, null, null, new C1024i.c(kVar, bVar, null), 3);
                }
                InterfaceC7000t0 interfaceC7000t2 = interfaceC7000t0;
                if (((Boolean) interfaceC7000t2.getValue()).booleanValue()) {
                    aVar.invoke();
                }
                interfaceC7000t2.setValue(Boolean.FALSE);
                return Unit.f62964a;
            }
        }, this.f2339c, continuation);
        return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
    }
}
