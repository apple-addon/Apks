package p362rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.widget.pins.PinsWidgetRepository$getOrPopulateCollectionItem$3", f = "PinsWidgetRepository.kt", l = {57}, m = "invokeSuspend")
public final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f74923a;

    public g() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            rc.g r0 = new rc.g
            r1 = 2
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            rc.g r0 = (p362rc.g) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f74923a
            r2 = 1
            if (r1 == 0) goto L12
            if (r1 != r2) goto La
            goto L12
        La:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L12:
            p020ai.r.b(r6)
        L15:
            boolean r6 = F9.o.t()
            if (r6 != 0) goto L2b
            rc.k r6 = p362rc.k.f74939c
            r6.getClass()
            r5.f74923a = r2
            r3 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r6 = Nj.S.b(r3, r5)
            if (r6 != r0) goto L15
            return r0
        L2b:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
