package X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25167c;

    public /* synthetic */ G(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f25165a = r2
            r0.f25166b = r1
            r0.f25167c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r8) {
            r7 = this;
            int r0 = r7.f25165a
            switch(r0) {
                case 0: goto Lfd;
                case 1: goto L29;
                default: goto L5;
            }
        L5:
            Gj.j r8 = (Gj.j) r8
            java.lang.Object r0 = r7.f25166b
            kotlin.jvm.internal.D r0 = (kotlin.jvm.internal.D) r0
            int r1 = r0.f62967a
            r2 = -1
            if (r1 != r2) goto L18
            ui.f r1 = r8.a()
            int r1 = r1.f76976a
            r0.f62967a = r1
        L18:
            ui.f r8 = r8.a()
            int r8 = r8.f76977b
            int r8 = r8 + 1
            java.lang.Object r7 = r7.f25167c
            kotlin.jvm.internal.D r7 = (kotlin.jvm.internal.D) r7
            r7.f62967a = r8
            java.lang.String r7 = ""
            return r7
        L29:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
            r0 = 0
            if (r8 == 0) goto L3b
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r8.getData()
            if (r1 == 0) goto L3b
            java.lang.Object r1 = p042bi.n.S(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            goto L3c
        L3b:
            r1 = r0
        L3c:
            boolean r2 = r1 instanceof com.apple.android.music.mediaapi.models.Recommendation
            if (r2 == 0) goto L43
            com.apple.android.music.mediaapi.models.Recommendation r1 = (com.apple.android.music.mediaapi.models.Recommendation) r1
            goto L44
        L43:
            r1 = r0
        L44:
            java.lang.Object r2 = r7.f25166b
            com.apple.android.music.listennow.RecommendationHelper r2 = (com.apple.android.music.listennow.RecommendationHelper) r2
            if (r1 == 0) goto L5a
            androidx.lifecycle.MediatorLiveData r3 = r2.a()
            com.apple.android.music.common.T0 r4 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r5 = com.apple.android.music.common.U0.SUCCESS
            r4.<init>(r5, r1, r0)
            r3.postValue(r4)
            goto Le6
        L5a:
            java.lang.Exception r1 = new java.lang.Exception
            if (r8 == 0) goto L63
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r8.getData()
            goto L64
        L63:
            r3 = r0
        L64:
            if (r8 == 0) goto L73
            com.apple.android.music.mediaapi.models.Error[] r4 = r8.getErrors()
            if (r4 == 0) goto L73
            java.lang.Object r4 = p042bi.n.S(r4)
            com.apple.android.music.mediaapi.models.Error r4 = (com.apple.android.music.mediaapi.models.Error) r4
            goto L74
        L73:
            r4 = r0
        L74:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Unable to find a single Recommendation in the response: "
            r5.<init>(r6)
            r5.append(r3)
            java.lang.String r3 = "   Error: "
            r5.append(r3)
            r5.append(r4)
            java.lang.String r3 = r5.toString()
            r1.<init>(r3)
            r1.getMessage()
            if (r8 == 0) goto Ld8
            com.apple.android.music.mediaapi.models.Error[] r3 = r8.getErrors()
            if (r3 == 0) goto Ld8
            java.lang.Object r3 = p042bi.n.S(r3)
            com.apple.android.music.mediaapi.models.Error r3 = (com.apple.android.music.mediaapi.models.Error) r3
            if (r3 == 0) goto Ld8
            java.lang.Integer r3 = r3.getStatus()
            if (r3 != 0) goto La7
            goto Laf
        La7:
            int r4 = r3.intValue()
            r5 = 500(0x1f4, float:7.0E-43)
            if (r4 == r5) goto Lc9
        Laf:
            if (r3 != 0) goto Lb2
            goto Lba
        Lb2:
            int r4 = r3.intValue()
            r5 = 408(0x198, float:5.72E-43)
            if (r4 == r5) goto Lc9
        Lba:
            if (r3 != 0) goto Lbd
            goto Lc6
        Lbd:
            int r3 = r3.intValue()
            r4 = 504(0x1f8, float:7.06E-43)
            if (r3 != r4) goto Lc6
            goto Lc9
        Lc6:
            com.apple.android.music.common.U0 r3 = com.apple.android.music.common.U0.FAIL
            goto Lcb
        Lc9:
            com.apple.android.music.common.U0 r3 = com.apple.android.music.common.U0.FAIL_RETRY_SUGGESTED
        Lcb:
            androidx.lifecycle.MediatorLiveData r4 = r2.a()
            com.apple.android.music.common.T0 r5 = new com.apple.android.music.common.T0
            r5.<init>(r3, r0, r1)
            r4.postValue(r5)
            goto Le6
        Ld8:
            androidx.lifecycle.MediatorLiveData r3 = r2.a()
            com.apple.android.music.common.T0 r4 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r5 = com.apple.android.music.common.U0.FAIL
            r4.<init>(r5, r0, r1)
            r3.postValue(r4)
        Le6:
            if (r8 == 0) goto Lfa
            boolean r8 = r8.isCommandCompleted()
            r0 = 1
            if (r8 != r0) goto Lfa
            androidx.lifecycle.MediatorLiveData r8 = r2.a()
            java.lang.Object r7 = r7.f25167c
            androidx.lifecycle.H r7 = (androidx.lifecycle.H) r7
            r8.removeSource(r7)
        Lfa:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        Lfd:
            m1.y0$a r8 = (m1.y0.a) r8
            O4.D r0 = new O4.D
            java.lang.Object r1 = r7.f25167c
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r2 = 2
            r0.<init>(r1, r2)
            r1 = 1
            r8.f65024a = r1
            r0.invoke(r8)
            r0 = 0
            r8.f65024a = r0
            java.lang.Object r7 = r7.f25166b
            z0.t0 r7 = (p506z0.InterfaceC7000t0) r7
            r7.getValue()
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
