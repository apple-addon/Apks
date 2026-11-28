package p371Re;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;
import ne.C20856m;

/* JADX INFO: renamed from: Re.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5381x0 extends AbstractC5382x1 {

    /* JADX INFO: renamed from: c0 */
    public static final Pair<String, Long> f18418c0 = new Pair<>("", 0L);

    /* JADX INFO: renamed from: H */
    public final C5114A0 f18419H;

    /* JADX INFO: renamed from: L */
    public final C5391z0 f18420L;

    /* JADX INFO: renamed from: M */
    public final C5375w0 f18421M;

    /* JADX INFO: renamed from: Q */
    public final C5386y0 f18422Q;

    /* JADX INFO: renamed from: T */
    public final C5386y0 f18423T;

    /* JADX INFO: renamed from: U */
    public boolean f18424U;

    /* JADX INFO: renamed from: V */
    public final C5375w0 f18425V;

    /* JADX INFO: renamed from: W */
    public final C5375w0 f18426W;

    /* JADX INFO: renamed from: X */
    public final C5386y0 f18427X;

    /* JADX INFO: renamed from: Y */
    public final C5114A0 f18428Y;

    /* JADX INFO: renamed from: Z */
    public final C5114A0 f18429Z;

    /* JADX INFO: renamed from: a0 */
    public final C5386y0 f18430a0;

    /* JADX INFO: renamed from: b0 */
    public final C5391z0 f18431b0;

    /* JADX INFO: renamed from: c */
    public SharedPreferences f18432c;

    /* JADX INFO: renamed from: d */
    public final Object f18433d;

    /* JADX INFO: renamed from: e */
    public SharedPreferences f18434e;

    /* JADX INFO: renamed from: f */
    public C5119B0 f18435f;

    /* JADX INFO: renamed from: g */
    public final C5386y0 f18436g;

    /* JADX INFO: renamed from: h */
    public final C5114A0 f18437h;

    /* JADX INFO: renamed from: j */
    public String f18438j;

    /* JADX INFO: renamed from: k */
    public boolean f18439k;

    /* JADX INFO: renamed from: l */
    public long f18440l;

    /* JADX INFO: renamed from: x */
    public final C5386y0 f18441x;

    /* JADX INFO: renamed from: y */
    public final C5375w0 f18442y;

    public C5381x0(C5198R0 c5198r0) {
        super(c5198r0);
        this.f18433d = new Object();
        this.f18441x = new C5386y0(this, "session_timeout", 1800000L);
        this.f18442y = new C5375w0(this, "start_new_session", true);
        this.f18422Q = new C5386y0(this, "last_pause_time", 0L);
        this.f18423T = new C5386y0(this, "session_id", 0L);
        this.f18419H = new C5114A0(this, "non_personalized_ads");
        this.f18420L = new C5391z0(this, "last_received_uri_timestamps_by_source");
        this.f18421M = new C5375w0(this, "allow_remote_dynamite", false);
        this.f18436g = new C5386y0(this, "first_open_time", 0L);
        C20856m.m27424e("app_install_time");
        this.f18437h = new C5114A0(this, "app_instance_id");
        this.f18425V = new C5375w0(this, "app_backgrounded", false);
        this.f18426W = new C5375w0(this, "deep_link_retrieval_complete", false);
        this.f18427X = new C5386y0(this, "deep_link_retrieval_attempts", 0L);
        this.f18428Y = new C5114A0(this, "firebase_feature_rollouts");
        this.f18429Z = new C5114A0(this, "deferred_attribution_cache");
        this.f18430a0 = new C5386y0(this, "deferred_attribution_cache_timestamp", 0L);
        this.f18431b0 = new C5391z0(this, "default_event_parameters");
    }

    @Override // p371Re.AbstractC5382x1
    /* JADX INFO: renamed from: l */
    public final boolean mo7410l() {
        return true;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m7985m(long j10) {
        return j10 - this.f18441x.m7999a() > this.f18422Q.m7999a();
    }

    /* JADX INFO: renamed from: n */
    public final boolean m7986n(C5157I3 c5157i3) {
        mo7517g();
        String string = m7989q().getString("stored_tcf_param", "");
        String strM7482c = c5157i3.m7482c();
        if (strM7482c.equals(string)) {
            return false;
        }
        SharedPreferences.Editor editorEdit = m7989q().edit();
        editorEdit.putString("stored_tcf_param", strM7482c);
        editorEdit.apply();
        return true;
    }

    /* JADX INFO: renamed from: o */
    public final void m7987o(boolean z10) {
        mo7517g();
        C5315m0 c5315m0Mo7589j = mo7589j();
        c5315m0Mo7589j.f18220H.m7867a(Boolean.valueOf(z10), "App measurement setting deferred collection");
        SharedPreferences.Editor editorEdit = m7989q().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z10);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: p */
    public final SharedPreferences m7988p() {
        mo7517g();
        m7992h();
        if (this.f18434e == null) {
            synchronized (this.f18433d) {
                try {
                    if (this.f18434e == null) {
                        String str = this.f18376a.f17811a.getPackageName() + "_preferences";
                        mo7589j().f18220H.m7867a(str, "Default prefs file");
                        this.f18434e = this.f18376a.f17811a.getSharedPreferences(str, 0);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f18434e;
    }

    /* JADX INFO: renamed from: q */
    public final SharedPreferences m7989q() {
        mo7517g();
        m7992h();
        C20856m.m27427h(this.f18432c);
        return this.f18432c;
    }

    /* JADX INFO: renamed from: r */
    public final SparseArray<Long> m7990r() {
        Bundle bundleM8018a = this.f18420L.m8018a();
        int[] intArray = bundleM8018a.getIntArray("uriSources");
        long[] longArray = bundleM8018a.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray<>();
        }
        if (intArray.length != longArray.length) {
            mo7589j().f18224f.m7868b("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray<>();
        }
        SparseArray<Long> sparseArray = new SparseArray<>();
        for (int i10 = 0; i10 < intArray.length; i10++) {
            sparseArray.put(intArray[i10], Long.valueOf(longArray[i10]));
        }
        return sparseArray;
    }

    /* JADX INFO: renamed from: s */
    public final C5387y1 m7991s() {
        mo7517g();
        return C5387y1.m8003c(m7989q().getInt("consent_source", 100), m7989q().getString("consent_settings", "G1"));
    }
}
