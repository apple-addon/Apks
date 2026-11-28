package p377s6;

/* JADX INFO: renamed from: s6.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6261e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f75284a;

    public C6261e(java.lang.String r2) throws org.json.JSONException {
            r1 = this;
            r1.<init>()
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r2)
            java.lang.String r2 = "countryCode"
            java.lang.String r2 = r0.optString(r2)
            r1.f75284a = r2
            return
    }

    public C6261e(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f75284a = r1
            return
    }
}
