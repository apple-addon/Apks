package Oa;

import Nj.G;
import android.content.Context;
import android.widget.Toast;
import com.apple.mediaservices.amsfacade.ErrorCode;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.settings.util.AmsDebugUtils$performHeartBeatAsync$1", f = "AmsDebugUtils.kt", l = {21, 23, 34}, m = "invokeSuspend")
public final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f14882b;

    /* JADX INFO: renamed from: Oa.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings.util.AmsDebugUtils$performHeartBeatAsync$1$1", f = "AmsDebugUtils.kt", l = {}, m = "invokeSuspend")
    public static final class C0150a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f14883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ErrorCode f14884b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0150a(Context context, ErrorCode errorCode, Continuation<? super C0150a> continuation) {
            super(2, continuation);
            this.f14883a = context;
            this.f14884b = errorCode;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0150a(this.f14883a, this.f14884b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C0150a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            ErrorCode errorCode = this.f14884b;
            Toast.makeText(this.f14883a, "AMS HeartBeat: " + errorCode.getValue() + " (server=" + errorCode.getServerCode() + ")", 1).show();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings.util.AmsDebugUtils$performHeartBeatAsync$1$2", f = "AmsDebugUtils.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f14885a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Exception f14886b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, Exception exc, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f14885a = context;
            this.f14886b = exc;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f14885a, this.f14886b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            Toast.makeText(this.f14885a, "AMS HeartBeat failed: " + this.f14886b.getMessage(), 1).show();
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, Continuation<? super a> continuation) {
        super(2, continuation);
        this.f14882b = context;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a(this.f14882b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        if (Nj.C1699g.f(r1, r6, r7) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005e, code lost:
    
        if (Nj.C1699g.f(r1, r5, r7) == r0) goto L24;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f14881a
            r2 = 0
            android.content.Context r3 = r7.f14882b
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L28
            if (r1 == r6) goto L24
            if (r1 == r5) goto L1e
            if (r1 != r4) goto L16
            p020ai.r.b(r8)
            goto L61
        L16:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1e:
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            goto L61
        L22:
            r8 = move-exception
            goto L4f
        L24:
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            goto L38
        L28:
            p020ai.r.b(r8)
            com.apple.mediaservices.amsfacade.AmsApi r8 = com.apple.mediaservices.amsfacade.AmsApiKt.getAmsApi()     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            r7.f14881a = r6     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            java.lang.Object r8 = r8.performHeartBeat(r7)     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            if (r8 != r0) goto L38
            goto L60
        L38:
            com.apple.mediaservices.amsfacade.ErrorCode r8 = (com.apple.mediaservices.amsfacade.ErrorCode) r8     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            java.util.Objects.toString(r8)     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            Xj.c r1 = Nj.Y.f13596a     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            Oj.e r1 = Uj.q.f22955a     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            Oa.a$a r6 = new Oa.a$a     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            r6.<init>(r3, r8, r2)     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            r7.f14881a = r5     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            java.lang.Object r7 = Nj.C1699g.f(r1, r6, r7)     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            if (r7 != r0) goto L61
            goto L60
        L4f:
            Xj.c r1 = Nj.Y.f13596a
            Oj.e r1 = Uj.q.f22955a
            Oa.a$b r5 = new Oa.a$b
            r5.<init>(r3, r8, r2)
            r7.f14881a = r4
            java.lang.Object r7 = Nj.C1699g.f(r1, r5, r7)
            if (r7 != r0) goto L61
        L60:
            return r0
        L61:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L64:
            r7 = move-exception
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Oa.a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
