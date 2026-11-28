package androidx.work;

import M5.k;
import Nj.C;
import Nj.C1727u0;
import Nj.G;
import Nj.Y;
import Zf.q;
import android.content.Context;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p020ai.r;
import p108ei.e;
import p150gi.i;
import p221k8.V;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001:\u0001\"B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\tH¦@¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u000f\u0010\rJ\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0004\b\u0018\u0010\u000bJ\r\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR \u0010\u001d\u001a\u00020\u001c8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b!\u0010\u001a\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Landroidx/work/CoroutineWorker;", "Landroidx/work/c;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "LZf/q;", "Landroidx/work/c$a;", "startWork", "()LZf/q;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LM5/k;", "getForegroundInfo", "Landroidx/work/b;", "data", "", "setProgress", "(Landroidx/work/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foregroundInfo", "setForeground", "(LM5/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getForegroundInfoAsync", "onStopped", "()V", "Landroidx/work/WorkerParameters;", "LNj/C;", "coroutineContext", "LNj/C;", "getCoroutineContext", "()LNj/C;", "getCoroutineContext$annotations", CarrierLinkQueryParameters.ADAM_ID, "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class CoroutineWorker extends androidx.work.c {
    private final C coroutineContext;
    private final WorkerParameters params;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends C {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f34030b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Xj.c f34031c = Y.f13596a;

        @Override // Nj.C
        public final void c0(e context, Runnable block) {
            l.g(context, "context");
            l.g(block, "block");
            f34031c.c0(context, block);
        }

        @Override // Nj.C
        public final boolean o0(e context) {
            l.g(context, "context");
            f34031c.getClass();
            return !false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.work.CoroutineWorker$getForegroundInfoAsync$1", f = "CoroutineWorker.kt", l = {121}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super k>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34032a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CoroutineWorker.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super k> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f34032a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            this.f34032a = 1;
            Object foregroundInfo = CoroutineWorker.this.getForegroundInfo(this);
            return foregroundInfo == aVar ? aVar : foregroundInfo;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.work.CoroutineWorker$startWork$1", f = "CoroutineWorker.kt", l = {67}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super androidx.work.c.a>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34034a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CoroutineWorker.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super androidx.work.c.a> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f34034a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            this.f34034a = 1;
            Object objDoWork = CoroutineWorker.this.doWork(this);
            return objDoWork == aVar ? aVar : objDoWork;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context appContext, WorkerParameters params) {
        super(appContext, params);
        l.g(appContext, "appContext");
        l.g(params, "params");
        this.params = params;
        this.coroutineContext = a.f34030b;
    }

    public static /* synthetic */ Object getForegroundInfo$suspendImpl(CoroutineWorker coroutineWorker, Continuation<? super k> continuation) {
        throw new IllegalStateException("Not implemented");
    }

    public abstract Object doWork(Continuation<? super androidx.work.c.a> continuation);

    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public C getF31394d() {
        return this.coroutineContext;
    }

    public Object getForegroundInfo(Continuation<? super k> continuation) {
        return getForegroundInfo$suspendImpl(this, continuation);
    }

    @Override // androidx.work.c
    public final q<k> getForegroundInfoAsync() {
        return M5.q.b(getF31394d().plus(C1727u0.c()), new b(null));
    }

    @Override // androidx.work.c
    public final void onStopped() {
        super.onStopped();
    }

    public final Object setForeground(k kVar, Continuation<? super Unit> continuation) throws Throwable {
        q<Void> foregroundAsync = setForegroundAsync(kVar);
        l.f(foregroundAsync, "setForegroundAsync(...)");
        Object objB = V.b(foregroundAsync, continuation);
        return objB == p129fi.a.COROUTINE_SUSPENDED ? objB : Unit.f62964a;
    }

    public final Object setProgress(androidx.work.b bVar, Continuation<? super Unit> continuation) throws Throwable {
        q<Void> progressAsync = setProgressAsync(bVar);
        l.f(progressAsync, "setProgressAsync(...)");
        Object objB = V.b(progressAsync, continuation);
        return objB == p129fi.a.COROUTINE_SUSPENDED ? objB : Unit.f62964a;
    }

    @Override // androidx.work.c
    public final q<androidx.work.c.a> startWork() {
        C coroutineContext = !l.c(getF31394d(), a.f34030b) ? getF31394d() : this.params.f34042g;
        l.d(coroutineContext);
        return M5.q.b(coroutineContext.plus(C1727u0.c()), new c(null));
    }

    @InterfaceC2824d
    public static /* synthetic */ void getCoroutineContext$annotations() {
    }
}
