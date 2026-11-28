package com.apple.android.music.storeapi.model.responses.icloud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fBU\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0017\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\\\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0002\u0010\fR$\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR*\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyDetailsResponse;", "", "isMemberOfFamily", "", "family", "", "", "familyMembers", "", "status", "<init>", "(Ljava/lang/Boolean;Ljava/util/Map;Ljava/util/List;Ljava/lang/Object;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getFamily", "()Ljava/util/Map;", "getFamilyMembers", "()Ljava/util/List;", "getStatus", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/util/Map;Ljava/util/List;Ljava/lang/Object;)Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyDetailsResponse;", "equals", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FamilyDetailsResponse {
    public static final com.apple.android.music.storeapi.model.responses.icloud.FamilyDetailsResponse.Companion Companion = null;

    @com.google.gson.annotations.SerializedName("family")
    private final java.util.Map<java.lang.String, java.lang.Object> family;

    @com.google.gson.annotations.SerializedName("familyMembers")
    private final java.util.List<java.util.Map<java.lang.String, java.lang.Object>> familyMembers;

    @com.google.gson.annotations.SerializedName("isMemberOfFamily")
    private final java.lang.Boolean isMemberOfFamily;

    @com.google.gson.annotations.SerializedName("status")
    private final java.lang.Object status;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyDetailsResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyDetailsResponse;", "toFamilyDetailsResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyDetailsResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.icloud.FamilyDetailsResponse toFamilyDetailsResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.storeapi.model.responses.icloud.FamilyDetailsResponse> r0 = com.apple.android.music.storeapi.model.responses.icloud.FamilyDetailsResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.storeapi.model.responses.icloud.FamilyDetailsResponse r2 = (com.apple.android.music.storeapi.model.responses.icloud.FamilyDetailsResponse) r2
                return r2
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.icloud.FamilyDetailsResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.icloud.FamilyDetailsResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.icloud.FamilyDetailsResponse.Companion = r0
            return
    }

    public FamilyDetailsResponse() {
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

    public FamilyDetailsResponse(java.lang.Boolean r1, java.util.Map<java.lang.String, ? extends java.lang.Object> r2, java.util.List<? extends java.util.Map<java.lang.String, ? extends java.lang.Object>> r3, java.lang.Object r4) {
            r0 = this;
            r0.<init>()
            r0.isMemberOfFamily = r1
            r0.family = r2
            r0.familyMembers = r3
            r0.status = r4
            return
    }

    public /* synthetic */ FamilyDetailsResponse(java.lang.Boolean r2, java.util.Map r3, java.util.List r4, java.lang.Object r5, int r6, kotlin.jvm.internal.C5263g r7) {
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

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.FamilyDetailsResponse copy$default(com.apple.android.music.storeapi.model.responses.icloud.FamilyDetailsResponse r0, java.lang.Boolean r1, java.util.Map r2, java.util.List r3, java.lang.Object r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            java.lang.Boolean r1 = r0.isMemberOfFamily
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            java.util.Map<java.lang.String, java.lang.Object> r2 = r0.family
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r3 = r0.familyMembers
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            java.lang.Object r4 = r0.status
        L18:
            com.apple.android.music.storeapi.model.responses.icloud.FamilyDetailsResponse r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final java.lang.Boolean component1() {
            r0 = this;
            java.lang.Boolean r0 = r0.isMemberOfFamily
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> component2() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.family
            return r0
    }

    public final java.util.List<java.util.Map<java.lang.String, java.lang.Object>> component3() {
            r0 = this;
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r0 = r0.familyMembers
            return r0
    }

    public final java.lang.Object component4() {
            r0 = this;
            java.lang.Object r0 = r0.status
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.icloud.FamilyDetailsResponse copy(java.lang.Boolean r1, java.util.Map<java.lang.String, ? extends java.lang.Object> r2, java.util.List<? extends java.util.Map<java.lang.String, ? extends java.lang.Object>> r3, java.lang.Object r4) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.icloud.FamilyDetailsResponse r0 = new com.apple.android.music.storeapi.model.responses.icloud.FamilyDetailsResponse
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.icloud.FamilyDetailsResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.icloud.FamilyDetailsResponse r5 = (com.apple.android.music.storeapi.model.responses.icloud.FamilyDetailsResponse) r5
            java.lang.Boolean r1 = r4.isMemberOfFamily
            java.lang.Boolean r3 = r5.isMemberOfFamily
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.util.Map<java.lang.String, java.lang.Object> r1 = r4.family
            java.util.Map<java.lang.String, java.lang.Object> r3 = r5.family
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r1 = r4.familyMembers
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r3 = r5.familyMembers
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.Object r4 = r4.status
            java.lang.Object r5 = r5.status
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L38
            return r2
        L38:
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> getFamily() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.family
            return r0
    }

    public final java.util.List<java.util.Map<java.lang.String, java.lang.Object>> getFamilyMembers() {
            r0 = this;
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r0 = r0.familyMembers
            return r0
    }

    public final java.lang.Object getStatus() {
            r0 = this;
            java.lang.Object r0 = r0.status
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.Boolean r0 = r3.isMemberOfFamily
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.util.Map<java.lang.String, java.lang.Object> r2 = r3.family
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r2 = r3.familyMembers
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Object r3 = r3.status
            if (r3 != 0) goto L2c
            goto L30
        L2c:
            int r1 = r3.hashCode()
        L30:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.Boolean isMemberOfFamily() {
            r0 = this;
            java.lang.Boolean r0 = r0.isMemberOfFamily
            return r0
    }

    public java.lang.String toString() {
            r5 = this;
            java.lang.Boolean r0 = r5.isMemberOfFamily
            java.util.Map<java.lang.String, java.lang.Object> r1 = r5.family
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r2 = r5.familyMembers
            java.lang.Object r5 = r5.status
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "FamilyDetailsResponse(isMemberOfFamily="
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = ", family="
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = ", familyMembers="
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = ", status="
            r3.append(r0)
            r3.append(r5)
            java.lang.String r5 = ")"
            r3.append(r5)
            java.lang.String r5 = r3.toString()
            return r5
    }
}
