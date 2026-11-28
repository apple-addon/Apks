package p215K2;

import ai.C8537n;
import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4101g;
import p355Qj.C4832F;
import p355Qj.C4837K;
import p355Qj.C4894v;
import p355Qj.C4900y;
import p355Qj.C4901y0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: K2.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl$data$1", m24904f = "DataStoreImpl.kt", m24905l = {72, 74, 100}, m24906m = "invokeSuspend")
public final class C3137o extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public C3115d f10177a;

    /* JADX INFO: renamed from: b */
    public int f10178b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f10179c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3133m<Object> f10180d;

    /* JADX INFO: renamed from: K2.o$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl$data$1$1", m24904f = "DataStoreImpl.kt", m24905l = {102}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super AbstractC3130k0<Object>>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f10181a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C3133m<Object> f10182b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3133m<Object> c3133m, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f10182b = c3133m;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f10182b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super AbstractC3130k0<Object>> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f10181a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f10181a = 1;
                if (C3133m.m4923d(this.f10182b, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: K2.o$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl$data$1$2", m24904f = "DataStoreImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<AbstractC3130k0<Object>, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f10183a;

        public b() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(2, continuation);
            bVar.f10183a = obj;
            return bVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(AbstractC3130k0<Object> abstractC3130k0, Continuation<? super Boolean> continuation) {
            return ((b) create(abstractC3130k0, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            return Boolean.valueOf(!(((AbstractC3130k0) this.f10183a) instanceof C3105W));
        }
    }

    /* JADX INFO: renamed from: K2.o$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl$data$1$3", m24904f = "DataStoreImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<AbstractC3130k0<Object>, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f10184a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC3130k0<Object> f10185b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC3130k0<Object> abstractC3130k0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f10185b = abstractC3130k0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f10185b, continuation);
            cVar.f10184a = obj;
            return cVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(AbstractC3130k0<Object> abstractC3130k0, Continuation<? super Boolean> continuation) {
            return ((c) create(abstractC3130k0, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            AbstractC3130k0 abstractC3130k0 = (AbstractC3130k0) this.f10184a;
            return Boolean.valueOf((abstractC3130k0 instanceof C3115d) && abstractC3130k0.f10145a <= this.f10185b.f10145a);
        }
    }

    /* JADX INFO: renamed from: K2.o$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl$data$1$5", m24904f = "DataStoreImpl.kt", m24905l = {C13449BR.displayTextTitle}, m24906m = "invokeSuspend")
    public static final class d extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<Object>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f10186a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C3133m<Object> f10187b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C3133m<Object> c3133m, Continuation<? super d> continuation) {
            super(3, continuation);
            this.f10187b = c3133m;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<Object> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            return new d(this.f10187b, continuation).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f10186a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f10186a = 1;
                if (C3133m.m4921b(this.f10187b, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: K2.o$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC4864g<Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4832F f10188a;

        /* JADX INFO: renamed from: K2.o$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4866h f10189a;

            /* JADX INFO: renamed from: K2.o$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2", m24904f = "DataStoreImpl.kt", m24905l = {C13449BR.isExplicit}, m24906m = "emit")
            public static final class C25974a extends AbstractC18775c {

                /* JADX INFO: renamed from: a */
                public /* synthetic */ Object f10190a;

                /* JADX INFO: renamed from: b */
                public int f10191b;

                public C25974a(Continuation continuation) {
                    super(continuation);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    this.f10190a = obj;
                    this.f10191b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC4866h interfaceC4866h) {
                this.f10189a = interfaceC4866h;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) throws Throwable {
                C25974a c25974a;
                if (continuation instanceof C25974a) {
                    c25974a = (C25974a) continuation;
                    int i10 = c25974a.f10191b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c25974a.f10191b = i10 - Integer.MIN_VALUE;
                    } else {
                        c25974a = new C25974a(continuation);
                    }
                } else {
                    c25974a = new C25974a(continuation);
                }
                Object obj2 = c25974a.f10190a;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = c25974a.f10191b;
                if (i11 == 0) {
                    C8541r.m11034b(obj2);
                    AbstractC3130k0 abstractC3130k0 = (AbstractC3130k0) obj;
                    if (abstractC3130k0 instanceof C3110a0) {
                        throw ((C3110a0) abstractC3130k0).f10086b;
                    }
                    if (!(abstractC3130k0 instanceof C3115d)) {
                        if (abstractC3130k0 instanceof C3105W ? true : abstractC3130k0 instanceof C3136n0) {
                            throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        }
                        throw new C8537n();
                    }
                    T t9 = ((C3115d) abstractC3130k0).f10092b;
                    c25974a.f10191b = 1;
                    if (this.f10189a.emit(t9, c25974a) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj2);
                }
                return Unit.f64582a;
            }
        }

        public e(C4832F c4832f) {
            this.f10188a = c4832f;
        }

        @Override // p355Qj.InterfaceC4864g
        public final Object collect(InterfaceC4866h<? super Object> interfaceC4866h, Continuation continuation) {
            Object objCollect = this.f10188a.collect(new a(interfaceC4866h), continuation);
            return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3137o(C3133m<Object> c3133m, Continuation<? super C3137o> continuation) {
        super(2, continuation);
        this.f10180d = c3133m;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C3137o c3137o = new C3137o(this.f10180d, continuation);
        c3137o.f10179c = obj;
        return c3137o;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4866h<Object> interfaceC4866h, Continuation<? super Unit> continuation) {
        return ((C3137o) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b9, code lost:
    
        if (com.apple.android.music.library3.C12947Q0.m16687q(r3, r4, r9) == r0) goto L31;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC4866h interfaceC4866h;
        AbstractC3130k0 abstractC3130k0;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f10178b;
        C3133m<Object> c3133m = this.f10180d;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4866h interfaceC4866h2 = (InterfaceC4866h) this.f10179c;
            this.f10179c = interfaceC4866h2;
            this.f10178b = 1;
            Object objM6224f = C4101g.m6224f(c3133m.f10161c.getCoroutineContext(), new C3085B(c3133m, null), this);
            if (objM6224f != enumC18475a) {
                interfaceC4866h = interfaceC4866h2;
                obj = objM6224f;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            InterfaceC4866h interfaceC4866h3 = (InterfaceC4866h) this.f10179c;
            C8541r.m11034b(obj);
            interfaceC4866h = interfaceC4866h3;
        } else if (i10 == 2) {
            abstractC3130k0 = this.f10177a;
            interfaceC4866h = (InterfaceC4866h) this.f10179c;
            C8541r.m11034b(obj);
            C4894v c4894v = new C4894v(new e(new C4832F(new C4837K(new C4900y((C4901y0) c3133m.f10166h.f10040a, new a(c3133m, null)), new b(2, null)), new c(abstractC3130k0, null))), new d(c3133m, null));
            this.f10179c = null;
            this.f10177a = null;
            this.f10178b = 3;
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
        abstractC3130k0 = (AbstractC3130k0) obj;
        if (abstractC3130k0 instanceof C3115d) {
            T t9 = ((C3115d) abstractC3130k0).f10092b;
            this.f10179c = interfaceC4866h;
            this.f10177a = (C3115d) abstractC3130k0;
            this.f10178b = 2;
            if (interfaceC4866h.emit(t9, this) != enumC18475a) {
            }
            return enumC18475a;
        }
        if (abstractC3130k0 instanceof C3136n0) {
            throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
        }
        if (abstractC3130k0 instanceof C3110a0) {
            throw ((C3110a0) abstractC3130k0).f10086b;
        }
        if (abstractC3130k0 instanceof C3105W) {
            return Unit.f64582a;
        }
        C4894v c4894v2 = new C4894v(new e(new C4832F(new C4837K(new C4900y((C4901y0) c3133m.f10166h.f10040a, new a(c3133m, null)), new b(2, null)), new c(abstractC3130k0, null))), new d(c3133m, null));
        this.f10179c = null;
        this.f10177a = null;
        this.f10178b = 3;
    }
}
