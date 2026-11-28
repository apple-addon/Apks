package p082de;

/* JADX INFO: renamed from: de.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4934m extends p082de.D {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f56846q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ p082de.C4929h f56847r;

    public C4934m(p082de.C4929h r1, int r2) {
            r0 = this;
            r0.f56846q = r2
            r0.f56847r = r1
            r2 = 0
            r0.<init>(r1, r2)
            return
    }

    @Override // p082de.D
    public final void l() throws p146ge.p {
            r8 = this;
            ge.r r0 = r8.m()
            int r1 = r8.f56846q
            int[] r1 = new int[]{r1}
            de.h r8 = r8.f56847r
            ge.q r8 = r8.f56834c
            r8.getClass()
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            long r3 = r8.c()
            java.lang.String r5 = "requestId"
            r2.put(r5, r3)     // Catch: org.json.JSONException -> L4c
            java.lang.String r5 = "type"
            java.lang.String r6 = "QUEUE_REMOVE"
            r2.put(r5, r6)     // Catch: org.json.JSONException -> L4c
            java.lang.String r5 = "mediaSessionId"
            long r6 = r8.e()     // Catch: org.json.JSONException -> L4c
            r2.put(r5, r6)     // Catch: org.json.JSONException -> L4c
            org.json.JSONArray r5 = new org.json.JSONArray     // Catch: org.json.JSONException -> L4c
            r5.<init>()     // Catch: org.json.JSONException -> L4c
            r6 = 0
            r1 = r1[r6]     // Catch: org.json.JSONException -> L4c
            r5.put(r6, r1)     // Catch: org.json.JSONException -> L4c
            java.lang.String r1 = "itemIds"
            r2.put(r1, r5)     // Catch: org.json.JSONException -> L4c
            int r1 = r8.f58799i     // Catch: org.json.JSONException -> L4c
            r5 = -1
            if (r1 == r5) goto L45
            r6 = 1
        L45:
            if (r6 == 0) goto L4c
            java.lang.String r5 = "sequenceNumber"
            r2.put(r5, r1)     // Catch: org.json.JSONException -> L4c
        L4c:
            java.lang.String r1 = r2.toString()
            r8.b(r3, r1)
            ge.o r1 = new ge.o
            r1.<init>(r8, r0)
            ge.t r8 = r8.f58809t
            r8.a(r3, r1)
            return
    }
}
