package Q7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15696a;

    public /* synthetic */ b(int r1) {
            r0 = this;
            r0.f15696a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r13) {
            r12 = this;
            java.lang.String r0 = "context"
            int r12 = r12.f15696a
            switch(r12) {
                case 0: goto Laa;
                case 1: goto L9f;
                case 2: goto L94;
                case 3: goto L79;
                case 4: goto L74;
                case 5: goto L5d;
                case 6: goto L50;
                case 7: goto L28;
                case 8: goto L18;
                default: goto L7;
            }
        L7:
            java.lang.String r12 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r13, r12)
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r12 = r13.intValue()
            K1.h r13 = new K1.h
            r13.<init>(r12)
            return r13
        L18:
            android.content.Context r13 = (android.content.Context) r13
            kotlin.jvm.internal.l.g(r13, r0)
            android.widget.ImageView r12 = new android.widget.ImageView
            r12.<init>(r13)
            android.widget.ImageView$ScaleType r13 = android.widget.ImageView.ScaleType.FIT_XY
            r12.setScaleType(r13)
            return r12
        L28:
            java.util.Map$Entry r13 = (java.util.Map.Entry) r13
            java.lang.String r12 = "<destruct>"
            kotlin.jvm.internal.l.g(r13, r12)
            java.lang.Object r12 = r13.getKey()
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r13 = r13.getValue()
            gk.l r13 = (gk.l) r13
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            hk.Y.a(r12, r0)
            r12 = 58
            r0.append(r12)
            r0.append(r13)
            java.lang.String r12 = r0.toString()
            return r12
        L50:
            w1.L r13 = (p447w1.L) r13
            java.lang.String r12 = "$this$semantics"
            kotlin.jvm.internal.l.g(r13, r12)
            p447w1.H.c(r13)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L5d:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            r13.getClass()
            int r12 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            p202ja.B.f60374B = r13
            ja.B r12 = p202ja.B.f60375a
            ja.E0 r12 = p202ja.B.b()
            O2.e$a<java.lang.Boolean> r0 = p202ja.B.f60376b
            r12.h(r0, r13)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L74:
            z1.Q r13 = (p507z1.Q) r13
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L79:
            c3.b$a r13 = (c3.b.a) r13
            int r12 = androidx.glance.appwidget.MyPackageReplacedReceiver.f31176a
            c3.b$d$a r12 = c3.b.d.r()
            androidx.glance.appwidget.protobuf.x r12 = r12.c()
            c3.b$d r12 = (c3.b.d) r12
            r13.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r13 = r13.f31385b
            c3.b r13 = (p049c3.b) r13
            p049c3.b.w(r13, r12)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L94:
            android.content.Context r13 = (android.content.Context) r13
            kotlin.jvm.internal.l.g(r13, r0)
            com.apple.android.music.common.views.DancingProgressBar r12 = new com.apple.android.music.common.views.DancingProgressBar
            r12.<init>(r13)
            return r12
        L9f:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r12 = r13.booleanValue()
            kotlin.Unit r12 = com.apple.android.music.settings2.model.SettingsViewModel.i(r12)
            return r12
        Laa:
            r2 = r13
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r12 = "message"
            kotlin.jvm.internal.l.g(r2, r12)
            Q7.e r0 = new Q7.e
            Q7.e$a r1 = Q7.e.a.MLI_PROGRESS_INDICATOR
            r12 = 0
            java.lang.Float r5 = java.lang.Float.valueOf(r12)
            r9 = 0
            r10 = 0
            r3 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r11 = 2012(0x7dc, float:2.82E-42)
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
    }
}
