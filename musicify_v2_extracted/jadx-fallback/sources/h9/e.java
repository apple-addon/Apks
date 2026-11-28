package h9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements Dh.e<com.apple.android.mediaservices.utils.b<com.apple.android.music.model.CollectionItemView>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h9.d.a f59108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.activity.BaseActivity f59109b;

    public e(h9.d.a r1, com.apple.android.music.common.activity.BaseActivity r2) {
            r0 = this;
            r0.<init>()
            r0.f59108a = r1
            r0.f59109b = r2
            return
    }

    @Override // Dh.e
    public final void accept(com.apple.android.mediaservices.utils.b<com.apple.android.music.model.CollectionItemView> r3) throws java.lang.Throwable {
            r2 = this;
            com.apple.android.mediaservices.utils.b r3 = (com.apple.android.mediaservices.utils.b) r3
            boolean r0 = r3.b()
            h9.d$a r1 = r2.f59108a
            if (r0 == 0) goto L10
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r1.accept(r2)
            return
        L10:
            java.lang.Object r3 = r3.a()
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
            com.apple.android.music.common.r.h0(r3)
            r0 = 0
            android.util.Pair[] r0 = new android.util.Pair[r0]
            com.apple.android.music.common.activity.BaseActivity r2 = r2.f59109b
            com.apple.android.music.player.L0.u(r3, r2, r0)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r1.accept(r2)
            return
    }
}
