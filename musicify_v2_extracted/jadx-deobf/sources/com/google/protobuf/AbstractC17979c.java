package com.google.protobuf;

import com.google.protobuf.InterfaceC17988g0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.google.protobuf.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17979c<MessageType extends InterfaceC17988g0> implements InterfaceC18012s0<MessageType> {
    private static final C18021x EMPTY_REGISTRY = C18021x.m23992a();

    private MessageType checkMessageInitialized(MessageType messagetype) throws C17951L {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        C17951L c17951lM23282a = newUninitializedMessageException(messagetype).m23282a();
        c17951lM23282a.f57255a = messagetype;
        throw c17951lM23282a;
    }

    private C17950K0 newUninitializedMessageException(MessageType messagetype) {
        return messagetype instanceof AbstractC17977b ? ((AbstractC17977b) messagetype).newUninitializedMessageException() : new C17950K0();
    }

    @Override // com.google.protobuf.InterfaceC18012s0
    public MessageType parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws C17951L {
        return (MessageType) checkMessageInitialized(m32855parsePartialDelimitedFrom(inputStream, c18021x));
    }

    /* JADX INFO: renamed from: parsePartialDelimitedFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m32855parsePartialDelimitedFrom(InputStream inputStream, C18021x c18021x) throws C17951L {
        try {
            int i10 = inputStream.read();
            if (i10 == -1) {
                return null;
            }
            return (MessageType) m32860parsePartialFrom((InputStream) new AbstractC17977b.a.C26203a(AbstractC17991i.m23455y(i10, inputStream), inputStream), c18021x);
        } catch (IOException e10) {
            throw new C17951L(e10);
        }
    }

    @Override // com.google.protobuf.InterfaceC18012s0
    public MessageType parseDelimitedFrom(InputStream inputStream) throws C17951L {
        return (MessageType) parseDelimitedFrom(inputStream, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialDelimitedFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m32854parsePartialDelimitedFrom(InputStream inputStream) throws C17951L {
        return (MessageType) m32855parsePartialDelimitedFrom(inputStream, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m32858parsePartialFrom(AbstractC17991i abstractC17991i) throws C17951L {
        return parsePartialFrom(abstractC17991i, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m32857parsePartialFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        AbstractC17991i abstractC17991iMo23445s = abstractC17989h.mo23445s();
        MessageType partialFrom = parsePartialFrom(abstractC17991iMo23445s, c18021x);
        try {
            abstractC17991iMo23445s.mo23465a(0);
            return partialFrom;
        } catch (C17951L e10) {
            e10.f57255a = partialFrom;
            throw e10;
        }
    }

    @Override // com.google.protobuf.InterfaceC18012s0
    public MessageType parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
        return (MessageType) checkMessageInitialized(parsePartialFrom(abstractC17991i, c18021x));
    }

    @Override // com.google.protobuf.InterfaceC18012s0
    public MessageType parseFrom(AbstractC17991i abstractC17991i) throws C17951L {
        return (MessageType) parseFrom(abstractC17991i, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.InterfaceC18012s0
    public MessageType parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return (MessageType) checkMessageInitialized(m32857parsePartialFrom(abstractC17989h, c18021x));
    }

    @Override // com.google.protobuf.InterfaceC18012s0
    public MessageType parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return (MessageType) parseFrom(abstractC17989h, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m32856parsePartialFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return (MessageType) m32857parsePartialFrom(abstractC17989h, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.InterfaceC18012s0
    public MessageType parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return (MessageType) parseFrom(byteBuffer, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m32863parsePartialFrom(byte[] bArr, int i10, int i11, C18021x c18021x) throws C17951L {
        AbstractC17991i.a aVarM23453h = AbstractC17991i.m23453h(bArr, i10, i11, false);
        MessageType partialFrom = parsePartialFrom(aVarM23453h, c18021x);
        try {
            aVarM23453h.mo23465a(0);
            return partialFrom;
        } catch (C17951L e10) {
            e10.f57255a = partialFrom;
            throw e10;
        }
    }

    @Override // com.google.protobuf.InterfaceC18012s0
    public MessageType parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        AbstractC17991i abstractC17991iM23453h;
        if (byteBuffer.hasArray()) {
            abstractC17991iM23453h = AbstractC17991i.m23453h(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining(), false);
        } else if (byteBuffer.isDirect() && C17963R0.f57287d) {
            abstractC17991iM23453h = new AbstractC17991i.c(byteBuffer, false);
        } else {
            int iRemaining = byteBuffer.remaining();
            byte[] bArr = new byte[iRemaining];
            byteBuffer.duplicate().get(bArr);
            abstractC17991iM23453h = AbstractC17991i.m23453h(bArr, 0, iRemaining, true);
        }
        MessageType partialFrom = parsePartialFrom(abstractC17991iM23453h, c18021x);
        try {
            abstractC17991iM23453h.mo23465a(0);
            return (MessageType) checkMessageInitialized(partialFrom);
        } catch (C17951L e10) {
            e10.f57255a = partialFrom;
            throw e10;
        }
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m32862parsePartialFrom(byte[] bArr, int i10, int i11) throws C17951L {
        return (MessageType) m32863parsePartialFrom(bArr, i10, i11, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m32864parsePartialFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return (MessageType) m32863parsePartialFrom(bArr, 0, bArr.length, c18021x);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m32861parsePartialFrom(byte[] bArr) throws C17951L {
        return (MessageType) m32863parsePartialFrom(bArr, 0, bArr.length, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m32860parsePartialFrom(InputStream inputStream, C18021x c18021x) throws C17951L {
        AbstractC17991i abstractC17991iM23454i = AbstractC17991i.m23454i(inputStream);
        MessageType partialFrom = parsePartialFrom(abstractC17991iM23454i, c18021x);
        try {
            abstractC17991iM23454i.mo23465a(0);
            return partialFrom;
        } catch (C17951L e10) {
            e10.f57255a = partialFrom;
            throw e10;
        }
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m32859parsePartialFrom(InputStream inputStream) throws C17951L {
        return (MessageType) m32860parsePartialFrom(inputStream, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parseFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m32853parseFrom(byte[] bArr, int i10, int i11, C18021x c18021x) throws C17951L {
        return (MessageType) checkMessageInitialized(m32863parsePartialFrom(bArr, i10, i11, c18021x));
    }

    /* JADX INFO: renamed from: parseFrom, reason: merged with bridge method [inline-methods] */
    public MessageType m32852parseFrom(byte[] bArr, int i10, int i11) throws C17951L {
        return (MessageType) m32853parseFrom(bArr, i10, i11, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.InterfaceC18012s0
    public MessageType parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return (MessageType) m32853parseFrom(bArr, 0, bArr.length, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC18012s0
    public MessageType parseFrom(byte[] bArr) throws C17951L {
        return (MessageType) parseFrom(bArr, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.InterfaceC18012s0
    public MessageType parseFrom(InputStream inputStream, C18021x c18021x) throws C17951L {
        return (MessageType) checkMessageInitialized(m32860parsePartialFrom(inputStream, c18021x));
    }

    @Override // com.google.protobuf.InterfaceC18012s0
    public MessageType parseFrom(InputStream inputStream) throws C17951L {
        return (MessageType) parseFrom(inputStream, EMPTY_REGISTRY);
    }
}
