package p074d6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "coil.intercept.EngineInterceptor$intercept$2", f = "EngineInterceptor.kt", l = {77}, m = "invokeSuspend")
public final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super p178i6.o>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p074d6.a f56633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p178i6.g f56634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f56635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p178i6.k f56636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ X5.c f56637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g6.b.a f56638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p074d6.k f56639h;

    public g(p074d6.a r1, p178i6.g r2, java.lang.Object r3, p178i6.k r4, X5.c r5, g6.b.a r6, p074d6.k r7, kotlin.coroutines.Continuation r8) {
            r0 = this;
            r0.f56633b = r1
            r0.f56634c = r2
            r0.f56635d = r3
            r0.f56636e = r4
            r0.f56637f = r5
            r0.f56638g = r6
            r0.f56639h = r7
            r1 = 2
            r0.<init>(r1, r8)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
            r9 = this;
            d6.g r0 = new d6.g
            i6.g r2 = r9.f56634c
            i6.k r4 = r9.f56636e
            X5.c r5 = r9.f56637f
            d6.a r1 = r9.f56633b
            java.lang.Object r3 = r9.f56635d
            g6.b$a r6 = r9.f56638g
            d6.k r7 = r9.f56639h
            r8 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super p178i6.o> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            d6.g r0 = (p074d6.g) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r13.f56632a
            r2 = 1
            if (r1 == 0) goto L16
            if (r1 != r2) goto Le
            p020ai.r.b(r14)
            r8 = r13
            goto L2d
        Le:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L16:
            p020ai.r.b(r14)
            d6.a r3 = r13.f56633b
            i6.g r4 = r13.f56634c
            java.lang.Object r5 = r13.f56635d
            i6.k r6 = r13.f56636e
            X5.c r7 = r13.f56637f
            r13.f56632a = r2
            r8 = r13
            java.lang.Object r14 = p074d6.a.c(r3, r4, r5, r6, r7, r8)
            if (r14 != r0) goto L2d
            return r0
        L2d:
            d6.a$a r14 = (p074d6.a.C0659a) r14
            d6.a r13 = r8.f56633b
            n6.l r13 = r13.f56580b
            monitor-enter(r13)
            java.lang.ref.WeakReference<X5.n> r0 = r13.f65756a     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L4b
            X5.n r0 = (X5.n) r0     // Catch: java.lang.Throwable -> L4b
            r1 = 0
            if (r0 == 0) goto L52
            android.content.Context r3 = r13.f65757b     // Catch: java.lang.Throwable -> L4b
            if (r3 != 0) goto L4f
            android.content.Context r0 = r0.f25834a     // Catch: java.lang.Throwable -> L4b
            r13.f65757b = r0     // Catch: java.lang.Throwable -> L4b
            r0.registerComponentCallbacks(r13)     // Catch: java.lang.Throwable -> L4b
            goto L4f
        L4b:
            r0 = move-exception
            r14 = r0
            goto Ld1
        L4f:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L4b
            goto L53
        L52:
            r0 = r1
        L53:
            if (r0 != 0) goto L58
            r13.b()     // Catch: java.lang.Throwable -> L4b
        L58:
            monitor-exit(r13)
            d6.a r13 = r8.f56633b
            g6.c r13 = r13.f56583e
            g6.b$a r0 = r8.f56638g
            i6.g r3 = r8.f56634c
            i6.b r3 = r3.f59603o
            boolean r3 = r3.e()
            r4 = 0
            if (r3 != 0) goto L6c
        L6a:
            r13 = r4
            goto Lac
        L6c:
            X5.n r13 = r13.f58635a
            g6.b r13 = r13.d()
            if (r13 == 0) goto L6a
            if (r0 != 0) goto L77
            goto L6a
        L77:
            android.graphics.drawable.Drawable r3 = r14.f56584a
            boolean r5 = r3 instanceof android.graphics.drawable.BitmapDrawable
            if (r5 == 0) goto L80
            android.graphics.drawable.BitmapDrawable r3 = (android.graphics.drawable.BitmapDrawable) r3
            goto L81
        L80:
            r3 = r1
        L81:
            if (r3 == 0) goto L6a
            android.graphics.Bitmap r3 = r3.getBitmap()
            if (r3 != 0) goto L8a
            goto L6a
        L8a:
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            boolean r6 = r14.f56585b
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            java.lang.String r7 = "coil#is_sampled"
            r5.put(r7, r6)
            java.lang.String r6 = r14.f56587d
            if (r6 == 0) goto La3
            java.lang.String r7 = "coil#disk_cache_key"
            r5.put(r7, r6)
        La3:
            g6.b$b r6 = new g6.b$b
            r6.<init>(r3, r5)
            r13.c(r0, r6)
            r13 = r2
        Lac:
            android.graphics.drawable.Drawable r6 = r14.f56584a
            i6.g r7 = r8.f56634c
            r0 = r8
            Z5.f r8 = r14.f56586c
            g6.b$a r3 = r0.f56638g
            if (r13 == 0) goto Lb9
            r9 = r3
            goto Lba
        Lb9:
            r9 = r1
        Lba:
            java.lang.String r10 = r14.f56587d
            boolean r11 = r14.f56585b
            d6.k r13 = r0.f56639h
            android.graphics.Bitmap$Config[] r14 = p276n6.g.f65741a
            if (r13 == 0) goto Lca
            boolean r13 = r13.f56662g
            if (r13 == 0) goto Lca
            r12 = r2
            goto Lcb
        Lca:
            r12 = r4
        Lcb:
            i6.o r5 = new i6.o
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            return r5
        Ld1:
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L4b
            throw r14
    }
}
