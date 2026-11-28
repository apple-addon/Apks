package T4;

/* JADX INFO: renamed from: T4.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.CachedPagingDataKt$cachedIn$$inlined$simpleMapLatest$1", f = "CachedPagingData.kt", l = {105}, m = "invokeSuspend")
public final class C2358h extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super T4.G<java.lang.Object>>, androidx.paging.W<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Qj.InterfaceC1833h f20990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f20991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p413u3.a f20992d;

    public C2358h(kotlin.coroutines.Continuation r1, p413u3.a r2) {
            r0 = this;
            r0.f20992d = r2
            r2 = 3
            r0.<init>(r2, r1)
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(Qj.InterfaceC1833h<? super T4.G<java.lang.Object>> r2, androidx.paging.W<java.lang.Object> r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r1 = this;
            Qj.h r2 = (Qj.InterfaceC1833h) r2
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            T4.h r0 = new T4.h
            u3.a r1 = r1.f20992d
            r0.<init>(r4, r1)
            r0.f20990b = r2
            r0.f20991c = r3
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r1 = r0.invokeSuspend(r1)
            return r1
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f20989a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L2e
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            Qj.h r6 = r5.f20990b
            java.lang.Object r1 = r5.f20991c
            androidx.paging.W r1 = (androidx.paging.W) r1
            T4.G r3 = new T4.G
            u3.a r4 = r5.f20992d
            r3.<init>(r4, r1)
            r5.f20989a = r2
            java.lang.Object r5 = r6.emit(r3, r5)
            if (r5 != r0) goto L2e
            return r0
        L2e:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
