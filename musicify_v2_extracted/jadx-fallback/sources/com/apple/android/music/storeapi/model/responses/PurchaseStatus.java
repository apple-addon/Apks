package com.apple.android.music.storeapi.model.responses;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\b\u0086\b\u0018\u0000 .2\u00020\u0001:\u0001.Bi\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tHÆ\u0003J\u0017\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bHÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010'\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0080\u0001\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\r2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\t\u0010-\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001f\u0010\u001d¨\u0006/"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus;", "", "status", "", "failureType", "", "errorCode", "customerMessage", "pings", "", "metrics", "", "cancelPurchaseBatch", "", "triggerDownload", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFailureType", "()Ljava/lang/String;", "getErrorCode", "getCustomerMessage", "getPings", "()Ljava/util/List;", "getMetrics", "()Ljava/util/Map;", "getCancelPurchaseBatch", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTriggerDownload", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus;", "equals", "other", "hashCode", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PurchaseStatus {
    public static final com.apple.android.music.storeapi.model.responses.PurchaseStatus.Companion Companion = null;

    @com.google.gson.annotations.SerializedName("cancel-purchase-batch")
    private final java.lang.Boolean cancelPurchaseBatch;
    private final java.lang.String customerMessage;
    private final java.lang.Integer errorCode;
    private final java.lang.String failureType;
    private final java.util.Map<java.lang.String, java.lang.Object> metrics;
    private final java.util.List<java.lang.Object> pings;
    private final java.lang.Integer status;

    @com.google.gson.annotations.SerializedName("trigger-download")
    private final java.lang.Boolean triggerDownload;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus;", "toPurchaseStatus", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.PurchaseStatus toPurchaseStatus(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r2) {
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
                java.lang.Class<com.apple.android.music.storeapi.model.responses.PurchaseStatus> r0 = com.apple.android.music.storeapi.model.responses.PurchaseStatus.class
                java.lang.Object r1 = r2.fromJson(r1, r0)
                java.lang.String r2 = "fromJson(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                com.apple.android.music.storeapi.model.responses.PurchaseStatus r1 = (com.apple.android.music.storeapi.model.responses.PurchaseStatus) r1
                return r1
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.PurchaseStatus$Companion r0 = new com.apple.android.music.storeapi.model.responses.PurchaseStatus$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.PurchaseStatus.Companion = r0
            return
    }

    public PurchaseStatus(java.lang.Integer r1, java.lang.String r2, java.lang.Integer r3, java.lang.String r4, java.util.List<? extends java.lang.Object> r5, java.util.Map<java.lang.String, ? extends java.lang.Object> r6, java.lang.Boolean r7, java.lang.Boolean r8) {
            r0 = this;
            r0.<init>()
            r0.status = r1
            r0.failureType = r2
            r0.errorCode = r3
            r0.customerMessage = r4
            r0.pings = r5
            r0.metrics = r6
            r0.cancelPurchaseBatch = r7
            r0.triggerDownload = r8
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.PurchaseStatus copy$default(com.apple.android.music.storeapi.model.responses.PurchaseStatus r0, java.lang.Integer r1, java.lang.String r2, java.lang.Integer r3, java.lang.String r4, java.util.List r5, java.util.Map r6, java.lang.Boolean r7, java.lang.Boolean r8, int r9, java.lang.Object r10) {
            r10 = r9 & 1
            if (r10 == 0) goto L6
            java.lang.Integer r1 = r0.status
        L6:
            r10 = r9 & 2
            if (r10 == 0) goto Lc
            java.lang.String r2 = r0.failureType
        Lc:
            r10 = r9 & 4
            if (r10 == 0) goto L12
            java.lang.Integer r3 = r0.errorCode
        L12:
            r10 = r9 & 8
            if (r10 == 0) goto L18
            java.lang.String r4 = r0.customerMessage
        L18:
            r10 = r9 & 16
            if (r10 == 0) goto L1e
            java.util.List<java.lang.Object> r5 = r0.pings
        L1e:
            r10 = r9 & 32
            if (r10 == 0) goto L24
            java.util.Map<java.lang.String, java.lang.Object> r6 = r0.metrics
        L24:
            r10 = r9 & 64
            if (r10 == 0) goto L2a
            java.lang.Boolean r7 = r0.cancelPurchaseBatch
        L2a:
            r9 = r9 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L30
            java.lang.Boolean r8 = r0.triggerDownload
        L30:
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            r2 = r0
            com.apple.android.music.storeapi.model.responses.PurchaseStatus r0 = r2.copy(r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }

    public final java.lang.Integer component1() {
            r0 = this;
            java.lang.Integer r0 = r0.status
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.failureType
            return r0
    }

    public final java.lang.Integer component3() {
            r0 = this;
            java.lang.Integer r0 = r0.errorCode
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.customerMessage
            return r0
    }

    public final java.util.List<java.lang.Object> component5() {
            r0 = this;
            java.util.List<java.lang.Object> r0 = r0.pings
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> component6() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.metrics
            return r0
    }

    public final java.lang.Boolean component7() {
            r0 = this;
            java.lang.Boolean r0 = r0.cancelPurchaseBatch
            return r0
    }

    public final java.lang.Boolean component8() {
            r0 = this;
            java.lang.Boolean r0 = r0.triggerDownload
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.PurchaseStatus copy(java.lang.Integer r1, java.lang.String r2, java.lang.Integer r3, java.lang.String r4, java.util.List<? extends java.lang.Object> r5, java.util.Map<java.lang.String, ? extends java.lang.Object> r6, java.lang.Boolean r7, java.lang.Boolean r8) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.PurchaseStatus r0 = new com.apple.android.music.storeapi.model.responses.PurchaseStatus
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.PurchaseStatus
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.PurchaseStatus r5 = (com.apple.android.music.storeapi.model.responses.PurchaseStatus) r5
            java.lang.Integer r1 = r4.status
            java.lang.Integer r3 = r5.status
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.failureType
            java.lang.String r3 = r5.failureType
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.Integer r1 = r4.errorCode
            java.lang.Integer r3 = r5.errorCode
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.customerMessage
            java.lang.String r3 = r5.customerMessage
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.util.List<java.lang.Object> r1 = r4.pings
            java.util.List<java.lang.Object> r3 = r5.pings
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.util.Map<java.lang.String, java.lang.Object> r1 = r4.metrics
            java.util.Map<java.lang.String, java.lang.Object> r3 = r5.metrics
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            java.lang.Boolean r1 = r4.cancelPurchaseBatch
            java.lang.Boolean r3 = r5.cancelPurchaseBatch
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            java.lang.Boolean r4 = r4.triggerDownload
            java.lang.Boolean r5 = r5.triggerDownload
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L64
            return r2
        L64:
            return r0
    }

    public final java.lang.Boolean getCancelPurchaseBatch() {
            r0 = this;
            java.lang.Boolean r0 = r0.cancelPurchaseBatch
            return r0
    }

    public final java.lang.String getCustomerMessage() {
            r0 = this;
            java.lang.String r0 = r0.customerMessage
            return r0
    }

    public final java.lang.Integer getErrorCode() {
            r0 = this;
            java.lang.Integer r0 = r0.errorCode
            return r0
    }

    public final java.lang.String getFailureType() {
            r0 = this;
            java.lang.String r0 = r0.failureType
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> getMetrics() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.metrics
            return r0
    }

    public final java.util.List<java.lang.Object> getPings() {
            r0 = this;
            java.util.List<java.lang.Object> r0 = r0.pings
            return r0
    }

    public final java.lang.Integer getStatus() {
            r0 = this;
            java.lang.Integer r0 = r0.status
            return r0
    }

    public final java.lang.Boolean getTriggerDownload() {
            r0 = this;
            java.lang.Boolean r0 = r0.triggerDownload
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.Integer r0 = r3.status
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.String r2 = r3.failureType
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Integer r2 = r3.errorCode
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.customerMessage
            if (r2 != 0) goto L2d
            r2 = r1
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.util.List<java.lang.Object> r2 = r3.pings
            if (r2 != 0) goto L3a
            r2 = r1
            goto L3e
        L3a:
            int r2 = r2.hashCode()
        L3e:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.util.Map<java.lang.String, java.lang.Object> r2 = r3.metrics
            if (r2 != 0) goto L47
            r2 = r1
            goto L4b
        L47:
            int r2 = r2.hashCode()
        L4b:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Boolean r2 = r3.cancelPurchaseBatch
            if (r2 != 0) goto L54
            r2 = r1
            goto L58
        L54:
            int r2 = r2.hashCode()
        L58:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Boolean r3 = r3.triggerDownload
            if (r3 != 0) goto L60
            goto L64
        L60:
            int r1 = r3.hashCode()
        L64:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r9 = this;
            java.lang.Integer r0 = r9.status
            java.lang.String r1 = r9.failureType
            java.lang.Integer r2 = r9.errorCode
            java.lang.String r3 = r9.customerMessage
            java.util.List<java.lang.Object> r4 = r9.pings
            java.util.Map<java.lang.String, java.lang.Object> r5 = r9.metrics
            java.lang.Boolean r6 = r9.cancelPurchaseBatch
            java.lang.Boolean r9 = r9.triggerDownload
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "PurchaseStatus(status="
            r7.<init>(r8)
            r7.append(r0)
            java.lang.String r0 = ", failureType="
            r7.append(r0)
            r7.append(r1)
            java.lang.String r0 = ", errorCode="
            r7.append(r0)
            r7.append(r2)
            java.lang.String r0 = ", customerMessage="
            r7.append(r0)
            r7.append(r3)
            java.lang.String r0 = ", pings="
            r7.append(r0)
            r7.append(r4)
            java.lang.String r0 = ", metrics="
            r7.append(r0)
            r7.append(r5)
            java.lang.String r0 = ", cancelPurchaseBatch="
            r7.append(r0)
            r7.append(r6)
            java.lang.String r0 = ", triggerDownload="
            r7.append(r0)
            r7.append(r9)
            java.lang.String r9 = ")"
            r7.append(r9)
            java.lang.String r9 = r7.toString()
            return r9
    }
}
