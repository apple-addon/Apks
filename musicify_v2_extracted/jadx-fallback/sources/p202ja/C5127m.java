package p202ja;

/* JADX INFO: renamed from: ja.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.ClosedCaptionPreferencesManager$cachedPreviousCcLanguage$initial$1", f = "ClosedCaptionPreferencesManager.kt", l = {222}, m = "invokeSuspend")
public final class C5127m extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.model.MediaPlayerTrackInfo>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60887a;

    public C5127m() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            ja.m r0 = new ja.m
            r1 = 2
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.model.MediaPlayerTrackInfo> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            ja.m r0 = (p202ja.C5127m) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            r0 = 2
            r1 = 0
            r2 = 1
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r9.f60887a
            if (r4 == 0) goto L17
            if (r4 != r2) goto Lf
            p020ai.r.b(r10)
            return r10
        Lf:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L17:
            p020ai.r.b(r10)
            O2.e$a<java.lang.String> r10 = p202ja.C5125l.f60868a
            r9.f60887a = r2
            ja.E0 r10 = p202ja.C5125l.b()
            O2.e$a<java.lang.String> r4 = p202ja.C5125l.f60870c
            java.lang.String r5 = ""
            Qj.g r10 = r10.c(r4, r5)
            ja.E0 r4 = p202ja.C5125l.b()
            r5 = 4
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            O2.e$a<java.lang.Integer> r7 = p202ja.C5125l.f60873f
            Qj.g r4 = r4.c(r7, r6)
            ja.E0 r6 = p202ja.C5125l.b()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r1)
            O2.e$a<java.lang.Integer> r8 = p202ja.C5125l.f60874g
            Qj.g r6 = r6.c(r8, r7)
            ja.p r7 = new ja.p
            r8 = 0
            r7.<init>(r5, r8)
            r5 = 3
            Qj.g[] r5 = new Qj.InterfaceC1832g[r5]
            r5[r1] = r10
            r5[r2] = r4
            r5[r0] = r6
            Qj.d0 r10 = new Qj.d0
            r10.<init>(r5, r7)
            Qj.g r10 = com.apple.android.music.library3.Q0.o(r10)
            ja.q r1 = new ja.q
            r1.<init>(r0, r8)
            Qj.b0 r0 = new Qj.b0
            r0.<init>(r10, r1)
            java.lang.Object r9 = com.apple.android.music.library3.Q0.v(r0, r9)
            if (r9 != r3) goto L70
            return r3
        L70:
            return r9
    }
}
