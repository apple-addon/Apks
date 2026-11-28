package P7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.audioanalysis.AudioAnalysisRefreshWorker$executeAudioAnalysisRefreshTracksSanitizer$1", f = "AudioAnalysisRefreshWorker.kt", l = {42}, m = "invokeSuspend")
public final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15312a;

    public a() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            P7.a r0 = new P7.a
            r1 = 2
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            P7.a r0 = (P7.a) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f15312a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L5b
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            n9.d r5 = p279n9.d.f65794d
            if (r5 != 0) goto L23
            n9.d r5 = new n9.d
            r5.<init>()
            p279n9.d.f65794d = r5
        L23:
            n9.d r5 = p279n9.d.f65794d
            kotlin.jvm.internal.l.d(r5)
            com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache r5 = p299o9.d.a()
            o9.a r5 = r5.b()
            java.util.List r5 = r5.b()
            r5.size()
            n9.d r1 = p279n9.d.f65794d
            if (r1 != 0) goto L42
            n9.d r1 = new n9.d
            r1.<init>()
            p279n9.d.f65794d = r1
        L42:
            n9.d r1 = p279n9.d.f65794d
            kotlin.jvm.internal.l.d(r1)
            r3 = r5
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L5b
            o9.g r3 = p299o9.g.DOWNLOAD
            r4.f15312a = r2
            java.lang.Object r4 = r1.b(r5, r3, r2, r4)
            if (r4 != r0) goto L5b
            return r0
        L5b:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
