package Qb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.subscription.SubscriptionCoordinator$cancelSubscription$2", f = "SubscriptionCoordinator.kt", l = {306}, m = "invokeSuspend")
public final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Object>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f15803b;

    public b(java.lang.String r1, kotlin.coroutines.Continuation<? super Qb.b> r2) {
            r0 = this;
            r0.f15803b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            Qb.b r1 = new Qb.b
            java.lang.String r0 = r0.f15803b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Object> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Qb.b r0 = (Qb.b) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f15802a
            java.lang.String r2 = r6.f15803b
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 != r3) goto L11
            p020ai.r.b(r7)     // Catch: java.lang.NumberFormatException -> Lf
            return r7
        Lf:
            r6 = move-exception
            goto L2d
        L11:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L19:
            p020ai.r.b(r7)
            D1.v.e()     // Catch: java.lang.NumberFormatException -> Lf
            long r4 = java.lang.Long.parseLong(r2)     // Catch: java.lang.NumberFormatException -> Lf
            r6.f15802a = r3     // Catch: java.lang.NumberFormatException -> Lf
            java.lang.Object r6 = Hb.v.b(r4, r6)     // Catch: java.lang.NumberFormatException -> Lf
            if (r6 != r0) goto L2c
            return r0
        L2c:
            return r6
        L2d:
            java.lang.String r7 = Qb.a.f15782b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cancel subscription - string "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r1 = " cannot be converted to long"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            int r6 = android.util.Log.w(r7, r0, r6)
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r6)
            return r7
    }
}
