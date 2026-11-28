package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class F implements Dh.g, com.airbnb.epoxy.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.io.Serializable f40438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f40439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.io.Serializable f40440c;

    public /* synthetic */ F(java.io.Serializable r1, java.lang.Object r2, java.io.Serializable r3) {
            r0 = this;
            r0.f40438a = r1
            r0.f40439b = r2
            r0.f40440c = r3
            r0.<init>()
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r6) {
            r5 = this;
            v6.a r6 = (p434v6.a) r6
            java.io.Serializable r0 = r5.f40438a
            M6.d r0 = (M6.d) r0
            java.util.Vector r6 = r6.a(r0)
            java.lang.Object r0 = r5.f40439b
            java.util.concurrent.atomic.AtomicReference r0 = (java.util.concurrent.atomic.AtomicReference) r0
            if (r6 == 0) goto L29
            int r1 = r6.size()
            java.lang.String[] r2 = new java.lang.String[r1]
            r3 = 0
        L17:
            if (r3 >= r1) goto L26
            java.lang.Object r4 = r6.get(r3)
            v6.a$a r4 = (p434v6.a.C0853a) r4
            java.lang.String r4 = r4.f77396b
            r2[r3] = r4
            int r3 = r3 + 1
            goto L17
        L26:
            r0.set(r2)
        L29:
            android.util.Pair r6 = new android.util.Pair
            java.lang.Object r0 = r0.get()
            java.lang.String[] r0 = (java.lang.String[]) r0
            java.io.Serializable r5 = r5.f40440c
            java.lang.String r5 = (java.lang.String) r5
            r6.<init>(r0, r5)
            return r6
    }

    @Override // com.airbnb.epoxy.e0
    public void i(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3, android.view.View r4, int r5) {
            r1 = this;
            com.apple.android.music.S r2 = (com.apple.android.music.S) r2
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            r2 = 2131363720(0x7f0a0788, float:1.8347257E38)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.shelf
            r4.setTag(r2, r3)
            java.io.Serializable r2 = r1.f40438a
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
            r3 = 0
            if (r2 == 0) goto L22
            com.apple.android.music.mediaapi.models.internals.Title r2 = r2.getTitleWithoutName()
            if (r2 == 0) goto L22
            java.lang.String r2 = r2.getStringForDisplay()
            goto L23
        L22:
            r2 = r3
        L23:
            r0 = 2131363717(0x7f0a0785, float:1.834725E38)
            r4.setTag(r0, r2)
            r2 = 2131363716(0x7f0a0784, float:1.8347249E38)
            r4.setTag(r2, r3)
            java.lang.Object r2 = r1.f40439b
            com.apple.android.music.common.S0 r2 = (com.apple.android.music.common.S0) r2
            java.io.Serializable r1 = r1.f40440c
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            r2.j(r1, r4, r5, r3)
            return
    }
}
