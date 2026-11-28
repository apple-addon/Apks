package X8;

/* JADX INFO: renamed from: X8.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC2727k implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f26033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f26034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f26035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.S0 f26036e;

    public /* synthetic */ ViewOnClickListenerC2727k(com.apple.android.music.common.S0 r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, java.lang.String r4, int r5) {
            r0 = this;
            r0.f26032a = r5
            r0.f26036e = r1
            r0.f26033b = r2
            r0.f26034c = r3
            r0.f26035d = r4
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r6) {
            r5 = this;
            com.apple.android.music.common.S0 r0 = r5.f26036e
            int r1 = r5.f26034c
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r5.f26033b
            java.lang.String r3 = r5.f26035d
            java.lang.String r4 = "KEY_RECOMMENDATION_ID"
            int r5 = r5.f26032a
            switch(r5) {
                case 0: goto L1e;
                default: goto Lf;
            }
        Lf:
            android.os.Bundle r5 = A.b.b(r6)
            r5.putString(r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            com.apple.android.music.common.t0 r0 = (com.apple.android.music.common.C3492t0) r0
            r0.j(r2, r6, r1, r5)
            return
        L1e:
            android.os.Bundle r5 = A.b.b(r6)
            r5.putString(r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            r0.j(r2, r6, r1, r5)
            return
    }
}
