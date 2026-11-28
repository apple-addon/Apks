package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6730a;

    public /* synthetic */ d1(int r1) {
            r0 = this;
            r0.f6730a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r4 = r4.f6730a
            switch(r4) {
                case 0: goto L7b;
                case 1: goto L73;
                case 2: goto L4a;
                case 3: goto L44;
                case 4: goto L36;
                case 5: goto L2f;
                case 6: goto L24;
                case 7: goto L1b;
                case 8: goto L16;
                default: goto L5;
            }
        L5:
            D1.p r4 = new D1.p
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r5, r0)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r4.<init>(r5)
            return r4
        L16:
            w1.L r5 = (p447w1.L) r5
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L1b:
            k0.a r5 = (p213k0.a) r5
            r4 = 0
            r5.e(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L24:
            android.os.Bundle r5 = (android.os.Bundle) r5
            java.lang.String r4 = "com.apple.android.music.playback.metadata.IN_LIBRARY"
            r0 = 2
            r5.putInt(r4, r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L2f:
            o5.a r5 = (p295o5.a) r5
            kotlin.Unit r4 = com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl.e(r5)
            return r4
        L36:
            com.apple.android.music.common.views.ContentArtDancingBarView r5 = (com.apple.android.music.common.views.ContentArtDancingBarView) r5
            java.lang.String r4 = "view"
            kotlin.jvm.internal.l.g(r5, r4)
            r4 = 1
            r5.setPlaying(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L44:
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.intValue()
            return r5
        L4a:
            android.view.View r5 = (android.view.View) r5
            java.lang.String r4 = "it"
            kotlin.jvm.internal.l.g(r5, r4)
            O4.Q r4 = O4.Q.f14693a
            r4.getClass()
            r4 = 2131363875(0x7f0a0823, float:1.8347571E38)
            java.lang.Object r4 = r5.getTag(r4)
            boolean r5 = r4 instanceof java.lang.ref.WeakReference
            if (r5 == 0) goto L6a
            java.lang.ref.WeakReference r4 = (java.lang.ref.WeakReference) r4
            java.lang.Object r4 = r4.get()
            O4.w r4 = (O4.C1812w) r4
            goto L72
        L6a:
            boolean r5 = r4 instanceof O4.C1812w
            if (r5 == 0) goto L71
            O4.w r4 = (O4.C1812w) r4
            goto L72
        L71:
            r4 = 0
        L72:
            return r4
        L73:
            java.util.Map r5 = (java.util.Map) r5
            L0.l r4 = new L0.l
            r4.<init>(r5)
            return r4
        L7b:
            I.p r5 = (I.C1257p) r5
            float r4 = r5.f6814a
            int r4 = java.lang.Math.round(r4)
            float r5 = r5.f6815b
            int r5 = java.lang.Math.round(r5)
            long r0 = (long) r4
            r4 = 32
            long r0 = r0 << r4
            long r4 = (long) r5
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            O1.j r0 = new O1.j
            r0.<init>(r4)
            return r0
    }
}
