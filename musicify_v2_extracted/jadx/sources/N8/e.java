package N8;

import com.apple.android.music.figarometrics.events.Event;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f13255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f13257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f13258d;

    public e(String str, String str2, Boolean bool, q qVar) {
        this.f13258d = str;
        this.f13255a = bool;
        this.f13256b = str2;
        this.f13257c = qVar;
    }

    public static HashMap a(String str, String str2) {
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

    @Override // N8.q
    public final d getMetricImpressionLogger() {
        return this.f13257c.getMetricImpressionLogger();
    }

    @Override // N8.q
    public final String getMetricPage() {
        return "NowPlaying_" + this.f13258d;
    }

    @Override // N8.q
    public final String getMetricPageContext() {
        return this.f13257c.getMetricPageContext();
    }

    @Override // N8.q
    public final HashMap<String, Object> getMetricPageDetails() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("lyricsLanguage", this.f13256b);
        Boolean bool = this.f13255a;
        if (bool != null) {
            map.put("currentItemHasTimeSyncedLyrics", Boolean.valueOf(!bool.booleanValue()));
        }
        return map;
    }

    @Override // N8.q
    public final String getMetricPageId() {
        return this.f13258d;
    }

    @Override // N8.q
    public final String getMetricPageSearchTerm() {
        return null;
    }

    @Override // N8.q
    public final String getMetricPageType() {
        return "NowPlaying";
    }

    @Override // N8.q
    public final String getMetricPageUrl() {
        return this.f13257c.getMetricPageUrl();
    }

    @Override // N8.q
    public final String getRefApp() {
        return null;
    }

    @Override // N8.q
    public final String getRefUrl() {
        return null;
    }

    @Override // N8.q
    /* JADX INFO: renamed from: isMetricEnabled */
    public final boolean getF48888h0() {
        return true;
    }

    @Override // N8.q
    public final boolean isMetricImpressionEnabled() {
        return this.f13257c.isMetricImpressionEnabled();
    }

    @Override // N8.q
    /* JADX INFO: renamed from: isPageReadyForMetric */
    public final boolean getIsPageReadyForMetric() {
        return this.f13257c.getIsPageReadyForMetric();
    }
}
