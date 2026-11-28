package Z2;

import Uj.C2505d;
import android.content.BroadcastReceiver;
import android.util.Log;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.CoroutineBroadcastReceiverKt$goAsync$2", f = "CoroutineBroadcastReceiver.kt", l = {54}, m = "invokeSuspend", v = 1)
public final class J extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2505d f27651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BroadcastReceiver.PendingResult f27652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f27653d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.appwidget.CoroutineBroadcastReceiverKt$goAsync$2$1", f = "CoroutineBroadcastReceiver.kt", l = {54}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f27654a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f27655b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f27656c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(p308oi.p<? super Nj.G, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f27656c = (p150gi.i) pVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f27656c, continuation);
            aVar.f27655b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f27654a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Nj.G g10 = (Nj.G) this.f27655b;
                this.f27654a = 1;
                if (this.f27656c.invoke(g10, this) == aVar) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public J(C2505d c2505d, BroadcastReceiver.PendingResult pendingResult, p308oi.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f27651b = c2505d;
        this.f27652c = pendingResult;
        this.f27653d = (p150gi.i) pVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [gi.i, oi.p] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new J(this.f27651b, this.f27652c, this.f27653d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((J) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f27650a;
        C2505d c2505d = this.f27651b;
        BroadcastReceiver.PendingResult pendingResult = this.f27652c;
        try {
            try {
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    a aVar2 = new a(this.f27653d, null);
                    this.f27650a = 1;
                    if (Nj.H.e(aVar2, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                try {
                    if ((th2 instanceof CancellationException) && th2.getCause() == null) {
                        Unit unit2 = Unit.f62964a;
                    } else {
                        Nj.K.c(Log.e("GlanceAppWidget", "BroadcastReceiver execution failed", th2));
                    }
                } catch (Throwable th3) {
                    Nj.H.d(c2505d, null);
                    throw th3;
                }
            }
            Nj.H.d(c2505d, null);
            try {
                pendingResult.finish();
            } catch (IllegalStateException unused) {
            }
            return Unit.f62964a;
        } catch (Throwable th4) {
            try {
                pendingResult.finish();
            } catch (IllegalStateException unused2) {
            }
            throw th4;
        }
    }
}
