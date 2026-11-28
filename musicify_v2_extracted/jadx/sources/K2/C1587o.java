package K2;

import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: K2.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$data$1", f = "DataStoreImpl.kt", l = {72, 74, 100}, m = "invokeSuspend")
public final class C1587o extends p150gi.i implements p308oi.p<InterfaceC1833h<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1576d f10064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f10066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1585m<Object> f10067d;

    /* JADX INFO: renamed from: K2.o$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.datastore.core.DataStoreImpl$data$1$1", f = "DataStoreImpl.kt", l = {102}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<InterfaceC1833h<? super k0<Object>>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f10068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C1585m<Object> f10069b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C1585m<Object> c1585m, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f10069b = c1585m;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f10069b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super k0<Object>> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f10068a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f10068a = 1;
                if (C1585m.d(this.f10069b, this) == aVar) {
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

    /* JADX INFO: renamed from: K2.o$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.datastore.core.DataStoreImpl$data$1$2", f = "DataStoreImpl.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<k0<Object>, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f10070a;

        public b() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(2, continuation);
            bVar.f10070a = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(k0<Object> k0Var, Continuation<? super Boolean> continuation) {
            return ((b) create(k0Var, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            return Boolean.valueOf(!(((k0) this.f10070a) instanceof W));
        }
    }

    /* JADX INFO: renamed from: K2.o$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.datastore.core.DataStoreImpl$data$1$3", f = "DataStoreImpl.kt", l = {}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<k0<Object>, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f10071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ k0<Object> f10072b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(k0<Object> k0Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f10072b = k0Var;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f10072b, continuation);
            cVar.f10071a = obj;
            return cVar;
        }

        @Override // p308oi.p
        public final Object invoke(k0<Object> k0Var, Continuation<? super Boolean> continuation) {
            return ((c) create(k0Var, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            k0 k0Var = (k0) this.f10071a;
            return Boolean.valueOf((k0Var instanceof C1576d) && k0Var.f10033a <= this.f10072b.f10033a);
        }
    }

    /* JADX INFO: renamed from: K2.o$d */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.datastore.core.DataStoreImpl$data$1$5", f = "DataStoreImpl.kt", l = {BR.displayTextTitle}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.q<InterfaceC1833h<Object>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f10073a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C1585m<Object> f10074b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C1585m<Object> c1585m, Continuation<? super d> continuation) {
            super(3, continuation);
            this.f10074b = c1585m;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<Object> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            return new d(this.f10074b, continuation).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f10073a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f10073a = 1;
                if (C1585m.b(this.f10074b, this) == aVar) {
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

    /* JADX INFO: renamed from: K2.o$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC1832g<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.F f10075a;

        /* JADX INFO: renamed from: K2.o$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1833h f10076a;

            /* JADX INFO: renamed from: K2.o$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2", f = "DataStoreImpl.kt", l = {BR.isExplicit}, m = "emit")
            public static final class C0084a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f10077a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f10078b;

                public C0084a(Continuation continuation) {
                    super(continuation);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    this.f10077a = obj;
                    this.f10078b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC1833h interfaceC1833h) {
                this.f10076a = interfaceC1833h;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) throws Throwable {
                C0084a c0084a;
                if (continuation instanceof C0084a) {
                    c0084a = (C0084a) continuation;
                    int i10 = c0084a.f10078b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0084a.f10078b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0084a = new C0084a(continuation);
                    }
                } else {
                    c0084a = new C0084a(continuation);
                }
                Object obj2 = c0084a.f10077a;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i11 = c0084a.f10078b;
                if (i11 == 0) {
                    p020ai.r.b(obj2);
                    k0 k0Var = (k0) obj;
                    if (k0Var instanceof a0) {
                        throw ((a0) k0Var).f9974b;
                    }
                    if (!(k0Var instanceof C1576d)) {
                        if (k0Var instanceof W ? true : k0Var instanceof n0) {
                            throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        }
                        throw new p020ai.n();
                    }
                    T t9 = ((C1576d) k0Var).f9980b;
                    c0084a.f10078b = 1;
                    if (this.f10076a.emit(t9, c0084a) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj2);
                }
                return Unit.f62964a;
            }
        }

        public e(Qj.F f10) {
            this.f10075a = f10;
        }

        @Override // Qj.InterfaceC1832g
        public final Object collect(InterfaceC1833h<? super Object> interfaceC1833h, Continuation continuation) {
            Object objCollect = this.f10075a.collect(new a(interfaceC1833h), continuation);
            return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1587o(C1585m<Object> c1585m, Continuation<? super C1587o> continuation) {
        super(2, continuation);
        this.f10067d = c1585m;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1587o c1587o = new C1587o(this.f10067d, continuation);
        c1587o.f10066c = obj;
        return c1587o;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC1833h<Object> interfaceC1833h, Continuation<? super Unit> continuation) {
        return ((C1587o) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b9, code lost:
    
        if (com.apple.android.music.library3.Q0.q(r3, r4, r9) == r0) goto L31;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.C1587o.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
