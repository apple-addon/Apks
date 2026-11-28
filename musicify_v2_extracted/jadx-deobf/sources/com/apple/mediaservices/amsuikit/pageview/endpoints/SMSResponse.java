package com.apple.mediaservices.amsuikit.pageview.endpoints;

import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18558k0;
import fk.C18566o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0017\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001d\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B9\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0002\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;", "", "<init>", "()V", "", "seen0", "", "errorMessageKey", "errorMessage", "subCode", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;Lek/b;Ldk/e;)V", "Ljava/lang/String;", "getErrorMessageKey", "()Ljava/lang/String;", "getErrorMessage", "Ljava/lang/Integer;", "getSubCode", "()Ljava/lang/Integer;", "Companion", "$serializer", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public class SMSResponse {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String errorMessage;
    private final String errorMessageKey;
    private final Integer subCode;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;", "serializer", "()Lbk/c;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<SMSResponse> serializer() {
            return SMSResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public SMSResponse() {
    }

    public static final /* synthetic */ void write$Self(SMSResponse self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.errorMessageKey != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.errorMessageKey);
        }
        if (output.mo24452u0(serialDesc) || self.errorMessage != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.errorMessage);
        }
        if (!output.mo24452u0(serialDesc) && self.getSubCode() == null) {
            return;
        }
        output.mo3434Z(serialDesc, 2, C18521J.f59822a, self.getSubCode());
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getErrorMessageKey() {
        return this.errorMessageKey;
    }

    public Integer getSubCode() {
        return this.subCode;
    }

    public /* synthetic */ SMSResponse(int i10, String str, String str2, Integer num, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.errorMessageKey = null;
        } else {
            this.errorMessageKey = str;
        }
        if ((i10 & 2) == 0) {
            this.errorMessage = null;
        } else {
            this.errorMessage = str2;
        }
        if ((i10 & 4) == 0) {
            this.subCode = null;
        } else {
            this.subCode = num;
        }
    }
}
