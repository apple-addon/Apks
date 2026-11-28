package com.apple.android.music.pushnotifications;

import D1.v;
import Dh.g;
import J4.H0;
import Mh.n;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.L0;
import com.apple.android.music.common.M0;
import com.apple.android.music.common.N0;
import com.apple.android.music.common.O0;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.android.music.model.notifications.NotificationsDB;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class InappQueryResultAddOn {
    public static final String ADD_ON_KEY = "com.apple.android.music.pushnotifications.InappQueryResultAddOn";
    private BannerTargetLocation bannerTarget;

    public InappQueryResultAddOn(BannerTargetLocation bannerTargetLocation) {
        this.bannerTarget = bannerTargetLocation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public m lambda$performAddOn$0(p076d8.a aVar) throws Throwable {
        BannerTargetLocation bannerTargetLocation = this.bannerTarget;
        O0 o10 = new O0();
        o10.f40608e = 1112;
        o10.f40609f = false;
        o10.f40606c = bannerTargetLocation;
        BannerTargetLocation bannerTargetLocation2 = BannerTargetLocation.Default;
        if (bannerTargetLocation == bannerTargetLocation2 || bannerTargetLocation == BannerTargetLocation.Unknown) {
            o10.f42691b = false;
        }
        Objects.toString(bannerTargetLocation);
        if (v.e().a().isLoggedIn()) {
            BannerTargetLocation bannerTargetLocation3 = o10.f40606c;
            if (bannerTargetLocation3 != bannerTargetLocation2 && bannerTargetLocation3 != BannerTargetLocation.Unknown) {
                Objects.toString(bannerTargetLocation3);
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                NotificationsDB inappNotificationsDB = InappNotificationsDB.getInstance(AppleMusicApplication.a.a());
                o10.f42691b = false;
                return new n(inappNotificationsDB.getNotificationSingle(bannerTargetLocation3.getLocation()).h(new M0(o10)), new L0(o10));
            }
            o10.f40609f = false;
            o10.f42691b = false;
        } else {
            o10.f42691b = true;
            o10.f40609f = false;
            Objects.toString(o10.f40606c);
            o10.f40607d = new N0(o10);
            o10.f40609f = false;
        }
        return m.g(o10);
    }

    public List<String> getDependenciesKeys() {
        return Collections.EMPTY_LIST;
    }

    public String getKey() {
        return ADD_ON_KEY;
    }

    public g<p076d8.a, m<?>> performAddOn() {
        return new H0(this);
    }
}
