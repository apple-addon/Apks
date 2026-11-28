package com.apple.android.music.model.automotive;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001b\b\u0007\u0018\u0000 -2\u00020\u0001:\u0002.-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BM\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0002\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010\u0018\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\b\u0010\u0018\u0012\u0004\b \u0010\u0003\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR*\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010\u0018\u0012\u0004\b#\u0010\u0003\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR*\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\n\u0010\u0018\u0012\u0004\b&\u0010\u0003\u001a\u0004\b$\u0010\u001a\"\u0004\b%\u0010\u001cR*\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000b\u0010'\u0012\u0004\b,\u0010\u0003\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/apple/android/music/model/automotive/DeviceLinkResponse;", "", "<init>", "()V", "", "seen0", "", "code", "validator", "qrCode", "url", "failure", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/automotive/DeviceLinkResponse;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getCode", "()Ljava/lang/String;", "setCode", "(Ljava/lang/String;)V", "getCode$annotations", "getValidator", "setValidator", "getValidator$annotations", "getQrCode", "setQrCode", "getQrCode$annotations", "getUrl", "setUrl", "getUrl$annotations", "Ljava/lang/Integer;", "getFailure", "()Ljava/lang/Integer;", "setFailure", "(Ljava/lang/Integer;)V", "getFailure$annotations", "Companion", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class DeviceLinkResponse {
    public static final com.apple.android.music.model.automotive.DeviceLinkResponse.Companion Companion = null;
    private java.lang.String code;
    private java.lang.Integer failure;
    private java.lang.String qrCode;
    private java.lang.String url;
    private java.lang.String validator;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/automotive/DeviceLinkResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/automotive/DeviceLinkResponse;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.model.automotive.DeviceLinkResponse> serializer() {
                r0 = this;
                com.apple.android.music.model.automotive.DeviceLinkResponse$$serializer r0 = com.apple.android.music.model.automotive.DeviceLinkResponse$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.model.automotive.DeviceLinkResponse$Companion r0 = new com.apple.android.music.model.automotive.DeviceLinkResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.automotive.DeviceLinkResponse.Companion = r0
            return
    }

    public DeviceLinkResponse() {
            r1 = this;
            r1.<init>()
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.failure = r0
            return
    }

    public /* synthetic */ DeviceLinkResponse(int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.Integer r7, fk.k0 r8) {
            r1 = this;
            r1.<init>()
            r8 = r2 & 1
            r0 = 0
            if (r8 != 0) goto Lb
            r1.code = r0
            goto Ld
        Lb:
            r1.code = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.validator = r0
            goto L16
        L14:
            r1.validator = r4
        L16:
            r3 = r2 & 4
            if (r3 != 0) goto L1d
            r1.qrCode = r0
            goto L1f
        L1d:
            r1.qrCode = r5
        L1f:
            r3 = r2 & 8
            if (r3 != 0) goto L26
            r1.url = r0
            goto L28
        L26:
            r1.url = r6
        L28:
            r2 = r2 & 16
            if (r2 != 0) goto L34
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.failure = r2
            return
        L34:
            r1.failure = r7
            return
    }

    public static /* synthetic */ void getCode$annotations() {
            return
    }

    public static /* synthetic */ void getFailure$annotations() {
            return
    }

    public static /* synthetic */ void getQrCode$annotations() {
            return
    }

    public static /* synthetic */ void getUrl$annotations() {
            return
    }

    public static /* synthetic */ void getValidator$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(com.apple.android.music.model.automotive.DeviceLinkResponse r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.String r0 = r3.code
            if (r0 == 0) goto L13
        Lb:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.code
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            java.lang.String r0 = r3.validator
            if (r0 == 0) goto L26
        L1e:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.validator
            r2 = 1
            r4.Z(r5, r2, r0, r1)
        L26:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L2d
            goto L31
        L2d:
            java.lang.String r0 = r3.qrCode
            if (r0 == 0) goto L39
        L31:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.qrCode
            r2 = 2
            r4.Z(r5, r2, r0, r1)
        L39:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L40
            goto L44
        L40:
            java.lang.String r0 = r3.url
            if (r0 == 0) goto L4c
        L44:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.url
            r2 = 3
            r4.Z(r5, r2, r0, r1)
        L4c:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L53
            goto L5e
        L53:
            java.lang.Integer r0 = r3.failure
            if (r0 != 0) goto L58
            goto L5e
        L58:
            int r0 = r0.intValue()
            if (r0 == 0) goto L66
        L5e:
            fk.J r0 = fk.J.f58272a
            java.lang.Integer r3 = r3.failure
            r1 = 4
            r4.Z(r5, r1, r0, r3)
        L66:
            return
    }

    public final java.lang.String getCode() {
            r0 = this;
            java.lang.String r0 = r0.code
            return r0
    }

    public final java.lang.Integer getFailure() {
            r0 = this;
            java.lang.Integer r0 = r0.failure
            return r0
    }

    public final java.lang.String getQrCode() {
            r0 = this;
            java.lang.String r0 = r0.qrCode
            return r0
    }

    public final java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public final java.lang.String getValidator() {
            r0 = this;
            java.lang.String r0 = r0.validator
            return r0
    }

    public final void setCode(java.lang.String r1) {
            r0 = this;
            r0.code = r1
            return
    }

    public final void setFailure(java.lang.Integer r1) {
            r0 = this;
            r0.failure = r1
            return
    }

    public final void setQrCode(java.lang.String r1) {
            r0 = this;
            r0.qrCode = r1
            return
    }

    public final void setUrl(java.lang.String r1) {
            r0 = this;
            r0.url = r1
            return
    }

    public final void setValidator(java.lang.String r1) {
            r0 = this;
            r0.validator = r1
            return
    }
}
