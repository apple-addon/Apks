package p439vc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class p<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.repository.RecommendationType> f77652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<java.util.List<com.apple.android.music.mediaapi.models.Recommendation>> f77653b;

    public p(java.util.List<? extends com.apple.android.music.mediaapi.repository.RecommendationType> r1, kotlin.jvm.internal.F<java.util.List<com.apple.android.music.mediaapi.models.Recommendation>> r2) {
            r0 = this;
            r0.<init>()
            r0.f77652a = r1
            r0.f77653b = r2
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            r6 = this;
            com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7
            if (r7 == 0) goto L89
            java.lang.Integer r8 = r7.getQueryCmdStatus()
            if (r8 != 0) goto Lc
            goto L89
        Lc:
            int r8 = r8.intValue()
            if (r8 != 0) goto L89
            java.util.List<com.apple.android.music.mediaapi.repository.RecommendationType> r8 = r6.f77652a
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r8, r1)
            r0.<init>(r1)
            java.util.Iterator r8 = r8.iterator()
        L25:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L39
            java.lang.Object r1 = r8.next()
            com.apple.android.music.mediaapi.repository.RecommendationType r1 = (com.apple.android.music.mediaapi.repository.RecommendationType) r1
            java.lang.String r1 = r1.getModuleName()
            r0.add(r1)
            goto L25
        L39:
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getData()
            r8 = 0
            if (r7 == 0) goto L82
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            int r2 = r7.length
            r3 = 0
        L47:
            if (r3 >= r2) goto L55
            r4 = r7[r3]
            boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.Recommendation
            if (r5 == 0) goto L52
            r1.add(r4)
        L52:
            int r3 = r3 + 1
            goto L47
        L55:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r1 = r1.iterator()
        L5e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L81
            java.lang.Object r2 = r1.next()
            r3 = r2
            com.apple.android.music.mediaapi.models.Recommendation r3 = (com.apple.android.music.mediaapi.models.Recommendation) r3
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
            if (r3 == 0) goto L76
            java.lang.String r3 = r3.getCanonicalKind()
            goto L77
        L76:
            r3 = r8
        L77:
            boolean r3 = p042bi.v.T(r0, r3)
            if (r3 == 0) goto L5e
            r7.add(r2)
            goto L5e
        L81:
            r8 = r7
        L82:
            kotlin.jvm.internal.F<java.util.List<com.apple.android.music.mediaapi.models.Recommendation>> r6 = r6.f77653b
            r6.f62969a = r8
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L89:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
