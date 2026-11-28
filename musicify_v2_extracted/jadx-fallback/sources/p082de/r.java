package p082de;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends p082de.D {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ p038be.C3121j f56856q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ p082de.C4929h f56857r;

    public r(p082de.C4929h r1, p038be.C3121j r2) {
            r0 = this;
            r0.f56856q = r2
            java.util.Objects.requireNonNull(r1)
            r0.f56857r = r1
            r2 = 0
            r0.<init>(r1, r2)
            return
    }

    @Override // p082de.D
    public final void l() throws p146ge.p {
            r9 = this;
            de.h r0 = r9.f56857r
            ge.q r0 = r0.f56834c
            ge.r r1 = r9.m()
            r0.getClass()
            java.lang.String r2 = "requestId"
            be.j r9 = r9.f56856q
            com.google.android.gms.cast.MediaInfo r3 = r9.f36007a
            be.m r4 = r9.f36008b
            if (r3 != 0) goto L20
            if (r4 == 0) goto L18
            goto L20
        L18:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "MediaInfo and MediaQueueData should not be both null"
            r9.<init>(r0)
            throw r9
        L20:
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            com.google.android.gms.cast.MediaInfo r5 = r9.f36007a     // Catch: org.json.JSONException -> L33
            if (r5 == 0) goto L35
            java.lang.String r6 = "media"
            org.json.JSONObject r5 = r5.b0()     // Catch: org.json.JSONException -> L33
            r3.put(r6, r5)     // Catch: org.json.JSONException -> L33
            goto L35
        L33:
            r9 = move-exception
            goto La7
        L35:
            if (r4 == 0) goto L40
            java.lang.String r5 = "queueData"
            org.json.JSONObject r4 = r4.a0()     // Catch: org.json.JSONException -> L33
            r3.put(r5, r4)     // Catch: org.json.JSONException -> L33
        L40:
            java.lang.String r4 = "autoplay"
            java.lang.Boolean r5 = r9.f36009c     // Catch: org.json.JSONException -> L33
            r3.putOpt(r4, r5)     // Catch: org.json.JSONException -> L33
            long r4 = r9.f36010d     // Catch: org.json.JSONException -> L33
            r6 = -1
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 == 0) goto L5d
            java.lang.String r6 = "currentTime"
            java.util.regex.Pattern r7 = p146ge.C4992a.f58768a     // Catch: org.json.JSONException -> L33
            double r4 = (double) r4     // Catch: org.json.JSONException -> L33
            r7 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r4 = r4 / r7
            r3.put(r6, r4)     // Catch: org.json.JSONException -> L33
        L5d:
            java.lang.String r4 = "playbackRate"
            double r5 = r9.f36011e     // Catch: org.json.JSONException -> L33
            r3.put(r4, r5)     // Catch: org.json.JSONException -> L33
            java.lang.String r4 = "credentials"
            java.lang.String r5 = r9.f36015j     // Catch: org.json.JSONException -> L33
            r3.putOpt(r4, r5)     // Catch: org.json.JSONException -> L33
            java.lang.String r4 = "credentialsType"
            java.lang.String r5 = r9.f36016k     // Catch: org.json.JSONException -> L33
            r3.putOpt(r4, r5)     // Catch: org.json.JSONException -> L33
            java.lang.String r4 = "atvCredentials"
            java.lang.String r5 = r9.l     // Catch: org.json.JSONException -> L33
            r3.putOpt(r4, r5)     // Catch: org.json.JSONException -> L33
            java.lang.String r4 = "atvCredentialsType"
            java.lang.String r5 = r9.f36017x     // Catch: org.json.JSONException -> L33
            r3.putOpt(r4, r5)     // Catch: org.json.JSONException -> L33
            long[] r4 = r9.f36012f     // Catch: org.json.JSONException -> L33
            if (r4 == 0) goto L9a
            org.json.JSONArray r5 = new org.json.JSONArray     // Catch: org.json.JSONException -> L33
            r5.<init>()     // Catch: org.json.JSONException -> L33
            r6 = 0
        L8a:
            int r7 = r4.length     // Catch: org.json.JSONException -> L33
            if (r6 >= r7) goto L95
            r7 = r4[r6]     // Catch: org.json.JSONException -> L33
            r5.put(r6, r7)     // Catch: org.json.JSONException -> L33
            int r6 = r6 + 1
            goto L8a
        L95:
            java.lang.String r4 = "activeTrackIds"
            r3.put(r4, r5)     // Catch: org.json.JSONException -> L33
        L9a:
            java.lang.String r4 = "customData"
            org.json.JSONObject r5 = r9.f36014h     // Catch: org.json.JSONException -> L33
            r3.putOpt(r4, r5)     // Catch: org.json.JSONException -> L33
            long r4 = r9.f36018y     // Catch: org.json.JSONException -> L33
            r3.put(r2, r4)     // Catch: org.json.JSONException -> L33
            goto Lb7
        La7:
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            ge.b r3 = p038be.C3121j.f36006H
            java.lang.String r4 = "Error transforming MediaLoadRequestData into JSONObject"
            r3.c(r4, r9)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
        Lb7:
            long r4 = r0.c()
            r3.put(r2, r4)     // Catch: org.json.JSONException -> Lc5
            java.lang.String r9 = "type"
            java.lang.String r2 = "LOAD"
            r3.put(r9, r2)     // Catch: org.json.JSONException -> Lc5
        Lc5:
            java.lang.String r9 = r3.toString()
            r0.b(r4, r9)
            ge.t r9 = r0.f58800j
            r9.a(r4, r1)
            return
    }
}
