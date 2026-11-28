package com.apple.mediaservices.amskit.webcontainers.action;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyActionData.$serializer", "Lfk/C;", "Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyActionData;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyActionData;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyActionData;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class PlayStoreBuyActionData$$serializer implements fk.C<com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyActionData> {
    public static final com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyActionData$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyActionData$$serializer r0 = new com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyActionData$$serializer
            r0.<init>()
            com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyActionData$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyActionData"
            r3 = 4
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "type"
            r2 = 0
            r1.j(r0, r2)
            java.lang.String r0 = "externalStoreSKU"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "externalOfferTag"
            r1.j(r0, r2)
            java.lang.String r0 = "redeemCode"
            r1.j(r0, r2)
            com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyActionData$$serializer.descriptor = r1
            return
    }

    private PlayStoreBuyActionData$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r5 = this;
            fk.o0 r5 = fk.o0.f58340a
            bk.c r0 = p066ck.a.b(r5)
            bk.c r1 = p066ck.a.b(r5)
            bk.c r5 = p066ck.a.b(r5)
            r2 = 4
            bk.c[] r2 = new p044bk.c[r2]
            com.apple.mediaservices.amskit.webcontainers.action.BuyTypeSerializer r3 = com.apple.mediaservices.amskit.webcontainers.action.BuyTypeSerializer.INSTANCE
            r4 = 0
            r2[r4] = r3
            r3 = 1
            r2[r3] = r0
            r0 = 2
            r2[r0] = r1
            r0 = 3
            r2[r0] = r5
            return r2
    }

    @Override // p044bk.b
    public final com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyActionData deserialize(ek.c r11) {
            r10 = this;
            java.lang.String r10 = "decoder"
            kotlin.jvm.internal.l.g(r11, r10)
            dk.e r10 = com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyActionData$$serializer.descriptor
            ek.a r11 = r11.e(r10)
            r0 = 1
            r1 = 0
            r2 = 0
            r4 = r1
            r5 = r2
            r6 = r5
            r7 = r6
            r8 = r7
            r2 = r0
        L14:
            if (r2 == 0) goto L5f
            int r3 = r11.v0(r10)
            r9 = -1
            if (r3 == r9) goto L5d
            if (r3 == 0) goto L51
            if (r3 == r0) goto L45
            r9 = 2
            if (r3 == r9) goto L39
            r9 = 3
            if (r3 != r9) goto L33
            fk.o0 r3 = fk.o0.f58340a
            java.lang.Object r3 = r11.z0(r10, r9, r3, r8)
            r8 = r3
            java.lang.String r8 = (java.lang.String) r8
            r4 = r4 | 8
            goto L14
        L33:
            bk.k r10 = new bk.k
            r10.<init>(r3)
            throw r10
        L39:
            fk.o0 r3 = fk.o0.f58340a
            java.lang.Object r3 = r11.z0(r10, r9, r3, r7)
            r7 = r3
            java.lang.String r7 = (java.lang.String) r7
            r4 = r4 | 4
            goto L14
        L45:
            fk.o0 r3 = fk.o0.f58340a
            java.lang.Object r3 = r11.z0(r10, r0, r3, r6)
            r6 = r3
            java.lang.String r6 = (java.lang.String) r6
            r4 = r4 | 2
            goto L14
        L51:
            com.apple.mediaservices.amskit.webcontainers.action.BuyTypeSerializer r3 = com.apple.mediaservices.amskit.webcontainers.action.BuyTypeSerializer.INSTANCE
            java.lang.Object r3 = r11.i0(r10, r1, r3, r5)
            r5 = r3
            com.apple.mediaservices.amskit.webcontainers.action.BuyType r5 = (com.apple.mediaservices.amskit.webcontainers.action.BuyType) r5
            r4 = r4 | 1
            goto L14
        L5d:
            r2 = r1
            goto L14
        L5f:
            r11.c(r10)
            com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyActionData r3 = new com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyActionData
            r9 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return r3
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyActionData r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyActionData$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyActionData r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyActionData$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyActionData.write$Self$AMSKit_fullRelease(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyActionData r2 = (com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyActionData) r2
            r0.serialize(r1, r2)
            return
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ p044bk.c[] typeParametersSerializers() {
            r0 = this;
            bk.c<?>[] r0 = fk.C4960c0.f58308a
            return r0
    }
}
