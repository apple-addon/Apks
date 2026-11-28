package androidx.compose.ui.platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.ui.platform.WrappedComposition$setContent$1$1$1$1", f = "Wrapper.android.kt", l = {138}, m = "invokeSuspend", v = 1)
public final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.platform.h f30159b;

    public d(androidx.compose.ui.platform.h r1, kotlin.coroutines.Continuation<? super androidx.compose.ui.platform.d> r2) {
            r0 = this;
            r0.f30159b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            androidx.compose.ui.platform.d r1 = new androidx.compose.ui.platform.d
            androidx.compose.ui.platform.h r0 = r0.f30159b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            androidx.compose.ui.platform.d r0 = (androidx.compose.ui.platform.d) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f30158a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L2c
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            androidx.compose.ui.platform.h r4 = r3.f30159b
            androidx.compose.ui.platform.a r4 = r4.f30166a
            r3.f30158a = r2
            androidx.compose.ui.platform.b r4 = r4.f30045d0
            java.lang.Object r3 = r4.l(r3)
            if (r3 != r0) goto L27
            goto L29
        L27:
            kotlin.Unit r3 = kotlin.Unit.f62964a
        L29:
            if (r3 != r0) goto L2c
            return r0
        L2c:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
