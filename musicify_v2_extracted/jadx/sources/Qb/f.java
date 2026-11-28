package Qb;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.subscription.SubscriptionCoordinator$retryWhenBagAvailable$1", f = "SubscriptionCoordinator.kt", l = {540, 540, 542}, m = "invokeSuspend")
public final class f extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f15811b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(boolean z10, Continuation<? super f> continuation) {
        super(2, continuation);
        this.f15811b = z10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new f(this.f15811b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0051, code lost:
    
        if (Qb.a.c(true, r1, r6) == r0) goto L23;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f15810a
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L23
            if (r1 == r4) goto L1f
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L54 java.util.concurrent.CancellationException -> L5d
            goto L5a
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1b:
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L54 java.util.concurrent.CancellationException -> L5d
            goto L44
        L1f:
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L54 java.util.concurrent.CancellationException -> L5d
            goto L39
        L23:
            p020ai.r.b(r7)
            lb.b r7 = D1.v.e()     // Catch: java.lang.Exception -> L54 java.util.concurrent.CancellationException -> L5d
            com.apple.android.music.storeapi.stores.ConfigurationStore r7 = r7.d()     // Catch: java.lang.Exception -> L54 java.util.concurrent.CancellationException -> L5d
            r6.f15810a = r4     // Catch: java.lang.Exception -> L54 java.util.concurrent.CancellationException -> L5d
            r1 = 0
            r5 = 0
            java.lang.Object r7 = com.apple.android.music.storeapi.stores.ConfigurationStore.bagConfigFlow$default(r7, r1, r6, r4, r5)     // Catch: java.lang.Exception -> L54 java.util.concurrent.CancellationException -> L5d
            if (r7 != r0) goto L39
            goto L53
        L39:
            Qj.g r7 = (Qj.InterfaceC1832g) r7     // Catch: java.lang.Exception -> L54 java.util.concurrent.CancellationException -> L5d
            r6.f15810a = r3     // Catch: java.lang.Exception -> L54 java.util.concurrent.CancellationException -> L5d
            java.lang.Object r7 = com.apple.android.music.library3.Q0.v(r7, r6)     // Catch: java.lang.Exception -> L54 java.util.concurrent.CancellationException -> L5d
            if (r7 != r0) goto L44
            goto L53
        L44:
            Qb.a r7 = Qb.a.f15781a     // Catch: java.lang.Exception -> L54 java.util.concurrent.CancellationException -> L5d
            boolean r1 = r6.f15811b     // Catch: java.lang.Exception -> L54 java.util.concurrent.CancellationException -> L5d
            r6.f15810a = r2     // Catch: java.lang.Exception -> L54 java.util.concurrent.CancellationException -> L5d
            r7.getClass()     // Catch: java.lang.Exception -> L54 java.util.concurrent.CancellationException -> L5d
            java.lang.Object r6 = Qb.a.c(r4, r1, r6)     // Catch: java.lang.Exception -> L54 java.util.concurrent.CancellationException -> L5d
            if (r6 != r0) goto L5a
        L53:
            return r0
        L54:
            r6 = move-exception
            Qb.a r7 = Qb.a.f15781a
            r6.getMessage()
        L5a:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L5d:
            r6 = move-exception
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Qb.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
