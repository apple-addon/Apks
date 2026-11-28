package K;

/* JADX INFO: renamed from: K.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1570y0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9846a;

    public /* synthetic */ C1570y0(int r1) {
            r0 = this;
            r0.f9846a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            java.lang.String r0 = "it"
            int r1 = r1.f9846a
            switch(r1) {
                case 0: goto L6d;
                case 1: goto L62;
                case 2: goto L56;
                case 3: goto L45;
                case 4: goto L40;
                case 5: goto L35;
                case 6: goto L2e;
                case 7: goto L22;
                case 8: goto L18;
                default: goto L7;
            }
        L7:
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r2, r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r1 = r2.intValue()
            K1.f$b r2 = new K1.f$b
            r2.<init>(r1)
            return r2
        L18:
            D7.p r2 = (D7.p) r2
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r1 = r2.getContentType()
            return r1
        L22:
            m7.d r2 = (p258m7.d) r2
            kotlin.jvm.internal.l.g(r2, r0)
            int r1 = r2.f65125b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        L2e:
            gk.z r2 = (gk.z) r2
            kotlin.Unit r1 = com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt.i(r2)
            return r1
        L35:
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r1 = r2.intValue()
            java.lang.CharSequence r1 = com.apple.mediaservices.amskit.bindings.GenerateTasksKt.a(r1)
            return r1
        L40:
            java.lang.Void r2 = (java.lang.Void) r2
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L45:
            w1.L r2 = (p447w1.L) r2
            java.util.HashMap<java.lang.String, java.lang.String> r1 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            java.lang.String r1 = "$this$semantics"
            kotlin.jvm.internal.l.g(r2, r1)
            r1 = 8
            p447w1.H.n(r2, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L56:
            w1.L r2 = (p447w1.L) r2
            vi.l<java.lang.Object>[] r1 = p447w1.H.f80111a
            w1.K<kotlin.Unit> r1 = p447w1.D.f80070e
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r2.d(r1, r0)
            return r0
        L62:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r1 = r2.booleanValue()
            kotlin.Unit r1 = com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.i(r1)
            return r1
        L6d:
            m1.y0$a r2 = (m1.y0.a) r2
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
