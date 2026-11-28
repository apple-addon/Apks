package Qb;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.subscription.SubscriptionCoordinator$refreshFairplaySubscriptionStatus$2", f = "SubscriptionCoordinator.kt", l = {566, 574}, m = "invokeSuspend")
public final class e extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15809a;

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new e(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007f, code lost:
    
        if (r10.getSubscriptionStatus(r9) == r0) goto L27;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f15809a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L11
            p020ai.r.b(r10)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            goto L82
        L11:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L19:
            p020ai.r.b(r10)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            goto L3c
        L1d:
            p020ai.r.b(r10)
            Qb.a r10 = Qb.a.f15781a
            r10.getClass()
            com.apple.android.music.model.subscription.MusicStatus r10 = p202ja.a1.i()
            com.apple.android.music.model.subscription.MusicStatus r1 = com.apple.android.music.model.subscription.MusicStatus.ENABLED
            if (r10 != r1) goto La8
            lb.b r10 = D1.v.e()     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            r9.f15809a = r3     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            r1 = 0
            r3 = 3
            java.lang.Object r10 = p243lb.b.b(r10, r1, r9, r3)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            if (r10 != r0) goto L3c
            goto L81
        L3c:
            com.apple.android.music.storeapi.model.Bag r10 = (com.apple.android.music.storeapi.model.Bag) r10     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            java.lang.String r1 = "subscription-status-refresh-interval-in-seconds"
            r3 = 0
            int r10 = r10.intFromKey(r1, r3)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            long r3 = (long) r10     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r5
            ja.a1 r10 = p202ja.a1.f60659a     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            r10.getClass()     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            Qj.y0 r10 = p202ja.a1.f60657H     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            java.lang.Object r10 = r10.getValue()     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            O2.e r10 = (O2.e) r10     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            if (r10 == 0) goto L67
            O2.e$a<java.lang.Long> r1 = p202ja.a1.f60651B     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            java.lang.Object r10 = r10.c(r1)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            java.lang.Long r10 = (java.lang.Long) r10     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            if (r10 == 0) goto L67
            long r5 = r10.longValue()     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            goto L69
        L67:
            r5 = 0
        L69:
            Qb.a r10 = Qb.a.f15781a     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            long r7 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            long r7 = r7 - r5
            int r10 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r10 < 0) goto La8
            com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor r10 = new com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            r10.<init>()     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            r9.f15809a = r2     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            java.lang.Object r9 = r10.getSubscriptionStatus(r9)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            if (r9 != r0) goto L82
        L81:
            return r0
        L82:
            ja.a1 r9 = p202ja.a1.f60659a     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            r9.getClass()     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            ja.E0 r9 = p202ja.a1.j()     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            java.lang.Long r10 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            O2.e$a<java.lang.Long> r0 = p202ja.a1.f60651B     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            r9.h(r0, r10)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La6
            goto La8
        L99:
            r9 = move-exception
            java.lang.String r10 = Qb.a.f15782b
            java.lang.String r0 = "refreshSubscription failed"
            int r9 = android.util.Log.e(r10, r0, r9)
            Nj.K.c(r9)
            goto La8
        La6:
            r9 = move-exception
            throw r9
        La8:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: Qb.e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
