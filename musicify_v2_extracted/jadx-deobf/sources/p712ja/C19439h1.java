package p712ja;

import com.apple.android.music.AppleMusicApplication;
import java.util.concurrent.atomic.AtomicReference;
import p296O2.AbstractC4310e;
import p296O2.C4313h;
import p355Qj.C4855b0;

/* JADX INFO: renamed from: ja.h1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19439h1 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC4310e.a<String> f62409a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC4310e.a<Boolean> f62410b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC4310e.a<Integer> f62411c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC4310e.a<Boolean> f62412d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC4310e.a<Boolean> f62413e;

    /* JADX INFO: renamed from: f */
    public static final AtomicReference<Boolean> f62414f;

    /* JADX INFO: renamed from: g */
    public static final AtomicReference<Boolean> f62415g;

    static {
        C4313h.m6545d("key_appwidget_chart_playlist");
        f62409a = C4313h.m6545d("key_appwidget_chart_playlist_id");
        f62410b = C4313h.m6542a("key_appwidget_dynamic_background");
        C4313h.m6545d("key_appwidget_recommendation");
        f62411c = C4313h.m6543b("key_appwidget_recommendation_type");
        f62412d = C4313h.m6542a("key_appwidget_vibrant_background_supported");
        f62413e = C4313h.m6542a("key_widget_config_enter_event");
        f62414f = new AtomicReference<>(null);
        f62415g = new AtomicReference<>(null);
    }

    /* JADX INFO: renamed from: a */
    public static C4855b0 m25785a() {
        return new C4855b0(m25787c().m25678c(f62412d, Boolean.TRUE), new C19433f1(2, null));
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m25786b() {
        AtomicReference<Boolean> atomicReference = f62415g;
        Boolean bool = atomicReference.get();
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean bool2 = (Boolean) m25787c().m25679d(f62413e, Boolean.FALSE);
        boolean zBooleanValue = bool2.booleanValue();
        while (!atomicReference.compareAndSet(null, bool2) && atomicReference.get() == null) {
        }
        Boolean bool3 = atomicReference.get();
        return bool3 != null ? bool3.booleanValue() : zBooleanValue;
    }

    /* JADX INFO: renamed from: c */
    public static C19374E0 m25787c() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15195c().m15187e();
    }

    /* JADX INFO: renamed from: d */
    public static final void m25788d(boolean z10) {
        f62414f.set(Boolean.valueOf(z10));
        m25787c().m25683h(f62412d, Boolean.valueOf(z10));
    }
}
