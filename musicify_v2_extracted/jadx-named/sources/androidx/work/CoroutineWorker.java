package androidx.work;

import ai.C8541r;
import ai.InterfaceC8527d;
import android.content.Context;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p258M5.C3632k;
import p258M5.C3638q;
import p292Nj.AbstractC4044C;
import p292Nj.C4087Y;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p533Zf.InterfaceFutureC8297q;
import p625ei.InterfaceC18310e;
import p731k8.C19754V;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001:\u0001\"B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\tH¦@¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u000f\u0010\rJ\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0004\b\u0018\u0010\u000bJ\r\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR \u0010\u001d\u001a\u00020\u001c8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b!\u0010\u001a\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, m26487d2 = {"Landroidx/work/CoroutineWorker;", "Landroidx/work/c;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "LZf/q;", "Landroidx/work/c$a;", "startWork", "()LZf/q;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LM5/k;", "getForegroundInfo", "Landroidx/work/b;", "data", "", "setProgress", "(Landroidx/work/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foregroundInfo", "setForeground", "(LM5/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getForegroundInfoAsync", "onStopped", "()V", "Landroidx/work/WorkerParameters;", "LNj/C;", "coroutineContext", "LNj/C;", "getCoroutineContext", "()LNj/C;", "getCoroutineContext$annotations", CarrierLinkQueryParameters.ADAM_ID, "work-runtime_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class CoroutineWorker extends AbstractC9554c {
    private final AbstractC4044C coroutineContext;
    private final WorkerParameters params;

    /* JADX INFO: renamed from: androidx.work.CoroutineWorker$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C9548a extends AbstractC4044C {

        /* JADX INFO: renamed from: b */
        public static final C9548a f34550b = new C9548a();

        /* JADX INFO: renamed from: c */
        public static final C7858c f34551c = C4087Y.f13770a;

        @Override // p292Nj.AbstractC4044C
        /* JADX INFO: renamed from: c0 */
        public final void mo6124c0(InterfaceC18310e context, Runnable block) {
            C19981l.m26525g(context, "context");
            C19981l.m26525g(block, "block");
            f34551c.mo6124c0(context, block);
        }

        @Override // p292Nj.AbstractC4044C
        /* JADX INFO: renamed from: o0 */
        public final boolean mo6126o0(InterfaceC18310e context) {
            C19981l.m26525g(context, "context");
            f34551c.getClass();
            return !false;
        }
    }

    /* JADX INFO: renamed from: androidx.work.CoroutineWorker$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.work.CoroutineWorker$getForegroundInfoAsync$1", m24904f = "CoroutineWorker.kt", m24905l = {121}, m24906m = "invokeSuspend")
    public static final class C9549b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C3632k>, Object> {

        /* JADX INFO: renamed from: a */
        public int f34552a;

        public C9549b(Continuation<? super C9549b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CoroutineWorker.this.new C9549b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C3632k> continuation) {
            return ((C9549b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f34552a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            this.f34552a = 1;
            Object foregroundInfo = CoroutineWorker.this.getForegroundInfo(this);
            return foregroundInfo == enumC18475a ? enumC18475a : foregroundInfo;
        }
    }

    /* JADX INFO: renamed from: androidx.work.CoroutineWorker$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.work.CoroutineWorker$startWork$1", m24904f = "CoroutineWorker.kt", m24905l = {67}, m24906m = "invokeSuspend")
    public static final class C9550c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super AbstractC9554c.a>, Object> {

        /* JADX INFO: renamed from: a */
        public int f34554a;

        public C9550c(Continuation<? super C9550c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CoroutineWorker.this.new C9550c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super AbstractC9554c.a> continuation) {
            return ((C9550c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f34554a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            this.f34554a = 1;
            Object objDoWork = CoroutineWorker.this.doWork(this);
            return objDoWork == enumC18475a ? enumC18475a : objDoWork;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context appContext, WorkerParameters params) {
        super(appContext, params);
        C19981l.m26525g(appContext, "appContext");
        C19981l.m26525g(params, "params");
        this.params = params;
        this.coroutineContext = C9548a.f34550b;
    }

    public static /* synthetic */ Object getForegroundInfo$suspendImpl(CoroutineWorker coroutineWorker, Continuation<? super C3632k> continuation) {
        throw new IllegalStateException("Not implemented");
    }

    public abstract Object doWork(Continuation<? super AbstractC9554c.a> continuation);

    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public AbstractC4044C getF31859d() {
        return this.coroutineContext;
    }

    public Object getForegroundInfo(Continuation<? super C3632k> continuation) {
        return getForegroundInfo$suspendImpl(this, continuation);
    }

    @Override // androidx.work.AbstractC9554c
    public final InterfaceFutureC8297q<C3632k> getForegroundInfoAsync() {
        return C3638q.m5642b(getF31859d().plus(C4130u0.m6259c()), new C9549b(null));
    }

    @Override // androidx.work.AbstractC9554c
    public final void onStopped() {
        super.onStopped();
    }

    public final Object setForeground(C3632k c3632k, Continuation<? super Unit> continuation) throws Throwable {
        InterfaceFutureC8297q<Void> foregroundAsync = setForegroundAsync(c3632k);
        C19981l.m26524f(foregroundAsync, "setForegroundAsync(...)");
        Object objM26289b = C19754V.m26289b(foregroundAsync, continuation);
        return objM26289b == EnumC18475a.COROUTINE_SUSPENDED ? objM26289b : Unit.f64582a;
    }

    public final Object setProgress(C9553b c9553b, Continuation<? super Unit> continuation) throws Throwable {
        InterfaceFutureC8297q<Void> progressAsync = setProgressAsync(c9553b);
        C19981l.m26524f(progressAsync, "setProgressAsync(...)");
        Object objM26289b = C19754V.m26289b(progressAsync, continuation);
        return objM26289b == EnumC18475a.COROUTINE_SUSPENDED ? objM26289b : Unit.f64582a;
    }

    @Override // androidx.work.AbstractC9554c
    public final InterfaceFutureC8297q<AbstractC9554c.a> startWork() {
        AbstractC4044C coroutineContext = !C19981l.m26521c(getF31859d(), C9548a.f34550b) ? getF31859d() : this.params.f34562g;
        C19981l.m26522d(coroutineContext);
        return C3638q.m5642b(coroutineContext.plus(C4130u0.m6259c()), new C9550c(null));
    }

    @InterfaceC8527d
    public static /* synthetic */ void getCoroutineContext$annotations() {
    }
}
