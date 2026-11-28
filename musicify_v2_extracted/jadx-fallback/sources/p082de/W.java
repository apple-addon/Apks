package p082de;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W extends p082de.D {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ p082de.C4929h f56764q;

    public W(p082de.C4929h r2) {
            r1 = this;
            java.util.Objects.requireNonNull(r2)
            r1.f56764q = r2
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    @Override // p082de.D
    public final void l() throws p146ge.p {
            r8 = this;
            de.h r0 = r8.f56764q
            ge.q r0 = r0.f56834c
            ge.r r8 = r8.m()
            r0.getClass()
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            long r2 = r0.c()
            java.lang.String r4 = "requestId"
            r1.put(r4, r2)     // Catch: org.json.JSONException -> L2b
            java.lang.String r4 = "type"
            java.lang.String r5 = "GET_STATUS"
            r1.put(r4, r5)     // Catch: org.json.JSONException -> L2b
            be.p r4 = r0.f58796f     // Catch: org.json.JSONException -> L2b
            if (r4 == 0) goto L2b
            java.lang.String r5 = "mediaSessionId"
            long r6 = r4.f36066b     // Catch: org.json.JSONException -> L2b
            r1.put(r5, r6)     // Catch: org.json.JSONException -> L2b
        L2b:
            java.lang.String r1 = r1.toString()
            r0.b(r2, r1)
            ge.t r0 = r0.f58806q
            r0.a(r2, r8)
            return
    }
}
