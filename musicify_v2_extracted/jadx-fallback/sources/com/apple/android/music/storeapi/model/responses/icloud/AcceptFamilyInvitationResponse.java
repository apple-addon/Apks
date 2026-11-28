package com.apple.android.music.storeapi.model.responses.icloud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0017\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003J2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR$\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;", "success", "", "family", "", "", "", "<init>", "(Ljava/lang/Boolean;Ljava/util/Map;)V", "getSuccess", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getFamily", "()Ljava/util/Map;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/util/Map;)Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse;", "equals", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AcceptFamilyInvitationResponse extends com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse {
    public static final com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse.Companion Companion = null;

    @com.google.gson.annotations.SerializedName("family")
    private final java.util.Map<java.lang.String, java.lang.Object> family;

    @com.google.gson.annotations.SerializedName("success")
    private final java.lang.Boolean success;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse;", "toAcceptFamilyInvitationResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse toAcceptFamilyInvitationResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse> r0 = com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse r2 = (com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse) r2
                return r2
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse.Companion = r0
            return
    }

    public AcceptFamilyInvitationResponse() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public AcceptFamilyInvitationResponse(java.lang.Boolean r1, java.util.Map<java.lang.String, ? extends java.lang.Object> r2) {
            r0 = this;
            r0.<init>()
            r0.success = r1
            r0.family = r2
            return
    }

    public /* synthetic */ AcceptFamilyInvitationResponse(java.lang.Boolean r2, java.util.Map r3, int r4, kotlin.jvm.internal.C5263g r5) {
            r1 = this;
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto L6
            r2 = r0
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r3 = r0
        Lb:
            r1.<init>(r2, r3)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse copy$default(com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse r0, java.lang.Boolean r1, java.util.Map r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.lang.Boolean r1 = r0.success
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            java.util.Map<java.lang.String, java.lang.Object> r2 = r0.family
        Lc:
            com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse r0 = r0.copy(r1, r2)
            return r0
    }

    public final java.lang.Boolean component1() {
            r0 = this;
            java.lang.Boolean r0 = r0.success
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> component2() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.family
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse copy(java.lang.Boolean r1, java.util.Map<java.lang.String, ? extends java.lang.Object> r2) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse r0 = new com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse r5 = (com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse) r5
            java.lang.Boolean r1 = r4.success
            java.lang.Boolean r3 = r5.success
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.util.Map<java.lang.String, java.lang.Object> r4 = r4.family
            java.util.Map<java.lang.String, java.lang.Object> r5 = r5.family
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> getFamily() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.family
            return r0
    }

    public final java.lang.Boolean getSuccess() {
            r0 = this;
            java.lang.Boolean r0 = r0.success
            return r0
    }

    public int hashCode() {
            r2 = this;
            java.lang.Boolean r0 = r2.success
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.util.Map<java.lang.String, java.lang.Object> r2 = r2.family
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r1 = r2.hashCode()
        L16:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.Boolean r0 = r3.success
            java.util.Map<java.lang.String, java.lang.Object> r3 = r3.family
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "AcceptFamilyInvitationResponse(success="
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ", family="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = ")"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
