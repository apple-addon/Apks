package com.apple.android.music.metrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {
    public static final N8.c.b a(com.apple.android.music.mediaapi.models.Link r3, android.view.View r4, int r5, com.apple.android.music.mediaapi.models.MediaEntity r6) {
            java.lang.String r0 = r6.getId()
            java.lang.String r1 = r3.getLabel()
            java.lang.String r2 = "-"
            java.lang.String r0 = J3.C1334e.a(r0, r2, r1)
            java.lang.String r1 = r6.getId()
            if (r1 != 0) goto L16
            java.lang.String r1 = ""
        L16:
            java.lang.String r1 = A.c.d(r0, r1)
            if (r4 == 0) goto L22
            r2 = 2131363690(0x7f0a076a, float:1.8347196E38)
            r4.setTag(r2, r1)
        L22:
            N8.c$b r4 = new N8.c$b
            r4.<init>()
            r4.f13233a = r0
            r4.f13236d = r5
            java.lang.String r5 = "MenuItem"
            r4.f13234b = r5
            N8.c$c r5 = N8.c.Companion
            r5.getClass()
            r5 = 15
            java.lang.String r5 = N8.c.C0128c.a(r5)
            r4.f13235c = r5
            java.lang.String r5 = r6.getKind()
            r4.f13241i = r5
            java.lang.String r3 = r3.getLabel()
            r4.f13240h = r3
            return r4
    }

    public static final N8.c.b b(com.apple.android.music.mediaapi.models.MediaEntity r1, android.view.View r2, int r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7) {
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r1, r0)
            if (r5 == 0) goto L10
            java.lang.String r0 = r1.getId()
            java.lang.String r5 = A.c.d(r0, r5)
            goto L14
        L10:
            java.lang.String r5 = r1.getId()
        L14:
            if (r2 == 0) goto L1c
            r0 = 2131363690(0x7f0a076a, float:1.8347196E38)
            r2.setTag(r0, r5)
        L1c:
            N8.c$b r2 = new N8.c$b
            r2.<init>()
            java.lang.String r5 = r1.getId()
            r2.f13233a = r5
            r2.f13236d = r3
            r2.f13234b = r4
            N8.c$c r3 = N8.c.Companion
            int r4 = r1.getContentType()
            r3.getClass()
            java.lang.String r3 = N8.c.C0128c.a(r4)
            r2.f13235c = r3
            java.lang.String r3 = r1.getKind()
            r2.f13241i = r3
            if (r7 != 0) goto L46
            java.lang.String r7 = r1.getTitle()
        L46:
            r2.f13240h = r7
            r2.f13245n = r6
            long r3 = java.lang.System.currentTimeMillis()
            r2.b(r3)
            return r2
    }

    public static /* synthetic */ N8.c.b c(com.apple.android.music.mediaapi.models.MediaEntity r2, android.view.View r3, int r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, int r8) {
            r0 = r8 & 16
            r1 = 0
            if (r0 == 0) goto L6
            r6 = r1
        L6:
            r8 = r8 & 32
            if (r8 == 0) goto Lb
            r7 = r1
        Lb:
            r8 = 0
            N8.c$b r2 = b(r2, r3, r4, r5, r6, r7, r8)
            return r2
    }

    public static final java.util.Map d(com.apple.android.music.mediaapi.models.MediaEntity r6, int r7) {
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "locationPosition"
            r0.<init>(r1, r7)
            java.lang.String r7 = r6.getId()
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "id"
            r1.<init>(r2, r7)
            java.lang.String r7 = r6.getTitle()
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "name"
            r2.<init>(r3, r7)
            java.lang.String r7 = r6.getKind()
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "kind"
            r3.<init>(r4, r7)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r7 = "locationType"
            java.lang.String r5 = "shelf"
            r4.<init>(r7, r5)
            java.lang.String r6 = r6.getRecommendationId()
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r7 = "data.reco.dataSetId"
            r5.<init>(r7, r6)
            kotlin.Pair[] r6 = new kotlin.Pair[]{r0, r1, r2, r3, r4, r5}
            java.util.Map r6 = p042bi.H.s(r6)
            return r6
    }

    public static java.util.HashMap e(int r2, java.lang.String r3) {
            r0 = 0
            java.lang.String r1 = "shelf"
            java.util.HashMap r2 = com.apple.android.music.metrics.b.g(r0, r2, r1, r3, r0)
            return r2
    }

    public static final void f(N8.q r12, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType r13, com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType r14, java.lang.String r15, java.lang.String r16, java.util.List<? extends java.util.Map<java.lang.String, ? extends java.lang.Object>> r17, java.util.Map<java.lang.String, ? extends java.lang.Object> r18, java.lang.String r19, java.lang.String r20) {
            java.lang.String r0 = "provider"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "targetType"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "actionType"
            kotlin.jvm.internal.l.g(r14, r0)
            r11 = 512(0x200, float:7.17E-43)
            r10 = 0
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            h(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
    }

    public static final void g(N8.q r13, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType r14, com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType r15, java.lang.String r16, java.lang.String r17, java.util.List<? extends java.util.Map<java.lang.String, ? extends java.lang.Object>> r18, java.util.Map<java.lang.String, ? extends java.lang.Object> r19, java.lang.String r20, java.lang.String r21, java.util.Map<java.lang.String, ? extends java.lang.Object> r22) {
            r0 = r16
            r1 = r20
            r2 = r22
            java.lang.String r3 = "provider"
            kotlin.jvm.internal.l.g(r13, r3)
            java.lang.String r3 = "targetType"
            kotlin.jvm.internal.l.g(r14, r3)
            java.lang.String r3 = "actionType"
            kotlin.jvm.internal.l.g(r15, r3)
            boolean r3 = r13 instanceof com.apple.android.music.common.MainActivity
            if (r3 == 0) goto L1d
            N8.q r13 = com.apple.android.music.metrics.b.p(r13)
        L1d:
            r5 = r13
            boolean r13 = r5.isMetricEnabled()
            if (r13 != 0) goto L25
            return
        L25:
            if (r0 == 0) goto L33
            r13 = 0
            java.lang.String r3 = "sp"
            boolean r13 = Gj.w.E(r0, r3, r13)
            if (r13 == 0) goto L33
            r13 = 0
            r8 = r13
            goto L34
        L33:
            r8 = r0
        L34:
            com.apple.android.music.figarometrics.events.ClickEvent r4 = new com.apple.android.music.figarometrics.events.ClickEvent
            r7 = r14
            r6 = r15
            r9 = r17
            r10 = r18
            r11 = r19
            r12 = r21
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            if (r1 == 0) goto L53
            java.util.HashMap r13 = r4.getEventData()
            java.lang.String r14 = "getEventData(...)"
            kotlin.jvm.internal.l.f(r13, r14)
            java.lang.String r14 = "pageContext"
            r13.put(r14, r1)
        L53:
            if (r2 == 0) goto L63
            boolean r13 = r2.isEmpty()
            if (r13 == 0) goto L5c
            goto L63
        L5c:
            java.util.HashMap r13 = r4.getEventData()
            r13.putAll(r2)
        L63:
            N8.j r13 = N8.j.c()
            r13.d(r4)
            return
    }

    public static /* synthetic */ void h(N8.q r2, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType r3, com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType r4, java.lang.String r5, java.lang.String r6, java.util.List r7, java.util.Map r8, java.lang.String r9, java.lang.String r10, java.util.LinkedHashMap r11, int r12) {
            r0 = r12 & 16
            r1 = 0
            if (r0 == 0) goto L6
            r6 = r1
        L6:
            r0 = r12 & 32
            if (r0 == 0) goto Lb
            r7 = r1
        Lb:
            r0 = r12 & 64
            if (r0 == 0) goto L10
            r8 = r1
        L10:
            r0 = r12 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L15
            r9 = r1
        L15:
            r0 = r12 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L1a
            r10 = r1
        L1a:
            r12 = r12 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto L1f
            r11 = r1
        L1f:
            g(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
    }

    public static final void i(java.lang.Object r1, java.util.Map<java.lang.String, ? extends java.lang.Object> r2) {
            N8.q r1 = com.apple.android.music.metrics.b.p(r1)
            java.lang.String r0 = "getMetricsProvider(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            boolean r0 = r1.isPageReadyForMetric()
            if (r0 == 0) goto L31
            boolean r0 = r1.isMetricEnabled()
            if (r0 == 0) goto L31
            com.apple.android.music.figarometrics.events.PageEvent r0 = new com.apple.android.music.figarometrics.events.PageEvent
            r0.<init>(r1)
            if (r2 == 0) goto L2a
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto L23
            goto L2a
        L23:
            java.util.HashMap r1 = r0.getEventData()
            r1.putAll(r2)
        L2a:
            N8.j r1 = N8.j.c()
            r1.d(r0)
        L31:
            return
    }
}
