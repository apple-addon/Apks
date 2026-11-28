package T4;

/* JADX INFO: renamed from: T4.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.CachedPagingDataKt$cachedIn$2", f = "CachedPagingData.kt", l = {104}, m = "invokeSuspend")
public final class C2359i extends p150gi.i implements p308oi.q<T4.G<java.lang.Object>, T4.G<java.lang.Object>, kotlin.coroutines.Continuation<? super T4.G<java.lang.Object>>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ T4.G f20999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ T4.G f21000c;

    @Override // p308oi.q
    public final java.lang.Object invoke(T4.G<java.lang.Object> r2, T4.G<java.lang.Object> r3, kotlin.coroutines.Continuation<? super T4.G<java.lang.Object>> r4) {
            r1 = this;
            T4.G r2 = (T4.G) r2
            T4.G r3 = (T4.G) r3
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            T4.i r1 = new T4.i
            r0 = 3
            r1.<init>(r0, r4)
            r1.f20999b = r2
            r1.f21000c = r3
            kotlin.Unit r2 = kotlin.Unit.f62964a
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f20998a
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            T4.G r3 = r3.f20999b
            p020ai.r.b(r4)
            return r3
        Lf:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L17:
            p020ai.r.b(r4)
            T4.G r4 = r3.f20999b
            T4.G r1 = r3.f21000c
            r3.f20999b = r1
            r3.f20998a = r2
            androidx.paging.e<T> r3 = r4.f20850b
            Nj.J0 r3 = r3.f32713d
            r4 = 0
            r3.a(r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            if (r3 != r0) goto L2f
            return r0
        L2f:
            return r1
    }
}
