package com.apple.mediaservices.amskit.purchase.commerceapi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0001\u0018\u0000  2\u00020\u0001:\u0002! B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006BY\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0005\u0010\u0013J'\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;", "", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffer;", "offers", "<init>", "(Ljava/util/List;)V", "", "seen0", "responseCode", "", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;", "errors", "", "error", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;", "dialog", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Integer;[Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;Ljava/util/List;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$AMSKit_fullRelease", "(Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;Lek/b;Ldk/e;)V", "write$Self", "Ljava/util/List;", "getOffers", "()Ljava/util/List;", "Companion", "$serializer", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class DeviceOffersResponse extends com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse {
    private static final p020ai.k<p044bk.c<java.lang.Object>>[] $childSerializers = null;
    public static final com.apple.mediaservices.amskit.purchase.commerceapi.DeviceOffersResponse.Companion Companion = null;
    private final java.util.List<com.apple.mediaservices.amskit.purchase.commerceapi.DeviceOffer> offers;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;", "serializer", "()Lbk/c;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.mediaservices.amskit.purchase.commerceapi.DeviceOffersResponse> serializer() {
                r0 = this;
                com.apple.mediaservices.amskit.purchase.commerceapi.DeviceOffersResponse$$serializer r0 = com.apple.mediaservices.amskit.purchase.commerceapi.DeviceOffersResponse$$serializer.INSTANCE
                return r0
        }
    }

    static {
            r0 = 5
            com.apple.mediaservices.amskit.purchase.commerceapi.DeviceOffersResponse$Companion r1 = new com.apple.mediaservices.amskit.purchase.commerceapi.DeviceOffersResponse$Companion
            r2 = 0
            r1.<init>(r2)
            com.apple.mediaservices.amskit.purchase.commerceapi.DeviceOffersResponse.Companion = r1
            ai.m r1 = p020ai.m.PUBLICATION
            Rb.g r3 = new Rb.g
            r3.<init>(r0)
            ai.k r3 = p020ai.l.a(r1, r3)
            Rb.h r4 = new Rb.h
            r5 = 6
            r4.<init>(r5)
            ai.k r1 = p020ai.l.a(r1, r4)
            ai.k[] r0 = new p020ai.k[r0]
            r4 = 0
            r0[r4] = r2
            r4 = 1
            r0[r4] = r3
            r3 = 2
            r0[r3] = r2
            r3 = 3
            r0[r3] = r2
            r2 = 4
            r0[r2] = r1
            com.apple.mediaservices.amskit.purchase.commerceapi.DeviceOffersResponse.$childSerializers = r0
            return
    }

    public DeviceOffersResponse() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public /* synthetic */ DeviceOffersResponse(int r8, java.lang.Integer r9, com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError[] r10, java.lang.String r11, com.apple.mediaservices.amskit.purchase.commerceapi.ErrorDialog r12, java.util.List r13, fk.k0 r14) {
            r7 = this;
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7 = r1 & 16
            if (r7 != 0) goto L12
            r7 = 0
            r0.offers = r7
            return
        L12:
            r0.offers = r13
            return
    }

    public DeviceOffersResponse(java.util.List<com.apple.mediaservices.amskit.purchase.commerceapi.DeviceOffer> r8) {
            r7 = this;
            r5 = 15
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0.offers = r8
            return
    }

    public /* synthetic */ DeviceOffersResponse(java.util.List r1, int r2, kotlin.jvm.internal.C5263g r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.<init>(r1)
            return
    }

    private static final p044bk.c _childSerializers$_anonymous_() {
            fk.i0 r0 = new fk.i0
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError> r2 = com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError.class
            vi.d r1 = r1.b(r2)
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError$$serializer r2 = com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError$$serializer.INSTANCE
            r0.<init>(r1, r2)
            return r0
    }

    private static final /* synthetic */ p044bk.c _childSerializers$_anonymous_$0() {
            fk.e r0 = new fk.e
            com.apple.mediaservices.amskit.purchase.commerceapi.DeviceOffer$$serializer r1 = com.apple.mediaservices.amskit.purchase.commerceapi.DeviceOffer$$serializer.INSTANCE
            r0.<init>(r1)
            return r0
    }

    public static final /* synthetic */ p020ai.k[] access$get$childSerializers$cp() {
            ai.k<bk.c<java.lang.Object>>[] r0 = com.apple.mediaservices.amskit.purchase.commerceapi.DeviceOffersResponse.$childSerializers
            return r0
    }

    public static /* synthetic */ p044bk.c b() {
            bk.c r0 = _childSerializers$_anonymous_$0()
            return r0
    }

    public static /* synthetic */ p044bk.c c() {
            bk.c r0 = _childSerializers$_anonymous_()
            return r0
    }

    public static final /* synthetic */ void write$Self$AMSKit_fullRelease(com.apple.mediaservices.amskit.purchase.commerceapi.DeviceOffersResponse r2, ek.b r3, p088dk.e r4) {
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse.write$Self(r2, r3, r4)
            ai.k<bk.c<java.lang.Object>>[] r0 = com.apple.mediaservices.amskit.purchase.commerceapi.DeviceOffersResponse.$childSerializers
            boolean r1 = r3.u0(r4)
            if (r1 == 0) goto Lc
            goto L10
        Lc:
            java.util.List<com.apple.mediaservices.amskit.purchase.commerceapi.DeviceOffer> r1 = r2.offers
            if (r1 == 0) goto L1e
        L10:
            r1 = 4
            r0 = r0[r1]
            java.lang.Object r0 = r0.getValue()
            bk.j r0 = (p044bk.j) r0
            java.util.List<com.apple.mediaservices.amskit.purchase.commerceapi.DeviceOffer> r2 = r2.offers
            r3.Z(r4, r1, r0, r2)
        L1e:
            return
    }

    public final java.util.List<com.apple.mediaservices.amskit.purchase.commerceapi.DeviceOffer> getOffers() {
            r0 = this;
            java.util.List<com.apple.mediaservices.amskit.purchase.commerceapi.DeviceOffer> r0 = r0.offers
            return r0
    }
}
