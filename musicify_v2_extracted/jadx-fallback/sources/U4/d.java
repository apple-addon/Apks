package U4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.compose.LazyPagingItems$collectPagingData$2", f = "LazyPagingItems.kt", l = {179}, m = "invokeSuspend")
public final class d extends p150gi.i implements p308oi.p<androidx.paging.W<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f22062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U4.e<java.lang.Object> f22063c;

    public d(U4.e<java.lang.Object> r1, kotlin.coroutines.Continuation<? super U4.d> r2) {
            r0 = this;
            r0.f22063c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            U4.d r0 = new U4.d
            U4.e<java.lang.Object> r1 = r1.f22063c
            r0.<init>(r1, r3)
            r0.f22062b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(androidx.paging.W<java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            androidx.paging.W r1 = (androidx.paging.W) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            U4.d r0 = (U4.d) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f22061a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L3a
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            java.lang.Object r5 = r4.f22062b
            androidx.paging.W r5 = (androidx.paging.W) r5
            U4.e<java.lang.Object> r1 = r4.f22063c
            U4.e$a r1 = r1.f22066c
            r4.f22061a = r2
            r1.getClass()
            androidx.paging.a0 r2 = new androidx.paging.a0
            r3 = 0
            r2.<init>(r1, r5, r3)
            r5 = 0
            T4.r0 r1 = r1.f32664g
            java.lang.Object r4 = r1.a(r5, r2, r4)
            if (r4 != r0) goto L35
            goto L37
        L35:
            kotlin.Unit r4 = kotlin.Unit.f62964a
        L37:
            if (r4 != r0) goto L3a
            return r0
        L3a:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
