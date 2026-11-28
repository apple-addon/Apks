package p201j9;

import Nj.C1699g;
import Nj.C1706j0;
import Nj.G;
import Nj.H;
import Nj.S0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f60359c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f60360a = Thread.getDefaultUncaughtExceptionHandler();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1706j0 f60361b;

    /* JADX INFO: renamed from: j9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0720a {
        public static void a() {
            R6.b.m("AppleMusicApplicationCrash", "installHandler");
            if (Thread.getDefaultUncaughtExceptionHandler() instanceof a) {
                return;
            }
            R6.b.m("AppleMusicApplicationCrash", "installHandler - safe");
            Thread.setDefaultUncaughtExceptionHandler(new a());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.log.AppleMusicApplicationCrashHandler$uncaughtException$1", f = "AppleMusicApplicationCrashHandler.kt", l = {33}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60362a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Thread f60364c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Throwable f60365d;

        /* JADX INFO: renamed from: j9.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "com.apple.android.music.log.AppleMusicApplicationCrashHandler$uncaughtException$1$1", f = "AppleMusicApplicationCrashHandler.kt", l = {36, 49}, m = "invokeSuspend")
        public static final class C0721a extends i implements p<G, Continuation<? super Integer>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f60366a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Throwable f60367b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0721a(Throwable th2, Continuation<? super C0721a> continuation) {
                super(2, continuation);
                this.f60367b = th2;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0721a(this.f60367b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Integer> continuation) {
                return ((C0721a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:23:0x0084, code lost:
            
                if (r8 == r0) goto L24;
             */
            @Override // p150gi.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    r8 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r8.f60366a
                    r2 = 0
                    r3 = 2
                    java.lang.String r4 = "a"
                    r5 = 1
                    if (r1 == 0) goto L20
                    if (r1 == r5) goto L1c
                    if (r1 != r3) goto L14
                    p020ai.r.b(r9)
                    goto L87
                L14:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L1c:
                    p020ai.r.b(r9)
                    goto L37
                L20:
                    p020ai.r.b(r9)
                    ja.c r9 = p202ja.C5107c.f60731a
                    r8.f60366a = r5
                    r9.getClass()
                    ja.E0 r9 = p202ja.C5107c.f()
                    O2.e$a<java.lang.Boolean> r1 = p202ja.C5107c.f60714J
                    java.lang.Object r9 = r9.f(r1, r8)
                    if (r9 != r0) goto L37
                    goto L86
                L37:
                    java.lang.Boolean r9 = (java.lang.Boolean) r9
                    if (r9 == 0) goto L40
                    boolean r9 = r9.booleanValue()
                    goto L41
                L40:
                    r9 = r5
                L41:
                    if (r9 == 0) goto L65
                    R6.b.f16947d = r5
                    java.lang.Throwable r9 = r8.f60367b
                    java.lang.String r1 = r9.toString()
                    java.lang.String r9 = android.util.Log.getStackTraceString(r9)
                    java.lang.Object[] r9 = new java.lang.Object[]{r1, r9}
                    java.lang.Object[] r9 = java.util.Arrays.copyOf(r9, r3)
                    java.lang.String r1 = "Exception: %s\n%s"
                    java.lang.String r9 = java.lang.String.format(r1, r9)
                    R6.b.f(r4, r9, r5)
                    java.lang.String r9 = "After Saving setPendingSendLogFile"
                    R6.b.f(r4, r9, r2)
                L65:
                    ja.c r9 = p202ja.C5107c.f60731a
                    long r6 = java.lang.System.currentTimeMillis()
                    r8.f60366a = r3
                    r9.getClass()
                    ja.E0 r9 = p202ja.C5107c.f()
                    java.lang.Long r1 = new java.lang.Long
                    r1.<init>(r6)
                    O2.e$a<java.lang.Long> r3 = p202ja.C5107c.f60720P
                    java.lang.Object r8 = r9.g(r3, r1, r8)
                    if (r8 != r0) goto L82
                    goto L84
                L82:
                    kotlin.Unit r8 = kotlin.Unit.f62964a
                L84:
                    if (r8 != r0) goto L87
                L86:
                    return r0
                L87:
                    java.lang.String r8 = "After Saving setNewestCrashTime"
                    R6.b.f(r4, r8, r2)
                    com.apple.android.music.AppleMusicApplication r8 = com.apple.android.music.AppleMusicApplication.f37873Q
                    android.content.Context r8 = com.apple.android.music.AppleMusicApplication.a.a()
                    android.content.SharedPreferences r8 = android.preference.PreferenceManager.getDefaultSharedPreferences(r8)
                    android.content.SharedPreferences$Editor r8 = r8.edit()
                    java.lang.String r9 = "key_reset_http_cache_on_next_context_create"
                    r8.putBoolean(r9, r5)
                    r8.commit()
                    java.lang.String r8 = "After Saving setResetHttpCrashOnNextContextCreate"
                    int r8 = R6.b.f(r4, r8, r2)
                    java.lang.Integer r9 = new java.lang.Integer
                    r9.<init>(r8)
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: j9.a.b.C0721a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Thread thread, Throwable th2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f60364c = thread;
            this.f60365d = th2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new b(this.f60364c, this.f60365d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object objB;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f60362a;
            Thread thread = this.f60364c;
            a aVar2 = a.this;
            Throwable th2 = this.f60365d;
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = aVar2.f60360a;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    R6.b.f(CarrierLinkQueryParameters.ADAM_ID, "uncaughtException()", false);
                    C0721a c0721a = new C0721a(th2, null);
                    this.f60362a = 1;
                    objB = S0.b(5000L, c0721a, this);
                    if (objB == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                    objB = obj;
                }
                ((Number) objB).intValue();
                R6.b.f(CarrierLinkQueryParameters.ADAM_ID, "Calling UncaughtExceptionHandler.uncaughtException()", false);
                if (uncaughtExceptionHandler != null) {
                }
            } catch (Throwable th3) {
                try {
                    W6.a aVar3 = R6.b.f16945b;
                    if (aVar3 != null) {
                        aVar3.a(6, CarrierLinkQueryParameters.ADAM_ID, "Error persisting diagnostics state during crash handling", th3, false);
                    }
                } finally {
                    R6.b.f(CarrierLinkQueryParameters.ADAM_ID, "Calling UncaughtExceptionHandler.uncaughtException()", false);
                    if (uncaughtExceptionHandler != null) {
                        uncaughtExceptionHandler.uncaughtException(thread, th2);
                    }
                    R6.b.f(CarrierLinkQueryParameters.ADAM_ID, "After Saving uncaughtException", false);
                }
            }
            return Unit.f62964a;
        }
    }

    public a() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        l.f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.f60361b = new C1706j0(executorServiceNewSingleThreadExecutor);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread t9, Throwable e10) {
        l.g(t9, "t");
        l.g(e10, "e");
        C1699g.c(H.a(this.f60361b), null, null, new b(t9, e10, null), 3);
    }
}
