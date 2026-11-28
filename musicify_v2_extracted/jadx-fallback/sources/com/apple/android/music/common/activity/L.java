package com.apple.android.music.common.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.notifications.Button f41227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f41228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.activity.PlayerActivity f41229c;

    public L(com.apple.android.music.common.activity.PlayerActivity r1, com.apple.android.music.model.notifications.Button r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f41229c = r1
            r0.f41227a = r2
            r0.f41228b = r3
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            com.apple.android.music.model.notifications.Button r2 = r1.f41227a
            gk.l r0 = r2.getMetrics()
            if (r0 == 0) goto L11
            gk.l r2 = r2.getMetrics()
            java.lang.String r2 = r2.toString()
            goto L12
        L11:
            r2 = 0
        L12:
            if (r2 == 0) goto L32
            com.apple.android.music.figarometrics.events.Event r0 = new com.apple.android.music.figarometrics.events.Event
            r0.<init>(r2)
            java.util.HashMap r2 = r0.getEventData()
            if (r2 == 0) goto L32
            java.util.HashMap r2 = r0.getEventData()
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L32
            com.apple.android.music.metrics.b r2 = com.apple.android.music.metrics.b.INSTANCE
            N8.j r2 = N8.j.c()
            r2.d(r0)
        L32:
            java.lang.String r2 = r1.f41228b
            if (r2 == 0) goto L4e
            android.net.Uri r2 = android.net.Uri.parse(r2)
            com.apple.android.music.common.activity.PlayerActivity r1 = r1.f41229c
            r0 = 0
            M9.s$a r2 = com.apple.android.music.utils.c1.a(r1, r2, r0)
            boolean r0 = M9.s.a(r1, r2)
            if (r0 != 0) goto L4e
            android.content.Intent r2 = r2.f12368b
            r0 = 1001(0x3e9, float:1.403E-42)
            r1.s0(r2, r0)
        L4e:
            return
    }
}
