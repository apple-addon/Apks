package Q7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.banner.UpsellBannerUtils$Companion$subscribeForBanners$1", f = "UpsellBannerUtils.kt", l = {128}, m = "invokeSuspend")
public final class m extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.notifications.BannerTargetLocation f15727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.Q0 f15728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<R7.a<com.apple.android.music.common.w0>>> f15729d;

    public m(com.apple.android.music.model.notifications.BannerTargetLocation r1, com.apple.android.music.common.Q0 r2, androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<R7.a<com.apple.android.music.common.w0>>> r3, kotlin.coroutines.Continuation<? super Q7.m> r4) {
            r0 = this;
            r0.f15727b = r1
            r0.f15728c = r2
            r0.f15729d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            Q7.m r3 = new Q7.m
            com.apple.android.music.common.Q0 r0 = r2.f15728c
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<R7.a<com.apple.android.music.common.w0>>> r1 = r2.f15729d
            com.apple.android.music.model.notifications.BannerTargetLocation r2 = r2.f15727b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Q7.m r0 = (Q7.m) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f15726a
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<R7.a<com.apple.android.music.common.w0>>> r2 = r8.f15729d
            com.apple.android.music.model.notifications.BannerTargetLocation r3 = r8.f15727b
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L1c
            if (r1 != r4) goto L14
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L12 java.util.concurrent.CancellationException -> L5d
            goto L39
        L12:
            r8 = move-exception
            goto L4b
        L14:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1c:
            p020ai.r.b(r9)
            R7.e r9 = new R7.e     // Catch: java.lang.Throwable -> L12 java.util.concurrent.CancellationException -> L5d
            r9.<init>()     // Catch: java.lang.Throwable -> L12 java.util.concurrent.CancellationException -> L5d
            com.apple.android.music.common.Q0 r1 = r8.f15728c     // Catch: java.lang.Throwable -> L12 java.util.concurrent.CancellationException -> L5d
            com.apple.android.music.common.w0 r6 = new com.apple.android.music.common.w0     // Catch: java.lang.Throwable -> L12 java.util.concurrent.CancellationException -> L5d
            r7 = 0
            r6.<init>(r5, r7)     // Catch: java.lang.Throwable -> L12 java.util.concurrent.CancellationException -> L5d
            Mh.e r9 = r9.a(r3, r1, r6)     // Catch: java.lang.Throwable -> L12 java.util.concurrent.CancellationException -> L5d
            r8.f15726a = r4     // Catch: java.lang.Throwable -> L12 java.util.concurrent.CancellationException -> L5d
            java.lang.Object r9 = com.apple.android.music.utils.P0.a(r9, r8)     // Catch: java.lang.Throwable -> L12 java.util.concurrent.CancellationException -> L5d
            if (r9 != r0) goto L39
            return r0
        L39:
            java.lang.String r8 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r9, r8)     // Catch: java.lang.Throwable -> L12 java.util.concurrent.CancellationException -> L5d
            R7.a r9 = (R7.a) r9     // Catch: java.lang.Throwable -> L12 java.util.concurrent.CancellationException -> L5d
            com.apple.android.music.common.T0 r8 = new com.apple.android.music.common.T0     // Catch: java.lang.Throwable -> L12 java.util.concurrent.CancellationException -> L5d
            com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.SUCCESS     // Catch: java.lang.Throwable -> L12 java.util.concurrent.CancellationException -> L5d
            r8.<init>(r0, r9, r5)     // Catch: java.lang.Throwable -> L12 java.util.concurrent.CancellationException -> L5d
            r2.postValue(r8)     // Catch: java.lang.Throwable -> L12 java.util.concurrent.CancellationException -> L5d
            goto L5a
        L4b:
            Q7.n$a r9 = Q7.n.f15730a
            r3.getLocation()
            com.apple.android.music.common.T0 r9 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
            r9.<init>(r0, r5, r8)
            r2.postValue(r9)
        L5a:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L5d:
            r8 = move-exception
            throw r8
    }
}
