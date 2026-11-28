package p439vc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<com.apple.android.music.mediaapi.models.Recommendation> f77644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f77645b;

    public n(java.lang.String r1, kotlin.jvm.internal.F r2) {
            r0 = this;
            r0.<init>()
            r0.f77644a = r2
            r0.f77645b = r1
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            r6 = this;
            com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7
            if (r7 == 0) goto L4a
            java.lang.Integer r8 = r7.getQueryCmdStatus()
            if (r8 != 0) goto Lb
            goto L4a
        Lb:
            int r8 = r8.intValue()
            if (r8 != 0) goto L4a
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getData()
            r8 = 0
            if (r7 == 0) goto L3b
            int r0 = r7.length
            r1 = 0
            r2 = r1
        L1b:
            if (r2 >= r0) goto L3b
            r3 = r7[r2]
            boolean r4 = r3 instanceof com.apple.android.music.mediaapi.models.Recommendation
            if (r4 == 0) goto L38
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r3.getAttributes()
            if (r4 == 0) goto L2e
            java.lang.String r4 = r4.getCanonicalKind()
            goto L2f
        L2e:
            r4 = r8
        L2f:
            java.lang.String r5 = r6.f77645b
            boolean r4 = Gj.w.y(r4, r5, r1)
            if (r4 == 0) goto L38
            goto L3c
        L38:
            int r2 = r2 + 1
            goto L1b
        L3b:
            r3 = r8
        L3c:
            boolean r7 = r3 instanceof com.apple.android.music.mediaapi.models.Recommendation
            if (r7 == 0) goto L43
            r8 = r3
            com.apple.android.music.mediaapi.models.Recommendation r8 = (com.apple.android.music.mediaapi.models.Recommendation) r8
        L43:
            kotlin.jvm.internal.F<com.apple.android.music.mediaapi.models.Recommendation> r6 = r6.f77644a
            r6.f62969a = r8
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L4a:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
