package androidx.glance.session;

import N5.Y;
import Nj.C;
import Nj.G;
import Nj.H;
import Uj.q;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.apple.android.music.playback.BR;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p020ai.r;
import p150gi.i;
import p195j3.AbstractC5090j;
import p195j3.C5085e;
import p195j3.F;
import p195j3.InterfaceC5091k;
import p195j3.s;
import p195j3.t;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/glance/session/SessionWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "Lj3/k;", "sessionManager", "Lj3/F;", "timeouts", "LNj/C;", "coroutineContext", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lj3/k;Lj3/F;LNj/C;)V", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "glance"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SessionWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WorkerParameters f31391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC5091k f31392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F f31393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C f31394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f31395e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.session.SessionWorker", f = "SessionWorker.kt", l = {103, 124, BR.hasCollab, BR.fullName, BR.hasCollab, BR.hasCollab}, m = "doWork", v = 1)
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f31397b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f31398c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f31400e;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f31398c = obj;
            this.f31400e |= Integer.MIN_VALUE;
            return SessionWorker.this.doWork(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.session.SessionWorker$doWork$2", f = "SessionWorker.kt", l = {BR.fullName}, m = "invokeSuspend", v = 1)
    public static final class b extends i implements p<t, Continuation<? super AbstractC5090j>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f31402b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AbstractC5090j f31403c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC5090j abstractC5090j, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f31403c = abstractC5090j;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f31403c, continuation);
            bVar.f31402b = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(t tVar, Continuation<? super AbstractC5090j> continuation) {
            return ((b) create(tVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f31401a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            t tVar = (t) this.f31402b;
            this.f31401a = 1;
            Object objB = tVar.b(this.f31403c, this);
            return objB == aVar ? aVar : objB;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.session.SessionWorker$doWork$3", f = "SessionWorker.kt", l = {BR.hasNext}, m = "invokeSuspend", v = 1)
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31404a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AbstractC5090j f31406c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.glance.session.SessionWorker$doWork$3$1", f = "SessionWorker.kt", l = {BR.hasNext}, m = "invokeSuspend", v = 1)
        public static final class a extends i implements p<t, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f31407a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ Object f31408b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ AbstractC5090j f31409c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC5090j abstractC5090j, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f31409c = abstractC5090j;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f31409c, continuation);
                aVar.f31408b = obj;
                return aVar;
            }

            @Override // p308oi.p
            public final Object invoke(t tVar, Continuation<? super Unit> continuation) {
                return ((a) create(tVar, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f31407a;
                if (i10 == 0) {
                    r.b(obj);
                    t tVar = (t) this.f31408b;
                    AbstractC5090j abstractC5090j = this.f31409c;
                    this.f31407a = 1;
                    if (tVar.a(abstractC5090j.f60082a) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC5090j abstractC5090j, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f31406c = abstractC5090j;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SessionWorker.this.new c(this.f31406c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f31404a;
            if (i10 == 0) {
                r.b(obj);
                SessionWorker sessionWorker = SessionWorker.this;
                a aVar2 = new a(this.f31406c, null);
                this.f31404a = 1;
                if (sessionWorker.f31392b.a(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.session.SessionWorker$doWork$result$1", f = "SessionWorker.kt", l = {125}, m = "invokeSuspend", v = 1)
    public static final class d extends i implements p<p195j3.G, Continuation<? super androidx.work.c.a>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f31411b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ AbstractC5090j f31413d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.glance.session.SessionWorker$doWork$result$1$1", f = "SessionWorker.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class a extends i implements l<Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p195j3.G f31414a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ SessionWorker f31415b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(p195j3.G g10, SessionWorker sessionWorker, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f31414a = g10;
                this.f31415b = sessionWorker;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new a(this.f31414a, this.f31415b, continuation);
            }

            @Override // p308oi.l
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((a) create(continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                r.b(obj);
                this.f31414a.n(this.f31415b.f31393c.f60012c);
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.glance.session.SessionWorker$doWork$result$1$2", f = "SessionWorker.kt", l = {BR.errorMode}, m = "invokeSuspend", v = 1)
        public static final class b extends i implements l<Continuation<? super androidx.work.c.a>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f31416a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p195j3.G f31417b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ SessionWorker f31418c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ AbstractC5090j f31419d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(p195j3.G g10, SessionWorker sessionWorker, AbstractC5090j abstractC5090j, Continuation<? super b> continuation) {
                super(1, continuation);
                this.f31417b = g10;
                this.f31418c = sessionWorker;
                this.f31419d = abstractC5090j;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new b(this.f31417b, this.f31418c, this.f31419d, continuation);
            }

            @Override // p308oi.l
            public final Object invoke(Continuation<? super androidx.work.c.a> continuation) {
                return ((b) create(continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f31416a;
                if (i10 == 0) {
                    r.b(obj);
                    SessionWorker sessionWorker = this.f31418c;
                    Context applicationContext = sessionWorker.getApplicationContext();
                    Y y10 = new Y(sessionWorker, 6);
                    this.f31416a = 1;
                    if (p195j3.C.a(this.f31417b, applicationContext, this.f31419d, sessionWorker.f31393c, y10, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return new androidx.work.c.a.C0409c();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC5090j abstractC5090j, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f31413d = abstractC5090j;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = SessionWorker.this.new d(this.f31413d, continuation);
            dVar.f31411b = obj;
            return dVar;
        }

        @Override // p308oi.p
        public final Object invoke(p195j3.G g10, Continuation<? super androidx.work.c.a> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f31410a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            p195j3.G g10 = (p195j3.G) this.f31411b;
            SessionWorker sessionWorker = SessionWorker.this;
            Context applicationContext = sessionWorker.getApplicationContext();
            a aVar2 = new a(g10, sessionWorker, null);
            b bVar = new b(g10, sessionWorker, this.f31413d, null);
            this.f31410a = 1;
            Object objE = H.e(new C5085e(applicationContext, bVar, aVar2, null), this);
            return objE == aVar ? aVar : objE;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.session.SessionWorker$doWork$session$1", f = "SessionWorker.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class e extends i implements p<t, Continuation<? super AbstractC5090j>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f31420a;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = SessionWorker.this.new e(continuation);
            eVar.f31420a = obj;
            return eVar;
        }

        @Override // p308oi.p
        public final Object invoke(t tVar, Continuation<? super AbstractC5090j> continuation) {
            return ((e) create(tVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            return ((t) this.f31420a).d(SessionWorker.this.f31395e);
        }
    }

    public SessionWorker(Context context, WorkerParameters workerParameters, InterfaceC5091k interfaceC5091k, F f10, C c10) {
        super(context, workerParameters);
        this.f31391a = workerParameters;
        this.f31392b = interfaceC5091k;
        this.f31393c = f10;
        this.f31394d = c10;
        androidx.work.b inputData = getInputData();
        interfaceC5091k.getClass();
        inputData.getClass();
        Object obj = inputData.f34063a.get("KEY");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            throw new IllegalStateException("SessionWorker must be started with a key");
        }
        this.f31395e = str;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00df A[Catch: all -> 0x004b, TRY_ENTER, TryCatch #0 {all -> 0x004b, blocks: (B:41:0x00a9, B:44:0x00c0, B:52:0x00df, B:55:0x00f2, B:15:0x0046, B:22:0x005c), top: B:71:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f2 A[Catch: all -> 0x004b, PHI: r2 r6 r10
      0x00f2: PHI (r2v9 int) = (r2v7 int), (r2v10 int) binds: [B:15:0x0046, B:53:0x00ef] A[DONT_GENERATE, DONT_INLINE]
      0x00f2: PHI (r6v6 j3.j) = (r6v4 j3.j), (r6v9 j3.j) binds: [B:15:0x0046, B:53:0x00ef] A[DONT_GENERATE, DONT_INLINE]
      0x00f2: PHI (r10v12 java.lang.Object) = (r10v1 java.lang.Object), (r10v17 java.lang.Object) binds: [B:15:0x0046, B:53:0x00ef] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x004b, blocks: (B:41:0x00a9, B:44:0x00c0, B:52:0x00df, B:55:0x00f2, B:15:0x0046, B:22:0x005c), top: B:71:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0073, code lost:
    
        if (r10 == r1) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (Nj.C1699g.f(r7, r8, r0) == r1) goto L65;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00a2 -> B:38:0x00a3). Please report as a decompilation issue!!! */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doWork(kotlin.coroutines.Continuation<? super androidx.work.c.a> r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.glance.session.SessionWorker.doWork(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.work.CoroutineWorker
    public final C getCoroutineContext() {
        return this.f31394d;
    }

    public SessionWorker(Context context, WorkerParameters workerParameters) {
        this(context, workerParameters, s.f60111a, null, null, 24, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SessionWorker(Context context, WorkerParameters workerParameters, InterfaceC5091k interfaceC5091k, F f10, C c10, int i10, C5263g c5263g) {
        InterfaceC5091k interfaceC5091k2 = (i10 & 4) != 0 ? s.f60111a : interfaceC5091k;
        F f11 = (i10 & 8) != 0 ? new F() : f10;
        if ((i10 & 16) != 0) {
            Xj.c cVar = Nj.Y.f13596a;
            c10 = q.f22955a;
        }
        this(context, workerParameters, interfaceC5091k2, f11, c10);
    }
}
