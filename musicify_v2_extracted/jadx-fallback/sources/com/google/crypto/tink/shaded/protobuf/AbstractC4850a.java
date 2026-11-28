package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractC4850a;
import com.google.crypto.tink.shaded.protobuf.AbstractC4850a.AbstractC0641a;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4850a<MessageType extends com.google.crypto.tink.shaded.protobuf.AbstractC4850a<MessageType, BuilderType>, BuilderType extends com.google.crypto.tink.shaded.protobuf.AbstractC4850a.AbstractC0641a<MessageType, BuilderType>> implements com.google.crypto.tink.shaded.protobuf.P {
    protected int memoizedHashCode;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC0641a<MessageType extends com.google.crypto.tink.shaded.protobuf.AbstractC4850a<MessageType, BuilderType>, BuilderType extends com.google.crypto.tink.shaded.protobuf.AbstractC4850a.AbstractC0641a<MessageType, BuilderType>> implements com.google.crypto.tink.shaded.protobuf.Q, java.lang.Cloneable {
    }

    public AbstractC4850a() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.memoizedHashCode = r0
            return
    }

    public int d() {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    public final java.lang.String f(java.lang.String r3) {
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

    public void g(int r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.P
    public final byte[] toByteArray() {
            r4 = this;
            r0 = r4
            com.google.crypto.tink.shaded.protobuf.w r0 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w) r0     // Catch: java.io.IOException -> L22
            int r1 = r0.getSerializedSize()     // Catch: java.io.IOException -> L22
            byte[] r2 = new byte[r1]     // Catch: java.io.IOException -> L22
            java.util.logging.Logger r3 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.f55484c     // Catch: java.io.IOException -> L22
            com.google.crypto.tink.shaded.protobuf.k$a r3 = new com.google.crypto.tink.shaded.protobuf.k$a     // Catch: java.io.IOException -> L22
            r3.<init>(r2, r1)     // Catch: java.io.IOException -> L22
            r0.b(r3)     // Catch: java.io.IOException -> L22
            int r0 = r3.v1()     // Catch: java.io.IOException -> L22
            if (r0 != 0) goto L1a
            return r2
        L1a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.io.IOException -> L22
            java.lang.String r1 = "Did not write as much data as expected."
            r0.<init>(r1)     // Catch: java.io.IOException -> L22
            throw r0     // Catch: java.io.IOException -> L22
        L22:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "byte array"
            java.lang.String r4 = r4.f(r2)
            r1.<init>(r4, r0)
            throw r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.P
    public final com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f toByteString() {
            r4 = this;
            r0 = r4
            com.google.crypto.tink.shaded.protobuf.w r0 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w) r0     // Catch: java.io.IOException -> L29
            int r1 = r0.getSerializedSize()     // Catch: java.io.IOException -> L29
            com.google.crypto.tink.shaded.protobuf.h$f r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f55442b     // Catch: java.io.IOException -> L29
            byte[] r2 = new byte[r1]     // Catch: java.io.IOException -> L29
            java.util.logging.Logger r3 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.f55484c     // Catch: java.io.IOException -> L29
            com.google.crypto.tink.shaded.protobuf.k$a r3 = new com.google.crypto.tink.shaded.protobuf.k$a     // Catch: java.io.IOException -> L29
            r3.<init>(r2, r1)     // Catch: java.io.IOException -> L29
            r0.b(r3)     // Catch: java.io.IOException -> L29
            int r0 = r3.v1()     // Catch: java.io.IOException -> L29
            if (r0 != 0) goto L21
            com.google.crypto.tink.shaded.protobuf.h$f r0 = new com.google.crypto.tink.shaded.protobuf.h$f     // Catch: java.io.IOException -> L29
            r0.<init>(r2)     // Catch: java.io.IOException -> L29
            return r0
        L21:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.io.IOException -> L29
            java.lang.String r1 = "Did not write as much data as expected."
            r0.<init>(r1)     // Catch: java.io.IOException -> L29
            throw r0     // Catch: java.io.IOException -> L29
        L29:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "ByteString"
            java.lang.String r4 = r4.f(r2)
            r1.<init>(r4, r0)
            throw r1
    }
}
