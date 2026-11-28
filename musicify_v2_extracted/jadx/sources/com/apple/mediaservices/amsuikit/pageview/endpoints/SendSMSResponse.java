package com.apple.mediaservices.amsuikit.pageview.endpoints;

import H.C1151a;
import ek.b;
import fk.S;
import fk.k0;
import fk.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p044bk.c;
import p044bk.h;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002,+B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007BM\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0006\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ(\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u001cJ\u0010\u0010 \u001a\u00020\bHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u001c¨\u0006-"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSResponse;", "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;", "", "otp", "", "sessionId", "<init>", "(Ljava/lang/Long;Ljava/lang/String;)V", "", "seen0", "errorMessageKey", "errorMessage", "subCode", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$AMSUIKit_release", "(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSResponse;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/Long;", "component2", "()Ljava/lang/String;", "copy", "(Ljava/lang/Long;Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSResponse;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Long;", "getOtp", "Ljava/lang/String;", "getSessionId", "Companion", "$serializer", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final /* data */ class SendSMSResponse extends SMSResponse {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long otp;
    private final String sessionId;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSResponse;", "serializer", "()Lbk/c;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<SendSMSResponse> serializer() {
            return SendSMSResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SendSMSResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ SendSMSResponse copy$default(SendSMSResponse sendSMSResponse, Long l, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l = sendSMSResponse.otp;
        }
        if ((i10 & 2) != 0) {
            str = sendSMSResponse.sessionId;
        }
        return sendSMSResponse.copy(l, str);
    }

    public static final /* synthetic */ void write$Self$AMSUIKit_release(SendSMSResponse self, b output, e serialDesc) {
        SMSResponse.write$Self(self, output, serialDesc);
        if (output.u0(serialDesc) || self.otp != null) {
            output.Z(serialDesc, 3, S.f58280a, self.otp);
        }
        if (!output.u0(serialDesc) && self.sessionId == null) {
            return;
        }
        output.Z(serialDesc, 4, o0.f58340a, self.sessionId);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getOtp() {
        return this.otp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    public final SendSMSResponse copy(Long otp, String sessionId) {
        return new SendSMSResponse(otp, sessionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SendSMSResponse)) {
            return false;
        }
        SendSMSResponse sendSMSResponse = (SendSMSResponse) other;
        return l.c(this.otp, sendSMSResponse.otp) && l.c(this.sessionId, sendSMSResponse.sessionId);
    }

    public final Long getOtp() {
        return this.otp;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        Long l = this.otp;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.sessionId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SendSMSResponse(otp=");
        sb2.append(this.otp);
        sb2.append(", sessionId=");
        return C1151a.f(sb2, this.sessionId, ')');
    }

    public /* synthetic */ SendSMSResponse(int i10, String str, String str2, Integer num, Long l, String str3, k0 k0Var) {
        super(i10, str, str2, num, k0Var);
        if ((i10 & 8) == 0) {
            this.otp = null;
        } else {
            this.otp = l;
        }
        if ((i10 & 16) == 0) {
            this.sessionId = null;
        } else {
            this.sessionId = str3;
        }
    }

    public SendSMSResponse(Long l, String str) {
        this.otp = l;
        this.sessionId = str;
    }

    public /* synthetic */ SendSMSResponse(Long l, String str, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? null : l, (i10 & 2) != 0 ? null : str);
    }
}
