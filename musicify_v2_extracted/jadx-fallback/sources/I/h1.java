package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6767a;

    public /* synthetic */ h1(int r1) {
            r0 = this;
            r0.f6767a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r3 = r3.f6767a
            switch(r3) {
                case 0: goto L2d;
                case 1: goto L22;
                case 2: goto L16;
                case 3: goto L11;
                case 4: goto La;
                default: goto L5;
            }
        L5:
            java.util.List r4 = (java.util.List) r4
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        La:
            com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r4 = (com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder) r4
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder r3 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.OptionsBuilder.Companion.a(r4)
            return r3
        L11:
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L16:
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            r3 = 70
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            return r3
        L22:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            kotlin.Unit r3 = com.apple.android.music.settings2.model.AccountSettingsViewModel.k(r3)
            return r3
        L2d:
            I.r r4 = (I.r) r4
            U0.d r3 = new U0.d
            float r0 = r4.f6840a
            float r1 = r4.f6841b
            float r2 = r4.f6842c
            float r4 = r4.f6843d
            r3.<init>(r0, r1, r2, r4)
            return r3
    }
}
