package p449w3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p449w3.b f80201a;

    public a(java.lang.String r3, int r4, int r5) {
            r2 = this;
            r2.<init>()
            if (r3 == 0) goto L26
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L1e
            w3.b r0 = new w3.b
            r0.<init>()
            r0.f80202a = r3
            r0.f80203b = r4
            r0.f80204c = r5
            android.media.session.MediaSessionManager$RemoteUserInfo r1 = new android.media.session.MediaSessionManager$RemoteUserInfo
            r1.<init>(r3, r4, r5)
            r2.f80201a = r0
            return
        L1e:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "packageName should be nonempty"
            r2.<init>(r3)
            throw r2
        L26:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r3 = "package shouldn't be null"
            r2.<init>(r3)
            throw r2
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof p449w3.a
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            w3.a r2 = (p449w3.a) r2
            w3.b r2 = r2.f80201a
            w3.b r1 = r1.f80201a
            boolean r1 = r1.equals(r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            w3.b r0 = r0.f80201a
            int r0 = r0.hashCode()
            return r0
    }
}
