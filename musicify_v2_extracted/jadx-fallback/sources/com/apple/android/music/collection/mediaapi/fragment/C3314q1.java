package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3314q1 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39271e;

    public /* synthetic */ C3314q1(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, int r5) {
            r0 = this;
            r0.f39267a = r5
            r0.f39268b = r1
            r0.f39269c = r2
            r0.f39270d = r3
            r0.f39271e = r4
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r12 = this;
            java.lang.Object r0 = r12.f39271e
            java.lang.Object r1 = r12.f39270d
            r2 = 0
            java.lang.Object r3 = r12.f39269c
            java.lang.Object r4 = r12.f39268b
            int r12 = r12.f39267a
            switch(r12) {
                case 0: goto L22;
                default: goto Le;
            }
        Le:
            oi.a r4 = (p308oi.a) r4
            r4.invoke()
            com.apple.android.music.common.t0 r3 = (com.apple.android.music.common.C3492t0) r3
            if (r3 == 0) goto L1f
            r12 = 0
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            android.view.View r0 = (android.view.View) r0
            r3.a0(r1, r0, r12, r2)
        L1f:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L22:
            p1.a1 r4 = (p312p1.InterfaceC5645a1) r4
            if (r4 == 0) goto L29
            r4.b()
        L29:
            java.util.HashMap<java.lang.String, java.lang.String> r12 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            r4 = r3
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r4 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r4
            r4.D1()
            com.apple.android.music.collection.mediaapi.fragment.C1 r12 = new com.apple.android.music.collection.mediaapi.fragment.C1
            r12.<init>(r4, r2)
            Nj.G r1 = (Nj.G) r1
            r3 = 3
            Nj.J0 r12 = Nj.C1699g.c(r1, r2, r2, r12, r3)
            com.apple.android.music.collection.mediaapi.fragment.B1 r5 = new com.apple.android.music.collection.mediaapi.fragment.B1
            oi.l r0 = (p308oi.l) r0
            r5.<init>(r0, r12, r4, r2)
            Nj.C1699g.c(r1, r2, r2, r5, r3)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            r9 = 0
            r10 = 0
            r7 = 0
            java.lang.String r8 = "Next"
            r11 = 492(0x1ec, float:6.9E-43)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.C1(r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
