package com.apple.android.music.pushnotifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class InappQueryResultAddOn {
    public static final java.lang.String ADD_ON_KEY = "com.apple.android.music.pushnotifications.InappQueryResultAddOn";
    private com.apple.android.music.model.notifications.BannerTargetLocation bannerTarget;

    public InappQueryResultAddOn(com.apple.android.music.model.notifications.BannerTargetLocation r1) {
            r0 = this;
            r0.<init>()
            r0.bannerTarget = r1
            return
    }

    public static /* synthetic */ p522zh.m a(com.apple.android.music.pushnotifications.InappQueryResultAddOn r0, p076d8.a r1) {
            zh.m r0 = r0.lambda$performAddOn$0(r1)
            return r0
    }

    private p522zh.m lambda$performAddOn$0(p076d8.a r4) throws java.lang.Throwable {
            r3 = this;
            com.apple.android.music.common.O0 r4 = new com.apple.android.music.common.O0
            com.apple.android.music.model.notifications.BannerTargetLocation r3 = r3.bannerTarget
            r4.<init>()
            r0 = 1112(0x458, float:1.558E-42)
            r4.f40608e = r0
            r0 = 0
            r4.f40609f = r0
            r4.f40606c = r3
            com.apple.android.music.model.notifications.BannerTargetLocation r1 = com.apple.android.music.model.notifications.BannerTargetLocation.Default
            if (r3 == r1) goto L18
            com.apple.android.music.model.notifications.BannerTargetLocation r2 = com.apple.android.music.model.notifications.BannerTargetLocation.Unknown
            if (r3 != r2) goto L1a
        L18:
            r4.f42691b = r0
        L1a:
            java.util.Objects.toString(r3)
            lb.b r3 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r3 = r3.a()
            boolean r3 = r3.isLoggedIn()
            if (r3 == 0) goto L64
            com.apple.android.music.model.notifications.BannerTargetLocation r3 = r4.f40606c
            if (r3 == r1) goto L5f
            com.apple.android.music.model.notifications.BannerTargetLocation r1 = com.apple.android.music.model.notifications.BannerTargetLocation.Unknown
            if (r3 != r1) goto L34
            goto L5f
        L34:
            java.util.Objects.toString(r3)
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.model.notifications.NotificationsDB r1 = com.apple.android.music.model.notifications.InappNotificationsDB.getInstance(r1)
            r4.f42691b = r0
            java.lang.String r3 = r3.getLocation()
            zh.m r3 = r1.getNotificationSingle(r3)
            com.apple.android.music.common.M0 r0 = new com.apple.android.music.common.M0
            r0.<init>(r4)
            Mh.l r3 = r3.h(r0)
            com.apple.android.music.common.L0 r0 = new com.apple.android.music.common.L0
            r0.<init>(r4)
            Mh.n r4 = new Mh.n
            r4.<init>(r3, r0)
            return r4
        L5f:
            r4.f40609f = r0
            r4.f42691b = r0
            goto L77
        L64:
            r3 = 1
            r4.f42691b = r3
            r4.f40609f = r0
            com.apple.android.music.model.notifications.BannerTargetLocation r3 = r4.f40606c
            java.util.Objects.toString(r3)
            com.apple.android.music.common.N0 r3 = new com.apple.android.music.common.N0
            r3.<init>(r4)
            r4.f40607d = r3
            r4.f40609f = r0
        L77:
            Mh.k r3 = p522zh.m.g(r4)
            return r3
    }

    public java.util.List<java.lang.String> getDependenciesKeys() {
            r0 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
    }

    public java.lang.String getKey() {
            r0 = this;
            java.lang.String r0 = com.apple.android.music.pushnotifications.InappQueryResultAddOn.ADD_ON_KEY
            return r0
    }

    public Dh.g<p076d8.a, p522zh.m<?>> performAddOn() {
            r1 = this;
            J4.H0 r0 = new J4.H0
            r0.<init>(r1)
            return r0
    }
}
