package p057cb;

/* JADX INFO: renamed from: cb.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3163g0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f36998b;

    public /* synthetic */ C3163g0(p506z0.InterfaceC7000t0 r1, int r2) {
            r0 = this;
            r0.f36997a = r2
            r0.f36998b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f36997a
            switch(r0) {
                case 0: goto L1b;
                default: goto L5;
            }
        L5:
            z0.t0 r2 = r2.f36998b
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.lyrics.StaticLyricsFragment r2 = (com.apple.android.music.lyrics.StaticLyricsFragment) r2
            com.apple.android.music.common.views.b0 r0 = new com.apple.android.music.common.views.b0
            r1 = 2131364643(0x7f0a0b23, float:1.8349129E38)
            r0.<init>(r1)
            r2.onOptionsItemSelected(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L1b:
            z0.t0 r2 = r2.f36998b
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2.setValue(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
