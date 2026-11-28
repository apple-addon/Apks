package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.DownloadPreferencesManager$setDownloadLocationVerifiedBlocking$1", f = "DownloadPreferencesManager.kt", l = {380, 381, 382, 383}, m = "invokeSuspend")
public final class F extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f60463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.download.g f60464c;

    public F(java.lang.String r1, com.apple.android.music.download.g r2, kotlin.coroutines.Continuation<? super p202ja.F> r3) {
            r0 = this;
            r0.f60463b = r1
            r0.f60464c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            ja.F r2 = new ja.F
            java.lang.String r0 = r1.f60463b
            com.apple.android.music.download.g r1 = r1.f60464c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            ja.F r0 = (p202ja.F) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f60462a
            java.lang.String r2 = r8.f60463b
            com.apple.android.music.download.g r3 = r8.f60464c
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            if (r1 == 0) goto L2e
            if (r1 == r7) goto L2a
            if (r1 == r6) goto L26
            if (r1 == r5) goto L22
            if (r1 != r4) goto L1a
            p020ai.r.b(r9)
            goto L7b
        L1a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L22:
            p020ai.r.b(r9)
            goto L61
        L26:
            p020ai.r.b(r9)
            goto L4d
        L2a:
            p020ai.r.b(r9)
            goto L3f
        L2e:
            p020ai.r.b(r9)
            ja.J r9 = p202ja.J.f60481a
            r8.f60462a = r7
            r9.getClass()
            java.lang.Object r9 = p202ja.J.i(r2, r8)
            if (r9 != r0) goto L3f
            goto L7a
        L3f:
            ja.J r9 = p202ja.J.f60481a
            r8.f60462a = r6
            r9.getClass()
            java.lang.Object r9 = p202ja.J.j(r3, r8)
            if (r9 != r0) goto L4d
            goto L7a
        L4d:
            ja.J r9 = p202ja.J.f60481a
            r9.getClass()
            ja.E0 r9 = p202ja.J.g()
            O2.e$a<java.lang.String> r1 = p202ja.J.f60482b
            r8.f60462a = r5
            java.lang.Object r9 = r9.f(r1, r8)
            if (r9 != r0) goto L61
            goto L7a
        L61:
            boolean r9 = kotlin.jvm.internal.l.c(r9, r2)
            if (r9 == 0) goto L86
            ja.J r9 = p202ja.J.f60481a
            r9.getClass()
            ja.E0 r9 = p202ja.J.f()
            O2.e$a<java.lang.String> r1 = p202ja.J.f60491k
            r8.f60462a = r4
            java.lang.Object r9 = r9.f(r1, r8)
            if (r9 != r0) goto L7b
        L7a:
            return r0
        L7b:
            java.lang.String r8 = r3.name()
            boolean r8 = kotlin.jvm.internal.l.c(r9, r8)
            if (r8 == 0) goto L86
            goto L87
        L86:
            r7 = 0
        L87:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r7)
            return r8
    }
}
