package p345Q9;

import com.apple.android.music.common.activity.BaseActivity;
import p282N8.C3930b;

/* JADX INFO: renamed from: Q9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4758b extends C3930b {

    /* JADX INFO: renamed from: a */
    public final BaseActivity f15930a;

    public C4758b(BaseActivity baseActivity) {
        this.f15930a = baseActivity;
    }

    @Override // p282N8.C3930b, p282N8.InterfaceC3945q
    public final String getMetricPage() {
        return "Picker_Welcome_GDPR";
    }

    @Override // p282N8.C3930b, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        BaseActivity baseActivity = this.f15930a;
        if (baseActivity != null) {
            return baseActivity.getMetricPageContext();
        }
        return null;
    }

    @Override // p282N8.C3930b, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return "Welcome_GDPR";
    }

    @Override // p282N8.C3930b, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Picker";
    }

    @Override // p282N8.C3930b, p282N8.InterfaceC3945q
    public final String getMetricPageUrl() {
        return null;
    }

    @Override // p282N8.C3930b, p282N8.InterfaceC3945q
    public final String getRefApp() {
        return null;
    }

    @Override // p282N8.C3930b, p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isMetricEnabled */
    public final boolean getF50278l0() {
        return true;
    }
}
