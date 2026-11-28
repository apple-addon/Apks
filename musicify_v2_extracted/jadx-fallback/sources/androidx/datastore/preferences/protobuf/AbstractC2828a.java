package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC2828a;
import androidx.datastore.preferences.protobuf.AbstractC2828a.AbstractC0354a;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2828a<MessageType extends androidx.datastore.preferences.protobuf.AbstractC2828a<MessageType, BuilderType>, BuilderType extends androidx.datastore.preferences.protobuf.AbstractC2828a.AbstractC0354a<MessageType, BuilderType>> implements androidx.datastore.preferences.protobuf.Q {
    protected int memoizedHashCode;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC0354a<MessageType extends androidx.datastore.preferences.protobuf.AbstractC2828a<MessageType, BuilderType>, BuilderType extends androidx.datastore.preferences.protobuf.AbstractC2828a.AbstractC0354a<MessageType, BuilderType>> implements androidx.datastore.preferences.protobuf.S, java.lang.Cloneable {
    }

    public AbstractC2828a() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.memoizedHashCode = r0
            return
    }

    public int c() {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    public int d(androidx.datastore.preferences.protobuf.f0 r3) {
            r2 = this;
            int r0 = r2.c()
            r1 = -1
            if (r0 != r1) goto Lf
            int r3 = r3.e(r2)
            r2.e(r3)
            return r3
        Lf:
            return r0
    }

    public void e(int r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // androidx.datastore.preferences.protobuf.Q
    public final androidx.datastore.preferences.protobuf.AbstractC2835h.f toByteString() {
            r4 = this;
            r0 = r4
            androidx.datastore.preferences.protobuf.w r0 = (androidx.datastore.preferences.protobuf.AbstractC2849w) r0     // Catch: java.io.IOException -> L2e
            r1 = 0
            int r0 = r0.d(r1)     // Catch: java.io.IOException -> L2e
            androidx.datastore.preferences.protobuf.h$f r1 = androidx.datastore.preferences.protobuf.AbstractC2835h.f30667b     // Catch: java.io.IOException -> L2e
            byte[] r1 = new byte[r0]     // Catch: java.io.IOException -> L2e
            java.util.logging.Logger r2 = androidx.datastore.preferences.protobuf.AbstractC2838k.f30715b     // Catch: java.io.IOException -> L2e
            androidx.datastore.preferences.protobuf.k$b r2 = new androidx.datastore.preferences.protobuf.k$b     // Catch: java.io.IOException -> L2e
            r2.<init>(r1, r0)     // Catch: java.io.IOException -> L2e
            r0 = r4
            androidx.datastore.preferences.protobuf.w r0 = (androidx.datastore.preferences.protobuf.AbstractC2849w) r0     // Catch: java.io.IOException -> L2e
            r0.b(r2)     // Catch: java.io.IOException -> L2e
            int r0 = r2.f30722e     // Catch: java.io.IOException -> L2e
            int r2 = r2.f30723f     // Catch: java.io.IOException -> L2e
            int r0 = r0 - r2
            if (r0 != 0) goto L26
            androidx.datastore.preferences.protobuf.h$f r0 = new androidx.datastore.preferences.protobuf.h$f     // Catch: java.io.IOException -> L2e
            r0.<init>(r1)     // Catch: java.io.IOException -> L2e
            return r0
        L26:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.io.IOException -> L2e
            java.lang.String r1 = "Did not write as much data as expected."
            r0.<init>(r1)     // Catch: java.io.IOException -> L2e
            throw r0     // Catch: java.io.IOException -> L2e
        L2e:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Serializing "
            r2.<init>(r3)
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getName()
            r2.append(r4)
            java.lang.String r4 = " to a ByteString threw an IOException (should never happen)."
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            r1.<init>(r4, r0)
            throw r1
    }
}
