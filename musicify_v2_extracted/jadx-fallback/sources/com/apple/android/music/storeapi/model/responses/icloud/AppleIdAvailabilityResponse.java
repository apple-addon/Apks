package com.apple.android.music.storeapi.model.responses.icloud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003JD\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\tHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse;", "", "success", "", "usernameErrorCode", "", "passwordErrorCode", "suggestions", "", "", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)V", "getSuccess", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUsernameErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPasswordErrorCode", "getSuggestions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse;", "equals", "other", "hashCode", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppleIdAvailabilityResponse {
    public static final com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse.Companion Companion = null;

    @com.google.gson.annotations.SerializedName("passwordErrorCode")
    private final java.lang.Integer passwordErrorCode;

    @com.google.gson.annotations.SerializedName("success")
    private final java.lang.Boolean success;

    @com.google.gson.annotations.SerializedName("suggestions")
    private final java.util.List<java.lang.String> suggestions;

    @com.google.gson.annotations.SerializedName("usernameErrorCode")
    private final java.lang.Integer usernameErrorCode;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse;", "toAppleIdAvailabilityResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse toAppleIdAvailabilityResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse> r0 = com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse r2 = (com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse) r2
                return r2
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse.Companion = r0
            return
    }

    public AppleIdAvailabilityResponse() {
            r7 = this;
            r5 = 15
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public AppleIdAvailabilityResponse(java.lang.Boolean r1, java.lang.Integer r2, java.lang.Integer r3, java.util.List<java.lang.String> r4) {
            r0 = this;
            r0.<init>()
            r0.success = r1
            r0.usernameErrorCode = r2
            r0.passwordErrorCode = r3
            r0.suggestions = r4
            return
    }

    public /* synthetic */ AppleIdAvailabilityResponse(java.lang.Boolean r2, java.lang.Integer r3, java.lang.Integer r4, java.util.List r5, int r6, kotlin.jvm.internal.C5263g r7) {
            r1 = this;
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto L6
            r2 = r0
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lb
            r3 = r0
        Lb:
            r7 = r6 & 4
            if (r7 == 0) goto L10
            r4 = r0
        L10:
            r6 = r6 & 8
            if (r6 == 0) goto L15
            r5 = r0
        L15:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse copy$default(com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse r0, java.lang.Boolean r1, java.lang.Integer r2, java.lang.Integer r3, java.util.List r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            java.lang.Boolean r1 = r0.success
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            java.lang.Integer r2 = r0.usernameErrorCode
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            java.lang.Integer r3 = r0.passwordErrorCode
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            java.util.List<java.lang.String> r4 = r0.suggestions
        L18:
            com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final java.lang.Boolean component1() {
            r0 = this;
            java.lang.Boolean r0 = r0.success
            return r0
    }

    public final java.lang.Integer component2() {
            r0 = this;
            java.lang.Integer r0 = r0.usernameErrorCode
            return r0
    }

    public final java.lang.Integer component3() {
            r0 = this;
            java.lang.Integer r0 = r0.passwordErrorCode
            return r0
    }

    public final java.util.List<java.lang.String> component4() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.suggestions
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse copy(java.lang.Boolean r1, java.lang.Integer r2, java.lang.Integer r3, java.util.List<java.lang.String> r4) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse r0 = new com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse r5 = (com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse) r5
            java.lang.Boolean r1 = r4.success
            java.lang.Boolean r3 = r5.success
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Integer r1 = r4.usernameErrorCode
            java.lang.Integer r3 = r5.usernameErrorCode
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.Integer r1 = r4.passwordErrorCode
            java.lang.Integer r3 = r5.passwordErrorCode
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.util.List<java.lang.String> r4 = r4.suggestions
            java.util.List<java.lang.String> r5 = r5.suggestions
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L38
            return r2
        L38:
            return r0
    }

    public final java.lang.Integer getPasswordErrorCode() {
            r0 = this;
            java.lang.Integer r0 = r0.passwordErrorCode
            return r0
    }

    public final java.lang.Boolean getSuccess() {
            r0 = this;
            java.lang.Boolean r0 = r0.success
            return r0
    }

    public final java.util.List<java.lang.String> getSuggestions() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.suggestions
            return r0
    }

    public final java.lang.Integer getUsernameErrorCode() {
            r0 = this;
            java.lang.Integer r0 = r0.usernameErrorCode
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.Boolean r0 = r3.success
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.Integer r2 = r3.usernameErrorCode
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Integer r2 = r3.passwordErrorCode
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.util.List<java.lang.String> r3 = r3.suggestions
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
            java.lang.Boolean r0 = r5.success
            java.lang.Integer r1 = r5.usernameErrorCode
            java.lang.Integer r2 = r5.passwordErrorCode
            java.util.List<java.lang.String> r5 = r5.suggestions
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "AppleIdAvailabilityResponse(success="
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = ", usernameErrorCode="
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = ", passwordErrorCode="
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = ", suggestions="
            r3.append(r0)
            r3.append(r5)
            java.lang.String r5 = ")"
            r3.append(r5)
            java.lang.String r5 = r3.toString()
            return r5
    }
}
