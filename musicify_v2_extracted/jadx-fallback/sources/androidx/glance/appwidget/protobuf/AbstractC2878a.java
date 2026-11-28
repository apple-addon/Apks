package androidx.glance.appwidget.protobuf;

import androidx.glance.appwidget.protobuf.AbstractC2878a;
import androidx.glance.appwidget.protobuf.AbstractC2878a.AbstractC0360a;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2878a<MessageType extends androidx.glance.appwidget.protobuf.AbstractC2878a<MessageType, BuilderType>, BuilderType extends androidx.glance.appwidget.protobuf.AbstractC2878a.AbstractC0360a<MessageType, BuilderType>> implements androidx.glance.appwidget.protobuf.S {
    protected int memoizedHashCode;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC0360a<MessageType extends androidx.glance.appwidget.protobuf.AbstractC2878a<MessageType, BuilderType>, BuilderType extends androidx.glance.appwidget.protobuf.AbstractC2878a.AbstractC0360a<MessageType, BuilderType>> implements androidx.glance.appwidget.protobuf.T, java.lang.Cloneable {
    }

    public AbstractC2878a() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.memoizedHashCode = r0
            return
    }

    public static <T> void c(java.lang.Iterable<T> r6, java.util.List<? super T> r7) {
            java.nio.charset.Charset r0 = androidx.glance.appwidget.protobuf.C2902z.f31389a
            boolean r0 = r6 instanceof androidx.glance.appwidget.protobuf.E
            java.lang.String r1 = " is null."
            java.lang.String r2 = "Element at index "
            if (r0 == 0) goto L6e
            androidx.glance.appwidget.protobuf.E r6 = (androidx.glance.appwidget.protobuf.E) r6
            java.util.List r6 = r6.h()
            r0 = r7
            androidx.glance.appwidget.protobuf.E r0 = (androidx.glance.appwidget.protobuf.E) r0
            int r7 = r7.size()
            java.util.Iterator r6 = r6.iterator()
        L1b:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto Ld2
            java.lang.Object r3 = r6.next()
            if (r3 != 0) goto L4f
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r2)
            int r2 = r0.size()
            int r2 = r2 - r7
            r6.append(r2)
            r6.append(r1)
            java.lang.String r6 = r6.toString()
            int r1 = r0.size()
            int r1 = r1 + (-1)
        L41:
            if (r1 < r7) goto L49
            r0.remove(r1)
            int r1 = r1 + (-1)
            goto L41
        L49:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException
            r7.<init>(r6)
            throw r7
        L4f:
            boolean r4 = r3 instanceof androidx.glance.appwidget.protobuf.AbstractC2886i
            if (r4 == 0) goto L59
            androidx.glance.appwidget.protobuf.i r3 = (androidx.glance.appwidget.protobuf.AbstractC2886i) r3
            r0.z()
            goto L1b
        L59:
            boolean r4 = r3 instanceof byte[]
            if (r4 == 0) goto L68
            byte[] r3 = (byte[]) r3
            int r4 = r3.length
            r5 = 0
            androidx.glance.appwidget.protobuf.AbstractC2886i.f(r3, r5, r4)
            r0.z()
            goto L1b
        L68:
            java.lang.String r3 = (java.lang.String) r3
            r0.add(r3)
            goto L1b
        L6e:
            boolean r0 = r6 instanceof androidx.glance.appwidget.protobuf.b0
            if (r0 == 0) goto L78
            java.util.Collection r6 = (java.util.Collection) r6
            r7.addAll(r6)
            return
        L78:
            boolean r0 = r7 instanceof java.util.ArrayList
            if (r0 == 0) goto L92
            boolean r0 = r6 instanceof java.util.Collection
            if (r0 == 0) goto L92
            r0 = r7
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r3 = r7.size()
            r4 = r6
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            int r4 = r4 + r3
            r0.ensureCapacity(r4)
        L92:
            int r0 = r7.size()
            java.util.Iterator r6 = r6.iterator()
        L9a:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto Ld2
            java.lang.Object r3 = r6.next()
            if (r3 != 0) goto Lce
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r2)
            int r2 = r7.size()
            int r2 = r2 - r0
            r6.append(r2)
            r6.append(r1)
            java.lang.String r6 = r6.toString()
            int r1 = r7.size()
            int r1 = r1 + (-1)
        Lc0:
            if (r1 < r0) goto Lc8
            r7.remove(r1)
            int r1 = r1 + (-1)
            goto Lc0
        Lc8:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException
            r7.<init>(r6)
            throw r7
        Lce:
            r7.add(r3)
            goto L9a
        Ld2:
            return
    }

    public int d() {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    public int e(androidx.glance.appwidget.protobuf.g0 r3) {
            r2 = this;
            int r0 = r2.d()
            r1 = -1
            if (r0 != r1) goto Lf
            int r3 = r3.i(r2)
            r2.g(r3)
            return r3
        Lf:
            return r0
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

    @Override // androidx.glance.appwidget.protobuf.S
    public final androidx.glance.appwidget.protobuf.AbstractC2886i.f toByteString() {
            r3 = this;
            r0 = r3
            androidx.glance.appwidget.protobuf.x r0 = (androidx.glance.appwidget.protobuf.AbstractC2900x) r0     // Catch: java.io.IOException -> L2d
            r1 = 0
            int r0 = r0.e(r1)     // Catch: java.io.IOException -> L2d
            androidx.glance.appwidget.protobuf.i$f r1 = androidx.glance.appwidget.protobuf.AbstractC2886i.f31288b     // Catch: java.io.IOException -> L2d
            byte[] r1 = new byte[r0]     // Catch: java.io.IOException -> L2d
            java.util.logging.Logger r2 = androidx.glance.appwidget.protobuf.AbstractC2889l.f31335b     // Catch: java.io.IOException -> L2d
            androidx.glance.appwidget.protobuf.l$b r2 = new androidx.glance.appwidget.protobuf.l$b     // Catch: java.io.IOException -> L2d
            r2.<init>(r1, r0)     // Catch: java.io.IOException -> L2d
            r0 = r3
            androidx.glance.appwidget.protobuf.x r0 = (androidx.glance.appwidget.protobuf.AbstractC2900x) r0     // Catch: java.io.IOException -> L2d
            r0.b(r2)     // Catch: java.io.IOException -> L2d
            int r0 = r2.D()     // Catch: java.io.IOException -> L2d
            if (r0 != 0) goto L25
            androidx.glance.appwidget.protobuf.i$f r0 = new androidx.glance.appwidget.protobuf.i$f     // Catch: java.io.IOException -> L2d
            r0.<init>(r1)     // Catch: java.io.IOException -> L2d
            return r0
        L25:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.io.IOException -> L2d
            java.lang.String r1 = "Did not write as much data as expected."
            r0.<init>(r1)     // Catch: java.io.IOException -> L2d
            throw r0     // Catch: java.io.IOException -> L2d
        L2d:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "ByteString"
            java.lang.String r3 = r3.f(r2)
            r1.<init>(r3, r0)
            throw r1
    }
}
