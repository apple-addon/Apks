package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4873y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.nio.charset.Charset f55538a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f55539b = null;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        int getNumber();
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<T extends com.google.crypto.tink.shaded.protobuf.C4873y.a> {
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        boolean a();
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d<E> extends java.util.List<E>, java.util.RandomAccess {
        void i();

        boolean j();

        com.google.crypto.tink.shaded.protobuf.C4873y.d<E> k(int r1);
    }

    static {
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            com.google.crypto.tink.shaded.protobuf.C4873y.f55538a = r0
            java.lang.String r0 = "ISO-8859-1"
            java.nio.charset.Charset.forName(r0)
            r0 = 0
            byte[] r1 = new byte[r0]
            com.google.crypto.tink.shaded.protobuf.C4873y.f55539b = r1
            java.nio.ByteBuffer.wrap(r1)
            com.google.crypto.tink.shaded.protobuf.i$a r2 = new com.google.crypto.tink.shaded.protobuf.i$a
            r2.<init>(r1, r0, r0, r0)
            r2.g(r0)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L1e
            return
        L1e:
            r0 = move-exception
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r0)
            throw r1
    }

    public static void a(java.lang.Object r0, java.lang.String r1) {
            if (r0 == 0) goto L3
            return
        L3:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r1)
            throw r0
    }

    public static int b(long r2) {
            r0 = 32
            long r0 = r2 >>> r0
            long r2 = r2 ^ r0
            int r2 = (int) r2
            return r2
    }

    public static com.google.crypto.tink.shaded.protobuf.AbstractC4871w c(java.lang.Object r1, java.lang.Object r2) {
            com.google.crypto.tink.shaded.protobuf.P r1 = (com.google.crypto.tink.shaded.protobuf.P) r1
            com.google.crypto.tink.shaded.protobuf.w$a r1 = r1.c()
            com.google.crypto.tink.shaded.protobuf.P r2 = (com.google.crypto.tink.shaded.protobuf.P) r2
            MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r0 = r1.f55533a
            java.lang.Class r0 = r0.getClass()
            boolean r0 = r0.isInstance(r2)
            if (r0 == 0) goto L25
            com.google.crypto.tink.shaded.protobuf.a r2 = (com.google.crypto.tink.shaded.protobuf.AbstractC4850a) r2
            com.google.crypto.tink.shaded.protobuf.w r2 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w) r2
            r1.h()
            MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r0 = r1.f55534b
            com.google.crypto.tink.shaded.protobuf.AbstractC4871w.a.j(r0, r2)
            com.google.crypto.tink.shaded.protobuf.w r1 = r1.g()
            return r1
        L25:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "mergeFrom(MessageLite) can only merge messages of the same type."
            r1.<init>(r2)
            throw r1
    }
}
