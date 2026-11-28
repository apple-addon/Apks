package F7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$start$3", f = "CollectionLibraryStateMachine.kt", l = {}, m = "invokeSuspend")
public final class F extends p150gi.i implements p308oi.p<com.apple.android.music.mediaapi.models.internals.LibraryAttributes, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F7.x f3973a;

    public F(F7.x r1, kotlin.coroutines.Continuation<? super F7.F> r2) {
            r0 = this;
            r0.f3973a = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            F7.F r1 = new F7.F
            F7.x r0 = r0.f3973a
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.LibraryAttributes) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            F7.F r0 = (F7.F) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r5)
            F7.x r5 = r4.f3973a
            Qj.y0 r5 = r5.f4033h
            java.lang.Object r5 = r5.getValue()
            B7.i r5 = (B7.i) r5
            D7.d r5 = r5.f962d
            F7.x r0 = r4.f3973a
            boolean r0 = r0.l
            if (r0 != 0) goto L35
            if (r5 != 0) goto L35
            F7.x r0 = r4.f3973a
            E7.g r1 = r0.f4028c
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r2 = r0.f4027b
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.currentContainer()
            F7.x r3 = r4.f3973a
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r3 = r3.f4027b
            int r3 = r3.launchMode()
            r1.getClass()
            B7.g r1 = E7.g.c(r2, r3)
            r0.h(r1)
        L35:
            F7.x r0 = r4.f3973a
            r0.e()
            if (r5 == 0) goto La2
            F7.x r4 = r4.f3973a
            Qj.y0 r0 = r4.f4033h
            java.lang.Object r0 = r0.getValue()
            B7.i r0 = (B7.i) r0
            B7.h r0 = r0.f960b
            D7.d$a r1 = D7.d.a.f2681a
            boolean r1 = r5.equals(r1)
            if (r1 == 0) goto L59
            B7.h$e r1 = B7.h.e.f958a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L81
            goto L83
        L59:
            D7.d$d r1 = D7.d.C0028d.f2684a
            boolean r1 = r5.equals(r1)
            if (r1 == 0) goto L68
            B7.h$e r1 = B7.h.e.f958a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            goto L93
        L68:
            D7.d$b r1 = D7.d.b.f2682a
            boolean r1 = r5.equals(r1)
            if (r1 == 0) goto L85
            B7.h$b r1 = B7.h.b.f955a
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 != 0) goto L83
            B7.h$a r1 = B7.h.a.f954a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L81
            goto L83
        L81:
            r0 = 0
            goto L93
        L83:
            r0 = 1
            goto L93
        L85:
            D7.d$c r1 = D7.d.c.f2683a
            boolean r1 = r5.equals(r1)
            if (r1 == 0) goto L9c
            B7.h$c r1 = B7.h.c.f956a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
        L93:
            if (r0 == 0) goto La2
            r4.g(r5)
            r4.e()
            goto La2
        L9c:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        La2:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
