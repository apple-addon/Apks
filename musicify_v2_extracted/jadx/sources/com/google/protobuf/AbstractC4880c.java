package com.google.protobuf;

import com.google.protobuf.InterfaceC4889g0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.google.protobuf.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4880c<MessageType extends InterfaceC4889g0> implements InterfaceC4912s0<MessageType> {
    private static final C4919x EMPTY_REGISTRY = C4919x.a();

    private MessageType checkMessageInitialized(MessageType messagetype) throws L {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        L lA = newUninitializedMessageException(messagetype).a();
        lA.f55777a = messagetype;
        throw lA;
    }

    private K0 newUninitializedMessageException(MessageType messagetype) {
        return messagetype instanceof AbstractC4878b ? ((AbstractC4878b) messagetype).newUninitializedMessageException() : new K0();
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public MessageType parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws L {
        return (MessageType) checkMessageInitialized(m552parsePartialDelimitedFrom(inputStream, c4919x));
    }

    /* JADX INFO: renamed from: parsePartialDelimitedFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m552parsePartialDelimitedFrom(InputStream inputStream, C4919x c4919x) throws L {
        try {
            int i10 = inputStream.read();
            if (i10 == -1) {
                return null;
            }
            return (MessageType) m557parsePartialFrom((InputStream) new AbstractC4878b.a.C0646a(AbstractC4892i.y(i10, inputStream), inputStream), c4919x);
        } catch (IOException e10) {
            throw new L(e10);
        }
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public MessageType parseDelimitedFrom(InputStream inputStream) throws L {
        return (MessageType) parseDelimitedFrom(inputStream, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialDelimitedFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m551parsePartialDelimitedFrom(InputStream inputStream) throws L {
        return (MessageType) m552parsePartialDelimitedFrom(inputStream, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m555parsePartialFrom(AbstractC4892i abstractC4892i) throws L {
        return parsePartialFrom(abstractC4892i, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m554parsePartialFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        AbstractC4892i abstractC4892iS = abstractC4890h.s();
        MessageType partialFrom = parsePartialFrom(abstractC4892iS, c4919x);
        try {
            abstractC4892iS.a(0);
            return partialFrom;
        } catch (L e10) {
            e10.f55777a = partialFrom;
            throw e10;
        }
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public MessageType parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
        return (MessageType) checkMessageInitialized(parsePartialFrom(abstractC4892i, c4919x));
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public MessageType parseFrom(AbstractC4892i abstractC4892i) throws L {
        return (MessageType) parseFrom(abstractC4892i, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public MessageType parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return (MessageType) checkMessageInitialized(m554parsePartialFrom(abstractC4890h, c4919x));
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public MessageType parseFrom(AbstractC4890h abstractC4890h) throws L {
        return (MessageType) parseFrom(abstractC4890h, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m553parsePartialFrom(AbstractC4890h abstractC4890h) throws L {
        return (MessageType) m554parsePartialFrom(abstractC4890h, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public MessageType parseFrom(ByteBuffer byteBuffer) throws L {
        return (MessageType) parseFrom(byteBuffer, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m560parsePartialFrom(byte[] bArr, int i10, int i11, C4919x c4919x) throws L {
        AbstractC4892i.a aVarH = AbstractC4892i.h(bArr, i10, i11, false);
        MessageType partialFrom = parsePartialFrom(aVarH, c4919x);
        try {
            aVarH.a(0);
            return partialFrom;
        } catch (L e10) {
            e10.f55777a = partialFrom;
            throw e10;
        }
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public MessageType parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        AbstractC4892i abstractC4892iH;
        if (byteBuffer.hasArray()) {
            abstractC4892iH = AbstractC4892i.h(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining(), false);
        } else if (byteBuffer.isDirect() && R0.f55809d) {
            abstractC4892iH = new AbstractC4892i.c(byteBuffer, false);
        } else {
            int iRemaining = byteBuffer.remaining();
            byte[] bArr = new byte[iRemaining];
            byteBuffer.duplicate().get(bArr);
            abstractC4892iH = AbstractC4892i.h(bArr, 0, iRemaining, true);
        }
        MessageType partialFrom = parsePartialFrom(abstractC4892iH, c4919x);
        try {
            abstractC4892iH.a(0);
            return (MessageType) checkMessageInitialized(partialFrom);
        } catch (L e10) {
            e10.f55777a = partialFrom;
            throw e10;
        }
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m559parsePartialFrom(byte[] bArr, int i10, int i11) throws L {
        return (MessageType) m560parsePartialFrom(bArr, i10, i11, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m561parsePartialFrom(byte[] bArr, C4919x c4919x) throws L {
        return (MessageType) m560parsePartialFrom(bArr, 0, bArr.length, c4919x);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m558parsePartialFrom(byte[] bArr) throws L {
        return (MessageType) m560parsePartialFrom(bArr, 0, bArr.length, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m557parsePartialFrom(InputStream inputStream, C4919x c4919x) throws L {
        AbstractC4892i abstractC4892iI = AbstractC4892i.i(inputStream);
        MessageType partialFrom = parsePartialFrom(abstractC4892iI, c4919x);
        try {
            abstractC4892iI.a(0);
            return partialFrom;
        } catch (L e10) {
            e10.f55777a = partialFrom;
            throw e10;
        }
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m556parsePartialFrom(InputStream inputStream) throws L {
        return (MessageType) m557parsePartialFrom(inputStream, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parseFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m550parseFrom(byte[] bArr, int i10, int i11, C4919x c4919x) throws L {
        return (MessageType) checkMessageInitialized(m560parsePartialFrom(bArr, i10, i11, c4919x));
    }

    /* JADX INFO: renamed from: parseFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m549parseFrom(byte[] bArr, int i10, int i11) throws L {
        return (MessageType) m550parseFrom(bArr, i10, i11, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public MessageType parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return (MessageType) m550parseFrom(bArr, 0, bArr.length, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public MessageType parseFrom(byte[] bArr) throws L {
        return (MessageType) parseFrom(bArr, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public MessageType parseFrom(InputStream inputStream, C4919x c4919x) throws L {
        return (MessageType) checkMessageInitialized(m557parsePartialFrom(inputStream, c4919x));
    }

    @Override // com.google.protobuf.InterfaceC4912s0
    public MessageType parseFrom(InputStream inputStream) throws L {
        return (MessageType) parseFrom(inputStream, EMPTY_REGISTRY);
    }
}
