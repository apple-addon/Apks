package com.apple.android.music.commerce.billing.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\b\u0017\u0018\u0000 )2\u00020\u0001:\u0002*)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BI\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0002\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010\f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\"\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&¨\u0006+"}, d2 = {"Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;", "", "<init>", "()V", "", "seen0", "responseCode", "", "Lcom/apple/android/music/mediaapi/models/Error;", "errors", "", "error", "code", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Integer;[Lcom/apple/android/music/mediaapi/models/Error;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;Lek/b;Ldk/e;)V", "Ljava/lang/Integer;", "getResponseCode", "()Ljava/lang/Integer;", "setResponseCode", "(Ljava/lang/Integer;)V", "[Lcom/apple/android/music/mediaapi/models/Error;", "getErrors", "()[Lcom/apple/android/music/mediaapi/models/Error;", "setErrors", "([Lcom/apple/android/music/mediaapi/models/Error;)V", "Ljava/lang/String;", "getError", "()Ljava/lang/String;", "setError", "(Ljava/lang/String;)V", "getCode", "setCode", "Companion", "$serializer", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public class ITunesAuthBaseResponse {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final int $stable = 0;
    public static final com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse.Companion Companion = null;
    private java.lang.String code;
    private java.lang.String error;
    private com.apple.android.music.mediaapi.models.Error[] errors;
    private java.lang.Integer responseCode;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;", "serializer", "()Lbk/c;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse> serializer() {
                r0 = this;
                com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse$$serializer r0 = com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse$Companion r0 = new com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse.Companion = r0
            r0 = 8
            com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse.$stable = r0
            fk.i0 r0 = new fk.i0
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.mediaapi.models.Error> r3 = com.apple.android.music.mediaapi.models.Error.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.mediaapi.models.Error$$serializer r3 = com.apple.android.music.mediaapi.models.Error$$serializer.INSTANCE
            r0.<init>(r2, r3)
            r2 = 4
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r1
            r3 = 1
            r2[r3] = r0
            r0 = 2
            r2[r0] = r1
            r0 = 3
            r2[r0] = r1
            com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse.$childSerializers = r2
            return
    }

    public ITunesAuthBaseResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ ITunesAuthBaseResponse(int r2, java.lang.Integer r3, com.apple.android.music.mediaapi.models.Error[] r4, java.lang.String r5, java.lang.String r6, fk.k0 r7) {
            r1 = this;
            r1.<init>()
            r7 = r2 & 1
            r0 = 0
            if (r7 != 0) goto Lb
            r1.responseCode = r0
            goto Ld
        Lb:
            r1.responseCode = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.errors = r0
            goto L16
        L14:
            r1.errors = r4
        L16:
            r3 = r2 & 4
            if (r3 != 0) goto L1d
            r1.error = r0
            goto L1f
        L1d:
            r1.error = r5
        L1f:
            r2 = r2 & 8
            if (r2 != 0) goto L26
            r1.code = r0
            return
        L26:
            r1.code = r6
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse.$childSerializers
            return r0
    }

    public static final /* synthetic */ void write$Self(com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.lang.Integer r1 = r4.responseCode
            if (r1 == 0) goto L15
        Ld:
            fk.J r1 = fk.J.f58272a
            java.lang.Integer r2 = r4.responseCode
            r3 = 0
            r5.Z(r6, r3, r1, r2)
        L15:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            com.apple.android.music.mediaapi.models.Error[] r1 = r4.errors
            if (r1 == 0) goto L28
        L20:
            r1 = 1
            r0 = r0[r1]
            com.apple.android.music.mediaapi.models.Error[] r2 = r4.errors
            r5.Z(r6, r1, r0, r2)
        L28:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L2f
            goto L33
        L2f:
            java.lang.String r0 = r4.error
            if (r0 == 0) goto L3b
        L33:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r4.error
            r2 = 2
            r5.Z(r6, r2, r0, r1)
        L3b:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L42
            goto L46
        L42:
            java.lang.String r0 = r4.code
            if (r0 == 0) goto L4e
        L46:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r4 = r4.code
            r1 = 3
            r5.Z(r6, r1, r0, r4)
        L4e:
            return
    }

    public final java.lang.String getCode() {
            r0 = this;
            java.lang.String r0 = r0.code
            return r0
    }

    public final java.lang.String getError() {
            r0 = this;
            java.lang.String r0 = r0.error
            return r0
    }

    public final com.apple.android.music.mediaapi.models.Error[] getErrors() {
            r0 = this;
            com.apple.android.music.mediaapi.models.Error[] r0 = r0.errors
            return r0
    }

    public final java.lang.Integer getResponseCode() {
            r0 = this;
            java.lang.Integer r0 = r0.responseCode
            return r0
    }

    public final void setCode(java.lang.String r1) {
            r0 = this;
            r0.code = r1
            return
    }

    public final void setError(java.lang.String r1) {
            r0 = this;
            r0.error = r1
            return
    }

    public final void setErrors(com.apple.android.music.mediaapi.models.Error[] r1) {
            r0 = this;
            r0.errors = r1
            return
    }

    public final void setResponseCode(java.lang.Integer r1) {
            r0 = this;
            r0.responseCode = r1
            return
    }
}
