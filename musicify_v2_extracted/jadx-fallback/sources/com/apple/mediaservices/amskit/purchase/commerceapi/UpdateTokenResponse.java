package com.apple.mediaservices.amskit.purchase.commerceapi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0001\u0018\u0000 '2\u00020\u0001:\u0002('BI\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012(\b\u0002\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007¢\u0006\u0004\b\t\u0010\nBs\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\t\u0010\u0016J'\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b#\u0010\"R7\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse;", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;", "", "eventType", "skuType", "Ljava/util/HashMap;", "Lgk/l;", "Lkotlin/collections/HashMap;", "metrics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "", "seen0", "responseCode", "", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;", "errors", "error", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;", "dialog", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Integer;[Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$AMSKit_fullRelease", "(Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getEventType", "()Ljava/lang/String;", "getSkuType", "Ljava/util/HashMap;", "getMetrics", "()Ljava/util/HashMap;", "Companion", "$serializer", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class UpdateTokenResponse extends com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse {
    private static final p020ai.k<p044bk.c<java.lang.Object>>[] $childSerializers = null;
    public static final com.apple.mediaservices.amskit.purchase.commerceapi.UpdateTokenResponse.Companion Companion = null;
    private final java.lang.String eventType;
    private final java.util.HashMap<java.lang.String, gk.l> metrics;
    private final java.lang.String skuType;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse;", "serializer", "()Lbk/c;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.mediaservices.amskit.purchase.commerceapi.UpdateTokenResponse> serializer() {
                r0 = this;
                com.apple.mediaservices.amskit.purchase.commerceapi.UpdateTokenResponse$$serializer r0 = com.apple.mediaservices.amskit.purchase.commerceapi.UpdateTokenResponse$$serializer.INSTANCE
                return r0
        }
    }

    static {
            r0 = 7
            com.apple.mediaservices.amskit.purchase.commerceapi.UpdateTokenResponse$Companion r1 = new com.apple.mediaservices.amskit.purchase.commerceapi.UpdateTokenResponse$Companion
            r2 = 0
            r1.<init>(r2)
            com.apple.mediaservices.amskit.purchase.commerceapi.UpdateTokenResponse.Companion = r1
            ai.m r1 = p020ai.m.PUBLICATION
            Rb.i r3 = new Rb.i
            r3.<init>(r0)
            ai.k r3 = p020ai.l.a(r1, r3)
            Rb.j r4 = new Rb.j
            r5 = 8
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
            r3 = 4
            r0[r3] = r2
            r3 = 5
            r0[r3] = r2
            r2 = 6
            r0[r2] = r1
            com.apple.mediaservices.amskit.purchase.commerceapi.UpdateTokenResponse.$childSerializers = r0
            return
    }

    public UpdateTokenResponse() {
            r6 = this;
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public /* synthetic */ UpdateTokenResponse(int r8, java.lang.Integer r9, com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError[] r10, java.lang.String r11, com.apple.mediaservices.amskit.purchase.commerceapi.ErrorDialog r12, java.lang.String r13, java.lang.String r14, java.util.HashMap r15, fk.k0 r16) {
            r7 = this;
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r9 = r8 & 16
            r10 = 0
            if (r9 != 0) goto L13
            r7.eventType = r10
            goto L15
        L13:
            r7.eventType = r13
        L15:
            r9 = r8 & 32
            if (r9 != 0) goto L1c
            r7.skuType = r10
            goto L1e
        L1c:
            r7.skuType = r14
        L1e:
            r8 = r8 & 64
            if (r8 != 0) goto L25
            r7.metrics = r10
            return
        L25:
            r7.metrics = r15
            return
    }

    public UpdateTokenResponse(java.lang.String r8, java.lang.String r9, java.util.HashMap<java.lang.String, gk.l> r10) {
            r7 = this;
            r5 = 15
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0.eventType = r8
            r0.skuType = r9
            r0.metrics = r10
            return
    }

    public /* synthetic */ UpdateTokenResponse(java.lang.String r2, java.lang.String r3, java.util.HashMap r4, int r5, kotlin.jvm.internal.C5263g r6) {
            r1 = this;
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto L6
            r2 = r0
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lb
            r3 = r0
        Lb:
            r5 = r5 & 4
            if (r5 == 0) goto L10
            r4 = r0
        L10:
            r1.<init>(r2, r3, r4)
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
            fk.E r0 = new fk.E
            fk.o0 r1 = fk.o0.f58340a
            gk.n r2 = gk.n.f58932a
            r0.<init>(r1, r2)
            return r0
    }

    public static final /* synthetic */ p020ai.k[] access$get$childSerializers$cp() {
            ai.k<bk.c<java.lang.Object>>[] r0 = com.apple.mediaservices.amskit.purchase.commerceapi.UpdateTokenResponse.$childSerializers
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

    public static final /* synthetic */ void write$Self$AMSKit_fullRelease(com.apple.mediaservices.amskit.purchase.commerceapi.UpdateTokenResponse r4, ek.b r5, p088dk.e r6) {
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse.write$Self(r4, r5, r6)
            ai.k<bk.c<java.lang.Object>>[] r0 = com.apple.mediaservices.amskit.purchase.commerceapi.UpdateTokenResponse.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto Lc
            goto L10
        Lc:
            java.lang.String r1 = r4.eventType
            if (r1 == 0) goto L18
        L10:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.eventType
            r3 = 4
            r5.Z(r6, r3, r1, r2)
        L18:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1f
            goto L23
        L1f:
            java.lang.String r1 = r4.skuType
            if (r1 == 0) goto L2b
        L23:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.skuType
            r3 = 5
            r5.Z(r6, r3, r1, r2)
        L2b:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L32
            goto L36
        L32:
            java.util.HashMap<java.lang.String, gk.l> r1 = r4.metrics
            if (r1 == 0) goto L44
        L36:
            r1 = 6
            r0 = r0[r1]
            java.lang.Object r0 = r0.getValue()
            bk.j r0 = (p044bk.j) r0
            java.util.HashMap<java.lang.String, gk.l> r4 = r4.metrics
            r5.Z(r6, r1, r0, r4)
        L44:
            return
    }

    public final java.lang.String getEventType() {
            r0 = this;
            java.lang.String r0 = r0.eventType
            return r0
    }

    public final java.util.HashMap<java.lang.String, gk.l> getMetrics() {
            r0 = this;
            java.util.HashMap<java.lang.String, gk.l> r0 = r0.metrics
            return r0
    }

    public final java.lang.String getSkuType() {
            r0 = this;
            java.lang.String r0 = r0.skuType
            return r0
    }
}
