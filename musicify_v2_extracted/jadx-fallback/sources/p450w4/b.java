package p450w4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static byte[] a(Uf.E r6, long r7) {
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r6.size()
            r0.<init>(r1)
            java.util.Iterator r6 = r6.iterator()
        Ld:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L3d
            java.lang.Object r1 = r6.next()
            B3.a r1 = (B3.a) r1
            android.os.Bundle r2 = r1.c()
            android.graphics.Bitmap r1 = r1.f837d
            if (r1 == 0) goto L39
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream
            r3.<init>()
            android.graphics.Bitmap$CompressFormat r4 = android.graphics.Bitmap.CompressFormat.PNG
            r5 = 0
            boolean r1 = r1.compress(r4, r5, r3)
            F3.m.y(r1)
            java.lang.String r1 = B3.a.f831x
            byte[] r3 = r3.toByteArray()
            r2.putByteArray(r1, r3)
        L39:
            r0.add(r2)
            goto Ld
        L3d:
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
            java.lang.String r1 = "c"
            r6.putParcelableArrayList(r1, r0)
            java.lang.String r0 = "d"
            r6.putLong(r0, r7)
            android.os.Parcel r7 = android.os.Parcel.obtain()
            r7.writeBundle(r6)
            byte[] r6 = r7.marshall()
            r7.recycle()
            return r6
    }
}
