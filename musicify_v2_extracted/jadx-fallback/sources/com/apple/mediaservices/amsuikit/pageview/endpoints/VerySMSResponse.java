package com.apple.mediaservices.amsuikit.pageview.endpoints;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002&%B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005BC\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0004\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u001c\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0018J\u0010\u0010\u001c\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0018¨\u0006'"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/endpoints/VerySMSResponse;", "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;", "", "sessionId", "<init>", "(Ljava/lang/String;)V", "", "seen0", "errorMessageKey", "errorMessage", "subCode", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$AMSUIKit_release", "(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/VerySMSResponse;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/endpoints/VerySMSResponse;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSessionId", "Companion", "$serializer", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class VerySMSResponse extends com.apple.mediaservices.amsuikit.pageview.endpoints.SMSResponse {
    public static final int $stable = 0;
    public static final com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSResponse.Companion Companion = null;
    private final java.lang.String sessionId;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/endpoints/VerySMSResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/VerySMSResponse;", "serializer", "()Lbk/c;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSResponse> serializer() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSResponse$$serializer r0 = com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSResponse$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSResponse$Companion r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSResponse.Companion = r0
            return
    }

    public VerySMSResponse() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public /* synthetic */ VerySMSResponse(int r7, java.lang.String r8, java.lang.String r9, java.lang.Integer r10, java.lang.String r11, fk.k0 r12) {
            r6 = this;
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            r6 = r1 & 8
            if (r6 != 0) goto L11
            r6 = 0
            r0.sessionId = r6
            return
        L11:
            r0.sessionId = r11
            return
    }

    public VerySMSResponse(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.sessionId = r1
            return
    }

    public /* synthetic */ VerySMSResponse(java.lang.String r1, int r2, kotlin.jvm.internal.C5263g r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSResponse copy$default(com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSResponse r0, java.lang.String r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            java.lang.String r1 = r0.sessionId
        L6:
            com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSResponse r0 = r0.copy(r1)
            return r0
    }

    public static final /* synthetic */ void write$Self$AMSUIKit_release(com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSResponse r2, ek.b r3, p088dk.e r4) {
            com.apple.mediaservices.amsuikit.pageview.endpoints.SMSResponse.write$Self(r2, r3, r4)
            boolean r0 = r3.u0(r4)
            if (r0 == 0) goto La
            goto Le
        La:
            java.lang.String r0 = r2.sessionId
            if (r0 == 0) goto L16
        Le:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r2 = r2.sessionId
            r1 = 3
            r3.Z(r4, r1, r0, r2)
        L16:
            return
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.sessionId
            return r0
    }

    public final com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSResponse copy(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSResponse r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSResponse
            r0.<init>(r1)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSResponse r4 = (com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSResponse) r4
            java.lang.String r3 = r3.sessionId
            java.lang.String r4 = r4.sessionId
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final java.lang.String getSessionId() {
            r0 = this;
            java.lang.String r0 = r0.sessionId
            return r0
    }

    public int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.sessionId
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.hashCode()
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "VerySMSResponse(sessionId="
            r0.<init>(r1)
            java.lang.String r2 = r2.sessionId
            r1 = 41
            java.lang.String r2 = H.C1151a.f(r0, r2, r1)
            return r2
    }
}
