package R7;

import Mh.n;
import android.os.Looper;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.Q0;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.android.music.model.notifications.InappPayload;
import java.util.Objects;
import java.util.concurrent.Semaphore;
import p202ja.a1;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements Dh.g<a, a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Q0 f16951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BannerTargetLocation f16952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f16953c;

    public c(e eVar, Q0 q2, BannerTargetLocation bannerTargetLocation) {
        this.f16953c = eVar;
        this.f16951a = q2;
        this.f16952b = bannerTargetLocation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public final a mo3apply(a aVar) throws Throwable {
        String string;
        a aVar2 = aVar;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new RuntimeException("Do not run this operation on a main thread!");
        }
        Q0 q2 = this.f16951a;
        boolean zA = q2.a();
        e eVar = this.f16953c;
        if (zA) {
            Qb.a.f15781a.getClass();
            if (!Qb.a.i() || Qb.a.j()) {
                BannerTargetLocation bannerTargetLocation = BannerTargetLocation.Default;
                BannerTargetLocation bannerTargetLocation2 = this.f16952b;
                if (bannerTargetLocation2 != bannerTargetLocation && bannerTargetLocation2 != BannerTargetLocation.Unknown) {
                    eVar.getClass();
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    m<InappPayload> notificationSingle = InappNotificationsDB.getInstance(AppleMusicApplication.a.a()).getNotificationSingle(bannerTargetLocation2.getLocation());
                    b bVar = new b();
                    notificationSingle.getClass();
                    InappPayload inappPayload = (InappPayload) new n(notificationSingle, bVar).d();
                    if (inappPayload != null && inappPayload != e.f16954a) {
                        Objects.toString(inappPayload.getBannerTarget());
                        inappPayload.getTitle();
                        aVar2.r(new g(inappPayload));
                    }
                }
                return aVar2;
            }
        }
        eVar.getClass();
        Semaphore semaphore = new Semaphore(0);
        Qb.a.f15781a.getClass();
        String strF = Qb.a.f("FUSE.UpsellBanner.Subscribe.Long");
        AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
        AppleMusicApplication.a.a().getString(R.string.default_welcome_button);
        q2.getClass();
        O2.e eVar2 = (O2.e) a1.f60657H.getValue();
        if (eVar2 == null || (string = (String) eVar2.c(a1.f60675r)) == null) {
            string = "";
        }
        if (string.isEmpty()) {
            string = null;
        }
        if (string == null) {
            string = AppleMusicApplication.a.a().getString(R.string.default_welcome_button_notrial);
        }
        if (strF.isEmpty()) {
            strF = string;
        }
        semaphore.release();
        String str = new String[]{strF}[0];
        InappPayload inappPayload2 = e.f16954a;
        aVar2.r(new h(str));
        return aVar2;
    }
}
