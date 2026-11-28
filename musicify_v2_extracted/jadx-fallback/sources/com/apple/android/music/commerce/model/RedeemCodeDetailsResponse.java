package com.apple.android.music.commerce.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;", "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "<init>", "()V", "buyParams", "", "getBuyParams", "()Ljava/lang/String;", "setBuyParams", "(Ljava/lang/String;)V", "redeemActionType", "Lcom/apple/android/music/commerce/model/RedeemActionType;", "getRedeemActionType", "()Lcom/apple/android/music/commerce/model/RedeemActionType;", "setRedeemActionType", "(Lcom/apple/android/music/commerce/model/RedeemActionType;)V", "hasError", "", "getHasError", "()Z", "setHasError", "(Z)V", "code", "getCode", "setCode", "RedeemCodeDetailsResponseSerializer", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h(with = com.apple.android.music.commerce.model.RedeemCodeDetailsResponse.RedeemCodeDetailsResponseSerializer.class)
public final class RedeemCodeDetailsResponse extends com.apple.android.music.commerce.model.CommerceBaseResponse {
    public static final com.apple.android.music.commerce.model.RedeemCodeDetailsResponse.Companion Companion = null;
    private static final gk.AbstractC5005c json = null;
    private java.lang.String buyParams;
    private java.lang.String code;
    private boolean hasError;
    private com.apple.android.music.commerce.model.RedeemActionType redeemActionType;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;", "toRedeemCodeDetailsResponse", "(Ltb/f;)Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;", "Lbk/c;", "serializer", "()Lbk/c;", "Lgk/c;", "json", "Lgk/c;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.commerce.model.RedeemCodeDetailsResponse> serializer() {
                r0 = this;
                com.apple.android.music.commerce.model.RedeemCodeDetailsResponse$RedeemCodeDetailsResponseSerializer r0 = com.apple.android.music.commerce.model.RedeemCodeDetailsResponse.RedeemCodeDetailsResponseSerializer.INSTANCE
                return r0
        }

        public final com.apple.android.music.commerce.model.RedeemCodeDetailsResponse toRedeemCodeDetailsResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r2) {
                r1 = this;
                java.lang.String r1 = "<this>"
                kotlin.jvm.internal.l.g(r2, r1)
                gk.c r1 = com.apple.android.music.commerce.model.RedeemCodeDetailsResponse.access$getJson$cp()
                B extends com.apple.android.music.storeapi.modelprivate.Response r2 = r2.f76211b
                java.lang.String r2 = r2.bodyAsString()
                r1.getClass()
                com.apple.android.music.commerce.model.RedeemCodeDetailsResponse$Companion r0 = com.apple.android.music.commerce.model.RedeemCodeDetailsResponse.Companion
                bk.c r0 = r0.serializer()
                java.lang.Object r1 = r1.b(r0, r2)
                com.apple.android.music.commerce.model.RedeemCodeDetailsResponse r1 = (com.apple.android.music.commerce.model.RedeemCodeDetailsResponse) r1
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$RedeemCodeDetailsResponseSerializer;", "Lbk/c;", "Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;", "<init>", "()V", "", "actionLowercase", "Lcom/apple/android/music/commerce/model/RedeemActionType;", "parseRedeemActionType", "(Ljava/lang/String;)Lcom/apple/android/music/commerce/model/RedeemActionType;", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RedeemCodeDetailsResponseSerializer implements p044bk.c<com.apple.android.music.commerce.model.RedeemCodeDetailsResponse> {
        public static final com.apple.android.music.commerce.model.RedeemCodeDetailsResponse.RedeemCodeDetailsResponseSerializer INSTANCE = null;
        private static final p088dk.e descriptor = null;

        static {
                com.apple.android.music.commerce.model.RedeemCodeDetailsResponse$RedeemCodeDetailsResponseSerializer r0 = new com.apple.android.music.commerce.model.RedeemCodeDetailsResponse$RedeemCodeDetailsResponseSerializer
                r0.<init>()
                com.apple.android.music.commerce.model.RedeemCodeDetailsResponse.RedeemCodeDetailsResponseSerializer.INSTANCE = r0
                r0 = 0
                dk.e[] r0 = new p088dk.e[r0]
                java.lang.String r1 = "RedeemCodeDetailsResponse"
                dk.f r0 = p088dk.h.b(r1, r0)
                com.apple.android.music.commerce.model.RedeemCodeDetailsResponse.RedeemCodeDetailsResponseSerializer.descriptor = r0
                return
        }

        private RedeemCodeDetailsResponseSerializer() {
                r0 = this;
                r0.<init>()
                return
        }

        private final com.apple.android.music.commerce.model.RedeemActionType parseRedeemActionType(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = "buyproduct"
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 == 0) goto Lb
                com.apple.android.music.commerce.model.RedeemActionType r0 = com.apple.android.music.commerce.model.RedeemActionType.BUY_PRODUCT
                return r0
            Lb:
                java.lang.String r0 = "redeemcodesrv"
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 == 0) goto L16
                com.apple.android.music.commerce.model.RedeemActionType r0 = com.apple.android.music.commerce.model.RedeemActionType.REDEEM_CODE_SRV
                return r0
            L16:
                if (r1 != 0) goto L1b
                com.apple.android.music.commerce.model.RedeemActionType r0 = com.apple.android.music.commerce.model.RedeemActionType.REDEEM_CODE_SRV
                return r0
            L1b:
                com.apple.android.music.commerce.model.RedeemActionType r0 = com.apple.android.music.commerce.model.RedeemActionType.REDEEM_CODE_SRV
                return r0
        }

        @Override // p044bk.b
        public com.apple.android.music.commerce.model.RedeemCodeDetailsResponse deserialize(ek.c r5) {
                r4 = this;
                java.lang.String r0 = "decoder"
                kotlin.jvm.internal.l.g(r5, r0)
                boolean r0 = r5 instanceof gk.k
                r1 = 0
                if (r0 == 0) goto Ld
                gk.k r5 = (gk.k) r5
                goto Le
            Ld:
                r5 = r1
            Le:
                if (r5 == 0) goto Le4
                com.apple.android.music.commerce.model.RedeemActionType r0 = com.apple.android.music.commerce.model.RedeemActionType.REDEEM_CODE_SRV
                gk.l r5 = r5.A()
                boolean r0 = r5 instanceof gk.y
                if (r0 == 0) goto Ldc
                gk.y r5 = gk.m.k(r5)
                java.lang.String r0 = "hasError"
                java.lang.Object r0 = r5.get(r0)
                gk.l r0 = (gk.l) r0
                r2 = 0
                r3 = 1
                if (r0 == 0) goto L35
                gk.B r0 = gk.m.l(r0)
                boolean r0 = gk.m.e(r0)
                if (r0 != 0) goto L35
                r2 = r3
            L35:
                r0 = r2 ^ 1
                java.lang.String r2 = "redeemableOptions"
                java.lang.Object r5 = r5.get(r2)
                gk.l r5 = (gk.l) r5
                if (r5 == 0) goto L4c
                gk.d r5 = gk.m.j(r5)
                java.lang.Object r5 = p042bi.v.d0(r5)
                gk.l r5 = (gk.l) r5
                goto L4d
            L4c:
                r5 = r1
            L4d:
                if (r5 == 0) goto L66
                gk.y r2 = gk.m.k(r5)
                java.lang.String r3 = "redeemActionType"
                java.lang.Object r2 = r2.get(r3)
                gk.l r2 = (gk.l) r2
                if (r2 == 0) goto L66
                gk.B r2 = gk.m.l(r2)
                java.lang.String r2 = r2.d()
                goto L67
            L66:
                r2 = r1
            L67:
                if (r5 == 0) goto L76
                gk.y r5 = gk.m.k(r5)
                java.lang.String r3 = "codeMetadata"
                java.lang.Object r5 = r5.get(r3)
                gk.l r5 = (gk.l) r5
                goto L77
            L76:
                r5 = r1
            L77:
                if (r2 == 0) goto L85
                java.util.Locale r3 = java.util.Locale.ROOT
                java.lang.String r2 = r2.toLowerCase(r3)
                java.lang.String r3 = "toLowerCase(...)"
                kotlin.jvm.internal.l.f(r2, r3)
                goto L86
            L85:
                r2 = r1
            L86:
                com.apple.android.music.commerce.model.RedeemActionType r4 = r4.parseRedeemActionType(r2)
                if (r5 == 0) goto Lb1
                gk.y r2 = gk.m.k(r5)
                java.lang.String r3 = "salableDetails"
                java.lang.Object r2 = r2.get(r3)
                gk.l r2 = (gk.l) r2
                if (r2 == 0) goto Lb1
                gk.y r2 = gk.m.k(r2)
                java.lang.String r3 = "buyParams"
                java.lang.Object r2 = r2.get(r3)
                gk.l r2 = (gk.l) r2
                if (r2 == 0) goto Lb1
                gk.B r2 = gk.m.l(r2)
                java.lang.String r2 = r2.d()
                goto Lb2
            Lb1:
                r2 = r1
            Lb2:
                if (r5 == 0) goto Lca
                gk.y r5 = gk.m.k(r5)
                java.lang.String r3 = "code"
                java.lang.Object r5 = r5.get(r3)
                gk.l r5 = (gk.l) r5
                if (r5 == 0) goto Lca
                gk.B r5 = gk.m.l(r5)
                java.lang.String r1 = r5.d()
            Lca:
                com.apple.android.music.commerce.model.RedeemCodeDetailsResponse r5 = new com.apple.android.music.commerce.model.RedeemCodeDetailsResponse
                r5.<init>()
                r5.setBuyParams(r2)
                r5.setRedeemActionType(r4)
                r5.setHasError(r0)
                r5.setCode(r1)
                return r5
            Ldc:
                bk.i r4 = new bk.i
                java.lang.String r5 = " Expected string or object"
                r4.<init>(r5)
                throw r4
            Le4:
                bk.i r4 = new bk.i
                java.lang.String r5 = "Expected JSON decoder"
                r4.<init>(r5)
                throw r4
        }

        @Override // p044bk.b
        public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
                r0 = this;
                com.apple.android.music.commerce.model.RedeemCodeDetailsResponse r0 = r0.deserialize(r1)
                return r0
        }

        @Override // p044bk.j, p044bk.b
        public p088dk.e getDescriptor() {
                r0 = this;
                dk.e r0 = com.apple.android.music.commerce.model.RedeemCodeDetailsResponse.RedeemCodeDetailsResponseSerializer.descriptor
                return r0
        }

        public void serialize(ek.d r3, com.apple.android.music.commerce.model.RedeemCodeDetailsResponse r4) {
                r2 = this;
                java.lang.String r2 = "encoder"
                kotlin.jvm.internal.l.g(r3, r2)
                java.lang.String r2 = "value"
                kotlin.jvm.internal.l.g(r4, r2)
                boolean r2 = r3 instanceof gk.p
                if (r2 == 0) goto L11
                gk.p r3 = (gk.p) r3
                goto L12
            L11:
                r3 = 0
            L12:
                if (r3 == 0) goto L4d
                gk.z r2 = new gk.z
                r2.<init>()
                java.lang.String r0 = "buyParams"
                java.lang.String r1 = r4.getBuyParams()
                E1.M.q(r2, r0, r1)
                com.apple.android.music.commerce.model.RedeemActionType r0 = r4.getRedeemActionType()
                java.lang.String r0 = r0.name()
                java.lang.String r1 = "redeemActionType"
                E1.M.q(r2, r1, r0)
                boolean r0 = r4.getHasError()
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                java.lang.String r1 = "hasError"
                E1.M.p(r2, r1, r0)
                java.lang.String r0 = "code"
                java.lang.String r4 = r4.getCode()
                E1.M.q(r2, r0, r4)
                gk.y r2 = r2.a()
                r3.E(r2)
                return
            L4d:
                bk.i r2 = new bk.i
                java.lang.String r3 = "This serializer can only be used with JSON"
                r2.<init>(r3)
                throw r2
        }

        @Override // p044bk.j
        public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.commerce.model.RedeemCodeDetailsResponse r2 = (com.apple.android.music.commerce.model.RedeemCodeDetailsResponse) r2
                r0.serialize(r1, r2)
                return
        }
    }

    static {
            com.apple.android.music.commerce.model.RedeemCodeDetailsResponse$Companion r0 = new com.apple.android.music.commerce.model.RedeemCodeDetailsResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.commerce.model.RedeemCodeDetailsResponse.Companion = r0
            U5.D r0 = new U5.D
            r1 = 1
            r0.<init>(r1)
            gk.r r0 = gk.s.a(r0)
            com.apple.android.music.commerce.model.RedeemCodeDetailsResponse.json = r0
            return
    }

    public RedeemCodeDetailsResponse() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.commerce.model.RedeemActionType r0 = com.apple.android.music.commerce.model.RedeemActionType.REDEEM_CODE_SRV
            r1.redeemActionType = r0
            return
    }

    public static /* synthetic */ kotlin.Unit a(gk.g r0) {
            kotlin.Unit r0 = json$lambda$0(r0)
            return r0
    }

    public static final /* synthetic */ gk.AbstractC5005c access$getJson$cp() {
            gk.c r0 = com.apple.android.music.commerce.model.RedeemCodeDetailsResponse.json
            return r0
    }

    private static final kotlin.Unit json$lambda$0(gk.g r1) {
            java.lang.String r0 = "$this$Json"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 1
            r1.f58912c = r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public final java.lang.String getBuyParams() {
            r0 = this;
            java.lang.String r0 = r0.buyParams
            return r0
    }

    public final java.lang.String getCode() {
            r0 = this;
            java.lang.String r0 = r0.code
            return r0
    }

    public final boolean getHasError() {
            r0 = this;
            boolean r0 = r0.hasError
            return r0
    }

    public final com.apple.android.music.commerce.model.RedeemActionType getRedeemActionType() {
            r0 = this;
            com.apple.android.music.commerce.model.RedeemActionType r0 = r0.redeemActionType
            return r0
    }

    public final void setBuyParams(java.lang.String r1) {
            r0 = this;
            r0.buyParams = r1
            return
    }

    public final void setCode(java.lang.String r1) {
            r0 = this;
            r0.code = r1
            return
    }

    public final void setHasError(boolean r1) {
            r0 = this;
            r0.hasError = r1
            return
    }

    public final void setRedeemActionType(com.apple.android.music.commerce.model.RedeemActionType r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.redeemActionType = r2
            return
    }
}
