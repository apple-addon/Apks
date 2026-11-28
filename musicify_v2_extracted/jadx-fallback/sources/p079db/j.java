package p079db;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.storeapi.model.UserProfile f56726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p079db.k f56727b;

    public j(com.apple.android.music.storeapi.model.UserProfile r1, p079db.k r2) {
            r0 = this;
            r0.<init>()
            r0.f56726a = r1
            r0.f56727b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p079db.j
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            db.j r5 = (p079db.j) r5
            com.apple.android.music.storeapi.model.UserProfile r1 = r5.f56726a
            com.apple.android.music.storeapi.model.UserProfile r3 = r4.f56726a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            db.k r4 = r4.f56727b
            db.k r5 = r5.f56727b
            if (r4 == r5) goto L1e
            return r2
        L1e:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            r0 = 0
            com.apple.android.music.storeapi.model.UserProfile r1 = r2.f56726a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            db.k r2 = r2.f56727b
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r0 = r2.hashCode()
        L16:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "UserProfileRequestData(userProfile="
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.UserProfile r1 = r2.f56726a
            r0.append(r1)
            java.lang.String r1 = ", userProfileRequestType="
            r0.append(r1)
            db.k r2 = r2.f56727b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
