package X8;

/* JADX INFO: renamed from: X8.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnLongClickListenerC2728l implements android.view.View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f26040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f26041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f26042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.S0 f26043e;

    public /* synthetic */ ViewOnLongClickListenerC2728l(com.apple.android.music.common.S0 r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, java.lang.String r4, int r5) {
            r0 = this;
            r0.f26039a = r5
            r0.f26043e = r1
            r0.f26040b = r2
            r0.f26041c = r3
            r0.f26042d = r4
            r0.<init>()
            return
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(android.view.View r6) {
            r5 = this;
            com.apple.android.music.common.S0 r0 = r5.f26043e
            int r1 = r5.f26041c
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r5.f26040b
            java.lang.String r3 = r5.f26042d
            java.lang.String r4 = "KEY_RECOMMENDATION_ID"
            int r5 = r5.f26039a
            switch(r5) {
                case 0: goto L1f;
                default: goto Lf;
            }
        Lf:
            android.os.Bundle r5 = A.b.b(r6)
            r5.putString(r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            com.apple.android.music.common.t0 r0 = (com.apple.android.music.common.C3492t0) r0
            boolean r5 = r0.q(r2, r6, r1, r5)
            return r5
        L1f:
            android.os.Bundle r5 = A.b.b(r6)
            r5.putString(r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            boolean r5 = r0.q(r2, r6, r1, r5)
            return r5
    }
}
