package p202ja;

import O2.e;
import O2.h;
import Qj.C1824b0;
import com.apple.android.music.AppleMusicApplication;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e.a<String> f60826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e.a<Boolean> f60827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e.a<Integer> f60828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e.a<Boolean> f60829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e.a<Boolean> f60830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicReference<Boolean> f60831f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicReference<Boolean> f60832g;

    static {
        h.d("key_appwidget_chart_playlist");
        f60826a = h.d("key_appwidget_chart_playlist_id");
        f60827b = h.a("key_appwidget_dynamic_background");
        h.d("key_appwidget_recommendation");
        f60828c = h.b("key_appwidget_recommendation_type");
        f60829d = h.a("key_appwidget_vibrant_background_supported");
        f60830e = h.a("key_widget_config_enter_event");
        f60831f = new AtomicReference<>(null);
        f60832g = new AtomicReference<>(null);
    }

    public static C1824b0 a() {
        return new C1824b0(c().c(f60829d, Boolean.TRUE), new f1(2, null));
    }

    public static final boolean b() {
        AtomicReference<Boolean> atomicReference = f60832g;
        Boolean bool = atomicReference.get();
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean bool2 = (Boolean) c().d(f60830e, Boolean.FALSE);
        boolean zBooleanValue = bool2.booleanValue();
        while (!atomicReference.compareAndSet(null, bool2) && atomicReference.get() == null) {
        }
        Boolean bool3 = atomicReference.get();
        return bool3 != null ? bool3.booleanValue() : zBooleanValue;
    }

    public static E0 c() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.c().e();
    }

    public static final void d(boolean z10) {
        f60831f.set(Boolean.valueOf(z10));
        c().h(f60829d, Boolean.valueOf(z10));
    }
}
