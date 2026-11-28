package p331q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$1$1", f = "FloatingActionButton.kt", l = {272}, m = "invokeSuspend", v = 1)
public final class C extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p331q0.X f68932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p331q0.F f68933c;

    public C(p331q0.X r1, p331q0.F r2, kotlin.coroutines.Continuation<? super p331q0.C> r3) {
            r0 = this;
            r0.f68932b = r1
            r0.f68933c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            q0.C r2 = new q0.C
            q0.X r0 = r1.f68932b
            q0.F r1 = r1.f68933c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            q0.C r0 = (p331q0.C) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f68931a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L3a
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            q0.F r4 = r3.f68933c
            float r1 = r4.f68948a
            r3.f68931a = r2
            q0.X r2 = r3.f68932b
            r2.f69045a = r1
            float r1 = r4.f68949b
            r2.f69046b = r1
            float r1 = r4.f68950c
            r2.f69047c = r1
            float r4 = r4.f68951d
            r2.f69048d = r4
            java.lang.Object r3 = r2.b(r3)
            if (r3 != r0) goto L35
            goto L37
        L35:
            kotlin.Unit r3 = kotlin.Unit.f62964a
        L37:
            if (r3 != r0) goto L3a
            return r0
        L3a:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
