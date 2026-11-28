package com.google.protobuf;

import com.google.protobuf.AbstractC17977b;
import com.google.protobuf.AbstractC17977b.a;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.protobuf.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17977b<MessageType extends AbstractC17977b<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements InterfaceC17988g0 {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: com.google.protobuf.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<MessageType extends AbstractC17977b<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements InterfaceC17988g0.a {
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

        public static C17950K0 newUninitializedMessageException(InterfaceC17988g0 interfaceC17988g0) {
            return new C17950K0();
        }

        @Override // 
        /* JADX INFO: renamed from: clone */
        public abstract BuilderType mo32334clone();

        public abstract BuilderType internalMergeFrom(MessageType messagetype);

        public boolean mergeDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            int i10 = inputStream.read();
            if (i10 == -1) {
                return false;
            }
            mo32850mergeFrom((InputStream) new C26203a(AbstractC17991i.m23455y(i10, inputStream), inputStream), c18021x);
            return true;
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a
        public abstract BuilderType mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException;

        @Override // 
        /* JADX INFO: renamed from: mergeFrom */
        public BuilderType mo32844mergeFrom(byte[] bArr, int i10, int i11) throws C17951L {
            try {
                AbstractC17991i.a aVarM23453h = AbstractC17991i.m23453h(bArr, i10, i11, false);
                mo32848mergeFrom((AbstractC17991i) aVarM23453h);
                aVarM23453h.mo23465a(0);
                return this;
            } catch (C17951L e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(getReadingExceptionMessage("byte array"), e11);
            }
        }

        public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
            Charset charset = C17949K.f57250a;
            iterable.getClass();
            if (!(iterable instanceof InterfaceC17961Q)) {
                if (iterable instanceof InterfaceC18014t0) {
                    list.addAll((Collection) iterable);
                    return;
                } else {
                    addAllCheckingNulls(iterable, list);
                    return;
                }
            }
            List<?> listMo23337h = ((InterfaceC17961Q) iterable).mo23337h();
            InterfaceC17961Q interfaceC17961Q = (InterfaceC17961Q) list;
            int size = list.size();
            for (Object obj : listMo23337h) {
                if (obj == null) {
                    String str = "Element at index " + (interfaceC17961Q.size() - size) + " is null.";
                    for (int size2 = interfaceC17961Q.size() - 1; size2 >= size; size2--) {
                        interfaceC17961Q.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof AbstractC17989h) {
                    interfaceC17961Q.mo23336G((AbstractC17989h) obj);
                } else {
                    interfaceC17961Q.add((String) obj);
                }
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26203a extends FilterInputStream {

            /* JADX INFO: renamed from: a */
            public int f57323a;

            public C26203a(int i10, InputStream inputStream) {
                super(inputStream);
                this.f57323a = i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int available() throws IOException {
                return Math.min(super.available(), this.f57323a);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int read() throws IOException {
                if (this.f57323a <= 0) {
                    return -1;
                }
                int i10 = super.read();
                if (i10 >= 0) {
                    this.f57323a--;
                }
                return i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final long skip(long j10) throws IOException {
                int iSkip = (int) super.skip(Math.min(j10, this.f57323a));
                if (iSkip >= 0) {
                    this.f57323a -= iSkip;
                }
                return iSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int read(byte[] bArr, int i10, int i11) throws IOException {
                int i12 = this.f57323a;
                if (i12 <= 0) {
                    return -1;
                }
                int i13 = super.read(bArr, i10, Math.min(i11, i12));
                if (i13 >= 0) {
                    this.f57323a -= i13;
                }
                return i13;
            }
        }

        public boolean mergeDelimitedFrom(InputStream inputStream) throws IOException {
            return mergeDelimitedFrom(inputStream, C18021x.m23992a());
        }

        @Override // 
        /* JADX INFO: renamed from: mergeFrom */
        public BuilderType mo32845mergeFrom(byte[] bArr, int i10, int i11, C18021x c18021x) throws C17951L {
            try {
                AbstractC17991i.a aVarM23453h = AbstractC17991i.m23453h(bArr, i10, i11, false);
                mergeFrom((AbstractC17991i) aVarM23453h, c18021x);
                aVarM23453h.mo23465a(0);
                return this;
            } catch (C17951L e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(getReadingExceptionMessage("byte array"), e11);
            }
        }

        @Override // 
        /* JADX INFO: renamed from: mergeFrom */
        public BuilderType mo32848mergeFrom(AbstractC17991i abstractC17991i) throws IOException {
            return (BuilderType) mergeFrom(abstractC17991i, C18021x.m23992a());
        }

        public BuilderType mergeFrom(AbstractC17989h abstractC17989h) throws C17951L {
            try {
                AbstractC17991i abstractC17991iMo23445s = abstractC17989h.mo23445s();
                mo32848mergeFrom(abstractC17991iMo23445s);
                abstractC17991iMo23445s.mo23465a(0);
                return this;
            } catch (C17951L e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(getReadingExceptionMessage("ByteString"), e11);
            }
        }

        @Override // 
        /* JADX INFO: renamed from: mergeFrom */
        public BuilderType mo32847mergeFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
            try {
                AbstractC17991i abstractC17991iMo23445s = abstractC17989h.mo23445s();
                mergeFrom(abstractC17991iMo23445s, c18021x);
                abstractC17991iMo23445s.mo23465a(0);
                return this;
            } catch (C17951L e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(getReadingExceptionMessage("ByteString"), e11);
            }
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a
        public BuilderType mergeFrom(byte[] bArr) throws C17951L {
            return (BuilderType) mo32844mergeFrom(bArr, 0, bArr.length);
        }

        @Override // 
        /* JADX INFO: renamed from: mergeFrom */
        public BuilderType mo32851mergeFrom(byte[] bArr, C18021x c18021x) throws C17951L {
            return (BuilderType) mo32845mergeFrom(bArr, 0, bArr.length, c18021x);
        }

        @Override // 
        /* JADX INFO: renamed from: mergeFrom */
        public BuilderType mo32849mergeFrom(InputStream inputStream) throws IOException {
            AbstractC17991i abstractC17991iM23454i = AbstractC17991i.m23454i(inputStream);
            mo32848mergeFrom(abstractC17991iM23454i);
            abstractC17991iM23454i.mo23465a(0);
            return this;
        }

        @Override // 
        /* JADX INFO: renamed from: mergeFrom */
        public BuilderType mo32850mergeFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            AbstractC17991i abstractC17991iM23454i = AbstractC17991i.m23454i(inputStream);
            mergeFrom(abstractC17991iM23454i, c18021x);
            abstractC17991iM23454i.mo23465a(0);
            return this;
        }

        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType m32846mergeFrom(InterfaceC17988g0 interfaceC17988g0) {
            if (getDefaultInstanceForType().getClass().isInstance(interfaceC17988g0)) {
                return (BuilderType) internalMergeFrom((AbstractC17977b) interfaceC17988g0);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    @Deprecated
    public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
        a.addAll((Iterable) iterable, (List) collection);
    }

    public static void checkByteStringIsUtf8(AbstractC17989h abstractC17989h) throws IllegalArgumentException {
        if (!abstractC17989h.mo23444r()) {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    private String getSerializingExceptionMessage(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    public int getMemoizedSerializedSize() {
        throw new UnsupportedOperationException();
    }

    public int getSerializedSize(InterfaceC17930A0 interfaceC17930A0) {
        int memoizedSerializedSize = getMemoizedSerializedSize();
        if (memoizedSerializedSize != -1) {
            return memoizedSerializedSize;
        }
        int iMo23090f = interfaceC17930A0.mo23090f(this);
        setMemoizedSerializedSize(iMo23090f);
        return iMo23090f;
    }

    public C17950K0 newUninitializedMessageException() {
        return new C17950K0();
    }

    public void setMemoizedSerializedSize(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.InterfaceC17988g0
    public byte[] toByteArray() {
        try {
            int serializedSize = getSerializedSize();
            byte[] bArr = new byte[serializedSize];
            Logger logger = AbstractC17995k.f57373b;
            AbstractC17995k.b bVar = new AbstractC17995k.b(bArr, serializedSize);
            writeTo(bVar);
            if (bVar.m23610V() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException(getSerializingExceptionMessage("byte array"), e10);
        }
    }

    @Override // com.google.protobuf.InterfaceC17988g0
    public AbstractC17989h toByteString() {
        try {
            int serializedSize = getSerializedSize();
            AbstractC17989h.h hVar = AbstractC17989h.f57332b;
            byte[] bArr = new byte[serializedSize];
            Logger logger = AbstractC17995k.f57373b;
            AbstractC17995k.b bVar = new AbstractC17995k.b(bArr, serializedSize);
            writeTo(bVar);
            if (bVar.m23610V() == 0) {
                return new AbstractC17989h.h(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException(getSerializingExceptionMessage("ByteString"), e10);
        }
    }

    public void writeDelimitedTo(OutputStream outputStream) throws IOException {
        int serializedSize = getSerializedSize();
        int iM23576s = AbstractC17995k.m23576s(serializedSize) + serializedSize;
        if (iM23576s > 4096) {
            iM23576s = 4096;
        }
        AbstractC17995k.d dVar = new AbstractC17995k.d(outputStream, iM23576s);
        dVar.mo23597S(serializedSize);
        writeTo(dVar);
        if (dVar.f57378f > 0) {
            dVar.m23612a0();
        }
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        int serializedSize = getSerializedSize();
        Logger logger = AbstractC17995k.f57373b;
        if (serializedSize > 4096) {
            serializedSize = 4096;
        }
        AbstractC17995k.d dVar = new AbstractC17995k.d(outputStream, serializedSize);
        writeTo(dVar);
        if (dVar.f57378f > 0) {
            dVar.m23612a0();
        }
    }

    public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
        a.addAll((Iterable) iterable, (List) list);
    }
}
