package com.apple.android.music.storeapi.model.responses.icloud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditionsResponse;", "", "acceptDialogString", "", "headerString", "tosObjects", "", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditions;", "versions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getAcceptDialogString", "()Ljava/lang/String;", "getHeaderString", "getTosObjects", "()Ljava/util/List;", "getVersions", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ICloudTermsConditionsResponse {
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse.Companion Companion = null;

    @com.google.gson.annotations.SerializedName("acceptDialogString")
    private final java.lang.String acceptDialogString;

    @com.google.gson.annotations.SerializedName("headerString")
    private final java.lang.String headerString;

    @com.google.gson.annotations.SerializedName("tosObjects")
    private final java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions> tosObjects;

    @com.google.gson.annotations.SerializedName("versions")
    private final java.lang.String versions;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditionsResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditionsResponse;", "toTermsConditionsResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditionsResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse toTermsConditionsResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse> r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse r2 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse) r2
                return r2
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse.Companion = r0
            return
    }

    public ICloudTermsConditionsResponse() {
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

    public ICloudTermsConditionsResponse(java.lang.String r1, java.lang.String r2, java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions> r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.acceptDialogString = r1
            r0.headerString = r2
            r0.tosObjects = r3
            r0.versions = r4
            return
    }

    public /* synthetic */ ICloudTermsConditionsResponse(java.lang.String r2, java.lang.String r3, java.util.List r4, java.lang.String r5, int r6, kotlin.jvm.internal.C5263g r7) {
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

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse copy$default(com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse r0, java.lang.String r1, java.lang.String r2, java.util.List r3, java.lang.String r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            java.lang.String r1 = r0.acceptDialogString
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            java.lang.String r2 = r0.headerString
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions> r3 = r0.tosObjects
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            java.lang.String r4 = r0.versions
        L18:
            com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.acceptDialogString
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.headerString
            return r0
    }

    public final java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions> component3() {
            r0 = this;
            java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions> r0 = r0.tosObjects
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.versions
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse copy(java.lang.String r1, java.lang.String r2, java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions> r3, java.lang.String r4) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse r5 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse) r5
            java.lang.String r1 = r4.acceptDialogString
            java.lang.String r3 = r5.acceptDialogString
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.headerString
            java.lang.String r3 = r5.headerString
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions> r1 = r4.tosObjects
            java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions> r3 = r5.tosObjects
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r4 = r4.versions
            java.lang.String r5 = r5.versions
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L38
            return r2
        L38:
            return r0
    }

    public final java.lang.String getAcceptDialogString() {
            r0 = this;
            java.lang.String r0 = r0.acceptDialogString
            return r0
    }

    public final java.lang.String getHeaderString() {
            r0 = this;
            java.lang.String r0 = r0.headerString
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
            java.lang.String r0 = r3.acceptDialogString
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.String r2 = r3.headerString
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions> r2 = r3.tosObjects
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r3 = r3.versions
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
            java.lang.String r0 = r6.acceptDialogString
            java.lang.String r1 = r6.headerString
            java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions> r2 = r6.tosObjects
            java.lang.String r6 = r6.versions
            java.lang.String r3 = "ICloudTermsConditionsResponse(acceptDialogString="
            java.lang.String r4 = ", headerString="
            java.lang.String r5 = ", tosObjects="
            java.lang.StringBuilder r0 = A6.m.b(r3, r0, r4, r1, r5)
            r0.append(r2)
            java.lang.String r1 = ", versions="
            r0.append(r1)
            r0.append(r6)
            java.lang.String r6 = ")"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            return r6
    }
}
