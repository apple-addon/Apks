package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$2", f = "PageFetcherSnapshot.kt", l = {646, 179}, m = "invokeSuspend")
public final class K extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super androidx.paging.C<java.lang.Object>>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Zj.c f32560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Qj.InterfaceC1833h f32561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f32563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.H<java.lang.Object, java.lang.Object> f32564e;

    public K(androidx.paging.H<java.lang.Object, java.lang.Object> r1, kotlin.coroutines.Continuation<? super androidx.paging.K> r2) {
            r0 = this;
            r0.f32564e = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            androidx.paging.K r0 = new androidx.paging.K
            androidx.paging.H<java.lang.Object, java.lang.Object> r1 = r1.f32564e
            r0.<init>(r1, r3)
            r0.f32563d = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Qj.InterfaceC1833h<? super androidx.paging.C<java.lang.Object>> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            androidx.paging.K r0 = (androidx.paging.K) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f32562c
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L24
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r6)
            goto L62
        L10:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L18:
            Qj.h r1 = r5.f32561b
            Zj.c r3 = r5.f32560a
            java.lang.Object r4 = r5.f32563d
            androidx.paging.N$a r4 = (androidx.paging.N.a) r4
            p020ai.r.b(r6)
            goto L42
        L24:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f32563d
            r1 = r6
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            androidx.paging.H<java.lang.Object, java.lang.Object> r6 = r5.f32564e
            androidx.paging.N$a<Key, Value> r4 = r6.f32522h
            Zj.c r6 = r4.f32592a
            r5.f32563d = r4
            r5.f32560a = r6
            r5.f32561b = r1
            r5.f32562c = r3
            java.lang.Object r3 = r6.a(r5)
            if (r3 != r0) goto L41
            goto L61
        L41:
            r3 = r6
        L42:
            r6 = 0
            androidx.paging.N<Key, Value> r4 = r4.f32593b     // Catch: java.lang.Throwable -> L65
            androidx.paging.B r4 = r4.l     // Catch: java.lang.Throwable -> L65
            androidx.paging.y r4 = r4.d()     // Catch: java.lang.Throwable -> L65
            r3.b(r6)
            androidx.paging.C$c r3 = new androidx.paging.C$c
            r3.<init>(r4, r6)
            r5.f32563d = r6
            r5.f32560a = r6
            r5.f32561b = r6
            r5.f32562c = r2
            java.lang.Object r5 = r1.emit(r3, r5)
            if (r5 != r0) goto L62
        L61:
            return r0
        L62:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L65:
            r5 = move-exception
            r3.b(r6)
            throw r5
    }
}
