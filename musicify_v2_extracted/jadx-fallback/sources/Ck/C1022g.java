package Ck;

/* JADX INFO: renamed from: Ck.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1022g implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2328f;

    public /* synthetic */ C1022g(Nj.G r2, Q.k r3, p308oi.a r4, p506z0.InterfaceC7000t0 r5, p506z0.InterfaceC7000t0 r6) {
            r1 = this;
            r0 = 0
            r1.f2323a = r0
            r1.<init>()
            r1.f2324b = r4
            r1.f2325c = r5
            r1.f2327e = r2
            r1.f2328f = r3
            r1.f2326d = r6
            return
    }

    public /* synthetic */ C1022g(com.apple.android.music.radio2.w r2, java.util.List r3, com.apple.android.music.mediaapi.models.MediaEntity[] r4, java.util.Map r5, R7.a r6) {
            r1 = this;
            r0 = 1
            r1.f2323a = r0
            r1.<init>()
            r1.f2324b = r2
            r1.f2325c = r3
            r1.f2326d = r4
            r1.f2327e = r5
            r1.f2328f = r6
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r7 = this;
            java.lang.Object r0 = r7.f2325c
            java.lang.Object r1 = r7.f2327e
            java.lang.Object r2 = r7.f2326d
            java.lang.Object r3 = r7.f2328f
            r4 = 0
            java.lang.Object r5 = r7.f2324b
            int r7 = r7.f2323a
            switch(r7) {
                case 0: goto L58;
                default: goto L10;
            }
        L10:
            com.apple.android.music.model.notifications.BannerTargetLocation r7 = com.apple.android.music.radio2.w.f48228U
            com.apple.android.music.radio2.w r5 = (com.apple.android.music.radio2.w) r5
            r5.removeErrorPage()
            androidx.fragment.app.t r7 = r5.getActivity()
            boolean r6 = r7 instanceof com.apple.android.music.common.MainContentActivity
            if (r6 == 0) goto L22
            com.apple.android.music.common.MainContentActivity r7 = (com.apple.android.music.common.MainContentActivity) r7
            goto L23
        L22:
            r7 = r4
        L23:
            if (r7 == 0) goto L30
            androidx.navigation.fragment.NavHostFragment r7 = r7.b()
            if (r7 == 0) goto L30
            java.lang.String r7 = r7.getTag()
            goto L31
        L30:
            r7 = r4
        L31:
            java.lang.String r6 = "RADIO"
            boolean r7 = kotlin.jvm.internal.l.c(r7, r6)
            if (r7 == 0) goto L3c
            r4 = r3
            R7.a r4 = (R7.a) r4
        L3c:
            com.apple.android.music.radio2.RadioEpoxyController r7 = r5.f48236h
            if (r7 == 0) goto L48
            com.apple.android.music.radio2.x r3 = new com.apple.android.music.radio2.x
            r3.<init>(r5)
            r7.addModelBuildListener(r3)
        L48:
            com.apple.android.music.radio2.RadioEpoxyController r7 = r5.f48236h
            if (r7 == 0) goto L55
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r2
            java.util.Map r1 = (java.util.Map) r1
            java.util.List r0 = (java.util.List) r0
            r7.setData(r0, r2, r1, r4)
        L55:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L58:
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r7 = r0.getValue()
            Q.b r7 = (Q.b) r7
            if (r7 == 0) goto L6f
            Ck.i$b r0 = new Ck.i$b
            Q.k r3 = (Q.k) r3
            r0.<init>(r3, r7, r4)
            r7 = 3
            Nj.G r1 = (Nj.G) r1
            Nj.C1699g.c(r1, r4, r4, r0, r7)
        L6f:
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            java.lang.Object r7 = r2.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L82
            oi.a r5 = (p308oi.a) r5
            r5.invoke()
        L82:
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            r2.setValue(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
