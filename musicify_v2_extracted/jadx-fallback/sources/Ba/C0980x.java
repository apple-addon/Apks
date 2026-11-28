package Ba;

/* JADX INFO: renamed from: Ba.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0980x implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1209e;

    public /* synthetic */ C0980x(Ba.C.d r2, int r3, p252m1.A r4, p506z0.InterfaceC7000t0 r5) {
            r1 = this;
            r0 = 0
            r1.f1205a = r0
            r1.<init>()
            r1.f1207c = r2
            r1.f1206b = r3
            r1.f1208d = r4
            r1.f1209e = r5
            return
    }

    public /* synthetic */ C0980x(com.apple.android.music.player.fragment.Z r2, J4.RunnableC1379c r3, p338q8.AbstractC6199xb r4, int r5) {
            r1 = this;
            r0 = 1
            r1.f1205a = r0
            r1.<init>()
            r1.f1207c = r2
            r1.f1208d = r3
            r1.f1209e = r4
            r1.f1206b = r5
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r8) {
            r7 = this;
            int r0 = r7.f1205a
            switch(r0) {
                case 0: goto L37;
                default: goto L5;
            }
        L5:
            android.view.View r8 = (android.view.View) r8
            java.lang.Object r0 = r7.f1207c
            com.apple.android.music.player.fragment.Z r0 = (com.apple.android.music.player.fragment.Z) r0
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r0 = r0.f46724a
            android.widget.PopupWindow r1 = r0.f46567l1
            r1.dismiss()
            java.lang.Object r1 = r7.f1208d
            J4.c r1 = (J4.RunnableC1379c) r1
            r1.run()
            java.lang.Object r1 = r7.f1209e
            q8.xb r1 = (p338q8.AbstractC6199xb) r1
            android.widget.LinearLayout r1 = r1.f73855X
            r2 = 0
            r1.setVisibility(r2)
            int r8 = r8.getWidth()
            int r8 = -r8
            int r7 = r7.f1206b
            int r8 = r8 - r7
            android.widget.PopupWindow r7 = r0.f46567l1
            q8.X4 r0 = r0.f46566l0
            android.widget.ImageView r0 = r0.f71515o0
            r7.showAsDropDown(r0, r8, r2)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L37:
            m1.A r8 = (p252m1.A) r8
            java.lang.String r0 = "lc"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.Object r0 = r7.f1207c
            Ba.C$d r0 = (Ba.C.d) r0
            oi.l<m1.A, kotlin.Unit> r0 = r0.f1005d
            if (r0 == 0) goto L49
            r0.invoke(r8)
        L49:
            int r0 = r7.f1206b
            if (r0 != 0) goto L8b
            java.lang.Object r0 = r7.f1208d
            m1.A r0 = (p252m1.A) r0
            if (r0 == 0) goto L8b
            boolean r1 = r0.b()
            r2 = 1
            if (r1 != r2) goto L8b
            r1 = 0
            long r3 = r8.y(r1)
            long r5 = r8.a()
            long r5 = O1.m.c(r5)
            U0.d r8 = L0.a.e(r3, r5)
            long r1 = r0.y(r1)
            long r3 = r0.a()
            long r3 = O1.m.c(r3)
            U0.d r0 = L0.a.e(r1, r3)
            boolean r8 = r8.i(r0)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            java.lang.Object r7 = r7.f1209e
            z0.t0 r7 = (p506z0.InterfaceC7000t0) r7
            r7.setValue(r8)
        L8b:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
