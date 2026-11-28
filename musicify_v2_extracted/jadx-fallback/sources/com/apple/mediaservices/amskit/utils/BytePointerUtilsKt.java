package com.apple.mediaservices.amskit.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002H\u0000\u001a\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0002H\u0000\u001a\u0012\u0010\u0004\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"stringOrEmpty", "", "Lorg/bytedeco/javacpp/BytePointer;", "stringOrNull", "withSizeToByteArray", "", "size", "", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BytePointerUtilsKt {
    public static final java.lang.String stringOrEmpty(org.bytedeco.javacpp.BytePointer r2) {
            java.lang.String r0 = ""
            if (r2 != 0) goto L5
            return r0
        L5:
            boolean r1 = r2.isNull()
            if (r1 == 0) goto Lc
            return r0
        Lc:
            java.lang.String r2 = r2.getString()
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
    }

    public static final java.lang.String stringOrNull(org.bytedeco.javacpp.BytePointer r2) {
            r0 = 0
            if (r2 != 0) goto L4
            return r0
        L4:
            boolean r1 = r2.isNull()
            if (r1 == 0) goto Lb
            return r0
        Lb:
            java.lang.String r2 = r2.getString()
            return r2
    }

    public static final byte[] withSizeToByteArray(org.bytedeco.javacpp.BytePointer r3, long r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 != 0) goto Lf
            r3 = 0
            byte[] r3 = new byte[r3]
            return r3
        Lf:
            org.bytedeco.javacpp.BytePointer r2 = r3.position(r0)
            r2.limit(r4)
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 > 0) goto L2a
            r0 = 2147483648(0x80000000, double:1.0609978955E-314)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 >= 0) goto L2a
            int r4 = (int) r4
            byte[] r4 = new byte[r4]
            r3.get(r4)
            return r4
        L2a:
            java.lang.String r3 = "Size must be between 0 and Int.MAX_VALUE, was "
            java.lang.String r3 = C3.J.b(r4, r3)
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }
}
