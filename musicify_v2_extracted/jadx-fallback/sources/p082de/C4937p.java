package p082de;

/* JADX INFO: renamed from: de.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4937p extends p082de.D {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ p082de.C4929h f56853q;

    public C4937p(p082de.C4929h r2) {
            r1 = this;
            java.util.Objects.requireNonNull(r2)
            r1.f56853q = r2
            r0 = 1
            r1.<init>(r2, r0)
            return
    }

    @Override // p082de.D
    public final void l() throws p146ge.p {
            r7 = this;
            de.h r0 = r7.f56853q
            ge.q r0 = r0.f56834c
            ge.r r7 = r7.m()
            r0.getClass()
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            long r2 = r0.c()
            java.lang.String r4 = "requestId"
            r1.put(r4, r2)     // Catch: org.json.JSONException -> L29
            java.lang.String r4 = "type"
            java.lang.String r5 = "QUEUE_GET_ITEM_IDS"
            r1.put(r4, r5)     // Catch: org.json.JSONException -> L29
            java.lang.String r4 = "mediaSessionId"
            long r5 = r0.e()     // Catch: org.json.JSONException -> L29
            r1.put(r4, r5)     // Catch: org.json.JSONException -> L29
        L29:
            java.lang.String r1 = r1.toString()
            r0.b(r2, r1)
            ge.t r0 = r0.f58811v
            r0.a(r2, r7)
            return
    }
}
