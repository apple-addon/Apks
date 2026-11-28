package com.google.protobuf;

import com.google.protobuf.InterfaceC4889g0;

/* JADX INFO: renamed from: com.google.protobuf.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4880c<MessageType extends com.google.protobuf.InterfaceC4889g0> implements com.google.protobuf.InterfaceC4912s0<MessageType> {
    private static final com.google.protobuf.C4919x EMPTY_REGISTRY = null;

    static {
            com.google.protobuf.x r0 = com.google.protobuf.C4919x.a()
            com.google.protobuf.AbstractC4880c.EMPTY_REGISTRY = r0
            return
    }

    public AbstractC4880c() {
            r0 = this;
            r0.<init>()
            return
    }

    private MessageType checkMessageInitialized(MessageType r2) throws com.google.protobuf.L {
            r1 = this;
            if (r2 == 0) goto L14
            boolean r0 = r2.isInitialized()
            if (r0 == 0) goto L9
            goto L14
        L9:
            com.google.protobuf.K0 r1 = r1.newUninitializedMessageException(r2)
            com.google.protobuf.L r1 = r1.a()
            r1.f55777a = r2
            throw r1
        L14:
            return r2
    }

    private com.google.protobuf.K0 newUninitializedMessageException(MessageType r1) {
            r0 = this;
            boolean r0 = r1 instanceof com.google.protobuf.AbstractC4878b
            if (r0 == 0) goto Lb
            com.google.protobuf.b r1 = (com.google.protobuf.AbstractC4878b) r1
            com.google.protobuf.K0 r0 = r1.newUninitializedMessageException()
            return r0
        Lb:
            com.google.protobuf.K0 r0 = new com.google.protobuf.K0
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public MessageType parseDelimitedFrom(java.io.InputStream r2) throws com.google.protobuf.L {
            r1 = this;
            com.google.protobuf.x r0 = com.google.protobuf.AbstractC4880c.EMPTY_REGISTRY
            com.google.protobuf.g0 r1 = r1.parseDelimitedFrom(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public MessageType parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r1 = r0.parsePartialDelimitedFrom(r1, r2)
            com.google.protobuf.g0 r0 = r0.checkMessageInitialized(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public /* bridge */ /* synthetic */ java.lang.Object parseDelimitedFrom(java.io.InputStream r1) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parseDelimitedFrom(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public /* bridge */ /* synthetic */ java.lang.Object parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parseDelimitedFrom(r1, r2)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public MessageType parseFrom(com.google.protobuf.AbstractC4890h r2) throws com.google.protobuf.L {
            r1 = this;
            com.google.protobuf.x r0 = com.google.protobuf.AbstractC4880c.EMPTY_REGISTRY
            com.google.protobuf.g0 r1 = r1.parseFrom(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public MessageType parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r1 = r0.parsePartialFrom(r1, r2)
            com.google.protobuf.g0 r0 = r0.checkMessageInitialized(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public MessageType parseFrom(com.google.protobuf.AbstractC4892i r2) throws com.google.protobuf.L {
            r1 = this;
            com.google.protobuf.x r0 = com.google.protobuf.AbstractC4880c.EMPTY_REGISTRY
            com.google.protobuf.g0 r1 = r1.parseFrom(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public MessageType parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            r0 = this;
            java.lang.Object r1 = r0.parsePartialFrom(r1, r2)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            com.google.protobuf.g0 r0 = r0.checkMessageInitialized(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public MessageType parseFrom(java.io.InputStream r2) throws com.google.protobuf.L {
            r1 = this;
            com.google.protobuf.x r0 = com.google.protobuf.AbstractC4880c.EMPTY_REGISTRY
            com.google.protobuf.g0 r1 = r1.parseFrom(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public MessageType parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r1 = r0.parsePartialFrom(r1, r2)
            com.google.protobuf.g0 r0 = r0.checkMessageInitialized(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public MessageType parseFrom(java.nio.ByteBuffer r2) throws com.google.protobuf.L {
            r1 = this;
            com.google.protobuf.x r0 = com.google.protobuf.AbstractC4880c.EMPTY_REGISTRY
            com.google.protobuf.g0 r1 = r1.parseFrom(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public MessageType parseFrom(java.nio.ByteBuffer r5, com.google.protobuf.C4919x r6) throws com.google.protobuf.L {
            r4 = this;
            r0 = 0
            boolean r1 = r5.hasArray()
            if (r1 == 0) goto L1d
            byte[] r1 = r5.array()
            int r2 = r5.arrayOffset()
            int r3 = r5.position()
            int r3 = r3 + r2
            int r5 = r5.remaining()
            com.google.protobuf.i$a r5 = com.google.protobuf.AbstractC4892i.h(r1, r3, r5, r0)
            goto L41
        L1d:
            boolean r1 = r5.isDirect()
            if (r1 == 0) goto L2e
            boolean r1 = com.google.protobuf.R0.f55809d
            if (r1 == 0) goto L2e
            com.google.protobuf.i$c r1 = new com.google.protobuf.i$c
            r1.<init>(r5, r0)
            r5 = r1
            goto L41
        L2e:
            int r1 = r5.remaining()
            byte[] r2 = new byte[r1]
            java.nio.ByteBuffer r5 = r5.duplicate()
            r5.get(r2)
            r5 = 0
            r3 = 1
            com.google.protobuf.i$a r5 = com.google.protobuf.AbstractC4892i.h(r2, r5, r1, r3)
        L41:
            java.lang.Object r6 = r4.parsePartialFrom(r5, r6)
            com.google.protobuf.g0 r6 = (com.google.protobuf.InterfaceC4889g0) r6
            r5.a(r0)     // Catch: com.google.protobuf.L -> L4f
            com.google.protobuf.g0 r4 = r4.checkMessageInitialized(r6)
            return r4
        L4f:
            r4 = move-exception
            r4.f55777a = r6
            throw r4
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public MessageType parseFrom(byte[] r2) throws com.google.protobuf.L {
            r1 = this;
            com.google.protobuf.x r0 = com.google.protobuf.AbstractC4880c.EMPTY_REGISTRY
            com.google.protobuf.g0 r1 = r1.parseFrom(r2, r0)
            return r1
    }

    public MessageType parseFrom(byte[] r2, int r3, int r4) throws com.google.protobuf.L {
            r1 = this;
            com.google.protobuf.x r0 = com.google.protobuf.AbstractC4880c.EMPTY_REGISTRY
            com.google.protobuf.g0 r1 = r1.parseFrom(r2, r3, r4, r0)
            return r1
    }

    public MessageType parseFrom(byte[] r1, int r2, int r3, com.google.protobuf.C4919x r4) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r1 = r0.parsePartialFrom(r1, r2, r3, r4)
            com.google.protobuf.g0 r0 = r0.checkMessageInitialized(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public MessageType parseFrom(byte[] r3, com.google.protobuf.C4919x r4) throws com.google.protobuf.L {
            r2 = this;
            int r0 = r3.length
            r1 = 0
            com.google.protobuf.g0 r2 = r2.parseFrom(r3, r1, r0, r4)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public /* bridge */ /* synthetic */ java.lang.Object parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parseFrom(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public /* bridge */ /* synthetic */ java.lang.Object parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parseFrom(r1, r2)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public /* bridge */ /* synthetic */ java.lang.Object parseFrom(com.google.protobuf.AbstractC4892i r1) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parseFrom(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public /* bridge */ /* synthetic */ java.lang.Object parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parseFrom(r1, r2)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public /* bridge */ /* synthetic */ java.lang.Object parseFrom(java.io.InputStream r1) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parseFrom(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public /* bridge */ /* synthetic */ java.lang.Object parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parseFrom(r1, r2)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public /* bridge */ /* synthetic */ java.lang.Object parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parseFrom(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public /* bridge */ /* synthetic */ java.lang.Object parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parseFrom(r1, r2)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public /* bridge */ /* synthetic */ java.lang.Object parseFrom(byte[] r1) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parseFrom(r1)
            return r0
    }

    /* JADX INFO: renamed from: parseFrom, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ java.lang.Object m549parseFrom(byte[] r1, int r2, int r3) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parseFrom(r1, r2, r3)
            return r0
    }

    /* JADX INFO: renamed from: parseFrom, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ java.lang.Object m550parseFrom(byte[] r1, int r2, int r3, com.google.protobuf.C4919x r4) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parseFrom(r1, r2, r3, r4)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public /* bridge */ /* synthetic */ java.lang.Object parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parseFrom(r1, r2)
            return r0
    }

    public MessageType parsePartialDelimitedFrom(java.io.InputStream r2) throws com.google.protobuf.L {
            r1 = this;
            com.google.protobuf.x r0 = com.google.protobuf.AbstractC4880c.EMPTY_REGISTRY
            com.google.protobuf.g0 r1 = r1.parsePartialDelimitedFrom(r2, r0)
            return r1
    }

    public MessageType parsePartialDelimitedFrom(java.io.InputStream r3, com.google.protobuf.C4919x r4) throws com.google.protobuf.L {
            r2 = this;
            int r0 = r3.read()     // Catch: java.io.IOException -> L17
            r1 = -1
            if (r0 != r1) goto L9
            r2 = 0
            return r2
        L9:
            int r0 = com.google.protobuf.AbstractC4892i.y(r0, r3)     // Catch: java.io.IOException -> L17
            com.google.protobuf.b$a$a r1 = new com.google.protobuf.b$a$a
            r1.<init>(r0, r3)
            com.google.protobuf.g0 r2 = r2.parsePartialFrom(r1, r4)
            return r2
        L17:
            r2 = move-exception
            com.google.protobuf.L r3 = new com.google.protobuf.L
            r3.<init>(r2)
            throw r3
    }

    /* JADX INFO: renamed from: parsePartialDelimitedFrom, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ java.lang.Object m551parsePartialDelimitedFrom(java.io.InputStream r1) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parsePartialDelimitedFrom(r1)
            return r0
    }

    /* JADX INFO: renamed from: parsePartialDelimitedFrom, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ java.lang.Object m552parsePartialDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parsePartialDelimitedFrom(r1, r2)
            return r0
    }

    public MessageType parsePartialFrom(com.google.protobuf.AbstractC4890h r2) throws com.google.protobuf.L {
            r1 = this;
            com.google.protobuf.x r0 = com.google.protobuf.AbstractC4880c.EMPTY_REGISTRY
            com.google.protobuf.g0 r1 = r1.parsePartialFrom(r2, r0)
            return r1
    }

    public MessageType parsePartialFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.i r1 = r1.s()
            java.lang.Object r0 = r0.parsePartialFrom(r1, r2)
            com.google.protobuf.g0 r0 = (com.google.protobuf.InterfaceC4889g0) r0
            r2 = 0
            r1.a(r2)     // Catch: com.google.protobuf.L -> Lf
            return r0
        Lf:
            r1 = move-exception
            r1.f55777a = r0
            throw r1
    }

    public MessageType parsePartialFrom(com.google.protobuf.AbstractC4892i r2) throws com.google.protobuf.L {
            r1 = this;
            com.google.protobuf.x r0 = com.google.protobuf.AbstractC4880c.EMPTY_REGISTRY
            java.lang.Object r1 = r1.parsePartialFrom(r2, r0)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            return r1
    }

    public MessageType parsePartialFrom(java.io.InputStream r2) throws com.google.protobuf.L {
            r1 = this;
            com.google.protobuf.x r0 = com.google.protobuf.AbstractC4880c.EMPTY_REGISTRY
            com.google.protobuf.g0 r1 = r1.parsePartialFrom(r2, r0)
            return r1
    }

    public MessageType parsePartialFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.i r1 = com.google.protobuf.AbstractC4892i.i(r1)
            java.lang.Object r0 = r0.parsePartialFrom(r1, r2)
            com.google.protobuf.g0 r0 = (com.google.protobuf.InterfaceC4889g0) r0
            r2 = 0
            r1.a(r2)     // Catch: com.google.protobuf.L -> Lf
            return r0
        Lf:
            r1 = move-exception
            r1.f55777a = r0
            throw r1
    }

    public MessageType parsePartialFrom(byte[] r4) throws com.google.protobuf.L {
            r3 = this;
            int r0 = r4.length
            com.google.protobuf.x r1 = com.google.protobuf.AbstractC4880c.EMPTY_REGISTRY
            r2 = 0
            com.google.protobuf.g0 r3 = r3.parsePartialFrom(r4, r2, r0, r1)
            return r3
    }

    public MessageType parsePartialFrom(byte[] r2, int r3, int r4) throws com.google.protobuf.L {
            r1 = this;
            com.google.protobuf.x r0 = com.google.protobuf.AbstractC4880c.EMPTY_REGISTRY
            com.google.protobuf.g0 r1 = r1.parsePartialFrom(r2, r3, r4, r0)
            return r1
    }

    public MessageType parsePartialFrom(byte[] r2, int r3, int r4, com.google.protobuf.C4919x r5) throws com.google.protobuf.L {
            r1 = this;
            r0 = 0
            com.google.protobuf.i$a r2 = com.google.protobuf.AbstractC4892i.h(r2, r3, r4, r0)
            java.lang.Object r1 = r1.parsePartialFrom(r2, r5)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            r2.a(r0)     // Catch: com.google.protobuf.L -> Lf
            return r1
        Lf:
            r2 = move-exception
            r2.f55777a = r1
            throw r2
    }

    public MessageType parsePartialFrom(byte[] r3, com.google.protobuf.C4919x r4) throws com.google.protobuf.L {
            r2 = this;
            int r0 = r3.length
            r1 = 0
            com.google.protobuf.g0 r2 = r2.parsePartialFrom(r3, r1, r0, r4)
            return r2
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ java.lang.Object m553parsePartialFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parsePartialFrom(r1)
            return r0
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ java.lang.Object m554parsePartialFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parsePartialFrom(r1, r2)
            return r0
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ java.lang.Object m555parsePartialFrom(com.google.protobuf.AbstractC4892i r1) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parsePartialFrom(r1)
            return r0
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ java.lang.Object m556parsePartialFrom(java.io.InputStream r1) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parsePartialFrom(r1)
            return r0
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ java.lang.Object m557parsePartialFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parsePartialFrom(r1, r2)
            return r0
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ java.lang.Object m558parsePartialFrom(byte[] r1) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parsePartialFrom(r1)
            return r0
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ java.lang.Object m559parsePartialFrom(byte[] r1, int r2, int r3) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parsePartialFrom(r1, r2, r3)
            return r0
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ java.lang.Object m560parsePartialFrom(byte[] r1, int r2, int r3, com.google.protobuf.C4919x r4) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parsePartialFrom(r1, r2, r3, r4)
            return r0
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ java.lang.Object m561parsePartialFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.parsePartialFrom(r1, r2)
            return r0
    }
}
