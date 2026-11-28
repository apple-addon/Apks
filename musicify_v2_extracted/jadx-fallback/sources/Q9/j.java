package Q9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.onboarding.composables.WhatsNewAndGdprDialogKt$WhatsNewAndGdprDialog$1$1", f = "WhatsNewAndGdprDialog.kt", l = {}, m = "invokeSuspend")
public final class j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f15764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q9.b f15765b;

    public j(boolean r1, Q9.b r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f15764a = r1
            r0.f15765b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            Q9.j r2 = new Q9.j
            boolean r0 = r1.f15764a
            Q9.b r1 = r1.f15765b
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Q9.j r0 = (Q9.j) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            boolean r2 = r1.f15764a
            if (r2 != 0) goto Lf
            r2 = 0
            Q9.b r1 = r1.f15765b
            com.apple.android.music.metrics.c.i(r1, r2)
        Lf:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
