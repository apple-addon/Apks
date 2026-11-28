package p082Dg;

import org.json.JSONException;
import org.json.JSONObject;
import p649g1.C18623c;

/* JADX INFO: renamed from: Dg.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0868l implements InterfaceC0866j {
    @Override // p082Dg.InterfaceC0866j
    /* JADX INFO: renamed from: a */
    public final C0860d mo1519a(C18623c c18623c, JSONObject jSONObject) throws JSONException {
        long jCurrentTimeMillis;
        jSONObject.optInt("settings_version", 0);
        int iOptInt = jSONObject.optInt("cache_duration", 3600);
        double dOptDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double dOptDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int iOptInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        C0860d.b bVar = jSONObject.has("session") ? new C0860d.b(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8)) : new C0860d.b(new JSONObject().optInt("max_custom_exception_events", 8));
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        C0860d.a aVar = new C0860d.a(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false));
        long j10 = iOptInt;
        if (jSONObject.has("expires_at")) {
            jCurrentTimeMillis = jSONObject.optLong("expires_at");
        } else {
            jCurrentTimeMillis = (j10 * 1000) + System.currentTimeMillis();
        }
        return new C0860d(jCurrentTimeMillis, bVar, aVar, dOptDouble, dOptDouble2, iOptInt2);
    }
}
