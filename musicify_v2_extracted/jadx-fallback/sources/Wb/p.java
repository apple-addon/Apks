package Wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsContainerKt$SwipeActionsContainer$6$1$1$1", f = "SwipeActionsContainer.kt", l = {127}, m = "invokeSuspend")
public final class p extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Wb.A f24944b;

    public p(Wb.A r1, kotlin.coroutines.Continuation<? super Wb.p> r2) {
            r0 = this;
            r0.f24944b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            Wb.p r1 = new Wb.p
            Wb.A r0 = r0.f24944b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Wb.p r0 = (Wb.p) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f24943a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L23
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            r3.f24943a = r2
            Wb.A r4 = r3.f24944b
            java.lang.Object r3 = r4.h(r3)
            if (r3 != r0) goto L23
            return r0
        L23:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
