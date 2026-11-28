package T4;

/* JADX INFO: renamed from: T4.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.CachedPageEventFlow$sharedForDownstream$1", f = "CachedPageEventFlow.kt", l = {62, 67}, m = "invokeSuspend")
public final class C2355e extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super p042bi.A<? extends androidx.paging.C<java.lang.Object>>>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.Iterator f20969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f20971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.C2932e<java.lang.Object> f20972d;

    public C2355e(androidx.paging.C2932e<java.lang.Object> r1, kotlin.coroutines.Continuation<? super T4.C2355e> r2) {
            r0 = this;
            r0.f20972d = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            T4.e r0 = new T4.e
            androidx.paging.e<java.lang.Object> r1 = r1.f20972d
            r0.<init>(r1, r3)
            r0.f20971c = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Qj.InterfaceC1833h<? super p042bi.A<? extends androidx.paging.C<java.lang.Object>>> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            T4.e r0 = (T4.C2355e) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f20970b
            androidx.paging.e<java.lang.Object> r2 = r5.f20972d
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L28
            if (r1 == r4) goto L20
            if (r1 != r3) goto L18
            java.util.Iterator r1 = r5.f20969a
            java.lang.Object r2 = r5.f20971c
            Qj.h r2 = (Qj.InterfaceC1833h) r2
            p020ai.r.b(r6)
            goto L4c
        L18:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L20:
            java.lang.Object r1 = r5.f20971c
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            p020ai.r.b(r6)
            goto L3d
        L28:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f20971c
            r1 = r6
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            androidx.paging.k<T> r6 = r2.f32710a
            r5.f20971c = r1
            r5.f20970b = r4
            java.io.Serializable r6 = r6.a(r5)
            if (r6 != r0) goto L3d
            goto L64
        L3d:
            java.util.List r6 = (java.util.List) r6
            Nj.J0 r2 = r2.f32713d
            r2.start()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
            r2 = r1
            r1 = r6
        L4c:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L65
            java.lang.Object r6 = r1.next()
            bi.A r6 = (p042bi.A) r6
            r5.f20971c = r2
            r5.f20969a = r1
            r5.f20970b = r3
            java.lang.Object r6 = r2.emit(r6, r5)
            if (r6 != r0) goto L4c
        L64:
            return r0
        L65:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
