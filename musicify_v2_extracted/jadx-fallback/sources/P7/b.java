package P7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker$executeAudioAnalysisDownloadedTracksSanitizer$1", f = "AudioAnalysisSanitizerWorker.kt", l = {46, 58}, m = "invokeSuspend")
public final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker f15314b;

    public b(com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker r1, kotlin.coroutines.Continuation<? super P7.b> r2) {
            r0 = this;
            r0.f15314b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            P7.b r1 = new P7.b
            com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker r0 = r0.f15314b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            P7.b r0 = (P7.b) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f15313a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r7)
            goto L70
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L18:
            p020ai.r.b(r7)
            goto L2a
        L1c:
            p020ai.r.b(r7)
            r6.f15313a = r3
            com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker r7 = r6.f15314b
            java.io.Serializable r7 = com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker.g(r7, r6)
            if (r7 != r0) goto L2a
            goto L6f
        L2a:
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            r7.size()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            n9.d r3 = p279n9.d.f65794d
            if (r3 != 0) goto L3f
            n9.d r3 = new n9.d
            r3.<init>()
            p279n9.d.f65794d = r3
        L3f:
            n9.d r3 = p279n9.d.f65794d
            kotlin.jvm.internal.l.d(r3)
            java.util.Iterator r7 = r7.iterator()
        L48:
            boolean r4 = r7.hasNext()
            if (r4 == 0) goto L5e
            java.lang.Object r4 = r7.next()
            java.lang.String r4 = (java.lang.String) r4
            com.apple.android.music.mediaapi.models.AudioAnalysis r5 = p279n9.d.e(r4)
            if (r5 != 0) goto L48
            r1.add(r4)
            goto L48
        L5e:
            boolean r7 = r1.isEmpty()
            if (r7 != 0) goto L70
            o9.g r7 = p299o9.g.DOWNLOAD
            r6.f15313a = r2
            r2 = 0
            java.lang.Object r6 = r3.b(r1, r7, r2, r6)
            if (r6 != r0) goto L70
        L6f:
            return r0
        L70:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
