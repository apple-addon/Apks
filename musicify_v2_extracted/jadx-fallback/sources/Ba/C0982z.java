package Ba;

/* JADX INFO: renamed from: Ba.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0982z implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f1216b;

    public /* synthetic */ C0982z(p506z0.InterfaceC7000t0 r1, int r2) {
            r0 = this;
            r0.f1215a = r2
            r0.f1216b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f1215a
            switch(r0) {
                case 0: goto L1b;
                default: goto L5;
            }
        L5:
            z0.t0 r2 = r2.f1216b
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.lyrics.StaticLyricsFragment r2 = (com.apple.android.music.lyrics.StaticLyricsFragment) r2
            com.apple.android.music.common.views.b0 r0 = new com.apple.android.music.common.views.b0
            r1 = 2131364643(0x7f0a0b23, float:1.8349129E38)
            r0.<init>(r1)
            r2.onOptionsItemSelected(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L1b:
            z0.t0 r2 = r2.f1216b
            java.lang.Object r0 = r2.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r0 = r0 ^ 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r2.setValue(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
