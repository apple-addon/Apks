package p377s6;

/* JADX INFO: renamed from: s6.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6267k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f75287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f75288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final org.json.JSONObject f75289c;

    public C6267k(java.lang.String r1, java.lang.String r2) throws org.json.JSONException {
            r0 = this;
            r0.<init>()
            r0.f75287a = r1
            r0.f75288b = r2
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>(r1)
            r0.f75289c = r2
            int r0 = com.google.android.gms.internal.play_billing.H.f53957c
            java.lang.Object[] r0 = com.google.android.gms.internal.play_billing.P.f54001j
            return
    }

    public final java.lang.String a() {
            r2 = this;
            org.json.JSONObject r2 = r2.f75289c
            java.lang.String r0 = "purchaseToken"
            java.lang.String r0 = r2.optString(r0)
            java.lang.String r1 = "token"
            java.lang.String r2 = r2.optString(r1, r0)
            return r2
    }

    public final java.util.ArrayList b() {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            org.json.JSONObject r3 = r3.f75289c
            java.lang.String r1 = "productIds"
            boolean r2 = r3.has(r1)
            if (r2 == 0) goto L26
            org.json.JSONArray r3 = r3.optJSONArray(r1)
            if (r3 == 0) goto L35
            r1 = 0
        L16:
            int r2 = r3.length()
            if (r1 >= r2) goto L35
            java.lang.String r2 = r3.optString(r1)
            r0.add(r2)
            int r1 = r1 + 1
            goto L16
        L26:
            java.lang.String r1 = "productId"
            boolean r2 = r3.has(r1)
            if (r2 == 0) goto L35
            java.lang.String r3 = r3.optString(r1)
            r0.add(r3)
        L35:
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p377s6.C6267k
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            s6.k r5 = (p377s6.C6267k) r5
            java.lang.String r1 = r5.f75287a
            java.lang.String r3 = r4.f75287a
            boolean r1 = android.text.TextUtils.equals(r3, r1)
            if (r1 == 0) goto L21
            java.lang.String r4 = r4.f75288b
            java.lang.String r5 = r5.f75288b
            boolean r4 = android.text.TextUtils.equals(r4, r5)
            if (r4 == 0) goto L21
            return r0
        L21:
            return r2
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f75287a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r1 = this;
            java.lang.String r1 = r1.f75287a
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r0 = "Purchase. Json: "
            java.lang.String r1 = r0.concat(r1)
            return r1
    }
}
