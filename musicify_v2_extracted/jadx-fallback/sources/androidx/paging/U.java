package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PagedList$Companion$create$resolvedInitialPage$1", f = "PagedList.kt", l = {178}, m = "invokeSuspend")
public final class U extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super androidx.paging.b0.b.C0388b<java.lang.Object, java.lang.Object>>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.b0<java.lang.Object, java.lang.Object> f32629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.b0.a.c<java.lang.Object> f32630c;

    public U(androidx.paging.b0<java.lang.Object, java.lang.Object> r1, androidx.paging.b0.a.c<java.lang.Object> r2, kotlin.coroutines.Continuation<? super androidx.paging.U> r3) {
            r0 = this;
            r0.f32629b = r1
            r0.f32630c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            androidx.paging.U r2 = new androidx.paging.U
            androidx.paging.b0<java.lang.Object, java.lang.Object> r0 = r1.f32629b
            androidx.paging.b0$a$c<java.lang.Object> r1 = r1.f32630c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super androidx.paging.b0.b.C0388b<java.lang.Object, java.lang.Object>> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            androidx.paging.U r0 = (androidx.paging.U) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f32628a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L25
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            r3.f32628a = r2
            androidx.paging.b0$a$c<java.lang.Object> r4 = r3.f32630c
            androidx.paging.b0<java.lang.Object, java.lang.Object> r1 = r3.f32629b
            java.lang.Object r4 = r1.d(r4, r3)
            if (r4 != r0) goto L25
            return r0
        L25:
            androidx.paging.b0$b r4 = (androidx.paging.b0.b) r4
            boolean r3 = r4 instanceof androidx.paging.b0.b.C0388b
            if (r3 == 0) goto L2e
            androidx.paging.b0$b$b r4 = (androidx.paging.b0.b.C0388b) r4
            return r4
        L2e:
            boolean r3 = r4 instanceof androidx.paging.b0.b.a
            if (r3 != 0) goto L38
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L38:
            androidx.paging.b0$b$a r4 = (androidx.paging.b0.b.a) r4
            r4.getClass()
            r3 = 0
            throw r3
    }
}
