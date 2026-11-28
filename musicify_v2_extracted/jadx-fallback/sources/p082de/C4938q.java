package p082de;

/* JADX INFO: renamed from: de.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4938q extends p082de.D {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int[] f56854q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ p082de.C4929h f56855r;

    public C4938q(p082de.C4929h r1, int[] r2) {
            r0 = this;
            r0.f56854q = r2
            java.util.Objects.requireNonNull(r1)
            r0.f56855r = r1
            r2 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // p082de.D
    public final void l() throws p146ge.p {
            r9 = this;
            de.h r0 = r9.f56855r
            ge.q r0 = r0.f56834c
            ge.r r1 = r9.m()
            int[] r9 = r9.f56854q
            r0.getClass()
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            long r3 = r0.c()
            java.lang.String r5 = "requestId"
            r2.put(r5, r3)     // Catch: org.json.JSONException -> L41
            java.lang.String r5 = "type"
            java.lang.String r6 = "QUEUE_GET_ITEMS"
            r2.put(r5, r6)     // Catch: org.json.JSONException -> L41
            java.lang.String r5 = "mediaSessionId"
            long r6 = r0.e()     // Catch: org.json.JSONException -> L41
            r2.put(r5, r6)     // Catch: org.json.JSONException -> L41
            org.json.JSONArray r5 = new org.json.JSONArray     // Catch: org.json.JSONException -> L41
            r5.<init>()     // Catch: org.json.JSONException -> L41
            int r6 = r9.length     // Catch: org.json.JSONException -> L41
            r7 = 0
        L32:
            if (r7 >= r6) goto L3c
            r8 = r9[r7]     // Catch: org.json.JSONException -> L41
            r5.put(r8)     // Catch: org.json.JSONException -> L41
            int r7 = r7 + 1
            goto L32
        L3c:
            java.lang.String r9 = "itemIds"
            r2.put(r9, r5)     // Catch: org.json.JSONException -> L41
        L41:
            java.lang.String r9 = r2.toString()
            r0.b(r3, r9)
            ge.t r9 = r0.w
            r9.a(r3, r1)
            return
    }
}
