package com.apple.android.music.common.activity;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3442h implements p448w2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f41321b;

    public /* synthetic */ C3442h(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f41320a = r2
            r0.f41321b = r1
            r0.<init>()
            return
    }

    @Override // p448w2.a
    public final void accept(java.lang.Object r10) {
            r9 = this;
            java.lang.Object r0 = r9.f41321b
            int r9 = r9.f41320a
            switch(r9) {
                case 0: goto Lf;
                default: goto L7;
            }
        L7:
            java.util.concurrent.atomic.AtomicBoolean r0 = (java.util.concurrent.atomic.AtomicBoolean) r0
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r10 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r10
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager.c(r0, r10)
            return
        Lf:
            com.apple.android.music.storeapi.model.Bag r10 = (com.apple.android.music.storeapi.model.Bag) r10
            int r9 = com.apple.android.music.common.activity.BaseActivity.f41145R0
            com.apple.android.music.common.activity.BaseActivity r0 = (com.apple.android.music.common.activity.BaseActivity) r0
            com.apple.android.music.utils.J0 r9 = r0.f39973j0
            ja.a1 r1 = p202ja.a1.f60659a
            r1.getClass()
            ja.E0 r1 = p202ja.a1.j()
            r2 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            O2.e$a<java.lang.Integer> r4 = p202ja.a1.f60662d
            java.lang.Object r1 = r1.d(r4, r3)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            ja.c r3 = p202ja.C5107c.f60731a
            r3.getClass()
            ja.E0 r3 = p202ja.C5107c.f()
            O2.e$a<java.lang.String> r4 = p202ja.C5107c.f60753p
            java.lang.String r5 = ""
            java.lang.Object r3 = r3.d(r4, r5)
            java.lang.String r3 = (java.lang.String) r3
            r9.getClass()
            r9 = 1
            if (r3 == 0) goto L53
            java.lang.String r4 = "DTIgnite"
            boolean r3 = r3.equalsIgnoreCase(r4)
            if (r3 == 0) goto L53
            r2 = r9
        L53:
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            if (r1 <= 0) goto L63
            java.lang.String r3 = "carrierOfferMonths"
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r8.put(r3, r1)
        L63:
            if (r2 == 0) goto L6c
            java.lang.String r1 = "preloaded"
            java.lang.String r2 = "true"
            r8.put(r1, r2)
        L6c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "financeApp"
            java.lang.String r3 = "baseUrl"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3}
            java.lang.String r10 = r10.urlFromPath(r2)
            java.lang.String r2 = "welcome-carrier"
            java.lang.String r4 = J3.B.a(r1, r10, r2)
            r3 = 0
            r7 = 0
            java.lang.String r5 = "splash"
            r6 = 0
            android.content.Intent r10 = com.apple.android.music.utils.J0.d(r3, r4, r5, r6, r7, r8)
            java.lang.String r1 = "bypassConsumptionOnly"
            r10.putExtra(r1, r9)
            r10.toString()
            r9 = 1001(0x3e9, float:1.403E-42)
            r0.s0(r10, r9)
            return
    }
}
