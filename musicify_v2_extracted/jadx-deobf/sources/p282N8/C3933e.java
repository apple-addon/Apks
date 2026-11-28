package p282N8;

import com.apple.android.music.figarometrics.events.Event;
import java.util.HashMap;

/* JADX INFO: renamed from: N8.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3933e implements InterfaceC3945q {

    /* JADX INFO: renamed from: a */
    public final Boolean f13424a;

    /* JADX INFO: renamed from: b */
    public final String f13425b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC3945q f13426c;

    /* JADX INFO: renamed from: d */
    public final String f13427d;

    public C3933e(String str, String str2, Boolean bool, InterfaceC3945q interfaceC3945q) {
        this.f13427d = str;
        this.f13424a = bool;
        this.f13425b = str2;
        this.f13426c = interfaceC3945q;
    }

    /* JADX INFO: renamed from: a */
    public static HashMap m6041a(String str, String str2) {
        String str3;
        HashMap map = new HashMap();
        if (str2 != null) {
            map.put(Event.PAGE_ID, str2);
            if (str != null) {
                map.put(Event.PAGE_TYPE, str);
                map.put(Event.PAGE, str + "_" + str2);
            }
            int iHashCode = str2.hashCode();
            if (iHashCode == -984666206) {
                str3 = "LyricsStatic";
            } else if (iHashCode == -921571084) {
                str3 = "LyricsSyllable";
            } else if (iHashCode == -472148164) {
                str3 = "LyricsTimeSync";
            }
            str2.equals(str3);
            return map;
        }
        return map;
    }

    @Override // p282N8.InterfaceC3945q
    public final C3932d getMetricImpressionLogger() {
        return this.f13426c.getMetricImpressionLogger();
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPage() {
        return "NowPlaying_" + this.f13427d;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return this.f13426c.getMetricPageContext();
    }

    @Override // p282N8.InterfaceC3945q
    public final HashMap<String, Object> getMetricPageDetails() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("lyricsLanguage", this.f13425b);
        Boolean bool = this.f13424a;
        if (bool != null) {
            map.put("currentItemHasTimeSyncedLyrics", Boolean.valueOf(!bool.booleanValue()));
        }
        return map;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return this.f13427d;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageSearchTerm() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "NowPlaying";
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageUrl() {
        return this.f13426c.getMetricPageUrl();
    }

    @Override // p282N8.InterfaceC3945q
    public final String getRefApp() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getRefUrl() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isMetricEnabled */
    public final boolean getF50253h0() {
        return true;
    }

    @Override // p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return this.f13426c.isMetricImpressionEnabled();
    }

    @Override // p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isPageReadyForMetric */
    public final boolean getIsPageReadyForMetric() {
        return this.f13426c.getIsPageReadyForMetric();
    }
}
