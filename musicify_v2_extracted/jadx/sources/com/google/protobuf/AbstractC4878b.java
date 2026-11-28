package com.google.protobuf;

import com.google.protobuf.AbstractC4878b;
import com.google.protobuf.AbstractC4878b.a;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.protobuf.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4878b<MessageType extends AbstractC4878b<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements InterfaceC4889g0 {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: com.google.protobuf.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<MessageType extends AbstractC4878b<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements InterfaceC4889g0.a {
        @Deprecated
        public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
            addAll((Iterable) iterable, (List) collection);
        }

        private static <T> void addAllCheckingNulls(Iterable<T> iterable, List<? super T> list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
            }
            int size = list.size();
            for (T t9 : iterable) {
                if (t9 == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(t9);
            }
        }

        private String getReadingExceptionMessage(String str) {
            return "Reading " + getClass().getName() + " from a " + str + " threw an IOException (should never happen).";
        }

        public static K0 newUninitializedMessageException(InterfaceC4889g0 interfaceC4889g0) {
            return new K0();
        }

        @Override // 
        /* JADX INFO: renamed from: clone */
        public abstract BuilderType mo29clone();

        public abstract BuilderType internalMergeFrom(MessageType messagetype);

        public boolean mergeDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
            int i10 = inputStream.read();
            if (i10 == -1) {
                return false;
            }
            mo547mergeFrom((InputStream) new C0646a(AbstractC4892i.y(i10, inputStream), inputStream), c4919x);
            return true;
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a
        public abstract BuilderType mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException;

        @Override // 
        /* JADX INFO: renamed from: mergeFrom */
        public BuilderType mo541mergeFrom(byte[] bArr, int i10, int i11) throws L {
            try {
                AbstractC4892i.a aVarH = AbstractC4892i.h(bArr, i10, i11, false);
                mo545mergeFrom((AbstractC4892i) aVarH);
                aVarH.a(0);
                return this;
            } catch (L e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(getReadingExceptionMessage("byte array"), e11);
            }
        }

        public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
            Charset charset = K.f55772a;
            iterable.getClass();
            if (!(iterable instanceof Q)) {
                if (iterable instanceof InterfaceC4914t0) {
                    list.addAll((Collection) iterable);
                    return;
                } else {
                    addAllCheckingNulls(iterable, list);
                    return;
                }
            }
            List<?> listH = ((Q) iterable).h();
            Q q2 = (Q) list;
            int size = list.size();
            for (Object obj : listH) {
                if (obj == null) {
                    String str = "Element at index " + (q2.size() - size) + " is null.";
                    for (int size2 = q2.size() - 1; size2 >= size; size2--) {
                        q2.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof AbstractC4890h) {
                    q2.G((AbstractC4890h) obj);
                } else {
                    q2.add((String) obj);
                }
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0646a extends FilterInputStream {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f55845a;

            public C0646a(int i10, InputStream inputStream) {
                super(inputStream);
                this.f55845a = i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int available() throws IOException {
                return Math.min(super.available(), this.f55845a);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int read() throws IOException {
                if (this.f55845a <= 0) {
                    return -1;
                }
                int i10 = super.read();
                if (i10 >= 0) {
                    this.f55845a--;
                }
                return i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final long skip(long j10) throws IOException {
                int iSkip = (int) super.skip(Math.min(j10, this.f55845a));
                if (iSkip >= 0) {
                    this.f55845a -= iSkip;
                }
                return iSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int read(byte[] bArr, int i10, int i11) throws IOException {
                int i12 = this.f55845a;
                if (i12 <= 0) {
                    return -1;
                }
                int i13 = super.read(bArr, i10, Math.min(i11, i12));
                if (i13 >= 0) {
                    this.f55845a -= i13;
                }
                return i13;
            }
        }

        public boolean mergeDelimitedFrom(InputStream inputStream) throws IOException {
            return mergeDelimitedFrom(inputStream, C4919x.a());
        }

        @Override // 
        /* JADX INFO: renamed from: mergeFrom */
        public BuilderType mo542mergeFrom(byte[] bArr, int i10, int i11, C4919x c4919x) throws L {
            try {
                AbstractC4892i.a aVarH = AbstractC4892i.h(bArr, i10, i11, false);
                mergeFrom((AbstractC4892i) aVarH, c4919x);
                aVarH.a(0);
                return this;
            } catch (L e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(getReadingExceptionMessage("byte array"), e11);
            }
        }

        @Override // 
        /* JADX INFO: renamed from: mergeFrom */
        public BuilderType mo545mergeFrom(AbstractC4892i abstractC4892i) throws IOException {
            return (BuilderType) mergeFrom(abstractC4892i, C4919x.a());
        }

        public BuilderType mergeFrom(AbstractC4890h abstractC4890h) throws L {
            try {
                AbstractC4892i abstractC4892iS = abstractC4890h.s();
                mo545mergeFrom(abstractC4892iS);
                abstractC4892iS.a(0);
                return this;
            } catch (L e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(getReadingExceptionMessage("ByteString"), e11);
            }
        }

        @Override // 
        /* JADX INFO: renamed from: mergeFrom */
        public BuilderType mo544mergeFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
            try {
                AbstractC4892i abstractC4892iS = abstractC4890h.s();
                mergeFrom(abstractC4892iS, c4919x);
                abstractC4892iS.a(0);
                return this;
            } catch (L e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(getReadingExceptionMessage("ByteString"), e11);
            }
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a
        public BuilderType mergeFrom(byte[] bArr) throws L {
            return (BuilderType) mo541mergeFrom(bArr, 0, bArr.length);
        }

        @Override // 
        /* JADX INFO: renamed from: mergeFrom */
        public BuilderType mo548mergeFrom(byte[] bArr, C4919x c4919x) throws L {
            return (BuilderType) mo542mergeFrom(bArr, 0, bArr.length, c4919x);
        }

        @Override // 
        /* JADX INFO: renamed from: mergeFrom */
        public BuilderType mo546mergeFrom(InputStream inputStream) throws IOException {
            AbstractC4892i abstractC4892iI = AbstractC4892i.i(inputStream);
            mo545mergeFrom(abstractC4892iI);
            abstractC4892iI.a(0);
            return this;
        }

        @Override // 
        /* JADX INFO: renamed from: mergeFrom */
        public BuilderType mo547mergeFrom(InputStream inputStream, C4919x c4919x) throws IOException {
            AbstractC4892i abstractC4892iI = AbstractC4892i.i(inputStream);
            mergeFrom(abstractC4892iI, c4919x);
            abstractC4892iI.a(0);
            return this;
        }

        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType m543mergeFrom(InterfaceC4889g0 interfaceC4889g0) {
            if (getDefaultInstanceForType().getClass().isInstance(interfaceC4889g0)) {
                return (BuilderType) internalMergeFrom((AbstractC4878b) interfaceC4889g0);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    @Deprecated
    public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
        a.addAll((Iterable) iterable, (List) collection);
    }

    public static void checkByteStringIsUtf8(AbstractC4890h abstractC4890h) throws IllegalArgumentException {
        if (!abstractC4890h.r()) {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    private String getSerializingExceptionMessage(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    public int getMemoizedSerializedSize() {
        throw new UnsupportedOperationException();
    }

    public int getSerializedSize(A0 a10) {
        int memoizedSerializedSize = getMemoizedSerializedSize();
        if (memoizedSerializedSize != -1) {
            return memoizedSerializedSize;
        }
        int iF = a10.f(this);
        setMemoizedSerializedSize(iF);
        return iF;
    }

    public K0 newUninitializedMessageException() {
        return new K0();
    }

    public void setMemoizedSerializedSize(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public byte[] toByteArray() {
        try {
            int serializedSize = getSerializedSize();
            byte[] bArr = new byte[serializedSize];
            Logger logger = AbstractC4896k.f55893b;
            AbstractC4896k.b bVar = new AbstractC4896k.b(bArr, serializedSize);
            writeTo(bVar);
            if (bVar.V() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException(getSerializingExceptionMessage("byte array"), e10);
        }
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public AbstractC4890h toByteString() {
        try {
            int serializedSize = getSerializedSize();
            AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
            byte[] bArr = new byte[serializedSize];
            Logger logger = AbstractC4896k.f55893b;
            AbstractC4896k.b bVar = new AbstractC4896k.b(bArr, serializedSize);
            writeTo(bVar);
            if (bVar.V() == 0) {
                return new AbstractC4890h.C0647h(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException(getSerializingExceptionMessage("ByteString"), e10);
        }
    }

    public void writeDelimitedTo(OutputStream outputStream) throws IOException {
        int serializedSize = getSerializedSize();
        int iS = AbstractC4896k.s(serializedSize) + serializedSize;
        if (iS > 4096) {
            iS = 4096;
        }
        AbstractC4896k.d dVar = new AbstractC4896k.d(outputStream, iS);
        dVar.S(serializedSize);
        writeTo(dVar);
        if (dVar.f55898f > 0) {
            dVar.a0();
        }
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        int serializedSize = getSerializedSize();
        Logger logger = AbstractC4896k.f55893b;
        if (serializedSize > 4096) {
            serializedSize = 4096;
        }
        AbstractC4896k.d dVar = new AbstractC4896k.d(outputStream, serializedSize);
        writeTo(dVar);
        if (dVar.f55898f > 0) {
            dVar.a0();
        }
    }

    public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
        a.addAll((Iterable) iterable, (List) list);
    }
}
