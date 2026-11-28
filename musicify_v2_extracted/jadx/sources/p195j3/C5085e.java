package p195j3;

import Nj.G;
import android.content.Context;
import androidx.glance.session.SessionWorker;
import com.apple.android.music.profiles.E;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: j3.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.glance.session.IdleEventBroadcastReceiverKt$observeIdleEvents$2", f = "IdleEventBroadcastReceiver.kt", l = {81}, m = "invokeSuspend", v = 1)
public final class C5085e extends i implements p<G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f60052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f60053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SessionWorker.d.b f60054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SessionWorker.d.a f60055e;

    /* JADX INFO: renamed from: j3.e$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.glance.session.IdleEventBroadcastReceiverKt$observeIdleEvents$2$idleReceiver$1$1", f = "IdleEventBroadcastReceiver.kt", l = {77}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ SessionWorker.d.a f60057b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SessionWorker.d.a aVar, Continuation continuation) {
            super(2, continuation);
            this.f60057b = aVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f60057b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f60056a;
            if (i10 == 0) {
                r.b(obj);
                this.f60056a = 1;
                if (this.f60057b.invoke(this) == aVar) {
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
    public C5085e(Context context, SessionWorker.d.b bVar, SessionWorker.d.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f60053c = context;
        this.f60054d = bVar;
        this.f60055e = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5085e c5085e = new C5085e(this.f60053c, this.f60054d, this.f60055e, continuation);
        c5085e.f60052b = obj;
        return c5085e;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<Object> continuation) {
        return ((C5085e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C5084d c5084d;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f60051a;
        Context context = this.f60053c;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5084d = (C5084d) this.f60052b;
            try {
                r.b(obj);
                context.unregisterReceiver(c5084d);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                context.unregisterReceiver(c5084d);
                throw th;
            }
        }
        r.b(obj);
        C5084d c5084d2 = new C5084d(new E((G) this.f60052b, 1, this.f60055e));
        context.registerReceiver(c5084d2, C5084d.f60049c);
        try {
            c5084d2.a(context);
            SessionWorker.d.b bVar = this.f60054d;
            this.f60052b = c5084d2;
            this.f60051a = 1;
            obj = bVar.invoke(this);
            if (obj == aVar) {
                return aVar;
            }
            c5084d = c5084d2;
            context.unregisterReceiver(c5084d);
            return obj;
        } catch (Throwable th3) {
            th = th3;
            c5084d = c5084d2;
            context.unregisterReceiver(c5084d);
            throw th;
        }
    }
}
