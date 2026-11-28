package com.apple.android.music.model.automotive;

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
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001b\b\u0007\u0018\u0000 -2\u00020\u0001:\u0002.-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BM\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0002\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010\u0018\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\b\u0010\u0018\u0012\u0004\b \u0010\u0003\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR*\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010\u0018\u0012\u0004\b#\u0010\u0003\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR*\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\n\u0010\u0018\u0012\u0004\b&\u0010\u0003\u001a\u0004\b$\u0010\u001a\"\u0004\b%\u0010\u001cR*\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000b\u0010'\u0012\u0004\b,\u0010\u0003\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006/"}, m26487d2 = {"Lcom/apple/android/music/model/automotive/DeviceLinkResponse;", "", "<init>", "()V", "", "seen0", "", "code", "validator", "qrCode", "url", "failure", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/automotive/DeviceLinkResponse;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getCode", "()Ljava/lang/String;", "setCode", "(Ljava/lang/String;)V", "getCode$annotations", "getValidator", "setValidator", "getValidator$annotations", "getQrCode", "setQrCode", "getQrCode$annotations", "getUrl", "setUrl", "getUrl$annotations", "Ljava/lang/Integer;", "getFailure", "()Ljava/lang/Integer;", "setFailure", "(Ljava/lang/Integer;)V", "getFailure$annotations", "Companion", "$serializer", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class DeviceLinkResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String code;
    private Integer failure;
    private String qrCode;
    private String url;
    private String validator;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/model/automotive/DeviceLinkResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/automotive/DeviceLinkResponse;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<DeviceLinkResponse> serializer() {
            return DeviceLinkResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public DeviceLinkResponse() {
        this.failure = 0;
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(DeviceLinkResponse self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        Integer num;
        if (output.mo24452u0(serialDesc) || self.code != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.code);
        }
        if (output.mo24452u0(serialDesc) || self.validator != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.validator);
        }
        if (output.mo24452u0(serialDesc) || self.qrCode != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.qrCode);
        }
        if (output.mo24452u0(serialDesc) || self.url != null) {
            output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.url);
        }
        if (output.mo24452u0(serialDesc) || (num = self.failure) == null || num.intValue() != 0) {
            output.mo3434Z(serialDesc, 4, C18521J.f59822a, self.failure);
        }
    }

    public final String getCode() {
        return this.code;
    }

    public final Integer getFailure() {
        return this.failure;
    }

    public final String getQrCode() {
        return this.qrCode;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getValidator() {
        return this.validator;
    }

    public final void setCode(String str) {
        this.code = str;
    }

    public final void setFailure(Integer num) {
        this.failure = num;
    }

    public final void setQrCode(String str) {
        this.qrCode = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setValidator(String str) {
        this.validator = str;
    }

    public /* synthetic */ DeviceLinkResponse(int i10, String str, String str2, String str3, String str4, Integer num, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.code = null;
        } else {
            this.code = str;
        }
        if ((i10 & 2) == 0) {
            this.validator = null;
        } else {
            this.validator = str2;
        }
        if ((i10 & 4) == 0) {
            this.qrCode = null;
        } else {
            this.qrCode = str3;
        }
        if ((i10 & 8) == 0) {
            this.url = null;
        } else {
            this.url = str4;
        }
        if ((i10 & 16) == 0) {
            this.failure = 0;
        } else {
            this.failure = num;
        }
    }

    public static /* synthetic */ void getCode$annotations() {
    }

    public static /* synthetic */ void getFailure$annotations() {
    }

    public static /* synthetic */ void getQrCode$annotations() {
    }

    public static /* synthetic */ void getUrl$annotations() {
    }

    public static /* synthetic */ void getValidator$annotations() {
    }
}
