package com.apple.mediaservices.amsuikit.pageview.endpoints;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0017\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001d\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B9\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0002\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;", "", "<init>", "()V", "", "seen0", "", "errorMessageKey", "errorMessage", "subCode", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;Lek/b;Ldk/e;)V", "Ljava/lang/String;", "getErrorMessageKey", "()Ljava/lang/String;", "getErrorMessage", "Ljava/lang/Integer;", "getSubCode", "()Ljava/lang/Integer;", "Companion", "$serializer", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public class SMSResponse {
    public static final int $stable = 0;
    public static final com.apple.mediaservices.amsuikit.pageview.endpoints.SMSResponse.Companion Companion = null;
    private final java.lang.String errorMessage;
    private final java.lang.String errorMessageKey;
    private final java.lang.Integer subCode;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;", "serializer", "()Lbk/c;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.mediaservices.amsuikit.pageview.endpoints.SMSResponse> serializer() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.endpoints.SMSResponse$$serializer r0 = com.apple.mediaservices.amsuikit.pageview.endpoints.SMSResponse$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.mediaservices.amsuikit.pageview.endpoints.SMSResponse$Companion r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.SMSResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amsuikit.pageview.endpoints.SMSResponse.Companion = r0
            return
    }

    public SMSResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ SMSResponse(int r2, java.lang.String r3, java.lang.String r4, java.lang.Integer r5, fk.k0 r6) {
            r1 = this;
            r1.<init>()
            r6 = r2 & 1
            r0 = 0
            if (r6 != 0) goto Lb
            r1.errorMessageKey = r0
            goto Ld
        Lb:
            r1.errorMessageKey = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.errorMessage = r0
            goto L16
        L14:
            r1.errorMessage = r4
        L16:
            r2 = r2 & 4
            if (r2 != 0) goto L1d
            r1.subCode = r0
            return
        L1d:
            r1.subCode = r5
            return
    }

    public static final /* synthetic */ void write$Self(com.apple.mediaservices.amsuikit.pageview.endpoints.SMSResponse r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.String r0 = r3.errorMessageKey
            if (r0 == 0) goto L13
        Lb:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.errorMessageKey
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            java.lang.String r0 = r3.errorMessage
            if (r0 == 0) goto L26
        L1e:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.errorMessage
            r2 = 1
            r4.Z(r5, r2, r0, r1)
        L26:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L2d
            goto L33
        L2d:
            java.lang.Integer r0 = r3.getSubCode()
            if (r0 == 0) goto L3d
        L33:
            fk.J r0 = fk.J.f58272a
            java.lang.Integer r3 = r3.getSubCode()
            r1 = 2
            r4.Z(r5, r1, r0, r3)
        L3d:
            return
    }

    public final java.lang.String getErrorMessage() {
            r0 = this;
            java.lang.String r0 = r0.errorMessage
            return r0
    }

    public final java.lang.String getErrorMessageKey() {
            r0 = this;
            java.lang.String r0 = r0.errorMessageKey
            return r0
    }

    public java.lang.Integer getSubCode() {
            r0 = this;
            java.lang.Integer r0 = r0.subCode
            return r0
    }
}
