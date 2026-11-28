package p377s6;

/* JADX INFO: renamed from: s6.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6273q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f75293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f75294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f75295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f75296d;

    public C6273q(java.lang.String r4) throws org.json.JSONException {
            r3 = this;
            r3.<init>()
            r3.f75293a = r4
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r4)
            java.lang.String r4 = "productId"
            java.lang.String r4 = r0.optString(r4)
            r3.f75294b = r4
            java.lang.String r4 = "type"
            java.lang.String r4 = r0.optString(r4)
            r3.f75295c = r4
            java.lang.String r1 = "statusCode"
            boolean r2 = r0.has(r1)
            if (r2 == 0) goto L27
            int r1 = r0.optInt(r1)
            goto L28
        L27:
            r1 = 0
        L28:
            r3.f75296d = r1
            boolean r3 = android.text.TextUtils.isEmpty(r4)
            if (r3 != 0) goto L36
            java.lang.String r3 = "serializedDocid"
            r0.optString(r3)
            return
        L36:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Product type cannot be empty."
            r3.<init>(r4)
            throw r3
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof p377s6.C6273q
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            s6.q r2 = (p377s6.C6273q) r2
            java.lang.String r1 = r1.f75293a
            java.lang.String r2 = r2.f75293a
            boolean r1 = android.text.TextUtils.equals(r1, r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f75293a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "UnfetchedProduct{productId='"
            r0.<init>(r1)
            java.lang.String r1 = r2.f75294b
            r0.append(r1)
            java.lang.String r1 = "', productType='"
            r0.append(r1)
            java.lang.String r1 = r2.f75295c
            r0.append(r1)
            java.lang.String r1 = "', statusCode="
            r0.append(r1)
            int r2 = r2.f75296d
            java.lang.String r1 = "}"
            java.lang.String r2 = G8.m.b(r2, r1, r0)
            return r2
    }
}
