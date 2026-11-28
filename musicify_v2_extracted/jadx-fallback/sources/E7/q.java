package E7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.helper.ContainerLibraryAttributesRefresher$reload$1", f = "ContainerLibraryAttributesRefresher.kt", l = {41}, m = "invokeSuspend")
public final class q extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E7.r f3243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.LibraryAttributes f3244c;

    public q(E7.r r1, com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2, kotlin.coroutines.Continuation<? super E7.q> r3) {
            r0 = this;
            r0.f3243b = r1
            r0.f3244c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            E7.q r2 = new E7.q
            E7.r r0 = r1.f3243b
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.f3244c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            E7.q r0 = (E7.q) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f3242a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L27
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            E7.r r4 = r3.f3243b
            Qj.o0 r4 = r4.f3248d
            r3.f3242a = r2
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r3.f3244c
            java.lang.Object r3 = r4.emit(r1, r3)
            if (r3 != r0) goto L27
            return r0
        L27:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
