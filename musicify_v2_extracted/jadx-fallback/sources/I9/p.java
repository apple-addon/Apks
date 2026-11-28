package I9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$queryIds$2", f = "MediaApiPlaylistSessionImpl.kt", l = {1590}, m = "invokeSuspend")
public final class p extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.results.l>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList<M6.d> f7507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N6.f.a f7508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I9.d f7509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.util.List<java.lang.String> f7510e;

    public p(java.util.ArrayList<M6.d> r1, N6.f.a r2, I9.d r3, java.util.List<java.lang.String> r4, kotlin.coroutines.Continuation<? super I9.p> r5) {
            r0 = this;
            r0.f7507b = r1
            r0.f7508c = r2
            r0.f7509d = r3
            r0.f7510e = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            I9.p r0 = new I9.p
            I9.d r3 = r6.f7509d
            java.util.List<java.lang.String> r4 = r6.f7510e
            java.util.ArrayList<M6.d> r1 = r6.f7507b
            N6.f$a r2 = r6.f7508c
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.results.l> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            I9.p r0 = (I9.p) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f7506a
            I9.d r2 = r5.f7509d
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            p020ai.r.b(r6)
            goto L38
        Lf:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L17:
            p020ai.r.b(r6)
            com.apple.android.medialibrary.library.MediaLibrary r6 = com.apple.android.medialibrary.library.a.d0()
            if (r6 == 0) goto L4d
            N6.f$a r1 = r5.f7508c
            N6.f r4 = new N6.f
            r4.<init>(r1)
            java.util.ArrayList<M6.d> r1 = r5.f7507b
            com.apple.android.medialibrary.library.a r6 = (com.apple.android.medialibrary.library.a) r6
            zh.m r6 = r6.j0(r1, r4)
            r5.f7506a = r3
            java.lang.Object r6 = com.apple.android.music.utils.P0.a(r6, r5)
            if (r6 != r0) goto L38
            return r0
        L38:
            java.lang.String r0 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r6, r0)
            com.apple.android.medialibrary.results.l r6 = (com.apple.android.medialibrary.results.l) r6
            java.lang.String r0 = r2.f7402g
            r6.getItemCount()
            java.util.List<java.lang.String> r5 = r5.f7510e
            r5.size()
            r6.j()
            return r6
        L4d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = r2.f7402g
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r6)
            java.lang.String r6 = " : queryIds: MediaLibrary is null"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
    }
}
