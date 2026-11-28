package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractC17732a;
import com.google.crypto.tink.shaded.protobuf.AbstractC17732a.a;
import java.io.IOException;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17732a<MessageType extends AbstractC17732a<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements InterfaceC17722P {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<MessageType extends AbstractC17732a<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements InterfaceC17723Q, Cloneable {
    }

    /* JADX INFO: renamed from: d */
    public int mo22684d() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: f */
    public final String m22685f(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    /* JADX INFO: renamed from: g */
    public void mo22686g(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17722P
    public final byte[] toByteArray() {
        try {
            AbstractC17774w abstractC17774w = (AbstractC17774w) this;
            int serializedSize = abstractC17774w.getSerializedSize();
            byte[] bArr = new byte[serializedSize];
            Logger logger = AbstractC17752k.f56958c;
            AbstractC17752k.a aVar = new AbstractC17752k.a(bArr, serializedSize);
            abstractC17774w.mo22627b(aVar);
            if (aVar.m22881v1() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException(m22685f("byte array"), e10);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17722P
    public final AbstractC17746h.f toByteString() {
        try {
            AbstractC17774w abstractC17774w = (AbstractC17774w) this;
            int serializedSize = abstractC17774w.getSerializedSize();
            AbstractC17746h.f fVar = AbstractC17746h.f56916b;
            byte[] bArr = new byte[serializedSize];
            Logger logger = AbstractC17752k.f56958c;
            AbstractC17752k.a aVar = new AbstractC17752k.a(bArr, serializedSize);
            abstractC17774w.mo22627b(aVar);
            if (aVar.m22881v1() == 0) {
                return new AbstractC17746h.f(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException(m22685f("ByteString"), e10);
        }
    }
}
