package E7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.helper.CollectionTrackListHelper$buildTrackListFlow$$inlined$flatMapLatest$1", f = "CollectionTrackListHelper.kt", l = {189}, m = "invokeSuspend")
public final class j extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super androidx.paging.W<D7.h>>, java.util.List<? extends D7.h>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Qj.InterfaceC1833h f3226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f3227c;

    @Override // p308oi.q
    public final java.lang.Object invoke(Qj.InterfaceC1833h<? super androidx.paging.W<D7.h>> r2, java.util.List<? extends D7.h> r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r1 = this;
            Qj.h r2 = (Qj.InterfaceC1833h) r2
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            E7.j r1 = new E7.j
            r0 = 3
            r1.<init>(r0, r4)
            r1.f3226b = r2
            r1.f3227c = r3
            kotlin.Unit r2 = kotlin.Unit.f62964a
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f3225a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r10)
            goto L4e
        Ld:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L15:
            p020ai.r.b(r10)
            Qj.h r10 = r9.f3226b
            java.lang.Object r1 = r9.f3227c
            java.util.List r1 = (java.util.List) r1
            T4.b0 r3 = new T4.b0
            int r4 = r1.size()
            r5 = 100
            int r5 = p425ui.j.h(r4, r2, r5)
            r4 = 0
            r7 = 0
            r6 = 0
            r8 = 58
            r3.<init>(r4, r5, r6, r7, r8)
            E7.m r4 = new E7.m
            r5 = 0
            r4.<init>(r1, r5)
            androidx.paging.F r1 = new androidx.paging.F
            T4.a0 r5 = new T4.a0
            r6 = 0
            r5.<init>(r4, r6)
            r1.<init>(r5, r3)
            r9.f3225a = r2
            Qj.g<androidx.paging.W<Value>> r1 = r1.f32493e
            java.lang.Object r9 = com.apple.android.music.library3.Q0.q(r10, r1, r9)
            if (r9 != r0) goto L4e
            return r0
        L4e:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
