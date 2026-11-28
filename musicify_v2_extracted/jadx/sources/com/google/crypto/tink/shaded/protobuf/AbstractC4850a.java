package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractC4850a;
import com.google.crypto.tink.shaded.protobuf.AbstractC4850a.AbstractC0641a;
import java.io.IOException;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4850a<MessageType extends AbstractC4850a<MessageType, BuilderType>, BuilderType extends AbstractC0641a<MessageType, BuilderType>> implements P {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC0641a<MessageType extends AbstractC4850a<MessageType, BuilderType>, BuilderType extends AbstractC0641a<MessageType, BuilderType>> implements Q, Cloneable {
    }

    public int d() {
        throw new UnsupportedOperationException();
    }

    public final String f(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    public void g(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.P
    public final byte[] toByteArray() {
        try {
            AbstractC4871w abstractC4871w = (AbstractC4871w) this;
            int serializedSize = abstractC4871w.getSerializedSize();
            byte[] bArr = new byte[serializedSize];
            Logger logger = AbstractC4860k.f55484c;
            AbstractC4860k.a aVar = new AbstractC4860k.a(bArr, serializedSize);
            abstractC4871w.b(aVar);
            if (aVar.v1() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException(f("byte array"), e10);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.P
    public final AbstractC4857h.f toByteString() {
        try {
            AbstractC4871w abstractC4871w = (AbstractC4871w) this;
            int serializedSize = abstractC4871w.getSerializedSize();
            AbstractC4857h.f fVar = AbstractC4857h.f55442b;
            byte[] bArr = new byte[serializedSize];
            Logger logger = AbstractC4860k.f55484c;
            AbstractC4860k.a aVar = new AbstractC4860k.a(bArr, serializedSize);
            abstractC4871w.b(aVar);
            if (aVar.v1() == 0) {
                return new AbstractC4857h.f(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException(f("ByteString"), e10);
        }
    }
}
