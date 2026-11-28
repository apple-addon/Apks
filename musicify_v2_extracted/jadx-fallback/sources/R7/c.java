package R7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements Dh.g<R7.a, R7.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.Q0 f16951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.notifications.BannerTargetLocation f16952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ R7.e f16953c;

    public c(R7.e r1, com.apple.android.music.common.Q0 r2, com.apple.android.music.model.notifications.BannerTargetLocation r3) {
            r0 = this;
            r0.<init>()
            r0.f16953c = r1
            r0.f16951a = r2
            r0.f16952b = r3
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public final R7.a mo3apply(R7.a r6) throws java.lang.Throwable {
            r5 = this;
            R7.a r6 = (R7.a) r6
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            if (r0 == r1) goto Ldb
            com.apple.android.music.common.Q0 r0 = r5.f16951a
            boolean r1 = r0.a()
            R7.e r2 = r5.f16953c
            if (r1 == 0) goto L73
            Qb.a r1 = Qb.a.f15781a
            r1.getClass()
            boolean r1 = Qb.a.i()
            if (r1 == 0) goto L28
            boolean r1 = Qb.a.j()
            if (r1 != 0) goto L28
            goto L73
        L28:
            com.apple.android.music.model.notifications.BannerTargetLocation r0 = com.apple.android.music.model.notifications.BannerTargetLocation.Default
            com.apple.android.music.model.notifications.BannerTargetLocation r5 = r5.f16952b
            if (r5 == r0) goto L72
            com.apple.android.music.model.notifications.BannerTargetLocation r0 = com.apple.android.music.model.notifications.BannerTargetLocation.Unknown
            if (r5 == r0) goto L72
            r2.getClass()
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.model.notifications.NotificationsDB r0 = com.apple.android.music.model.notifications.InappNotificationsDB.getInstance(r0)
            java.lang.String r5 = r5.getLocation()
            zh.m r5 = r0.getNotificationSingle(r5)
            R7.b r0 = new R7.b
            r0.<init>()
            r5.getClass()
            Mh.n r1 = new Mh.n
            r1.<init>(r5, r0)
            java.lang.Object r5 = r1.d()
            com.apple.android.music.model.notifications.InappPayload r5 = (com.apple.android.music.model.notifications.InappPayload) r5
            if (r5 == 0) goto L72
            com.apple.android.music.model.notifications.InappPayload r0 = R7.e.f16954a
            if (r5 == r0) goto L72
            com.apple.android.music.model.notifications.BannerTargetLocation r0 = r5.getBannerTarget()
            java.util.Objects.toString(r0)
            r5.getTitle()
            R7.g r0 = new R7.g
            r0.<init>(r5)
            r6.r(r0)
        L72:
            return r6
        L73:
            r2.getClass()
            java.util.concurrent.Semaphore r5 = new java.util.concurrent.Semaphore
            r1 = 0
            r5.<init>(r1)
            Qb.a r2 = Qb.a.f15781a
            r2.getClass()
            java.lang.String r2 = "FUSE.UpsellBanner.Subscribe.Long"
            java.lang.String r2 = Qb.a.f(r2)
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            r4 = 2132018189(0x7f14040d, float:1.9674678E38)
            r3.getString(r4)
            r0.getClass()
            Qj.y0 r0 = p202ja.a1.f60657H
            java.lang.Object r0 = r0.getValue()
            O2.e r0 = (O2.e) r0
            if (r0 == 0) goto Laa
            O2.e$a<java.lang.String> r3 = p202ja.a1.f60675r
            java.lang.Object r0 = r0.c(r3)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto Lac
        Laa:
            java.lang.String r0 = ""
        Lac:
            boolean r3 = r0.isEmpty()
            if (r3 == 0) goto Lb3
            r0 = 0
        Lb3:
            if (r0 != 0) goto Lc0
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r3 = 2132018190(0x7f14040e, float:1.967468E38)
            java.lang.String r0 = r0.getString(r3)
        Lc0:
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto Lc7
            r2 = r0
        Lc7:
            java.lang.String[] r0 = new java.lang.String[]{r2}
            r5.release()
            r5 = r0[r1]
            com.apple.android.music.model.notifications.InappPayload r0 = R7.e.f16954a
            R7.h r0 = new R7.h
            r0.<init>(r5)
            r6.r(r0)
            return r6
        Ldb:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r6 = "Do not run this operation on a main thread!"
            r5.<init>(r6)
            throw r5
    }
}
