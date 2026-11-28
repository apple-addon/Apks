package p364R7;

import android.os.Looper;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.C11562Q0;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.android.music.model.notifications.InappPayload;
import java.util.Objects;
import java.util.concurrent.Semaphore;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25927m;
import p270Mh.C3760n;
import p296O2.AbstractC4310e;
import p347Qb.C4777a;
import p712ja.C19418a1;

/* JADX INFO: renamed from: R7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5036c implements InterfaceC0875g<C5034a, C5034a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C11562Q0 f17167a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BannerTargetLocation f17168b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5038e f17169c;

    public C5036c(C5038e c5038e, C11562Q0 c11562q0, BannerTargetLocation bannerTargetLocation) {
        this.f17169c = c5038e;
        this.f17167a = c11562q0;
        this.f17168b = bannerTargetLocation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public final C5034a mo32311apply(C5034a c5034a) throws Throwable {
        String string;
        C5034a c5034a2 = c5034a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new RuntimeException("Do not run this operation on a main thread!");
        }
        C11562Q0 c11562q0 = this.f17167a;
        boolean zM15838a = c11562q0.m15838a();
        C5038e c5038e = this.f17169c;
        if (zM15838a) {
            C4777a.f15977a.getClass();
            if (!C4777a.m7055i() || C4777a.m7056j()) {
                BannerTargetLocation bannerTargetLocation = BannerTargetLocation.Default;
                BannerTargetLocation bannerTargetLocation2 = this.f17168b;
                if (bannerTargetLocation2 != bannerTargetLocation && bannerTargetLocation2 != BannerTargetLocation.Unknown) {
                    c5038e.getClass();
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    AbstractC25927m<InappPayload> notificationSingle = InappNotificationsDB.getInstance(AppleMusicApplication.C10541a.m15193a()).getNotificationSingle(bannerTargetLocation2.getLocation());
                    C5035b c5035b = new C5035b();
                    notificationSingle.getClass();
                    InappPayload inappPayload = (InappPayload) new C3760n(notificationSingle, c5035b).m32291d();
                    if (inappPayload != null && inappPayload != C5038e.f17170a) {
                        Objects.toString(inappPayload.getBannerTarget());
                        inappPayload.getTitle();
                        c5034a2.m7342r(new C5040g(inappPayload));
                    }
                }
                return c5034a2;
            }
        }
        c5038e.getClass();
        Semaphore semaphore = new Semaphore(0);
        C4777a.f15977a.getClass();
        String strM7052f = C4777a.m7052f("FUSE.UpsellBanner.Subscribe.Long");
        AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
        AppleMusicApplication.C10541a.m15193a().getString(R.string.default_welcome_button);
        c11562q0.getClass();
        AbstractC4310e abstractC4310e = (AbstractC4310e) C19418a1.f62235H.getValue();
        if (abstractC4310e == null || (string = (String) abstractC4310e.mo6534c(C19418a1.f62254r)) == null) {
            string = "";
        }
        if (string.isEmpty()) {
            string = null;
        }
        if (string == null) {
            string = AppleMusicApplication.C10541a.m15193a().getString(R.string.default_welcome_button_notrial);
        }
        if (strM7052f.isEmpty()) {
            strM7052f = string;
        }
        semaphore.release();
        String str = new String[]{strM7052f}[0];
        InappPayload inappPayload2 = C5038e.f17170a;
        c5034a2.m7342r(new C5041h(str));
        return c5034a2;
    }
}
