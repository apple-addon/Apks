package X8;

/* JADX INFO: renamed from: X8.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnLongClickListenerC2730n implements android.view.View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f26062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f26063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f26064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.S0 f26065e;

    public /* synthetic */ ViewOnLongClickListenerC2730n(com.apple.android.music.common.S0 r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, java.lang.String r4, int r5) {
            r0 = this;
            r0.f26061a = r5
            r0.f26065e = r1
            r0.f26062b = r2
            r0.f26063c = r3
            r0.f26064d = r4
            r0.<init>()
            return
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(android.view.View r6) {
            r5 = this;
            com.apple.android.music.common.S0 r0 = r5.f26065e
            int r1 = r5.f26063c
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r5.f26062b
            java.lang.String r3 = r5.f26064d
            java.lang.String r4 = "KEY_RECOMMENDATION_ID"
            int r5 = r5.f26061a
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
