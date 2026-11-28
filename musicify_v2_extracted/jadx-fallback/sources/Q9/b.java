package Q9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends N8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.common.activity.BaseActivity f15734a;

    public b(com.apple.android.music.common.activity.BaseActivity r1) {
            r0 = this;
            r0.<init>()
            r0.f15734a = r1
            return
    }

    @Override // N8.b, N8.q
    public final java.lang.String getMetricPage() {
            r0 = this;
            java.lang.String r0 = "Picker_Welcome_GDPR"
            return r0
    }

    @Override // N8.b, N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            com.apple.android.music.common.activity.BaseActivity r0 = r0.f15734a
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.getMetricPageContext()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // N8.b, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            java.lang.String r0 = "Welcome_GDPR"
            return r0
    }

    @Override // N8.b, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Picker"
            return r0
    }

    @Override // N8.b, N8.q
    public final java.lang.String getMetricPageUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.b, N8.q
    public final java.lang.String getRefApp() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.b, N8.q
    public final boolean isMetricEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }
}
