package com.apple.mediaservices.amskit.webcontainers.action;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/action/BuyTypeSerializer;", "Lbk/c;", "Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BuyTypeSerializer implements p044bk.c<com.apple.mediaservices.amskit.webcontainers.action.BuyType> {
    public static final com.apple.mediaservices.amskit.webcontainers.action.BuyTypeSerializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.mediaservices.amskit.webcontainers.action.BuyTypeSerializer r0 = new com.apple.mediaservices.amskit.webcontainers.action.BuyTypeSerializer
            r0.<init>()
            com.apple.mediaservices.amskit.webcontainers.action.BuyTypeSerializer.INSTANCE = r0
            dk.d$f r0 = dk.d.f.f56957a
            java.lang.String r1 = "type"
            fk.g0 r0 = p088dk.h.a(r1, r0)
            com.apple.mediaservices.amskit.webcontainers.action.BuyTypeSerializer.descriptor = r0
            return
    }

    private BuyTypeSerializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p044bk.b
    public com.apple.mediaservices.amskit.webcontainers.action.BuyType deserialize(ek.c r3) {
            r2 = this;
            java.lang.String r2 = "decoder"
            kotlin.jvm.internal.l.g(r3, r2)
            int r2 = r3.B()
            hi.a r3 = com.apple.mediaservices.amskit.webcontainers.action.BuyType.getEntries()
            java.util.Iterator r3 = r3.iterator()
        L11:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L25
            java.lang.Object r0 = r3.next()
            r1 = r0
            com.apple.mediaservices.amskit.webcontainers.action.BuyType r1 = (com.apple.mediaservices.amskit.webcontainers.action.BuyType) r1
            int r1 = r1.getValue()
            if (r1 != r2) goto L11
            goto L26
        L25:
            r0 = 0
        L26:
            com.apple.mediaservices.amskit.webcontainers.action.BuyType r0 = (com.apple.mediaservices.amskit.webcontainers.action.BuyType) r0
            if (r0 == 0) goto L2b
            return r0
        L2b:
            bk.i r3 = new bk.i
            java.lang.String r0 = "BuyType not found for "
            java.lang.String r2 = F9.c.a(r2, r0)
            r3.<init>(r2)
            throw r3
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.action.BuyType r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.mediaservices.amskit.webcontainers.action.BuyTypeSerializer.descriptor
            return r0
    }

    public void serialize(ek.d r1, com.apple.mediaservices.amskit.webcontainers.action.BuyType r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.getValue()
            r1.x0(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.action.BuyType r2 = (com.apple.mediaservices.amskit.webcontainers.action.BuyType) r2
            r0.serialize(r1, r2)
            return
    }
}
