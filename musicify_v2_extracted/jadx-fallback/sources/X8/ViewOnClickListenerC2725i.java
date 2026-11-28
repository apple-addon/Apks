package X8;

/* JADX INFO: renamed from: X8.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC2725i implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.S0 f26018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f26019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f26020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.io.Serializable f26021e;

    public /* synthetic */ ViewOnClickListenerC2725i(com.apple.android.music.common.S0 r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, java.io.Serializable r4, int r5) {
            r0 = this;
            r0.f26017a = r5
            r0.f26018b = r1
            r0.f26019c = r2
            r0.f26020d = r3
            r0.f26021e = r4
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r6) {
            r5 = this;
            com.apple.android.music.common.S0 r0 = r5.f26018b
            int r1 = r5.f26020d
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r5.f26019c
            java.lang.String r3 = "KEY_RECOMMENDATION_ID"
            java.io.Serializable r4 = r5.f26021e
            int r5 = r5.f26017a
            switch(r5) {
                case 0: goto L24;
                default: goto Lf;
            }
        Lf:
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            com.apple.android.music.mediaapi.models.Recommendation r4 = (com.apple.android.music.mediaapi.models.Recommendation) r4
            java.lang.String r4 = r4.getRecommendationId()
            r5.putString(r3, r4)
            kotlin.jvm.internal.l.d(r6)
            r0.j(r2, r6, r1, r5)
            return
        L24:
            android.os.Bundle r5 = A.b.b(r6)
            java.lang.String r4 = (java.lang.String) r4
            r5.putString(r3, r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            r0.j(r2, r6, r1, r5)
            return
    }
}
