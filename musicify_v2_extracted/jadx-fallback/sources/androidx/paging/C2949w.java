package androidx.paging;

/* JADX INFO: renamed from: androidx.paging.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.LegacyPagingSource$load$2", f = "LegacyPagingSource.jvm.kt", l = {110}, m = "invokeSuspend")
public final class C2949w extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super androidx.paging.b0.b.C0388b<java.lang.Object, java.lang.Object>>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.C2947u<java.lang.Object, java.lang.Object> f32871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.AbstractC2935h.e<java.lang.Object> f32872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.b0.a<java.lang.Object> f32873d;

    public C2949w(androidx.paging.C2947u<java.lang.Object, java.lang.Object> r1, androidx.paging.AbstractC2935h.e<java.lang.Object> r2, androidx.paging.b0.a<java.lang.Object> r3, kotlin.coroutines.Continuation<? super androidx.paging.C2949w> r4) {
            r0 = this;
            r0.f32871b = r1
            r0.f32872c = r2
            r0.f32873d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.paging.w r3 = new androidx.paging.w
            androidx.paging.h$e<java.lang.Object> r0 = r2.f32872c
            androidx.paging.b0$a<java.lang.Object> r1 = r2.f32873d
            androidx.paging.u<java.lang.Object, java.lang.Object> r2 = r2.f32871b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super androidx.paging.b0.b.C0388b<java.lang.Object, java.lang.Object>> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            androidx.paging.w r0 = (androidx.paging.C2949w) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f32870a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r7)
            goto L27
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L15:
            p020ai.r.b(r7)
            androidx.paging.u<java.lang.Object, java.lang.Object> r7 = r6.f32871b
            androidx.paging.h<Key, Value> r7 = r7.f32864c
            r6.f32870a = r2
            androidx.paging.h$e<java.lang.Object> r1 = r6.f32872c
            java.lang.Object r7 = r7.e(r1, r6)
            if (r7 != r0) goto L27
            return r0
        L27:
            androidx.paging.h$a r7 = (androidx.paging.AbstractC2935h.a) r7
            androidx.paging.b0$b$b r0 = new androidx.paging.b0$b$b
            java.util.List<Value> r1 = r7.f32748a
            boolean r2 = r1.isEmpty()
            androidx.paging.b0$a<java.lang.Object> r6 = r6.f32873d
            r3 = 0
            if (r2 == 0) goto L3c
            boolean r2 = r6 instanceof androidx.paging.b0.a.b
            if (r2 == 0) goto L3c
            r2 = r3
            goto L3e
        L3c:
            java.lang.Integer r2 = r7.f32749b
        L3e:
            java.util.List<Value> r4 = r7.f32748a
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L4b
            boolean r6 = r6 instanceof androidx.paging.b0.a.C0387a
            if (r6 == 0) goto L4b
            goto L4d
        L4b:
            java.lang.Integer r3 = r7.f32750c
        L4d:
            int r4 = r7.f32751d
            int r5 = r7.f32752e
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }
}
