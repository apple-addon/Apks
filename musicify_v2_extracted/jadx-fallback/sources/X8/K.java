package X8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class K implements android.view.View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.C3492t0 f25925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f25926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f25927c;

    public /* synthetic */ K(int r1, com.apple.android.music.common.C3492t0 r2, com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r0 = this;
            r0.<init>()
            r0.f25925a = r2
            r0.f25926b = r3
            r0.f25927c = r1
            return
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(android.view.View r4) {
            r3 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "KEY_RECOMMENDATION_ID"
            r2 = 0
            r0.putString(r1, r2)
            kotlin.jvm.internal.l.d(r4)
            com.apple.android.music.common.t0 r1 = r3.f25925a
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r3.f25926b
            int r3 = r3.f25927c
            boolean r3 = r1.q(r2, r4, r3, r0)
            return r3
    }
}
