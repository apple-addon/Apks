package com.google.android.gms.cast.framework.media.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ResourceProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.Map f52807a = null;

    static {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1 = 2131231734(0x7f0803f6, float:1.8079557E38)
            java.lang.String r2 = "smallIconDrawableResId"
            r3 = 2131231735(0x7f0803f7, float:1.807956E38)
            java.lang.String r4 = "stopLiveStreamDrawableResId"
            A.b.f(r1, r0, r2, r3, r4)
            r1 = 2131231727(0x7f0803ef, float:1.8079543E38)
            java.lang.String r2 = "pauseDrawableResId"
            r3 = 2131231728(0x7f0803f0, float:1.8079545E38)
            java.lang.String r4 = "playDrawableResId"
            A.b.f(r1, r0, r2, r3, r4)
            r1 = 2131231732(0x7f0803f4, float:1.8079553E38)
            java.lang.String r2 = "skipNextDrawableResId"
            r3 = 2131231733(0x7f0803f5, float:1.8079555E38)
            java.lang.String r4 = "skipPrevDrawableResId"
            A.b.f(r1, r0, r2, r3, r4)
            r1 = 2131231723(0x7f0803eb, float:1.8079535E38)
            java.lang.String r2 = "forwardDrawableResId"
            r3 = 2131231724(0x7f0803ec, float:1.8079537E38)
            java.lang.String r4 = "forward10DrawableResId"
            A.b.f(r1, r0, r2, r3, r4)
            r1 = 2131231725(0x7f0803ed, float:1.807954E38)
            java.lang.String r2 = "forward30DrawableResId"
            r3 = 2131231729(0x7f0803f1, float:1.8079547E38)
            java.lang.String r4 = "rewindDrawableResId"
            A.b.f(r1, r0, r2, r3, r4)
            r1 = 2131231730(0x7f0803f2, float:1.807955E38)
            java.lang.String r2 = "rewind10DrawableResId"
            r3 = 2131231731(0x7f0803f3, float:1.8079551E38)
            java.lang.String r4 = "rewind30DrawableResId"
            A.b.f(r1, r0, r2, r3, r4)
            r1 = 2131231722(0x7f0803ea, float:1.8079533E38)
            java.lang.String r2 = "disconnectDrawableResId"
            r3 = 2131165354(0x7f0700aa, float:1.7944923E38)
            java.lang.String r4 = "notificationImageSizeDimenResId"
            A.b.f(r1, r0, r2, r3, r4)
            r1 = 2132017839(0x7f1402af, float:1.9673968E38)
            java.lang.String r2 = "castingToDeviceStringResId"
            r3 = 2132017874(0x7f1402d2, float:1.9674039E38)
            java.lang.String r4 = "stopLiveStreamStringResId"
            A.b.f(r1, r0, r2, r3, r4)
            r1 = 2132017865(0x7f1402c9, float:1.967402E38)
            java.lang.String r2 = "pauseStringResId"
            r3 = 2132017866(0x7f1402ca, float:1.9674023E38)
            java.lang.String r4 = "playStringResId"
            A.b.f(r1, r0, r2, r3, r4)
            r1 = 2132017871(0x7f1402cf, float:1.9674033E38)
            java.lang.String r2 = "skipNextStringResId"
            r3 = 2132017872(0x7f1402d0, float:1.9674035E38)
            java.lang.String r4 = "skipPrevStringResId"
            A.b.f(r1, r0, r2, r3, r4)
            r1 = 2132017853(0x7f1402bd, float:1.9673996E38)
            java.lang.String r2 = "forwardStringResId"
            r3 = 2132017854(0x7f1402be, float:1.9673998E38)
            java.lang.String r4 = "forward10StringResId"
            A.b.f(r1, r0, r2, r3, r4)
            r1 = 2132017855(0x7f1402bf, float:1.9674E38)
            java.lang.String r2 = "forward30StringResId"
            r3 = 2132017867(0x7f1402cb, float:1.9674025E38)
            java.lang.String r4 = "rewindStringResId"
            A.b.f(r1, r0, r2, r3, r4)
            r1 = 2132017868(0x7f1402cc, float:1.9674027E38)
            java.lang.String r2 = "rewind10StringResId"
            r3 = 2132017869(0x7f1402cd, float:1.9674029E38)
            java.lang.String r4 = "rewind30StringResId"
            A.b.f(r1, r0, r2, r3, r4)
            r1 = 2132017843(0x7f1402b3, float:1.9673976E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "disconnectStringResId"
            r0.put(r2, r1)
            java.util.Map r0 = java.util.Collections.unmodifiableMap(r0)
            com.google.android.gms.cast.framework.media.internal.ResourceProvider.f52807a = r0
            return
    }

    public ResourceProvider() {
            r0 = this;
            r0.<init>()
            return
    }

    @androidx.annotation.Keep
    public static java.lang.Integer findResourceByName(java.lang.String r1) {
            if (r1 != 0) goto L4
            r1 = 0
            return r1
        L4:
            java.util.Map r0 = com.google.android.gms.cast.framework.media.internal.ResourceProvider.f52807a
            java.lang.Object r1 = r0.get(r1)
            java.lang.Integer r1 = (java.lang.Integer) r1
            return r1
    }
}
