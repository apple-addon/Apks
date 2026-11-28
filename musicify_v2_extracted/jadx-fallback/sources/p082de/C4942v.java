package p082de;

/* JADX INFO: renamed from: de.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4942v extends p082de.D {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ p038be.C3126o f56861q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ p082de.C4929h f56862r;

    public C4942v(p082de.C4929h r1, p038be.C3126o r2) {
            r0 = this;
            r0.f56861q = r2
            java.util.Objects.requireNonNull(r1)
            r0.f56862r = r1
            r2 = 0
            r0.<init>(r1, r2)
            return
    }

    @Override // p082de.D
    public final void l() throws p146ge.p {
            r11 = this;
            de.h r0 = r11.f56862r
            ge.q r0 = r0.f56834c
            ge.r r1 = r11.m()
            r0.getClass()
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            long r3 = r0.c()
            be.o r11 = r11.f56861q
            long r5 = r11.f36053a
            java.lang.String r11 = "requestId"
            r2.put(r11, r3)     // Catch: org.json.JSONException -> L3b
            java.lang.String r11 = "type"
            java.lang.String r7 = "SEEK"
            r2.put(r11, r7)     // Catch: org.json.JSONException -> L3b
            java.lang.String r11 = "mediaSessionId"
            long r7 = r0.e()     // Catch: org.json.JSONException -> L3b
            r2.put(r11, r7)     // Catch: org.json.JSONException -> L3b
            java.lang.String r11 = "currentTime"
            java.util.regex.Pattern r7 = p146ge.C4992a.f58768a     // Catch: org.json.JSONException -> L3b
            double r7 = (double) r5     // Catch: org.json.JSONException -> L3b
            r9 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r7 = r7 / r9
            r2.put(r11, r7)     // Catch: org.json.JSONException -> L3b
        L3b:
            java.lang.String r11 = r2.toString()
            r0.b(r3, r11)
            java.lang.Long r11 = java.lang.Long.valueOf(r5)
            r0.f58797g = r11
            Qg.b r11 = new Qg.b
            r11.<init>(r0, r1)
            ge.t r0 = r0.f58803n
            r0.a(r3, r11)
            return
    }
}
