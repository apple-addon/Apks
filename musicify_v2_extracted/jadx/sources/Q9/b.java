package Q9;

import com.apple.android.music.common.activity.BaseActivity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends N8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BaseActivity f15734a;

    public b(BaseActivity baseActivity) {
        this.f15734a = baseActivity;
    }

    @Override // N8.b, N8.q
    public final String getMetricPage() {
        return "Picker_Welcome_GDPR";
    }

    @Override // N8.b, N8.q
    public final String getMetricPageContext() {
        BaseActivity baseActivity = this.f15734a;
        if (baseActivity != null) {
            return baseActivity.getMetricPageContext();
        }
        return null;
    }

    @Override // N8.b, N8.q
    public final String getMetricPageId() {
        return "Welcome_GDPR";
    }

    @Override // N8.b, N8.q
    public final String getMetricPageType() {
        return "Picker";
    }

    @Override // N8.b, N8.q
    public final String getMetricPageUrl() {
        return null;
    }

    @Override // N8.b, N8.q
    public final String getRefApp() {
        return null;
    }

    @Override // N8.b, N8.q
    /* JADX INFO: renamed from: isMetricEnabled */
    public final boolean getF48913l0() {
        return true;
    }
}
