package com.apple.android.music.storeapi.model.responses.icloud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001!BU\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0017\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JW\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R$\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006\""}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse;", "", "organizerStoreFront", "", "tosObjects", "", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditions;", "terms", "", "disclosureText", "versions", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "getOrganizerStoreFront", "()Ljava/lang/String;", "getTosObjects", "()Ljava/util/List;", "getTerms", "()Ljava/util/Map;", "getDisclosureText", "getVersions", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ParentConsentTermsConditionsResponse {
    public static final com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse.Companion Companion = null;

    @com.google.gson.annotations.SerializedName("disclosureText")
    private final java.lang.String disclosureText;

    @com.google.gson.annotations.SerializedName("organizer-storefront")
    private final java.lang.String organizerStoreFront;

    @com.google.gson.annotations.SerializedName("terms")
    private final java.util.Map<java.lang.String, java.lang.Object> terms;

    @com.google.gson.annotations.SerializedName("tosObjects")
    private final java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions> tosObjects;

    @com.google.gson.annotations.SerializedName("tos-versions")
    private final java.lang.String versions;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse;", "toParentConsentTermsConditionsResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse toParentConsentTermsConditionsResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse> r0 = com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse r2 = (com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse) r2
                return r2
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse.Companion = r0
            return
    }

    public ParentConsentTermsConditionsResponse() {
            r8 = this;
            r6 = 31
            r7 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public ParentConsentTermsConditionsResponse(java.lang.String r1, java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions> r2, java.util.Map<java.lang.String, ? extends java.lang.Object> r3, java.lang.String r4, java.lang.String r5) {
            r0 = this;
            r0.<init>()
            r0.organizerStoreFront = r1
            r0.tosObjects = r2
            r0.terms = r3
            r0.disclosureText = r4
            r0.versions = r5
            return
    }

    public /* synthetic */ ParentConsentTermsConditionsResponse(java.lang.String r2, java.util.List r3, java.util.Map r4, java.lang.String r5, java.lang.String r6, int r7, kotlin.jvm.internal.C5263g r8) {
            r1 = this;
            r8 = r7 & 1
            r0 = 0
            if (r8 == 0) goto L6
            r2 = r0
        L6:
            r8 = r7 & 2
            if (r8 == 0) goto Lb
            r3 = r0
        Lb:
            r8 = r7 & 4
            if (r8 == 0) goto L10
            r4 = r0
        L10:
            r8 = r7 & 8
            if (r8 == 0) goto L15
            r5 = r0
        L15:
            r7 = r7 & 16
            if (r7 == 0) goto L1a
            r6 = r0
        L1a:
            r1.<init>(r2, r3, r4, r5, r6)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse copy$default(com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse r0, java.lang.String r1, java.util.List r2, java.util.Map r3, java.lang.String r4, java.lang.String r5, int r6, java.lang.Object r7) {
            r7 = r6 & 1
            if (r7 == 0) goto L6
            java.lang.String r1 = r0.organizerStoreFront
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lc
            java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions> r2 = r0.tosObjects
        Lc:
            r7 = r6 & 4
            if (r7 == 0) goto L12
            java.util.Map<java.lang.String, java.lang.Object> r3 = r0.terms
        L12:
            r7 = r6 & 8
            if (r7 == 0) goto L18
            java.lang.String r4 = r0.disclosureText
        L18:
            r6 = r6 & 16
            if (r6 == 0) goto L1e
            java.lang.String r5 = r0.versions
        L1e:
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r2 = r0
            r3 = r1
            com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse r0 = r2.copy(r3, r4, r5, r6, r7)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.organizerStoreFront
            return r0
    }

    public final java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions> component2() {
            r0 = this;
            java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions> r0 = r0.tosObjects
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> component3() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.terms
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.disclosureText
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.versions
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse copy(java.lang.String r1, java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions> r2, java.util.Map<java.lang.String, ? extends java.lang.Object> r3, java.lang.String r4, java.lang.String r5) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse r0 = new com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse r5 = (com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse) r5
            java.lang.String r1 = r4.organizerStoreFront
            java.lang.String r3 = r5.organizerStoreFront
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions> r1 = r4.tosObjects
            java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions> r3 = r5.tosObjects
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.util.Map<java.lang.String, java.lang.Object> r1 = r4.terms
            java.util.Map<java.lang.String, java.lang.Object> r3 = r5.terms
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.disclosureText
            java.lang.String r3 = r5.disclosureText
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.String r4 = r4.versions
            java.lang.String r5 = r5.versions
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L43
            return r2
        L43:
            return r0
    }

    public final java.lang.String getDisclosureText() {
            r0 = this;
            java.lang.String r0 = r0.disclosureText
            return r0
    }

    public final java.lang.String getOrganizerStoreFront() {
            r0 = this;
            java.lang.String r0 = r0.organizerStoreFront
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> getTerms() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.terms
            return r0
    }

    public final java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions> getTosObjects() {
            r0 = this;
            java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions> r0 = r0.tosObjects
            return r0
    }

    public final java.lang.String getVersions() {
            r0 = this;
            java.lang.String r0 = r0.versions
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.organizerStoreFront
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions> r2 = r3.tosObjects
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.util.Map<java.lang.String, java.lang.Object> r2 = r3.terms
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.disclosureText
            if (r2 != 0) goto L2d
            r2 = r1
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r3 = r3.versions
            if (r3 != 0) goto L39
            goto L3d
        L39:
            int r1 = r3.hashCode()
        L3d:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r6 = this;
            java.lang.String r0 = r6.organizerStoreFront
            java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions> r1 = r6.tosObjects
            java.util.Map<java.lang.String, java.lang.Object> r2 = r6.terms
            java.lang.String r3 = r6.disclosureText
            java.lang.String r6 = r6.versions
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "ParentConsentTermsConditionsResponse(organizerStoreFront="
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r0 = ", tosObjects="
            r4.append(r0)
            r4.append(r1)
            java.lang.String r0 = ", terms="
            r4.append(r0)
            r4.append(r2)
            java.lang.String r0 = ", disclosureText="
            r4.append(r0)
            r4.append(r3)
            java.lang.String r0 = ", versions="
            r4.append(r0)
            java.lang.String r0 = ")"
            java.lang.String r6 = J3.B.a(r4, r6, r0)
            return r6
    }
}
