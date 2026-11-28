package com.apple.android.music.storeapi.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;", "", "status", "", "code", "", "message", "error", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMessage", "getError", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;", "equals", "", "other", "hashCode", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpdateProfileStatus {
    public static final com.apple.android.music.storeapi.model.UpdateProfileStatus.Companion Companion = null;
    private final java.lang.Integer code;
    private final java.lang.String error;
    private final java.lang.String message;
    private final java.lang.String status;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/UpdateProfileStatus$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;", "toUpdateProfileStatus", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.android.music.storeapi.model.UpdateProfileStatus toUpdateProfileStatus(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.storeapi.model.UpdateProfileStatus> r0 = com.apple.android.music.storeapi.model.UpdateProfileStatus.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.storeapi.model.UpdateProfileStatus r2 = (com.apple.android.music.storeapi.model.UpdateProfileStatus) r2
                return r2
        }
    }

    static {
            com.apple.android.music.storeapi.model.UpdateProfileStatus$Companion r0 = new com.apple.android.music.storeapi.model.UpdateProfileStatus$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.UpdateProfileStatus.Companion = r0
            return
    }

    public UpdateProfileStatus(java.lang.String r1, java.lang.Integer r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.status = r1
            r0.code = r2
            r0.message = r3
            r0.error = r4
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.UpdateProfileStatus copy$default(com.apple.android.music.storeapi.model.UpdateProfileStatus r0, java.lang.String r1, java.lang.Integer r2, java.lang.String r3, java.lang.String r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            java.lang.String r1 = r0.status
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            java.lang.Integer r2 = r0.code
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            java.lang.String r3 = r0.message
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            java.lang.String r4 = r0.error
        L18:
            com.apple.android.music.storeapi.model.UpdateProfileStatus r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.status
            return r0
    }

    public final java.lang.Integer component2() {
            r0 = this;
            java.lang.Integer r0 = r0.code
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.message
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.error
            return r0
    }

    public final com.apple.android.music.storeapi.model.UpdateProfileStatus copy(java.lang.String r1, java.lang.Integer r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            com.apple.android.music.storeapi.model.UpdateProfileStatus r0 = new com.apple.android.music.storeapi.model.UpdateProfileStatus
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.UpdateProfileStatus
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.UpdateProfileStatus r5 = (com.apple.android.music.storeapi.model.UpdateProfileStatus) r5
            java.lang.String r1 = r4.status
            java.lang.String r3 = r5.status
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Integer r1 = r4.code
            java.lang.Integer r3 = r5.code
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.message
            java.lang.String r3 = r5.message
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r4 = r4.error
            java.lang.String r5 = r5.error
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L38
            return r2
        L38:
            return r0
    }

    public final java.lang.Integer getCode() {
            r0 = this;
            java.lang.Integer r0 = r0.code
            return r0
    }

    public final java.lang.String getError() {
            r0 = this;
            java.lang.String r0 = r0.error
            return r0
    }

    public final java.lang.String getMessage() {
            r0 = this;
            java.lang.String r0 = r0.message
            return r0
    }

    public final java.lang.String getStatus() {
            r0 = this;
            java.lang.String r0 = r0.status
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.status
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.Integer r2 = r3.code
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.message
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r3 = r3.error
            if (r3 != 0) goto L2c
            goto L30
        L2c:
            int r1 = r3.hashCode()
        L30:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r5 = this;
            java.lang.String r0 = r5.status
            java.lang.Integer r1 = r5.code
            java.lang.String r2 = r5.message
            java.lang.String r5 = r5.error
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "UpdateProfileStatus(status="
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = ", code="
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = ", message="
            r3.append(r0)
            java.lang.String r0 = ", error="
            java.lang.String r1 = ")"
            java.lang.String r5 = I3.C1283d.e(r3, r2, r0, r5, r1)
            return r5
    }
}
