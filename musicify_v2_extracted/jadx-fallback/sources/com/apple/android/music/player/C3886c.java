package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3886c implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f46342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f46343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f46344d;

    public /* synthetic */ C3886c(java.lang.String r2, p509z3.y r3, com.apple.android.music.model.PlaybackItem r4) {
            r1 = this;
            r0 = 0
            r1.f46341a = r0
            r1.<init>()
            r1.f46342b = r2
            r1.f46343c = r3
            com.apple.android.music.model.BaseContentItem r4 = (com.apple.android.music.model.BaseContentItem) r4
            r1.f46344d = r4
            return
    }

    public /* synthetic */ C3886c(p506z0.InterfaceC7000t0 r2, p506z0.InterfaceC7000t0 r3, p506z0.InterfaceC7000t0 r4) {
            r1 = this;
            r0 = 1
            r1.f46341a = r0
            r1.<init>()
            r1.f46342b = r2
            r1.f46343c = r3
            r1.f46344d = r4
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            int r0 = r4.f46341a
            switch(r0) {
                case 0: goto L40;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r4.f46342b
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L3a
            java.lang.Object r0 = r4.f46343c
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L3a
            java.lang.Object r4 = r4.f46344d
            z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
            java.lang.Object r4 = r4.getValue()
            androidx.lifecycle.u$b r4 = (androidx.lifecycle.AbstractC2922u.b) r4
            androidx.lifecycle.u$b r0 = androidx.lifecycle.AbstractC2922u.b.RESUMED
            boolean r4 = r4.a(r0)
            if (r4 != 0) goto L38
            goto L3a
        L38:
            r4 = 0
            goto L3b
        L3a:
            r4 = 1
        L3b:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        L40:
            android.os.Handler r0 = com.apple.android.music.player.C3890e.f46362d
            J4.g4 r1 = new J4.g4
            java.lang.Object r2 = r4.f46342b
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r4.f46344d
            com.apple.android.music.model.BaseContentItem r3 = (com.apple.android.music.model.BaseContentItem) r3
            java.lang.Object r4 = r4.f46343c
            z3.y r4 = (p509z3.y) r4
            r1.<init>(r2, r4, r3)
            r0.post(r1)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
