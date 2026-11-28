package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3318s0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39285e;

    public /* synthetic */ C3318s0(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, int r5) {
            r0 = this;
            r0.f39281a = r5
            r0.f39282b = r1
            r0.f39283c = r2
            r0.f39284d = r3
            r0.f39285e = r4
            r0.<init>()
            return
    }

    public /* synthetic */ C3318s0(java.util.List r2, p506z0.InterfaceC7000t0 r3, N8.q r4, p308oi.l r5) {
            r1 = this;
            r0 = 2
            r1.f39281a = r0
            r1.<init>()
            r1.f39282b = r2
            r1.f39284d = r3
            r1.f39283c = r4
            r1.f39285e = r5
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r18 = this;
            r0 = r18
            r1 = 0
            r2 = 1
            java.lang.Object r3 = r0.f39285e
            java.lang.Object r4 = r0.f39284d
            java.lang.Object r5 = r0.f39283c
            java.lang.Object r6 = r0.f39282b
            int r0 = r0.f39281a
            switch(r0) {
                case 0: goto L9b;
                case 1: goto L85;
                default: goto L11;
            }
        L11:
            java.util.List r6 = (java.util.List) r6
            int r0 = r6.size()
            r7 = r5
            N8.q r7 = (N8.q) r7
            if (r0 <= r2) goto L42
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
            r4.setValue(r0)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r8 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r9 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ACTION_SHEET
            java.lang.Object r0 = p042bi.v.d0(r6)
            com.apple.android.music.mediaapi.models.Ticket r0 = (com.apple.android.music.mediaapi.models.Ticket) r0
            if (r0 == 0) goto L33
            java.lang.String r1 = r0.getVendor()
        L33:
            r11 = r1
            r15 = 0
            r16 = 0
            java.lang.String r10 = "GetTickets"
            r12 = 0
            r13 = 0
            r14 = 0
            r17 = 992(0x3e0, float:1.39E-42)
            com.apple.android.music.metrics.c.h(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            goto L82
        L42:
            java.lang.Object r0 = p042bi.v.d0(r6)
            com.apple.android.music.mediaapi.models.Ticket r0 = (com.apple.android.music.mediaapi.models.Ticket) r0
            if (r0 == 0) goto L4f
            java.lang.String r0 = r0.getUrl()
            goto L50
        L4f:
            r0 = r1
        L50:
            if (r0 == 0) goto L57
            oi.l r3 = (p308oi.l) r3
            r3.invoke(r0)
        L57:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r8 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r9 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ACTION_SHEET
            java.lang.Object r0 = p042bi.v.d0(r6)
            com.apple.android.music.mediaapi.models.Ticket r0 = (com.apple.android.music.mediaapi.models.Ticket) r0
            if (r0 == 0) goto L69
            java.lang.String r0 = r0.getVendor()
            r10 = r0
            goto L6a
        L69:
            r10 = r1
        L6a:
            java.lang.Object r0 = p042bi.v.d0(r6)
            com.apple.android.music.mediaapi.models.Ticket r0 = (com.apple.android.music.mediaapi.models.Ticket) r0
            if (r0 == 0) goto L76
            java.lang.String r1 = r0.getVendor()
        L76:
            r11 = r1
            r15 = 0
            r16 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r17 = 992(0x3e0, float:1.39E-42)
            com.apple.android.music.metrics.c.h(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
        L82:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L85:
            com.apple.android.music.library2.J$a r0 = com.apple.android.music.library2.J.f44065t
            Ck.C r0 = new Ck.C
            com.apple.android.music.library2.J r6 = (com.apple.android.music.library2.J) r6
            r1 = 4
            r0.<init>(r6, r1)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r5 = (java.lang.String) r5
            r6.showResponseErrorPage(r5, r4, r3, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L9b:
            p1.a1 r6 = (p312p1.InterfaceC5645a1) r6
            if (r6 == 0) goto La2
            r6.b()
        La2:
            java.util.HashMap<java.lang.String, java.lang.String> r0 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r5 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment) r5
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r5.x1()
            int r0 = r0.getCurrentCoverIndex()
            if (r0 != 0) goto Lf8
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r5.x1()
            Qj.x0 r0 = r0.getArtworkCovers()
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto Leb
            int r6 = r0.size()
            if (r6 <= r2) goto Leb
            r6 = 0
            java.lang.Object r0 = p042bi.v.e0(r6, r0)
            n7.a$a r0 = (p277n7.a.C0776a) r0
            if (r0 == 0) goto Lda
            java.util.List<java.lang.String> r0 = r0.f65772i
            if (r0 == 0) goto Lda
            java.lang.Object r0 = p042bi.v.e0(r6, r0)
            java.lang.String r0 = (java.lang.String) r0
            goto Ldb
        Lda:
            r0 = r1
        Ldb:
            if (r0 == 0) goto Le3
            int r0 = r0.length()
            if (r0 != 0) goto Leb
        Le3:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r5.x1()
            r0.setCoverSelected(r2)
            goto Lf8
        Leb:
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            java.lang.Object r0 = r3.getValue()
            java.lang.String r0 = (java.lang.String) r0
            z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.w1(r5, r1, r0, r4)
        Lf8:
            z0.C0 r0 = r5.f38842a
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.setValue(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
