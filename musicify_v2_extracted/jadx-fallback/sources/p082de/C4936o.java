package p082de;

/* JADX INFO: renamed from: de.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4936o extends p082de.D {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f56850q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f56851r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ p082de.C4929h f56852s;

    public C4936o(p082de.C4929h r1, int r2, int r3) {
            r0 = this;
            r0.f56850q = r2
            r0.f56851r = r3
            r0.f56852s = r1
            r2 = 0
            r0.<init>(r1, r2)
            return
    }

    @Override // p082de.D
    public final void l() throws p146ge.p {
            r11 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            de.h r1 = r11.f56852s
            de.d r2 = r1.f()
            r2.getClass()
            p283ne.C5538m.d(r0)
            android.util.SparseIntArray r2 = r2.f56783e
            int r3 = r11.f56850q
            r4 = -1
            int r2 = r2.get(r3, r4)
            r5 = 0
            r6 = 0
            if (r2 != r4) goto L4c
            be.p r2 = r1.g()
            p283ne.C5538m.h(r2)
            r7 = r5
        L26:
            java.util.ArrayList r8 = r2.f36057Q
            int r9 = r8.size()
            if (r7 >= r9) goto L4b
            if (r7 < 0) goto L3e
            int r9 = r8.size()
            if (r7 < r9) goto L37
            goto L3e
        L37:
            java.lang.Object r8 = r8.get(r7)
            be.n r8 = (p038be.C3125n) r8
            goto L3f
        L3e:
            r8 = r6
        L3f:
            p283ne.C5538m.h(r8)
            int r8 = r8.f36042b
            if (r8 != r3) goto L48
            r2 = r7
            goto L4c
        L48:
            int r7 = r7 + 1
            goto L26
        L4b:
            r2 = r4
        L4c:
            int r7 = r11.f56851r
            if (r7 >= 0) goto L6a
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r1 = "Invalid request: Invalid newIndex "
            java.lang.String r2 = "."
            java.lang.String r1 = J3.C1358q.d(r7, r1, r2)
            r2 = 2001(0x7d1, float:2.804E-42)
            r0.<init>(r2, r1, r6, r6)
            de.C r1 = new de.C
            r1.<init>(r11, r0)
            r11.g(r1)
            return
        L6a:
            if (r2 != r7) goto L7a
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status
            r0.<init>(r5, r6, r6, r6)
            de.C r1 = new de.C
            r1.<init>(r11, r0)
            r11.g(r1)
            return
        L7a:
            if (r7 <= r2) goto L7e
            int r7 = r7 + 1
        L7e:
            p283ne.C5538m.d(r0)
            de.d r0 = r1.f()
            int r0 = r0.d(r7)
            if (r0 == 0) goto L8c
            goto Laa
        L8c:
            be.p r0 = r1.g()
            if (r0 != 0) goto L94
        L92:
            r0 = r5
            goto Laa
        L94:
            if (r7 < 0) goto La6
            java.util.ArrayList r0 = r0.f36057Q
            int r2 = r0.size()
            if (r7 < r2) goto L9f
            goto La6
        L9f:
            java.lang.Object r0 = r0.get(r7)
            r6 = r0
            be.n r6 = (p038be.C3125n) r6
        La6:
            if (r6 == 0) goto L92
            int r0 = r6.f36042b
        Laa:
            ge.r r11 = r11.m()
            int[] r2 = new int[]{r3}
            ge.q r1 = r1.f56834c
            r1.getClass()
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            long r6 = r1.c()
            java.lang.String r8 = "requestId"
            r3.put(r8, r6)     // Catch: org.json.JSONException -> Lf7
            java.lang.String r8 = "type"
            java.lang.String r9 = "QUEUE_REORDER"
            r3.put(r8, r9)     // Catch: org.json.JSONException -> Lf7
            java.lang.String r8 = "mediaSessionId"
            long r9 = r1.e()     // Catch: org.json.JSONException -> Lf7
            r3.put(r8, r9)     // Catch: org.json.JSONException -> Lf7
            org.json.JSONArray r8 = new org.json.JSONArray     // Catch: org.json.JSONException -> Lf7
            r8.<init>()     // Catch: org.json.JSONException -> Lf7
            r2 = r2[r5]     // Catch: org.json.JSONException -> Lf7
            r8.put(r5, r2)     // Catch: org.json.JSONException -> Lf7
            java.lang.String r2 = "itemIds"
            r3.put(r2, r8)     // Catch: org.json.JSONException -> Lf7
            if (r0 == 0) goto Leb
            java.lang.String r2 = "insertBefore"
            r3.put(r2, r0)     // Catch: org.json.JSONException -> Lf7
        Leb:
            int r0 = r1.f58799i     // Catch: org.json.JSONException -> Lf7
            if (r0 == r4) goto Lf0
            r5 = 1
        Lf0:
            if (r5 == 0) goto Lf7
            java.lang.String r2 = "sequenceNumber"
            r3.put(r2, r0)     // Catch: org.json.JSONException -> Lf7
        Lf7:
            java.lang.String r0 = r3.toString()
            r1.b(r6, r0)
            ge.o r0 = new ge.o
            r0.<init>(r1, r11)
            ge.t r11 = r1.f58810u
            r11.a(r6, r0)
            return
    }
}
