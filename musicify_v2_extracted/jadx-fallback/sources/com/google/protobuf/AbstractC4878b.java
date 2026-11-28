package com.google.protobuf;

import com.google.protobuf.AbstractC4878b;
import com.google.protobuf.AbstractC4878b.a;

/* JADX INFO: renamed from: com.google.protobuf.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4878b<MessageType extends com.google.protobuf.AbstractC4878b<MessageType, BuilderType>, BuilderType extends com.google.protobuf.AbstractC4878b.a<MessageType, BuilderType>> implements com.google.protobuf.InterfaceC4889g0 {
    protected int memoizedHashCode;

    /* JADX INFO: renamed from: com.google.protobuf.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<MessageType extends com.google.protobuf.AbstractC4878b<MessageType, BuilderType>, BuilderType extends com.google.protobuf.AbstractC4878b.a<MessageType, BuilderType>> implements com.google.protobuf.InterfaceC4889g0.a {

        /* JADX INFO: renamed from: com.google.protobuf.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0646a extends java.io.FilterInputStream {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f55845a;

            public C0646a(int r1, java.io.InputStream r2) {
                    r0 = this;
                    r0.<init>(r2)
                    r0.f55845a = r1
                    return
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int available() throws java.io.IOException {
                    r1 = this;
                    int r0 = super.available()
                    int r1 = r1.f55845a
                    int r1 = java.lang.Math.min(r0, r1)
                    return r1
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int read() throws java.io.IOException {
                    r2 = this;
                    int r0 = r2.f55845a
                    if (r0 > 0) goto L6
                    r2 = -1
                    return r2
                L6:
                    int r0 = super.read()
                    if (r0 < 0) goto L12
                    int r1 = r2.f55845a
                    int r1 = r1 + (-1)
                    r2.f55845a = r1
                L12:
                    return r0
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int read(byte[] r2, int r3, int r4) throws java.io.IOException {
                    r1 = this;
                    int r0 = r1.f55845a
                    if (r0 > 0) goto L6
                    r1 = -1
                    return r1
                L6:
                    int r4 = java.lang.Math.min(r4, r0)
                    int r2 = super.read(r2, r3, r4)
                    if (r2 < 0) goto L15
                    int r3 = r1.f55845a
                    int r3 = r3 - r2
                    r1.f55845a = r3
                L15:
                    return r2
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final long skip(long r3) throws java.io.IOException {
                    r2 = this;
                    int r0 = r2.f55845a
                    long r0 = (long) r0
                    long r3 = java.lang.Math.min(r3, r0)
                    long r3 = super.skip(r3)
                    int r3 = (int) r3
                    if (r3 < 0) goto L13
                    int r4 = r2.f55845a
                    int r4 = r4 - r3
                    r2.f55845a = r4
                L13:
                    long r2 = (long) r3
                    return r2
            }
        }

        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        @java.lang.Deprecated
        public static <T> void addAll(java.lang.Iterable<T> r0, java.util.Collection<? super T> r1) {
                java.util.List r1 = (java.util.List) r1
                addAll(r0, r1)
                return
        }

        public static <T> void addAll(java.lang.Iterable<T> r3, java.util.List<? super T> r4) {
                java.nio.charset.Charset r0 = com.google.protobuf.K.f55772a
                r3.getClass()
                boolean r0 = r3 instanceof com.google.protobuf.Q
                if (r0 == 0) goto L63
                com.google.protobuf.Q r3 = (com.google.protobuf.Q) r3
                java.util.List r3 = r3.h()
                r0 = r4
                com.google.protobuf.Q r0 = (com.google.protobuf.Q) r0
                int r4 = r4.size()
                java.util.Iterator r3 = r3.iterator()
            L1a:
                boolean r1 = r3.hasNext()
                if (r1 == 0) goto L62
                java.lang.Object r1 = r3.next()
                if (r1 != 0) goto L52
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r1 = "Element at index "
                r3.<init>(r1)
                int r1 = r0.size()
                int r1 = r1 - r4
                r3.append(r1)
                java.lang.String r1 = " is null."
                r3.append(r1)
                java.lang.String r3 = r3.toString()
                int r1 = r0.size()
                int r1 = r1 + (-1)
            L44:
                if (r1 < r4) goto L4c
                r0.remove(r1)
                int r1 = r1 + (-1)
                goto L44
            L4c:
                java.lang.NullPointerException r4 = new java.lang.NullPointerException
                r4.<init>(r3)
                throw r4
            L52:
                boolean r2 = r1 instanceof com.google.protobuf.AbstractC4890h
                if (r2 == 0) goto L5c
                com.google.protobuf.h r1 = (com.google.protobuf.AbstractC4890h) r1
                r0.G(r1)
                goto L1a
            L5c:
                java.lang.String r1 = (java.lang.String) r1
                r0.add(r1)
                goto L1a
            L62:
                return
            L63:
                boolean r0 = r3 instanceof com.google.protobuf.InterfaceC4914t0
                if (r0 == 0) goto L6d
                java.util.Collection r3 = (java.util.Collection) r3
                r4.addAll(r3)
                return
            L6d:
                addAllCheckingNulls(r3, r4)
                return
        }

        private static <T> void addAllCheckingNulls(java.lang.Iterable<T> r3, java.util.List<? super T> r4) {
                boolean r0 = r4 instanceof java.util.ArrayList
                if (r0 == 0) goto L1a
                boolean r0 = r3 instanceof java.util.Collection
                if (r0 == 0) goto L1a
                r0 = r4
                java.util.ArrayList r0 = (java.util.ArrayList) r0
                int r1 = r4.size()
                r2 = r3
                java.util.Collection r2 = (java.util.Collection) r2
                int r2 = r2.size()
                int r2 = r2 + r1
                r0.ensureCapacity(r2)
            L1a:
                int r0 = r4.size()
                java.util.Iterator r3 = r3.iterator()
            L22:
                boolean r1 = r3.hasNext()
                if (r1 == 0) goto L5e
                java.lang.Object r1 = r3.next()
                if (r1 != 0) goto L5a
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r1 = "Element at index "
                r3.<init>(r1)
                int r1 = r4.size()
                int r1 = r1 - r0
                r3.append(r1)
                java.lang.String r1 = " is null."
                r3.append(r1)
                java.lang.String r3 = r3.toString()
                int r1 = r4.size()
                int r1 = r1 + (-1)
            L4c:
                if (r1 < r0) goto L54
                r4.remove(r1)
                int r1 = r1 + (-1)
                goto L4c
            L54:
                java.lang.NullPointerException r4 = new java.lang.NullPointerException
                r4.<init>(r3)
                throw r4
            L5a:
                r4.add(r1)
                goto L22
            L5e:
                return
        }

        private java.lang.String getReadingExceptionMessage(java.lang.String r3) {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Reading "
                r0.<init>(r1)
                java.lang.Class r2 = r2.getClass()
                java.lang.String r2 = r2.getName()
                r0.append(r2)
                java.lang.String r2 = " from a "
                r0.append(r2)
                r0.append(r3)
                java.lang.String r2 = " threw an IOException (should never happen)."
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }

        public static com.google.protobuf.K0 newUninitializedMessageException(com.google.protobuf.InterfaceC4889g0 r0) {
                com.google.protobuf.K0 r0 = new com.google.protobuf.K0
                r0.<init>()
                return r0
        }

        public abstract BuilderType clone();

        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.google.protobuf.b$a r0 = r0.clone()
                return r0
        }

        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.google.protobuf.b$a r0 = r0.clone()
                return r0
        }

        public abstract BuilderType internalMergeFrom(MessageType r1);

        public boolean mergeDelimitedFrom(java.io.InputStream r2) throws java.io.IOException {
                r1 = this;
                com.google.protobuf.x r0 = com.google.protobuf.C4919x.a()
                boolean r1 = r1.mergeDelimitedFrom(r2, r0)
                return r1
        }

        public boolean mergeDelimitedFrom(java.io.InputStream r3, com.google.protobuf.C4919x r4) throws java.io.IOException {
                r2 = this;
                int r0 = r3.read()
                r1 = -1
                if (r0 != r1) goto L9
                r2 = 0
                return r2
            L9:
                int r0 = com.google.protobuf.AbstractC4892i.y(r0, r3)
                com.google.protobuf.b$a$a r1 = new com.google.protobuf.b$a$a
                r1.<init>(r0, r3)
                r2.mergeFrom(r1, r4)
                r2 = 1
                return r2
        }

        public BuilderType mergeFrom(com.google.protobuf.InterfaceC4889g0 r2) {
                r1 = this;
                com.google.protobuf.g0 r0 = r1.getDefaultInstanceForType()
                java.lang.Class r0 = r0.getClass()
                boolean r0 = r0.isInstance(r2)
                if (r0 == 0) goto L15
                com.google.protobuf.b r2 = (com.google.protobuf.AbstractC4878b) r2
                com.google.protobuf.b$a r1 = r1.internalMergeFrom(r2)
                return r1
            L15:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "mergeFrom(MessageLite) can only merge messages of the same type."
                r1.<init>(r2)
                throw r1
        }

        public BuilderType mergeFrom(com.google.protobuf.AbstractC4890h r3) throws com.google.protobuf.L {
                r2 = this;
                com.google.protobuf.i r3 = r3.s()     // Catch: java.io.IOException -> Lc com.google.protobuf.L -> L19
                r2.mergeFrom(r3)     // Catch: java.io.IOException -> Lc com.google.protobuf.L -> L19
                r0 = 0
                r3.a(r0)     // Catch: java.io.IOException -> Lc com.google.protobuf.L -> L19
                return r2
            Lc:
                r3 = move-exception
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                java.lang.String r1 = "ByteString"
                java.lang.String r2 = r2.getReadingExceptionMessage(r1)
                r0.<init>(r2, r3)
                throw r0
            L19:
                r2 = move-exception
                throw r2
        }

        public BuilderType mergeFrom(com.google.protobuf.AbstractC4890h r2, com.google.protobuf.C4919x r3) throws com.google.protobuf.L {
                r1 = this;
                com.google.protobuf.i r2 = r2.s()     // Catch: java.io.IOException -> Lc com.google.protobuf.L -> L19
                r1.mergeFrom(r2, r3)     // Catch: java.io.IOException -> Lc com.google.protobuf.L -> L19
                r3 = 0
                r2.a(r3)     // Catch: java.io.IOException -> Lc com.google.protobuf.L -> L19
                return r1
            Lc:
                r2 = move-exception
                java.lang.RuntimeException r3 = new java.lang.RuntimeException
                java.lang.String r0 = "ByteString"
                java.lang.String r1 = r1.getReadingExceptionMessage(r0)
                r3.<init>(r1, r2)
                throw r3
            L19:
                r1 = move-exception
                throw r1
        }

        public BuilderType mergeFrom(com.google.protobuf.AbstractC4892i r2) throws java.io.IOException {
                r1 = this;
                com.google.protobuf.x r0 = com.google.protobuf.C4919x.a()
                com.google.protobuf.b$a r1 = r1.mergeFrom(r2, r0)
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a
        public abstract BuilderType mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException;

        public BuilderType mergeFrom(java.io.InputStream r2) throws java.io.IOException {
                r1 = this;
                com.google.protobuf.i r2 = com.google.protobuf.AbstractC4892i.i(r2)
                r1.mergeFrom(r2)
                r0 = 0
                r2.a(r0)
                return r1
        }

        public BuilderType mergeFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.google.protobuf.i r1 = com.google.protobuf.AbstractC4892i.i(r1)
                r0.mergeFrom(r1, r2)
                r2 = 0
                r1.a(r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a
        public BuilderType mergeFrom(byte[] r3) throws com.google.protobuf.L {
                r2 = this;
                int r0 = r3.length
                r1 = 0
                com.google.protobuf.b$a r2 = r2.mergeFrom(r3, r1, r0)
                return r2
        }

        public BuilderType mergeFrom(byte[] r2, int r3, int r4) throws com.google.protobuf.L {
                r1 = this;
                r0 = 0
                com.google.protobuf.i$a r2 = com.google.protobuf.AbstractC4892i.h(r2, r3, r4, r0)     // Catch: java.io.IOException -> Lc com.google.protobuf.L -> Le
                r1.mergeFrom(r2)     // Catch: java.io.IOException -> Lc com.google.protobuf.L -> Le
                r2.a(r0)     // Catch: java.io.IOException -> Lc com.google.protobuf.L -> Le
                return r1
            Lc:
                r2 = move-exception
                goto L10
            Le:
                r1 = move-exception
                goto L1c
            L10:
                java.lang.RuntimeException r3 = new java.lang.RuntimeException
                java.lang.String r4 = "byte array"
                java.lang.String r1 = r1.getReadingExceptionMessage(r4)
                r3.<init>(r1, r2)
                throw r3
            L1c:
                throw r1
        }

        public BuilderType mergeFrom(byte[] r2, int r3, int r4, com.google.protobuf.C4919x r5) throws com.google.protobuf.L {
                r1 = this;
                r0 = 0
                com.google.protobuf.i$a r2 = com.google.protobuf.AbstractC4892i.h(r2, r3, r4, r0)     // Catch: java.io.IOException -> Lc com.google.protobuf.L -> Le
                r1.mergeFrom(r2, r5)     // Catch: java.io.IOException -> Lc com.google.protobuf.L -> Le
                r2.a(r0)     // Catch: java.io.IOException -> Lc com.google.protobuf.L -> Le
                return r1
            Lc:
                r2 = move-exception
                goto L10
            Le:
                r1 = move-exception
                goto L1c
            L10:
                java.lang.RuntimeException r3 = new java.lang.RuntimeException
                java.lang.String r4 = "byte array"
                java.lang.String r1 = r1.getReadingExceptionMessage(r4)
                r3.<init>(r1, r2)
                throw r3
            L1c:
                throw r1
        }

        public BuilderType mergeFrom(byte[] r3, com.google.protobuf.C4919x r4) throws com.google.protobuf.L {
                r2 = this;
                int r0 = r3.length
                r1 = 0
                com.google.protobuf.b$a r2 = r2.mergeFrom(r3, r1, r0, r4)
                return r2
        }

        /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a m543mergeFrom(com.google.protobuf.InterfaceC4889g0 r1) {
                r0 = this;
                com.google.protobuf.b$a r0 = r0.mergeFrom(r1)
                return r0
        }

        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.b$a r0 = r0.mergeFrom(r1)
                return r0
        }

        /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo544mergeFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.b$a r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo545mergeFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
                r0 = this;
                com.google.protobuf.b$a r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.google.protobuf.b$a r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo546mergeFrom(java.io.InputStream r1) throws java.io.IOException {
                r0 = this;
                com.google.protobuf.b$a r0 = r0.mergeFrom(r1)
                return r0
        }

        /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo547mergeFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.google.protobuf.b$a r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(byte[] r1) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.b$a r0 = r0.mergeFrom(r1)
                return r0
        }

        /* JADX INFO: renamed from: mergeFrom */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo541mergeFrom(byte[] r1, int r2, int r3) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.b$a r0 = r0.mergeFrom(r1, r2, r3)
                return r0
        }

        /* JADX INFO: renamed from: mergeFrom */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo542mergeFrom(byte[] r1, int r2, int r3, com.google.protobuf.C4919x r4) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.b$a r0 = r0.mergeFrom(r1, r2, r3, r4)
                return r0
        }

        /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo548mergeFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.b$a r0 = r0.mergeFrom(r1, r2)
                return r0
        }
    }

    public AbstractC4878b() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.memoizedHashCode = r0
            return
    }

    @java.lang.Deprecated
    public static <T> void addAll(java.lang.Iterable<T> r0, java.util.Collection<? super T> r1) {
            java.util.List r1 = (java.util.List) r1
            com.google.protobuf.AbstractC4878b.a.addAll(r0, r1)
            return
    }

    public static <T> void addAll(java.lang.Iterable<T> r0, java.util.List<? super T> r1) {
            com.google.protobuf.AbstractC4878b.a.addAll(r0, r1)
            return
    }

    public static void checkByteStringIsUtf8(com.google.protobuf.AbstractC4890h r1) throws java.lang.IllegalArgumentException {
            boolean r1 = r1.r()
            if (r1 == 0) goto L7
            return
        L7:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Byte string is not UTF-8."
            r1.<init>(r0)
            throw r1
    }

    private java.lang.String getSerializingExceptionMessage(java.lang.String r3) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Serializing "
            r0.<init>(r1)
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getName()
            r0.append(r2)
            java.lang.String r2 = " to a "
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = " threw an IOException (should never happen)."
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public int getMemoizedSerializedSize() {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    public int getSerializedSize(com.google.protobuf.A0 r3) {
            r2 = this;
            int r0 = r2.getMemoizedSerializedSize()
            r1 = -1
            if (r0 != r1) goto Lf
            int r3 = r3.f(r2)
            r2.setMemoizedSerializedSize(r3)
            return r3
        Lf:
            return r0
    }

    public com.google.protobuf.K0 newUninitializedMessageException() {
            r0 = this;
            com.google.protobuf.K0 r0 = new com.google.protobuf.K0
            r0.<init>()
            return r0
    }

    public void setMemoizedSerializedSize(int r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public byte[] toByteArray() {
            r3 = this;
            int r0 = r3.getSerializedSize()     // Catch: java.io.IOException -> L1f
            byte[] r1 = new byte[r0]     // Catch: java.io.IOException -> L1f
            java.util.logging.Logger r2 = com.google.protobuf.AbstractC4896k.f55893b     // Catch: java.io.IOException -> L1f
            com.google.protobuf.k$b r2 = new com.google.protobuf.k$b     // Catch: java.io.IOException -> L1f
            r2.<init>(r1, r0)     // Catch: java.io.IOException -> L1f
            r3.writeTo(r2)     // Catch: java.io.IOException -> L1f
            int r0 = r2.V()     // Catch: java.io.IOException -> L1f
            if (r0 != 0) goto L17
            return r1
        L17:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.io.IOException -> L1f
            java.lang.String r1 = "Did not write as much data as expected."
            r0.<init>(r1)     // Catch: java.io.IOException -> L1f
            throw r0     // Catch: java.io.IOException -> L1f
        L1f:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "byte array"
            java.lang.String r3 = r3.getSerializingExceptionMessage(r2)
            r1.<init>(r3, r0)
            throw r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.AbstractC4890h toByteString() {
            r3 = this;
            int r0 = r3.getSerializedSize()     // Catch: java.io.IOException -> L26
            com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.f55854b     // Catch: java.io.IOException -> L26
            byte[] r1 = new byte[r0]     // Catch: java.io.IOException -> L26
            java.util.logging.Logger r2 = com.google.protobuf.AbstractC4896k.f55893b     // Catch: java.io.IOException -> L26
            com.google.protobuf.k$b r2 = new com.google.protobuf.k$b     // Catch: java.io.IOException -> L26
            r2.<init>(r1, r0)     // Catch: java.io.IOException -> L26
            r3.writeTo(r2)     // Catch: java.io.IOException -> L26
            int r0 = r2.V()     // Catch: java.io.IOException -> L26
            if (r0 != 0) goto L1e
            com.google.protobuf.h$h r0 = new com.google.protobuf.h$h     // Catch: java.io.IOException -> L26
            r0.<init>(r1)     // Catch: java.io.IOException -> L26
            return r0
        L1e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.io.IOException -> L26
            java.lang.String r1 = "Did not write as much data as expected."
            r0.<init>(r1)     // Catch: java.io.IOException -> L26
            throw r0     // Catch: java.io.IOException -> L26
        L26:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "ByteString"
            java.lang.String r3 = r3.getSerializingExceptionMessage(r2)
            r1.<init>(r3, r0)
            throw r1
    }

    public void writeDelimitedTo(java.io.OutputStream r4) throws java.io.IOException {
            r3 = this;
            int r0 = r3.getSerializedSize()
            int r1 = com.google.protobuf.AbstractC4896k.s(r0)
            int r1 = r1 + r0
            r2 = 4096(0x1000, float:5.74E-42)
            if (r1 <= r2) goto Le
            r1 = r2
        Le:
            com.google.protobuf.k$d r2 = new com.google.protobuf.k$d
            r2.<init>(r4, r1)
            r2.S(r0)
            r3.writeTo(r2)
            int r3 = r2.f55898f
            if (r3 <= 0) goto L20
            r2.a0()
        L20:
            return
    }

    public void writeTo(java.io.OutputStream r3) throws java.io.IOException {
            r2 = this;
            int r0 = r2.getSerializedSize()
            java.util.logging.Logger r1 = com.google.protobuf.AbstractC4896k.f55893b
            r1 = 4096(0x1000, float:5.74E-42)
            if (r0 <= r1) goto Lb
            r0 = r1
        Lb:
            com.google.protobuf.k$d r1 = new com.google.protobuf.k$d
            r1.<init>(r3, r0)
            r2.writeTo(r1)
            int r2 = r1.f55898f
            if (r2 <= 0) goto L1a
            r1.a0()
        L1a:
            return
    }
}
