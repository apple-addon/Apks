package com.apple.mediaservices.amsuikit.pageview.endpoints;

import H.C1151a;
import J3.C;
import Ji.e;
import ek.b;
import fk.k0;
import fk.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p044bk.c;
import p044bk.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002+*B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J:\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0018J\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b(\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b)\u0010\u0018¨\u0006,"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSRequest;", "", "", "msisdn", "productCode", "carrier", "sessionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$AMSUIKit_release", "(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSRequest;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSRequest;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMsisdn", "getProductCode", "getCarrier", "getSessionId", "Companion", "$serializer", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final /* data */ class SendSMSRequest {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String carrier;
    private final String msisdn;
    private final String productCode;
    private final String sessionId;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSRequest$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSRequest;", "serializer", "()Lbk/c;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<SendSMSRequest> serializer() {
            return SendSMSRequest$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    public /* synthetic */ SendSMSRequest(int i10, String str, String str2, String str3, String str4, k0 k0Var) {
        if (7 != (i10 & 7)) {
            e.h(i10, 7, SendSMSRequest$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.msisdn = str;
        this.productCode = str2;
        this.carrier = str3;
        if ((i10 & 8) == 0) {
            this.sessionId = null;
        } else {
            this.sessionId = str4;
        }
    }

    public static /* synthetic */ SendSMSRequest copy$default(SendSMSRequest sendSMSRequest, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = sendSMSRequest.msisdn;
        }
        if ((i10 & 2) != 0) {
            str2 = sendSMSRequest.productCode;
        }
        if ((i10 & 4) != 0) {
            str3 = sendSMSRequest.carrier;
        }
        if ((i10 & 8) != 0) {
            str4 = sendSMSRequest.sessionId;
        }
        return sendSMSRequest.copy(str, str2, str3, str4);
    }

    public static final /* synthetic */ void write$Self$AMSUIKit_release(SendSMSRequest self, b output, p088dk.e serialDesc) {
        output.w0(serialDesc, 0, self.msisdn);
        output.w0(serialDesc, 1, self.productCode);
        output.w0(serialDesc, 2, self.carrier);
        if (!output.u0(serialDesc) && self.sessionId == null) {
            return;
        }
        output.Z(serialDesc, 3, o0.f58340a, self.sessionId);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMsisdn() {
        return this.msisdn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductCode() {
        return this.productCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCarrier() {
        return this.carrier;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    public final SendSMSRequest copy(String msisdn, String productCode, String carrier, String sessionId) {
        l.g(msisdn, "msisdn");
        l.g(productCode, "productCode");
        l.g(carrier, "carrier");
        return new SendSMSRequest(msisdn, productCode, carrier, sessionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SendSMSRequest)) {
            return false;
        }
        SendSMSRequest sendSMSRequest = (SendSMSRequest) other;
        return l.c(this.msisdn, sendSMSRequest.msisdn) && l.c(this.productCode, sendSMSRequest.productCode) && l.c(this.carrier, sendSMSRequest.carrier) && l.c(this.sessionId, sendSMSRequest.sessionId);
    }

    public final String getCarrier() {
        return this.carrier;
    }

    public final String getMsisdn() {
        return this.msisdn;
    }

    public final String getProductCode() {
        return this.productCode;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        int iA = C.a(C.a(this.msisdn.hashCode() * 31, 31, this.productCode), 31, this.carrier);
        String str = this.sessionId;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SendSMSRequest(msisdn=");
        sb2.append(this.msisdn);
        sb2.append(", productCode=");
        sb2.append(this.productCode);
        sb2.append(", carrier=");
        sb2.append(this.carrier);
        sb2.append(", sessionId=");
        return C1151a.f(sb2, this.sessionId, ')');
    }

    public SendSMSRequest(String msisdn, String productCode, String carrier, String str) {
        l.g(msisdn, "msisdn");
        l.g(productCode, "productCode");
        l.g(carrier, "carrier");
        this.msisdn = msisdn;
        this.productCode = productCode;
        this.carrier = carrier;
        this.sessionId = str;
    }

    public /* synthetic */ SendSMSRequest(String str, String str2, String str3, String str4, int i10, C5263g c5263g) {
        this(str, str2, str3, (i10 & 8) != 0 ? null : str4);
    }
}
