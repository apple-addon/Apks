package Zg;

import K2.C1574b;
import K2.InterfaceC1581i;
import Nj.C1699g;
import Qj.C1850z;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.apple.android.music.playback.BR;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u implements t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f28542e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final N2.c f28543f = Eg.b.e(s.f28540a, new L2.b(b.f28551a), null, 12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f28544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p108ei.e f28545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference<m> f28546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f28547d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.google.firebase.sessions.SessionDatastoreImpl$1", f = "SessionDatastore.kt", l = {82}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f28548a;

        /* JADX INFO: renamed from: Zg.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0324a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ u f28550a;

            public C0324a(u uVar) {
                this.f28550a = uVar;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                this.f28550a.f28546c.set((m) obj);
                return Unit.f62964a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return u.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f28548a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                u uVar = u.this;
                f fVar = uVar.f28547d;
                C0324a c0324a = new C0324a(uVar);
                this.f28548a = 1;
                if (fVar.collect(c0324a, this) == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<C1574b, O2.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f28551a = new b(1);

        @Override // p308oi.l
        public final O2.e invoke(C1574b c1574b) {
            C1574b ex = c1574b;
            kotlin.jvm.internal.l.g(ex, "ex");
            if (Build.VERSION.SDK_INT >= 33) {
                kotlin.jvm.internal.l.f(Process.myProcessName(), "myProcessName()");
            } else if (Application.getProcessName() == null) {
                p384se.f.a();
            }
            return O2.f.a();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ p445vi.l<Object>[] f28552a = {kotlin.jvm.internal.G.f62970a.h(new kotlin.jvm.internal.z("dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", c.class))};
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final O2.e.a<String> f28553a = O2.h.d("session_id");
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.google.firebase.sessions.SessionDatastoreImpl$firebaseSessionDataFlow$1", f = "SessionDatastore.kt", l = {76}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.q<InterfaceC1833h<? super O2.e>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f28554a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f28555b;

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super O2.e> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            e eVar = new e(3, continuation);
            eVar.f28555b = interfaceC1833h;
            return eVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f28554a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f28555b;
                O2.a aVarA = O2.f.a();
                this.f28555b = null;
                this.f28554a = 1;
                if (interfaceC1833h.emit(aVarA, this) == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements InterfaceC1832g<m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1850z f28556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ u f28557b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1833h f28558a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ u f28559b;

            /* JADX INFO: renamed from: Zg.u$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.google.firebase.sessions.SessionDatastoreImpl$special$$inlined$map$1$2", f = "SessionDatastore.kt", l = {BR.isExplicit}, m = "emit")
            public static final class C0325a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f28560a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f28561b;

                public C0325a(Continuation continuation) {
                    super(continuation);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    this.f28560a = obj;
                    this.f28561b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC1833h interfaceC1833h, u uVar) {
                this.f28558a = interfaceC1833h;
                this.f28559b = uVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                C0325a c0325a;
                if (continuation instanceof C0325a) {
                    c0325a = (C0325a) continuation;
                    int i10 = c0325a.f28561b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0325a.f28561b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0325a = new C0325a(continuation);
                    }
                } else {
                    c0325a = new C0325a(continuation);
                }
                Object obj2 = c0325a.f28560a;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i11 = c0325a.f28561b;
                if (i11 == 0) {
                    p020ai.r.b(obj2);
                    c cVar = u.f28542e;
                    this.f28559b.getClass();
                    m mVar = new m((String) ((O2.e) obj).c(d.f28553a));
                    c0325a.f28561b = 1;
                    if (this.f28558a.emit(mVar, c0325a) == aVar) {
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

        public f(C1850z c1850z, u uVar) {
            this.f28556a = c1850z;
            this.f28557b = uVar;
        }

        @Override // Qj.InterfaceC1832g
        public final Object collect(InterfaceC1833h<? super m> interfaceC1833h, Continuation continuation) {
            Object objCollect = this.f28556a.collect(new a(interfaceC1833h, this.f28557b), continuation);
            return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.google.firebase.sessions.SessionDatastoreImpl$updateSessionId$1", f = "SessionDatastore.kt", l = {89}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f28563a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f28565c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.google.firebase.sessions.SessionDatastoreImpl$updateSessionId$1$1", f = "SessionDatastore.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<O2.a, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f28566a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f28567b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f28567b = str;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f28567b, continuation);
                aVar.f28566a = obj;
                return aVar;
            }

            @Override // p308oi.p
            public final Object invoke(O2.a aVar, Continuation<? super Unit> continuation) {
                return ((a) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                O2.a aVar2 = (O2.a) this.f28566a;
                O2.e.a<String> aVar3 = d.f28553a;
                aVar2.h(d.f28553a, this.f28567b);
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f28565c = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return u.this.new g(this.f28565c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f28563a;
            try {
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    c cVar = u.f28542e;
                    Context context = u.this.f28544a;
                    cVar.getClass();
                    InterfaceC1581i interfaceC1581i = (InterfaceC1581i) u.f28543f.a(context, c.f28552a[0]);
                    a aVar2 = new a(this.f28565c, null);
                    this.f28563a = 1;
                    if (O2.j.f(interfaceC1581i, aVar2, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
            } catch (IOException e10) {
                e10.toString();
            }
            return Unit.f62964a;
        }
    }

    public u(Context context, p108ei.e eVar) {
        kotlin.jvm.internal.l.g(context, "context");
        this.f28544a = context;
        this.f28545b = eVar;
        this.f28546c = new AtomicReference<>();
        f28542e.getClass();
        this.f28547d = new f(new C1850z(((InterfaceC1581i) f28543f.a(context, c.f28552a[0])).getData(), new e(3, null)), this);
        C1699g.c(Nj.H.a(eVar), null, null, new a(null), 3);
    }

    @Override // Zg.t
    public final String a() {
        m mVar = this.f28546c.get();
        if (mVar != null) {
            return mVar.f28528a;
        }
        return null;
    }

    @Override // Zg.t
    public final void b(String sessionId) {
        kotlin.jvm.internal.l.g(sessionId, "sessionId");
        C1699g.c(Nj.H.a(this.f28545b), null, null, new g(sessionId, null), 3);
    }
}
