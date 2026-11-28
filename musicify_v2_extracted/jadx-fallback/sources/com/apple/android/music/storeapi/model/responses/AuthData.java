package com.apple.android.music.storeapi.model.responses;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/AuthData;", "", "username", "", "password", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getUsername", "()Ljava/lang/String;", "getPassword", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AuthData {
    private final java.lang.String password;
    private final java.lang.String username;

    public AuthData(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "username"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "password"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.username = r2
            r1.password = r3
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.AuthData copy$default(com.apple.android.music.storeapi.model.responses.AuthData r0, java.lang.String r1, java.lang.String r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.lang.String r1 = r0.username
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            java.lang.String r2 = r0.password
        Lc:
            com.apple.android.music.storeapi.model.responses.AuthData r0 = r0.copy(r1, r2)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.username
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.password
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.AuthData copy(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            java.lang.String r0 = "username"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "password"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.storeapi.model.responses.AuthData r0 = new com.apple.android.music.storeapi.model.responses.AuthData
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.AuthData
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.AuthData r5 = (com.apple.android.music.storeapi.model.responses.AuthData) r5
            java.lang.String r1 = r4.username
            java.lang.String r3 = r5.username
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r4 = r4.password
            java.lang.String r5 = r5.password
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final java.lang.String getPassword() {
            r0 = this;
            java.lang.String r0 = r0.password
            return r0
    }

    public final java.lang.String getUsername() {
            r0 = this;
            java.lang.String r0 = r0.username
            return r0
    }

    public int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.username
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r1.password
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public java.lang.String toString() {
            r4 = this;
            java.lang.String r0 = r4.username
            java.lang.String r4 = r4.password
            java.lang.String r1 = "AuthData(username="
            java.lang.String r2 = ", password="
            java.lang.String r3 = ")"
            java.lang.String r4 = J3.C1344j.e(r1, r0, r2, r4, r3)
            return r4
    }
}
