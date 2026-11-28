package com.apple.android.music.storeapi.model.responses.p000private;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0003\u0011\u0012\u0013B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse;", "", "results", "Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$Results;", "<init>", "(Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$Results;)V", "getResults", "()Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$Results;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Results", "User", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceLinkResultResponse {
    public static final com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse.Companion Companion = null;
    private final com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse.Results results;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u0006*\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$Companion;", "", "<init>", "()V", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "response", "Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse;", "fromResponse", "(Lcom/apple/android/music/storeapi/modelprivate/Response;)Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse;", "Ltb/f;", "toDeviceLinkResultResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.p000private.DeviceLinkResultResponse fromResponse(com.apple.android.music.storeapi.modelprivate.Response r2) {
                r1 = this;
                java.lang.String r1 = "response"
                kotlin.jvm.internal.l.g(r2, r1)
                com.google.gson.Gson r1 = new com.google.gson.Gson
                r1.<init>()
                java.lang.String r2 = r2.bodyAsString()
                java.lang.Class<com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse> r0 = com.apple.android.music.storeapi.model.responses.p000private.DeviceLinkResultResponse.class
                java.lang.Object r1 = r1.fromJson(r2, r0)
                com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse r1 = (com.apple.android.music.storeapi.model.responses.p000private.DeviceLinkResultResponse) r1
                return r1
        }

        public final com.apple.android.music.storeapi.model.responses.p000private.DeviceLinkResultResponse toDeviceLinkResultResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r2) {
                r1 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r2, r0)
                B extends com.apple.android.music.storeapi.modelprivate.Response r2 = r2.f76211b
                com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse r1 = r1.fromResponse(r2)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ>\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$Results;", "", "wait", "", "status", "", "user", "Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$User;", "failure", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$User;Ljava/lang/Integer;)V", "getWait", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStatus", "()Ljava/lang/String;", "getUser", "()Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$User;", "getFailure", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$User;Ljava/lang/Integer;)Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$Results;", "equals", "", "other", "hashCode", "toString", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Results {
        private final java.lang.Integer failure;
        private final java.lang.String status;
        private final com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse.User user;
        private final java.lang.Integer wait;

        public Results(java.lang.Integer r1, java.lang.String r2, com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse.User r3, java.lang.Integer r4) {
                r0 = this;
                r0.<init>()
                r0.wait = r1
                r0.status = r2
                r0.user = r3
                r0.failure = r4
                return
        }

        public static /* synthetic */ com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse.Results copy$default(com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse.Results r0, java.lang.Integer r1, java.lang.String r2, com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse.User r3, java.lang.Integer r4, int r5, java.lang.Object r6) {
                r6 = r5 & 1
                if (r6 == 0) goto L6
                java.lang.Integer r1 = r0.wait
            L6:
                r6 = r5 & 2
                if (r6 == 0) goto Lc
                java.lang.String r2 = r0.status
            Lc:
                r6 = r5 & 4
                if (r6 == 0) goto L12
                com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$User r3 = r0.user
            L12:
                r5 = r5 & 8
                if (r5 == 0) goto L18
                java.lang.Integer r4 = r0.failure
            L18:
                com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$Results r0 = r0.copy(r1, r2, r3, r4)
                return r0
        }

        public final java.lang.Integer component1() {
                r0 = this;
                java.lang.Integer r0 = r0.wait
                return r0
        }

        public final java.lang.String component2() {
                r0 = this;
                java.lang.String r0 = r0.status
                return r0
        }

        public final com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse.User component3() {
                r0 = this;
                com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$User r0 = r0.user
                return r0
        }

        public final java.lang.Integer component4() {
                r0 = this;
                java.lang.Integer r0 = r0.failure
                return r0
        }

        public final com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse.Results copy(java.lang.Integer r1, java.lang.String r2, com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse.User r3, java.lang.Integer r4) {
                r0 = this;
                com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$Results r0 = new com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$Results
                r0.<init>(r1, r2, r3, r4)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse.Results
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$Results r5 = (com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse.Results) r5
                java.lang.Integer r1 = r4.wait
                java.lang.Integer r3 = r5.wait
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.status
                java.lang.String r3 = r5.status
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$User r1 = r4.user
                com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$User r3 = r5.user
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2d
                return r2
            L2d:
                java.lang.Integer r4 = r4.failure
                java.lang.Integer r5 = r5.failure
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L38
                return r2
            L38:
                return r0
        }

        public final java.lang.Integer getFailure() {
                r0 = this;
                java.lang.Integer r0 = r0.failure
                return r0
        }

        public final java.lang.String getStatus() {
                r0 = this;
                java.lang.String r0 = r0.status
                return r0
        }

        public final com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse.User getUser() {
                r0 = this;
                com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$User r0 = r0.user
                return r0
        }

        public final java.lang.Integer getWait() {
                r0 = this;
                java.lang.Integer r0 = r0.wait
                return r0
        }

        public int hashCode() {
                r3 = this;
                java.lang.Integer r0 = r3.wait
                r1 = 0
                if (r0 != 0) goto L7
                r0 = r1
                goto Lb
            L7:
                int r0 = r0.hashCode()
            Lb:
                int r0 = r0 * 31
                java.lang.String r2 = r3.status
                if (r2 != 0) goto L13
                r2 = r1
                goto L17
            L13:
                int r2 = r2.hashCode()
            L17:
                int r0 = r0 + r2
                int r0 = r0 * 31
                com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$User r2 = r3.user
                if (r2 != 0) goto L20
                r2 = r1
                goto L24
            L20:
                int r2 = r2.hashCode()
            L24:
                int r0 = r0 + r2
                int r0 = r0 * 31
                java.lang.Integer r3 = r3.failure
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
                java.lang.Integer r0 = r5.wait
                java.lang.String r1 = r5.status
                com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$User r2 = r5.user
                java.lang.Integer r5 = r5.failure
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r4 = "Results(wait="
                r3.<init>(r4)
                r3.append(r0)
                java.lang.String r0 = ", status="
                r3.append(r0)
                r3.append(r1)
                java.lang.String r0 = ", user="
                r3.append(r0)
                r3.append(r2)
                java.lang.String r0 = ", failure="
                r3.append(r0)
                r3.append(r5)
                java.lang.String r5 = ")"
                r3.append(r5)
                java.lang.String r5 = r3.toString()
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$User;", "", "appleId", "", "dsId", "firstName", "lastName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppleId", "()Ljava/lang/String;", "getDsId", "getFirstName", "getLastName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class User {

        @com.google.gson.annotations.SerializedName("apple-id")
        private final java.lang.String appleId;

        @com.google.gson.annotations.SerializedName("ds-person-id")
        private final java.lang.String dsId;

        @com.google.gson.annotations.SerializedName("first-name")
        private final java.lang.String firstName;

        @com.google.gson.annotations.SerializedName("last-name")
        private final java.lang.String lastName;

        public User(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4) {
                r0 = this;
                r0.<init>()
                r0.appleId = r1
                r0.dsId = r2
                r0.firstName = r3
                r0.lastName = r4
                return
        }

        public static /* synthetic */ com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse.User copy$default(com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse.User r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, int r5, java.lang.Object r6) {
                r6 = r5 & 1
                if (r6 == 0) goto L6
                java.lang.String r1 = r0.appleId
            L6:
                r6 = r5 & 2
                if (r6 == 0) goto Lc
                java.lang.String r2 = r0.dsId
            Lc:
                r6 = r5 & 4
                if (r6 == 0) goto L12
                java.lang.String r3 = r0.firstName
            L12:
                r5 = r5 & 8
                if (r5 == 0) goto L18
                java.lang.String r4 = r0.lastName
            L18:
                com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$User r0 = r0.copy(r1, r2, r3, r4)
                return r0
        }

        public final java.lang.String component1() {
                r0 = this;
                java.lang.String r0 = r0.appleId
                return r0
        }

        public final java.lang.String component2() {
                r0 = this;
                java.lang.String r0 = r0.dsId
                return r0
        }

        public final java.lang.String component3() {
                r0 = this;
                java.lang.String r0 = r0.firstName
                return r0
        }

        public final java.lang.String component4() {
                r0 = this;
                java.lang.String r0 = r0.lastName
                return r0
        }

        public final com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse.User copy(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4) {
                r0 = this;
                com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$User r0 = new com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$User
                r0.<init>(r1, r2, r3, r4)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse.User
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$User r5 = (com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse.User) r5
                java.lang.String r1 = r4.appleId
                java.lang.String r3 = r5.appleId
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.dsId
                java.lang.String r3 = r5.dsId
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                java.lang.String r1 = r4.firstName
                java.lang.String r3 = r5.firstName
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2d
                return r2
            L2d:
                java.lang.String r4 = r4.lastName
                java.lang.String r5 = r5.lastName
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L38
                return r2
            L38:
                return r0
        }

        public final java.lang.String getAppleId() {
                r0 = this;
                java.lang.String r0 = r0.appleId
                return r0
        }

        public final java.lang.String getDsId() {
                r0 = this;
                java.lang.String r0 = r0.dsId
                return r0
        }

        public final java.lang.String getFirstName() {
                r0 = this;
                java.lang.String r0 = r0.firstName
                return r0
        }

        public final java.lang.String getLastName() {
                r0 = this;
                java.lang.String r0 = r0.lastName
                return r0
        }

        public int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.appleId
                r1 = 0
                if (r0 != 0) goto L7
                r0 = r1
                goto Lb
            L7:
                int r0 = r0.hashCode()
            Lb:
                int r0 = r0 * 31
                java.lang.String r2 = r3.dsId
                if (r2 != 0) goto L13
                r2 = r1
                goto L17
            L13:
                int r2 = r2.hashCode()
            L17:
                int r0 = r0 + r2
                int r0 = r0 * 31
                java.lang.String r2 = r3.firstName
                if (r2 != 0) goto L20
                r2 = r1
                goto L24
            L20:
                int r2 = r2.hashCode()
            L24:
                int r0 = r0 + r2
                int r0 = r0 * 31
                java.lang.String r3 = r3.lastName
                if (r3 != 0) goto L2c
                goto L30
            L2c:
                int r1 = r3.hashCode()
            L30:
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r6 = this;
                java.lang.String r0 = r6.appleId
                java.lang.String r1 = r6.dsId
                java.lang.String r2 = r6.firstName
                java.lang.String r6 = r6.lastName
                java.lang.String r3 = "User(appleId="
                java.lang.String r4 = ", dsId="
                java.lang.String r5 = ", firstName="
                java.lang.StringBuilder r0 = A6.m.b(r3, r0, r4, r1, r5)
                java.lang.String r1 = ", lastName="
                java.lang.String r3 = ")"
                java.lang.String r6 = I3.C1283d.e(r0, r2, r1, r6, r3)
                return r6
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.p000private.DeviceLinkResultResponse.Companion = r0
            return
    }

    public DeviceLinkResultResponse(com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse.Results r1) {
            r0 = this;
            r0.<init>()
            r0.results = r1
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.p000private.DeviceLinkResultResponse copy$default(com.apple.android.music.storeapi.model.responses.p000private.DeviceLinkResultResponse r0, com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse.Results r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$Results r1 = r0.results
        L6:
            com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse r0 = r0.copy(r1)
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse.Results component1() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$Results r0 = r0.results
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.p000private.DeviceLinkResultResponse copy(com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse.Results r1) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse r0 = new com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse
            r0.<init>(r1)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof com.apple.android.music.storeapi.model.responses.p000private.DeviceLinkResultResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse r4 = (com.apple.android.music.storeapi.model.responses.p000private.DeviceLinkResultResponse) r4
            com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$Results r3 = r3.results
            com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$Results r4 = r4.results
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse.Results getResults() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$Results r0 = r0.results
            return r0
    }

    public int hashCode() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$Results r0 = r0.results
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.hashCode()
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$Results r2 = r2.results
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DeviceLinkResultResponse(results="
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
