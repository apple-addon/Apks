package com.apple.android.music.pushnotifications;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.C11513L0;
import com.apple.android.music.common.C11515M0;
import com.apple.android.music.common.C11552N0;
import com.apple.android.music.common.C11558O0;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.android.music.model.notifications.NotificationsDB;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p067D1.C0767v;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25927m;
import p196J4.C2575H0;
import p270Mh.C3760n;
import p599d8.InterfaceC18065a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class InappQueryResultAddOn {
    public static final String ADD_ON_KEY = "com.apple.android.music.pushnotifications.InappQueryResultAddOn";
    private BannerTargetLocation bannerTarget;

    public InappQueryResultAddOn(BannerTargetLocation bannerTargetLocation) {
        this.bannerTarget = bannerTargetLocation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AbstractC25927m lambda$performAddOn$0(InterfaceC18065a interfaceC18065a) throws Throwable {
        BannerTargetLocation bannerTargetLocation = this.bannerTarget;
        C11558O0 c11558o0 = new C11558O0();
        c11558o0.f41794e = 1112;
        c11558o0.f41795f = false;
        c11558o0.f41792c = bannerTargetLocation;
        BannerTargetLocation bannerTargetLocation2 = BannerTargetLocation.Default;
        if (bannerTargetLocation == bannerTargetLocation2 || bannerTargetLocation == BannerTargetLocation.Unknown) {
            c11558o0.f43897b = false;
        }
        Objects.toString(bannerTargetLocation);
        if (C0767v.m1394e().m26791a().isLoggedIn()) {
            BannerTargetLocation bannerTargetLocation3 = c11558o0.f41792c;
            if (bannerTargetLocation3 != bannerTargetLocation2 && bannerTargetLocation3 != BannerTargetLocation.Unknown) {
                Objects.toString(bannerTargetLocation3);
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                NotificationsDB inappNotificationsDB = InappNotificationsDB.getInstance(AppleMusicApplication.C10541a.m15193a());
                c11558o0.f43897b = false;
                return new C3760n(inappNotificationsDB.getNotificationSingle(bannerTargetLocation3.getLocation()).m32293h(new C11515M0(c11558o0)), new C11513L0(c11558o0));
            }
            c11558o0.f41795f = false;
            c11558o0.f43897b = false;
        } else {
            c11558o0.f43897b = true;
            c11558o0.f41795f = false;
            Objects.toString(c11558o0.f41792c);
            c11558o0.f41793d = new C11552N0(c11558o0);
            c11558o0.f41795f = false;
        }
        return AbstractC25927m.m32287g(c11558o0);
    }

    public List<String> getDependenciesKeys() {
        return Collections.EMPTY_LIST;
    }

    public String getKey() {
        return ADD_ON_KEY;
    }

    public InterfaceC0875g<InterfaceC18065a, AbstractC25927m<?>> performAddOn() {
        return new C2575H0(this);
    }
}
