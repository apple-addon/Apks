package p202ja;

/* JADX INFO: renamed from: ja.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.ConcertsPreferencesManager$cachedIsConcertSelectedLocationNearby$2$initial$1", f = "ConcertsPreferencesManager.kt", l = {119}, m = "invokeSuspend")
public final class C5138s extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60935a;

    public C5138s() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            ja.s r0 = new ja.s
            r1 = 2
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            ja.s r0 = (p202ja.C5138s) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f60935a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            return r6
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            ja.r r6 = p202ja.r.f60901a
            r6.getClass()
            ja.E0 r6 = p202ja.r.f()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r3 = p202ja.r.f60902b
            Qj.g r6 = r6.c(r3, r1)
            ja.y r1 = new ja.y
            r3 = 2
            r4 = 0
            r1.<init>(r3, r4)
            Qj.b0 r3 = new Qj.b0
            r3.<init>(r6, r1)
            r5.f60935a = r2
            java.lang.Object r5 = com.apple.android.music.library3.Q0.v(r3, r5)
            if (r5 != r0) goto L3e
            return r0
        L3e:
            return r5
    }
}
