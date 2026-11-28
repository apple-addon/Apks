package p229kg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f62906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f62907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f62908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f62909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f62910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f62911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f62912g;

    public g(java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9) {
            r2 = this;
            r2.<init>()
            int r0 = p384se.g.f75684a
            r0 = 1
            if (r3 == 0) goto L15
            java.lang.String r1 = r3.trim()
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L13
            goto L15
        L13:
            r1 = 0
            goto L16
        L15:
            r1 = r0
        L16:
            r0 = r0 ^ r1
            java.lang.String r1 = "ApplicationId must be set."
            p283ne.C5538m.j(r1, r0)
            r2.f62907b = r3
            r2.f62906a = r4
            r2.f62908c = r5
            r2.f62909d = r6
            r2.f62910e = r7
            r2.f62911f = r8
            r2.f62912g = r9
            return
    }

    public static p229kg.g a(android.content.Context r9) {
            I3.b0 r0 = new I3.b0
            r0.<init>()
            p283ne.C5538m.h(r9)
            android.content.res.Resources r9 = r9.getResources()
            r0.f7017a = r9
            r1 = 2132018015(0x7f14035f, float:1.9674325E38)
            java.lang.String r9 = r9.getResourcePackageName(r1)
            r0.f7018b = r9
            java.lang.String r9 = "google_app_id"
            java.lang.String r2 = r0.b(r9)
            boolean r9 = android.text.TextUtils.isEmpty(r2)
            if (r9 == 0) goto L25
            r9 = 0
            return r9
        L25:
            kg.g r1 = new kg.g
            java.lang.String r9 = "google_api_key"
            java.lang.String r3 = r0.b(r9)
            java.lang.String r9 = "firebase_database_url"
            java.lang.String r4 = r0.b(r9)
            java.lang.String r9 = "ga_trackingId"
            java.lang.String r5 = r0.b(r9)
            java.lang.String r9 = "gcm_defaultSenderId"
            java.lang.String r6 = r0.b(r9)
            java.lang.String r9 = "google_storage_bucket"
            java.lang.String r7 = r0.b(r9)
            java.lang.String r9 = "project_id"
            java.lang.String r8 = r0.b(r9)
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return r1
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof p229kg.g
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            kg.g r4 = (p229kg.g) r4
            java.lang.String r0 = r4.f62907b
            java.lang.String r2 = r3.f62907b
            boolean r0 = p283ne.C5537l.a(r2, r0)
            if (r0 == 0) goto L50
            java.lang.String r0 = r3.f62906a
            java.lang.String r2 = r4.f62906a
            boolean r0 = p283ne.C5537l.a(r0, r2)
            if (r0 == 0) goto L50
            java.lang.String r0 = r3.f62908c
            java.lang.String r2 = r4.f62908c
            boolean r0 = p283ne.C5537l.a(r0, r2)
            if (r0 == 0) goto L50
            java.lang.String r0 = r3.f62909d
            java.lang.String r2 = r4.f62909d
            boolean r0 = p283ne.C5537l.a(r0, r2)
            if (r0 == 0) goto L50
            java.lang.String r0 = r3.f62910e
            java.lang.String r2 = r4.f62910e
            boolean r0 = p283ne.C5537l.a(r0, r2)
            if (r0 == 0) goto L50
            java.lang.String r0 = r3.f62911f
            java.lang.String r2 = r4.f62911f
            boolean r0 = p283ne.C5537l.a(r0, r2)
            if (r0 == 0) goto L50
            java.lang.String r3 = r3.f62912g
            java.lang.String r4 = r4.f62912g
            boolean r3 = p283ne.C5537l.a(r3, r4)
            if (r3 == 0) goto L50
            r3 = 1
            return r3
        L50:
            return r1
    }

    public final int hashCode() {
            r7 = this;
            java.lang.String r5 = r7.f62911f
            java.lang.String r6 = r7.f62912g
            java.lang.String r0 = r7.f62907b
            java.lang.String r1 = r7.f62906a
            java.lang.String r2 = r7.f62908c
            java.lang.String r3 = r7.f62909d
            java.lang.String r4 = r7.f62910e
            java.lang.Object[] r7 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6}
            int r7 = java.util.Arrays.hashCode(r7)
            return r7
    }

    public final java.lang.String toString() {
            r3 = this;
            ne.l$a r0 = new ne.l$a
            r0.<init>(r3)
            java.lang.String r1 = "applicationId"
            java.lang.String r2 = r3.f62907b
            r0.a(r2, r1)
            java.lang.String r1 = "apiKey"
            java.lang.String r2 = r3.f62906a
            r0.a(r2, r1)
            java.lang.String r1 = "databaseUrl"
            java.lang.String r2 = r3.f62908c
            r0.a(r2, r1)
            java.lang.String r1 = "gcmSenderId"
            java.lang.String r2 = r3.f62910e
            r0.a(r2, r1)
            java.lang.String r1 = "storageBucket"
            java.lang.String r2 = r3.f62911f
            r0.a(r2, r1)
            java.lang.String r1 = "projectId"
            java.lang.String r3 = r3.f62912g
            r0.a(r3, r1)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
