package Xa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26103c;

    public /* synthetic */ a(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f26101a = r2
            r0.f26102b = r1
            r0.f26103c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r13 = this;
            java.lang.Object r0 = r13.f26103c
            java.lang.Object r1 = r13.f26102b
            int r13 = r13.f26101a
            switch(r13) {
                case 0: goto L95;
                case 1: goto L43;
                case 2: goto L25;
                default: goto L9;
            }
        L9:
            oi.a r1 = (p308oi.a) r1
            r1.invoke()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            r10 = 0
            r11 = 0
            r2 = r0
            N8.q r2 = (N8.q) r2
            java.lang.String r5 = "LocationFilter"
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r12 = 1008(0x3f0, float:1.413E-42)
            com.apple.android.music.metrics.c.h(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L25:
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r1.setValue(r13)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DISMISS
            r2 = r0
            N8.q r2 = (N8.q) r2
            r10 = 0
            r11 = 0
            java.lang.String r5 = "Close"
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r12 = 1008(0x3f0, float:1.413E-42)
            com.apple.android.music.metrics.c.h(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L43:
            int r13 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r13 = r0.getValue()
            com.apple.android.music.mediaapi.models.Album r13 = (com.apple.android.music.mediaapi.models.Album) r13
            com.apple.android.music.collection2.fragment.AlbumPageFragment r1 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r1
            if (r13 != 0) goto L52
            goto L92
        L52:
            r0 = 0
            r2 = 0
            com.apple.android.music.model.CollectionItemView r13 = r13.toCollectionItemView(r0, r2)
            if (r13 != 0) goto L5b
            goto L92
        L5b:
            java.lang.String r0 = r13.getShortUrl()
            if (r0 != 0) goto L65
            java.lang.String r0 = r13.getUrl()
        L65:
            if (r0 == 0) goto L72
            int r0 = r0.length()
            if (r0 != 0) goto L6e
            goto L72
        L6e:
            r1.C1(r13)
            goto L92
        L72:
            android.content.Context r0 = r1.getContext()
            if (r0 != 0) goto L79
            goto L92
        L79:
            Jh.b r2 = r1.f39677f
            if (r2 == 0) goto L80
            Eh.b.a(r2)
        L80:
            r2 = 1
            zh.g r0 = W7.c.a(r0, r13, r2)
            com.apple.android.music.collection2.fragment.A r2 = new com.apple.android.music.collection2.fragment.A
            r2.<init>(r1, r13)
            com.apple.android.music.collection2.fragment.B<T> r13 = com.apple.android.music.collection2.fragment.B.f39740a
            Jh.b r13 = r0.a(r2, r13)
            r1.f39677f = r13
        L92:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L95:
            Xa.b$a r2 = new Xa.b$a
            r4 = r0
            Xa.b r4 = (Xa.b) r4
            java.lang.String r7 = "lookupVisibleProfiles()V"
            r8 = 0
            r3 = 0
            java.lang.Class<Xa.b> r5 = Xa.b.class
            java.lang.String r6 = "lookupVisibleProfiles"
            r2.<init>(r3, r4, r5, r6, r7, r8)
            java.lang.String r13 = "owner"
            androidx.lifecycle.C r1 = (androidx.lifecycle.C) r1
            kotlin.jvm.internal.l.g(r1, r13)
            r5 = r2
            r2 = r1
            kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
            r1.<init>()
            com.apple.android.music.utils.W0 r0 = new com.apple.android.music.utils.W0
            r3 = 500(0x1f4, double:2.47E-321)
            r0.<init>(r1, r2, r3, r5)
            return r0
    }
}
