package p082de;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X extends p082de.D {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ p038be.C3125n[] f56765q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f56766r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ org.json.JSONObject f56767s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ p082de.C4929h f56768t;

    public X(p082de.C4929h r1, p038be.C3125n[] r2, int r3, org.json.JSONObject r4) {
            r0 = this;
            r0.f56765q = r2
            r0.f56766r = r3
            r0.f56767s = r4
            java.util.Objects.requireNonNull(r1)
            r0.f56768t = r1
            r2 = 0
            r0.<init>(r1, r2)
            return
    }

    @Override // p082de.D
    public final void l() throws p146ge.p {
            r10 = this;
            de.h r0 = r10.f56768t
            ge.q r0 = r0.f56834c
            ge.r r1 = r10.m()
            r0.getClass()
            be.n[] r2 = r10.f56765q
            int r3 = r2.length
            if (r3 == 0) goto L7a
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            long r4 = r0.c()
            java.lang.String r6 = "requestId"
            r3.put(r6, r4)     // Catch: org.json.JSONException -> L68
            java.lang.String r6 = "type"
            java.lang.String r7 = "QUEUE_INSERT"
            r3.put(r6, r7)     // Catch: org.json.JSONException -> L68
            java.lang.String r6 = "mediaSessionId"
            long r7 = r0.e()     // Catch: org.json.JSONException -> L68
            r3.put(r6, r7)     // Catch: org.json.JSONException -> L68
            org.json.JSONArray r6 = new org.json.JSONArray     // Catch: org.json.JSONException -> L68
            r6.<init>()     // Catch: org.json.JSONException -> L68
            r7 = 0
            r8 = r7
        L35:
            int r9 = r2.length     // Catch: org.json.JSONException -> L68
            if (r8 >= r9) goto L44
            r9 = r2[r8]     // Catch: org.json.JSONException -> L68
            org.json.JSONObject r9 = r9.b0()     // Catch: org.json.JSONException -> L68
            r6.put(r8, r9)     // Catch: org.json.JSONException -> L68
            int r8 = r8 + 1
            goto L35
        L44:
            java.lang.String r2 = "items"
            r3.put(r2, r6)     // Catch: org.json.JSONException -> L68
            int r2 = r10.f56766r
            if (r2 == 0) goto L52
            java.lang.String r6 = "insertBefore"
            r3.put(r6, r2)     // Catch: org.json.JSONException -> L68
        L52:
            org.json.JSONObject r10 = r10.f56767s
            if (r10 == 0) goto L5b
            java.lang.String r2 = "customData"
            r3.put(r2, r10)     // Catch: org.json.JSONException -> L68
        L5b:
            int r10 = r0.f58799i     // Catch: org.json.JSONException -> L68
            r2 = -1
            if (r10 == r2) goto L61
            r7 = 1
        L61:
            if (r7 == 0) goto L68
            java.lang.String r2 = "sequenceNumber"
            r3.put(r2, r10)     // Catch: org.json.JSONException -> L68
        L68:
            java.lang.String r10 = r3.toString()
            r0.b(r4, r10)
            ge.o r10 = new ge.o
            r10.<init>(r0, r1)
            ge.t r0 = r0.f58807r
            r0.a(r4, r10)
            return
        L7a:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "itemsToInsert must not be null or empty."
            r10.<init>(r0)
            throw r10
    }
}
