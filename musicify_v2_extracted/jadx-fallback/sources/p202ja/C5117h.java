package p202ja;

/* JADX INFO: renamed from: ja.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.AppStatePreferencesManager$getBatteryBackgroundAlertStateBlocking$1", f = "AppStatePreferencesManager.kt", l = {1078}, m = "invokeSuspend")
public final class C5117h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super p202ja.C5107c.a>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60823a;

    public C5117h() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            ja.h r0 = new ja.h
            r1 = 2
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super p202ja.C5107c.a> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            ja.h r0 = (p202ja.C5117h) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f60823a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L30
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            ja.c r4 = p202ja.C5107c.f60731a
            r4.getClass()
            ja.E0 r4 = p202ja.C5107c.f()
            K2.i<O2.e> r4 = r4.f60418a
            Qj.g r4 = r4.getData()
            r3.f60823a = r2
            java.lang.Object r4 = com.apple.android.music.library3.Q0.v(r4, r3)
            if (r4 != r0) goto L30
            return r0
        L30:
            O2.e r4 = (O2.e) r4
            ja.c$a r3 = new ja.c$a
            O2.e$a<java.lang.Boolean> r0 = p202ja.C5107c.f60713I
            java.lang.Object r0 = r4.c(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L43
            boolean r0 = r0.booleanValue()
            goto L44
        L43:
            r0 = 0
        L44:
            O2.e$a<java.lang.Long> r1 = p202ja.C5107c.f60712H
            java.lang.Object r4 = r4.c(r1)
            java.lang.Long r4 = (java.lang.Long) r4
            if (r4 == 0) goto L53
            long r1 = r4.longValue()
            goto L55
        L53:
            r1 = 0
        L55:
            r3.<init>(r1, r0)
            return r3
    }
}
