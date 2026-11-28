package p082de;

/* JADX INFO: renamed from: de.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4939s extends p082de.D {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ p082de.C4929h f56858q;

    public C4939s(p082de.C4929h r2) {
            r1 = this;
            java.util.Objects.requireNonNull(r2)
            r1.f56858q = r2
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    @Override // p082de.D
    public final void l() throws p146ge.p {
            r7 = this;
            de.h r0 = r7.f56858q
            ge.q r0 = r0.f56834c
            ge.r r7 = r7.m()
            r0.getClass()
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            long r2 = r0.c()
            java.lang.String r4 = "requestId"
            r1.put(r4, r2)     // Catch: org.json.JSONException -> L29
            java.lang.String r4 = "type"
            java.lang.String r5 = "PAUSE"
            r1.put(r4, r5)     // Catch: org.json.JSONException -> L29
            java.lang.String r4 = "mediaSessionId"
            long r5 = r0.e()     // Catch: org.json.JSONException -> L29
            r1.put(r4, r5)     // Catch: org.json.JSONException -> L29
        L29:
            java.lang.String r1 = r1.toString()
            r0.b(r2, r1)
            ge.t r0 = r0.f58801k
            r0.a(r2, r7)
            return
    }
}
