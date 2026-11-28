package p202ja;

/* JADX INFO: renamed from: ja.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.AppStatePreferencesManager$getInstallerRefStateBlocking$1", f = "AppStatePreferencesManager.kt", l = {633}, m = "invokeSuspend")
public final class C5119i extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super p202ja.C5107c.b>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60833a;

    public C5119i() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            ja.i r0 = new ja.i
            r1 = 2
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super p202ja.C5107c.b> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            ja.i r0 = (p202ja.C5119i) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f60833a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L30
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            ja.c r5 = p202ja.C5107c.f60731a
            r5.getClass()
            ja.E0 r5 = p202ja.C5107c.f()
            K2.i<O2.e> r5 = r5.f60418a
            Qj.g r5 = r5.getData()
            r4.f60833a = r2
            java.lang.Object r5 = com.apple.android.music.library3.Q0.v(r5, r4)
            if (r5 != r0) goto L30
            return r0
        L30:
            O2.e r5 = (O2.e) r5
            ja.c$b r4 = new ja.c$b
            O2.e$a<java.lang.Boolean> r0 = p202ja.C5107c.f60752o
            java.lang.Object r0 = r5.c(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r1 = 0
            if (r0 == 0) goto L44
            boolean r0 = r0.booleanValue()
            goto L45
        L44:
            r0 = r1
        L45:
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5107c.f60751n
            java.lang.Object r2 = r5.c(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            if (r2 == 0) goto L54
            boolean r2 = r2.booleanValue()
            goto L55
        L54:
            r2 = r1
        L55:
            O2.e$a<java.lang.Boolean> r3 = p202ja.C5107c.f60750m
            java.lang.Object r5 = r5.c(r3)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            if (r5 == 0) goto L63
            boolean r1 = r5.booleanValue()
        L63:
            r4.<init>(r0, r2, r1)
            return r4
    }
}
