package Dc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2850a;

    public /* synthetic */ a(int r1) {
            r0 = this;
            r0.f2850a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r11) {
            r10 = this;
            int r10 = r10.f2850a
            switch(r10) {
                case 0: goto L62;
                case 1: goto L5a;
                case 2: goto L51;
                case 3: goto L46;
                case 4: goto L2e;
                case 5: goto L27;
                case 6: goto L20;
                case 7: goto L1b;
                case 8: goto L14;
                case 9: goto Lf;
                default: goto L5;
            }
        L5:
            w1.L r11 = (p447w1.L) r11
            java.lang.String r10 = "$this$semantics"
            kotlin.jvm.internal.l.g(r11, r10)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        Lf:
            E1.p r11 = (E1.C1057p) r11
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L14:
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Result r11 = (com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Result) r11
            com.apple.mediaservices.amskit.network.HTTPResponse r10 = com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.a(r11)
            return r10
        L1b:
            java.lang.Throwable r11 = (java.lang.Throwable) r11
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L20:
            java.lang.Throwable r11 = (java.lang.Throwable) r11
            v6.a r10 = com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.a(r11)
            return r10
        L27:
            o5.a r11 = (p295o5.a) r11
            java.util.List r10 = com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl.j(r11)
            return r10
        L2e:
            r0 = r11
            X0.e r0 = (X0.e) r0
            java.lang.String r10 = "$this$onDrawBehind"
            kotlin.jvm.internal.l.g(r0, r10)
            long r1 = V0.C2558y.f23304b
            r7 = 0
            r8 = 0
            r3 = 0
            r5 = 0
            r9 = 126(0x7e, float:1.77E-43)
            X0.e.u1(r0, r1, r3, r5, r7, r8, r9)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L46:
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r10 = r11.intValue()
            kotlin.Unit r10 = com.apple.android.music.settings2.model.SettingsViewModel.s(r10)
            return r10
        L51:
            I.o r11 = (I.C1255o) r11
            float r10 = r11.f6810a
            java.lang.Float r10 = java.lang.Float.valueOf(r10)
            return r10
        L5a:
            G5.p r11 = (G5.p) r11
            java.lang.String r10 = "it"
            kotlin.jvm.internal.l.g(r11, r10)
            return r11
        L62:
            com.apple.mediaservices.amskit.bindings.StringVector r11 = (com.apple.mediaservices.amskit.bindings.StringVector) r11
            java.util.List r10 = com.apple.mediaservices.amskit.itfe.ITFEProvider.a(r11)
            return r10
    }
}
