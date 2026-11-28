package com.apple.android.music.storeapi.model.responses;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB1\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J8\u0010\u0014\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/SignOutStatus;", "", "pings", "", "status", "", "sidebarSendsInfo", "", "<init>", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;)V", "getPings", "()Ljava/util/List;", "getStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSidebarSendsInfo", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;)Lcom/apple/android/music/storeapi/model/responses/SignOutStatus;", "equals", "", "other", "hashCode", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SignOutStatus {
    public static final com.apple.android.music.storeapi.model.responses.SignOutStatus.Companion Companion = null;
    private final java.util.List<java.lang.Object> pings;

    @com.google.gson.annotations.SerializedName("sidebar-sends-info")
    private final java.lang.String sidebarSendsInfo;
    private final java.lang.Integer status;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/SignOutStatus$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/SignOutStatus;", "toSignOutStatus", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/SignOutStatus;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.SignOutStatus toSignOutStatus(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r2) {
                r1 = this;
                java.lang.String r1 = "<this>"
                kotlin.jvm.internal.l.g(r2, r1)
                B extends com.apple.android.music.storeapi.modelprivate.Response r1 = r2.f76211b
                java.util.Map r1 = Pb.e.d(r1)
                com.google.gson.Gson r2 = new com.google.gson.Gson
                r2.<init>()
                com.google.gson.JsonElement r1 = r2.toJsonTree(r1)
                com.google.gson.Gson r2 = new com.google.gson.Gson
                r2.<init>()
                java.lang.Class<com.apple.android.music.storeapi.model.responses.SignOutStatus> r0 = com.apple.android.music.storeapi.model.responses.SignOutStatus.class
                java.lang.Object r1 = r2.fromJson(r1, r0)
                java.lang.String r2 = "fromJson(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                com.apple.android.music.storeapi.model.responses.SignOutStatus r1 = (com.apple.android.music.storeapi.model.responses.SignOutStatus) r1
                return r1
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.SignOutStatus$Companion r0 = new com.apple.android.music.storeapi.model.responses.SignOutStatus$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.SignOutStatus.Companion = r0
            return
    }

    public SignOutStatus() {
            r6 = this;
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public SignOutStatus(java.util.List<? extends java.lang.Object> r1, java.lang.Integer r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.pings = r1
            r0.status = r2
            r0.sidebarSendsInfo = r3
            return
    }

    public /* synthetic */ SignOutStatus(java.util.List r2, java.lang.Integer r3, java.lang.String r4, int r5, kotlin.jvm.internal.C5263g r6) {
            r1 = this;
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto L6
            r2 = r0
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lb
            r3 = r0
        Lb:
            r5 = r5 & 4
            if (r5 == 0) goto L10
            r4 = r0
        L10:
            r1.<init>(r2, r3, r4)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.SignOutStatus copy$default(com.apple.android.music.storeapi.model.responses.SignOutStatus r0, java.util.List r1, java.lang.Integer r2, java.lang.String r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            java.util.List<java.lang.Object> r1 = r0.pings
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            java.lang.Integer r2 = r0.status
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            java.lang.String r3 = r0.sidebarSendsInfo
        L12:
            com.apple.android.music.storeapi.model.responses.SignOutStatus r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final java.util.List<java.lang.Object> component1() {
            r0 = this;
            java.util.List<java.lang.Object> r0 = r0.pings
            return r0
    }

    public final java.lang.Integer component2() {
            r0 = this;
            java.lang.Integer r0 = r0.status
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.sidebarSendsInfo
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.SignOutStatus copy(java.util.List<? extends java.lang.Object> r1, java.lang.Integer r2, java.lang.String r3) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.SignOutStatus r0 = new com.apple.android.music.storeapi.model.responses.SignOutStatus
            r0.<init>(r1, r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.SignOutStatus
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.SignOutStatus r5 = (com.apple.android.music.storeapi.model.responses.SignOutStatus) r5
            java.util.List<java.lang.Object> r1 = r4.pings
            java.util.List<java.lang.Object> r3 = r5.pings
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Integer r1 = r4.status
            java.lang.Integer r3 = r5.status
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r4 = r4.sidebarSendsInfo
            java.lang.String r5 = r5.sidebarSendsInfo
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final java.util.List<java.lang.Object> getPings() {
            r0 = this;
            java.util.List<java.lang.Object> r0 = r0.pings
            return r0
    }

    public final java.lang.String getSidebarSendsInfo() {
            r0 = this;
            java.lang.String r0 = r0.sidebarSendsInfo
            return r0
    }

    public final java.lang.Integer getStatus() {
            r0 = this;
            java.lang.Integer r0 = r0.status
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.util.List<java.lang.Object> r0 = r3.pings
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.Integer r2 = r3.status
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r3 = r3.sidebarSendsInfo
            if (r3 != 0) goto L1f
            goto L23
        L1f:
            int r1 = r3.hashCode()
        L23:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r4 = this;
            java.util.List<java.lang.Object> r0 = r4.pings
            java.lang.Integer r1 = r4.status
            java.lang.String r4 = r4.sidebarSendsInfo
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "SignOutStatus(pings="
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = ", status="
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = ", sidebarSendsInfo="
            r2.append(r0)
            java.lang.String r0 = ")"
            java.lang.String r4 = J3.B.a(r2, r4, r0)
            return r4
    }
}
