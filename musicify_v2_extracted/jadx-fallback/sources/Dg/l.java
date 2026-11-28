package Dg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements Dg.j {
    @Override // Dg.j
    public final Dg.d a(p133g1.c r14, org.json.JSONObject r15) throws org.json.JSONException {
            r13 = this;
            java.lang.String r13 = "settings_version"
            r14 = 0
            r15.optInt(r13, r14)
            java.lang.String r13 = "cache_duration"
            r0 = 3600(0xe10, float:5.045E-42)
            int r13 = r15.optInt(r13, r0)
            java.lang.String r0 = "on_demand_upload_rate_per_minute"
            r1 = 4621819117588971520(0x4024000000000000, double:10.0)
            double r8 = r15.optDouble(r0, r1)
            java.lang.String r0 = "on_demand_backoff_base"
            r1 = 4608083138725491507(0x3ff3333333333333, double:1.2)
            double r10 = r15.optDouble(r0, r1)
            java.lang.String r0 = "on_demand_backoff_step_duration_seconds"
            r1 = 60
            int r12 = r15.optInt(r0, r1)
            java.lang.String r0 = "session"
            boolean r1 = r15.has(r0)
            r2 = 8
            java.lang.String r3 = "max_custom_exception_events"
            if (r1 == 0) goto L44
            org.json.JSONObject r0 = r15.getJSONObject(r0)
            int r0 = r0.optInt(r3, r2)
            Dg.d$b r1 = new Dg.d$b
            r1.<init>(r0)
        L42:
            r6 = r1
            goto L53
        L44:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            int r0 = r0.optInt(r3, r2)
            Dg.d$b r1 = new Dg.d$b
            r1.<init>(r0)
            goto L42
        L53:
            java.lang.String r0 = "features"
            org.json.JSONObject r0 = r15.getJSONObject(r0)
            java.lang.String r1 = "collect_reports"
            r2 = 1
            boolean r1 = r0.optBoolean(r1, r2)
            java.lang.String r2 = "collect_anrs"
            boolean r2 = r0.optBoolean(r2, r14)
            java.lang.String r3 = "collect_build_ids"
            boolean r14 = r0.optBoolean(r3, r14)
            Dg.d$a r7 = new Dg.d$a
            r7.<init>(r1, r2, r14)
            long r13 = (long) r13
            java.lang.String r0 = "expires_at"
            boolean r1 = r15.has(r0)
            if (r1 == 0) goto L80
            long r13 = r15.optLong(r0)
        L7e:
            r4 = r13
            goto L89
        L80:
            long r0 = java.lang.System.currentTimeMillis()
            r2 = 1000(0x3e8, double:4.94E-321)
            long r13 = r13 * r2
            long r13 = r13 + r0
            goto L7e
        L89:
            Dg.d r3 = new Dg.d
            r3.<init>(r4, r6, r7, r8, r10, r12)
            return r3
    }
}
