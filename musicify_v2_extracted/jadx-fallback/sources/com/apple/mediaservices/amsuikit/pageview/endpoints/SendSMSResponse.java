package com.apple.mediaservices.amsuikit.pageview.endpoints;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002,+B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007BM\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0006\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ(\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u001cJ\u0010\u0010 \u001a\u00020\bHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u001c¨\u0006-"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSResponse;", "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;", "", "otp", "", "sessionId", "<init>", "(Ljava/lang/Long;Ljava/lang/String;)V", "", "seen0", "errorMessageKey", "errorMessage", "subCode", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$AMSUIKit_release", "(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSResponse;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/Long;", "component2", "()Ljava/lang/String;", "copy", "(Ljava/lang/Long;Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSResponse;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Long;", "getOtp", "Ljava/lang/String;", "getSessionId", "Companion", "$serializer", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class SendSMSResponse extends com.apple.mediaservices.amsuikit.pageview.endpoints.SMSResponse {
    public static final int $stable = 0;
    public static final com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSResponse.Companion Companion = null;
    private final java.lang.Long otp;
    private final java.lang.String sessionId;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSResponse;", "serializer", "()Lbk/c;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSResponse> serializer() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSResponse$$serializer r0 = com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSResponse$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSResponse$Companion r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSResponse.Companion = r0
            return
    }

    public SendSMSResponse() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public /* synthetic */ SendSMSResponse(int r7, java.lang.String r8, java.lang.String r9, java.lang.Integer r10, java.lang.Long r11, java.lang.String r12, fk.k0 r13) {
            r6 = this;
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r13
            r0.<init>(r1, r2, r3, r4, r5)
            r6 = r1 & 8
            r7 = 0
            if (r6 != 0) goto L11
            r0.otp = r7
            goto L13
        L11:
            r0.otp = r11
        L13:
            r6 = r1 & 16
            if (r6 != 0) goto L1a
            r0.sessionId = r7
            return
        L1a:
            r0.sessionId = r12
            return
    }

    public SendSMSResponse(java.lang.Long r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.otp = r1
            r0.sessionId = r2
            return
    }

    public /* synthetic */ SendSMSResponse(java.lang.Long r2, java.lang.String r3, int r4, kotlin.jvm.internal.C5263g r5) {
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

    public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSResponse copy$default(com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSResponse r0, java.lang.Long r1, java.lang.String r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.lang.Long r1 = r0.otp
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            java.lang.String r2 = r0.sessionId
        Lc:
            com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSResponse r0 = r0.copy(r1, r2)
            return r0
    }

    public static final /* synthetic */ void write$Self$AMSUIKit_release(com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSResponse r3, ek.b r4, p088dk.e r5) {
            com.apple.mediaservices.amsuikit.pageview.endpoints.SMSResponse.write$Self(r3, r4, r5)
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto La
            goto Le
        La:
            java.lang.Long r0 = r3.otp
            if (r0 == 0) goto L16
        Le:
            fk.S r0 = fk.S.f58280a
            java.lang.Long r1 = r3.otp
            r2 = 3
            r4.Z(r5, r2, r0, r1)
        L16:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1d
            goto L21
        L1d:
            java.lang.String r0 = r3.sessionId
            if (r0 == 0) goto L29
        L21:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r3 = r3.sessionId
            r1 = 4
            r4.Z(r5, r1, r0, r3)
        L29:
            return
    }

    public final java.lang.Long component1() {
            r0 = this;
            java.lang.Long r0 = r0.otp
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.sessionId
            return r0
    }

    public final com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSResponse copy(java.lang.Long r1, java.lang.String r2) {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSResponse r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSResponse
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSResponse r5 = (com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSResponse) r5
            java.lang.Long r1 = r4.otp
            java.lang.Long r3 = r5.otp
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r4 = r4.sessionId
            java.lang.String r5 = r5.sessionId
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final java.lang.Long getOtp() {
            r0 = this;
            java.lang.Long r0 = r0.otp
            return r0
    }

    public final java.lang.String getSessionId() {
            r0 = this;
            java.lang.String r0 = r0.sessionId
            return r0
    }

    public int hashCode() {
            r2 = this;
            java.lang.Long r0 = r2.otp
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.String r2 = r2.sessionId
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r1 = r2.hashCode()
        L16:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SendSMSResponse(otp="
            r0.<init>(r1)
            java.lang.Long r1 = r2.otp
            r0.append(r1)
            java.lang.String r1 = ", sessionId="
            r0.append(r1)
            java.lang.String r2 = r2.sessionId
            r1 = 41
            java.lang.String r2 = H.C1151a.f(r0, r2, r1)
            return r2
    }
}
