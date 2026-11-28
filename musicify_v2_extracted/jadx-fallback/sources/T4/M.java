package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$3", f = "PageFetcherSnapshot.kt", l = {}, m = "invokeSuspend")
public final class M extends p150gi.i implements p308oi.q<T4.C2374y, T4.C2374y, kotlin.coroutines.Continuation<? super T4.C2374y>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ T4.C2374y f20870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ T4.C2374y f20871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T4.D f20872c;

    public M(T4.D r1, kotlin.coroutines.Continuation<? super T4.M> r2) {
            r0 = this;
            r0.f20872c = r1
            r1 = 3
            r0.<init>(r1, r2)
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(T4.C2374y r2, T4.C2374y r3, kotlin.coroutines.Continuation<? super T4.C2374y> r4) {
            r1 = this;
            T4.y r2 = (T4.C2374y) r2
            T4.y r3 = (T4.C2374y) r3
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            T4.M r0 = new T4.M
            T4.D r1 = r1.f20872c
            r0.<init>(r1, r4)
            r0.f20870a = r2
            r0.f20871b = r3
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r1 = r0.invokeSuspend(r1)
            return r1
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r4)
            T4.y r4 = r3.f20870a
            T4.y r0 = r3.f20871b
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.String r1 = "previous"
            kotlin.jvm.internal.l.g(r4, r1)
            T4.D r3 = r3.f20872c
            java.lang.String r1 = "loadType"
            kotlin.jvm.internal.l.g(r3, r1)
            int r1 = r0.f21137a
            int r2 = r4.f21137a
            if (r1 <= r2) goto L22
            r3 = 1
            goto L2e
        L22:
            if (r1 >= r2) goto L26
            r3 = 0
            goto L2e
        L26:
            androidx.paging.o0 r1 = r0.f21138b
            androidx.paging.o0 r2 = r4.f21138b
            boolean r3 = com.apple.android.music.library3.librarypin.p.o(r1, r2, r3)
        L2e:
            if (r3 == 0) goto L31
            return r0
        L31:
            return r4
    }
}
