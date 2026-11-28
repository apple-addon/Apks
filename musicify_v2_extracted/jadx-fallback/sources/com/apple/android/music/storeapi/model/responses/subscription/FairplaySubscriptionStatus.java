package com.apple.android.music.storeapi.model.responses.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/subscription/FairplaySubscriptionStatus;", "", "statusCode", "", "subKeyBag", "", "failureType", "customerMessage", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStatusCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSubKeyBag", "()Ljava/lang/String;", "getFailureType", "getCustomerMessage", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/storeapi/model/responses/subscription/FairplaySubscriptionStatus;", "equals", "", "other", "hashCode", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FairplaySubscriptionStatus {
    public static final com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private final java.lang.String customerMessage;
    private final java.lang.String failureType;
    private final java.lang.Integer statusCode;
    private final java.lang.String subKeyBag;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/subscription/FairplaySubscriptionStatus$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/subscription/FairplaySubscriptionStatus;", "toFairplaySubscriptionStatus", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/subscription/FairplaySubscriptionStatus;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus toFairplaySubscriptionStatus(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r2) {
                r1 = this;
                java.lang.String r1 = "<this>"
                com.google.gson.Gson r1 = Hd.a.b(r2, r1)
                B extends com.apple.android.music.storeapi.modelprivate.Response r2 = r2.f76211b
                java.lang.String r2 = r2.bodyAsString()
                java.lang.Class<com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus> r0 = com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus.class
                java.lang.Object r1 = r1.fromJson(r2, r0)
                com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus r1 = (com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus) r1
                kotlin.jvm.internal.l.d(r1)
                return r1
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus$Companion r0 = new com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus.Companion = r0
            java.lang.String r0 = "FairplaySubscriptionStatus"
            com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus.TAG = r0
            return
    }

    public FairplaySubscriptionStatus() {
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

    public FairplaySubscriptionStatus(java.lang.Integer r1, java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.statusCode = r1
            r0.subKeyBag = r2
            r0.failureType = r3
            r0.customerMessage = r4
            return
    }

    public /* synthetic */ FairplaySubscriptionStatus(java.lang.Integer r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, int r6, kotlin.jvm.internal.C5263g r7) {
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

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus copy$default(com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus r0, java.lang.Integer r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            java.lang.Integer r1 = r0.statusCode
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            java.lang.String r2 = r0.subKeyBag
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            java.lang.String r3 = r0.failureType
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            java.lang.String r4 = r0.customerMessage
        L18:
            com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final java.lang.Integer component1() {
            r0 = this;
            java.lang.Integer r0 = r0.statusCode
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.subKeyBag
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.failureType
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.customerMessage
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus copy(java.lang.Integer r1, java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus r0 = new com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus r5 = (com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus) r5
            java.lang.Integer r1 = r4.statusCode
            java.lang.Integer r3 = r5.statusCode
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.subKeyBag
            java.lang.String r3 = r5.subKeyBag
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.failureType
            java.lang.String r3 = r5.failureType
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r4 = r4.customerMessage
            java.lang.String r5 = r5.customerMessage
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L38
            return r2
        L38:
            return r0
    }

    public final java.lang.String getCustomerMessage() {
            r0 = this;
            java.lang.String r0 = r0.customerMessage
            return r0
    }

    public final java.lang.String getFailureType() {
            r0 = this;
            java.lang.String r0 = r0.failureType
            return r0
    }

    public final java.lang.Integer getStatusCode() {
            r0 = this;
            java.lang.Integer r0 = r0.statusCode
            return r0
    }

    public final java.lang.String getSubKeyBag() {
            r0 = this;
            java.lang.String r0 = r0.subKeyBag
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.Integer r0 = r3.statusCode
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.String r2 = r3.subKeyBag
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.failureType
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r3 = r3.customerMessage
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
            java.lang.Integer r0 = r5.statusCode
            java.lang.String r1 = r5.subKeyBag
            java.lang.String r2 = r5.failureType
            java.lang.String r5 = r5.customerMessage
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "FairplaySubscriptionStatus(statusCode="
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = ", subKeyBag="
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = ", failureType="
            r3.append(r0)
            java.lang.String r0 = ", customerMessage="
            java.lang.String r1 = ")"
            java.lang.String r5 = I3.C1283d.e(r3, r2, r0, r5, r1)
            return r5
    }
}
