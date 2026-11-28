package p304oe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends java.lang.RuntimeException {
        public a(java.lang.String r5, android.os.Parcel r6) {
                r4 = this;
                int r0 = r6.dataPosition()
                int r6 = r6.dataSize()
                java.lang.String r1 = java.lang.String.valueOf(r5)
                int r1 = r1.length()
                java.lang.String r2 = java.lang.String.valueOf(r0)
                int r2 = r2.length()
                java.lang.String r3 = java.lang.String.valueOf(r6)
                int r3 = r3.length()
                int r1 = r1 + 13
                int r1 = r1 + r2
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                int r1 = r1 + 6
                int r1 = r1 + r3
                r2.<init>(r1)
                java.lang.String r1 = " Parcel: pos="
                java.lang.String r3 = " size="
                J3.B.e(r2, r5, r1, r0, r3)
                r2.append(r6)
                java.lang.String r5 = r2.toString()
                r4.<init>(r5)
                return
        }
    }

    public static android.os.Bundle a(android.os.Parcel r2, int r3) {
            int r3 = t(r2, r3)
            int r0 = r2.dataPosition()
            if (r3 != 0) goto Lc
            r2 = 0
            return r2
        Lc:
            android.os.Bundle r1 = r2.readBundle()
            int r0 = r0 + r3
            r2.setDataPosition(r0)
            return r1
    }

    public static byte[] b(android.os.Parcel r2, int r3) {
            int r3 = t(r2, r3)
            int r0 = r2.dataPosition()
            if (r3 != 0) goto Lc
            r2 = 0
            return r2
        Lc:
            byte[] r1 = r2.createByteArray()
            int r0 = r0 + r3
            r2.setDataPosition(r0)
            return r1
    }

    public static int[] c(android.os.Parcel r2, int r3) {
            int r3 = t(r2, r3)
            int r0 = r2.dataPosition()
            if (r3 != 0) goto Lc
            r2 = 0
            return r2
        Lc:
            int[] r1 = r2.createIntArray()
            int r0 = r0 + r3
            r2.setDataPosition(r0)
            return r1
    }

    public static java.util.ArrayList<java.lang.Integer> d(android.os.Parcel r5, int r6) {
            int r6 = t(r5, r6)
            int r0 = r5.dataPosition()
            if (r6 != 0) goto Lc
            r5 = 0
            return r5
        Lc:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            int r2 = r5.readInt()
            r3 = 0
        L16:
            if (r3 >= r2) goto L26
            int r4 = r5.readInt()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r1.add(r4)
            int r3 = r3 + 1
            goto L16
        L26:
            int r0 = r0 + r6
            r5.setDataPosition(r0)
            return r1
    }

    public static long[] e(android.os.Parcel r2, int r3) {
            int r3 = t(r2, r3)
            int r0 = r2.dataPosition()
            if (r3 != 0) goto Lc
            r2 = 0
            return r2
        Lc:
            long[] r1 = r2.createLongArray()
            int r0 = r0 + r3
            r2.setDataPosition(r0)
            return r1
    }

    public static <T extends android.os.Parcelable> T f(android.os.Parcel r1, int r2, android.os.Parcelable.Creator<T> r3) {
            int r2 = t(r1, r2)
            int r0 = r1.dataPosition()
            if (r2 != 0) goto Lc
            r1 = 0
            return r1
        Lc:
            java.lang.Object r3 = r3.createFromParcel(r1)
            android.os.Parcelable r3 = (android.os.Parcelable) r3
            int r0 = r0 + r2
            r1.setDataPosition(r0)
            return r3
    }

    public static java.lang.String g(android.os.Parcel r2, int r3) {
            int r3 = t(r2, r3)
            int r0 = r2.dataPosition()
            if (r3 != 0) goto Lc
            r2 = 0
            return r2
        Lc:
            java.lang.String r1 = r2.readString()
            int r0 = r0 + r3
            r2.setDataPosition(r0)
            return r1
    }

    public static java.util.ArrayList<java.lang.String> h(android.os.Parcel r2, int r3) {
            int r3 = t(r2, r3)
            int r0 = r2.dataPosition()
            if (r3 != 0) goto Lc
            r2 = 0
            return r2
        Lc:
            java.util.ArrayList r1 = r2.createStringArrayList()
            int r0 = r0 + r3
            r2.setDataPosition(r0)
            return r1
    }

    public static <T> T[] i(android.os.Parcel r1, int r2, android.os.Parcelable.Creator<T> r3) {
            int r2 = t(r1, r2)
            int r0 = r1.dataPosition()
            if (r2 != 0) goto Lc
            r1 = 0
            return r1
        Lc:
            java.lang.Object[] r3 = r1.createTypedArray(r3)
            int r0 = r0 + r2
            r1.setDataPosition(r0)
            return r3
    }

    public static <T> java.util.ArrayList<T> j(android.os.Parcel r1, int r2, android.os.Parcelable.Creator<T> r3) {
            int r2 = t(r1, r2)
            int r0 = r1.dataPosition()
            if (r2 != 0) goto Lc
            r1 = 0
            return r1
        Lc:
            java.util.ArrayList r3 = r1.createTypedArrayList(r3)
            int r0 = r0 + r2
            r1.setDataPosition(r0)
            return r3
    }

    public static void k(android.os.Parcel r3, int r4) {
            int r0 = r3.dataPosition()
            if (r0 != r4) goto L7
            return
        L7:
            oe.b$a r0 = new oe.b$a
            java.lang.String r1 = java.lang.String.valueOf(r4)
            int r1 = r1.length()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r1 = r1 + 26
            r2.<init>(r1)
            java.lang.String r1 = "Overread allowed size end="
            java.lang.String r4 = C3.c0.a(r4, r1, r2)
            r0.<init>(r4, r3)
            throw r0
    }

    public static boolean l(android.os.Parcel r1, int r2) {
            r0 = 4
            w(r1, r2, r0)
            int r1 = r1.readInt()
            if (r1 == 0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    public static java.lang.Boolean m(android.os.Parcel r1, int r2) {
            int r2 = t(r1, r2)
            if (r2 != 0) goto L8
            r1 = 0
            return r1
        L8:
            r0 = 4
            x(r1, r2, r0)
            int r1 = r1.readInt()
            if (r1 == 0) goto L14
            r1 = 1
            goto L15
        L14:
            r1 = 0
        L15:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
    }

    public static double n(android.os.Parcel r1, int r2) {
            r0 = 8
            w(r1, r2, r0)
            double r1 = r1.readDouble()
            return r1
    }

    public static float o(android.os.Parcel r1, int r2) {
            r0 = 4
            w(r1, r2, r0)
            float r1 = r1.readFloat()
            return r1
    }

    public static android.os.IBinder p(android.os.Parcel r2, int r3) {
            int r3 = t(r2, r3)
            int r0 = r2.dataPosition()
            if (r3 != 0) goto Lc
            r2 = 0
            return r2
        Lc:
            android.os.IBinder r1 = r2.readStrongBinder()
            int r0 = r0 + r3
            r2.setDataPosition(r0)
            return r1
    }

    public static int q(android.os.Parcel r1, int r2) {
            r0 = 4
            w(r1, r2, r0)
            int r1 = r1.readInt()
            return r1
    }

    public static java.lang.Integer r(android.os.Parcel r1, int r2) {
            int r2 = t(r1, r2)
            if (r2 != 0) goto L8
            r1 = 0
            return r1
        L8:
            r0 = 4
            x(r1, r2, r0)
            int r1 = r1.readInt()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
    }

    public static long s(android.os.Parcel r1, int r2) {
            r0 = 8
            w(r1, r2, r0)
            long r1 = r1.readLong()
            return r1
    }

    public static int t(android.os.Parcel r2, int r3) {
            r0 = -65536(0xffffffffffff0000, float:NaN)
            r1 = r3 & r0
            if (r1 == r0) goto La
            int r2 = r3 >> 16
            char r2 = (char) r2
            return r2
        La:
            int r2 = r2.readInt()
            return r2
    }

    public static void u(android.os.Parcel r1, int r2) {
            int r2 = t(r1, r2)
            int r0 = r1.dataPosition()
            int r0 = r0 + r2
            r1.setDataPosition(r0)
            return
    }

    public static int v(android.os.Parcel r6) {
            int r0 = r6.readInt()
            int r1 = t(r6, r0)
            char r2 = (char) r0
            int r3 = r6.dataPosition()
            r4 = 20293(0x4f45, float:2.8437E-41)
            if (r2 != r4) goto L4d
            int r1 = r1 + r3
            if (r1 < r3) goto L1b
            int r0 = r6.dataSize()
            if (r1 > r0) goto L1b
            return r1
        L1b:
            oe.b$a r0 = new oe.b$a
            java.lang.String r2 = java.lang.String.valueOf(r3)
            int r2 = r2.length()
            java.lang.String r4 = java.lang.String.valueOf(r1)
            int r2 = r2 + 32
            int r4 = r4.length()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            int r2 = r2 + r4
            r5.<init>(r2)
            java.lang.String r2 = "Size read is invalid start="
            r5.append(r2)
            r5.append(r3)
            java.lang.String r2 = " end="
            r5.append(r2)
            r5.append(r1)
            java.lang.String r1 = r5.toString()
            r0.<init>(r1, r6)
            throw r0
        L4d:
            oe.b$a r1 = new oe.b$a
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r2 = "Expected object header. Got 0x"
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0, r6)
            throw r1
    }

    public static void w(android.os.Parcel r5, int r6, int r7) {
            int r6 = t(r5, r6)
            if (r6 != r7) goto L7
            return
        L7:
            oe.b$a r0 = new oe.b$a
            java.lang.String r1 = java.lang.Integer.toHexString(r6)
            java.lang.String r2 = java.lang.String.valueOf(r7)
            int r2 = r2.length()
            java.lang.String r3 = java.lang.String.valueOf(r6)
            int r2 = r2 + 19
            int r3 = r3.length()
            java.lang.String r4 = java.lang.String.valueOf(r1)
            int r2 = r2 + r3
            int r2 = r2 + 4
            int r3 = r4.length()
            int r3 = r3 + r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r3 = r3 + 1
            r2.<init>(r3)
            java.lang.String r3 = "Expected size "
            r2.append(r3)
            r2.append(r7)
            java.lang.String r7 = " got "
            r2.append(r7)
            r2.append(r6)
            java.lang.String r6 = " (0x"
            java.lang.String r7 = ")"
            java.lang.String r6 = F9.k.c(r2, r6, r1, r7)
            r0.<init>(r6, r5)
            throw r0
    }

    public static void x(android.os.Parcel r5, int r6, int r7) {
            if (r6 != r7) goto L3
            return
        L3:
            oe.b$a r0 = new oe.b$a
            java.lang.String r1 = java.lang.Integer.toHexString(r6)
            java.lang.String r2 = java.lang.String.valueOf(r7)
            int r2 = r2.length()
            java.lang.String r3 = java.lang.String.valueOf(r6)
            int r2 = r2 + 19
            int r3 = r3.length()
            java.lang.String r4 = java.lang.String.valueOf(r1)
            int r2 = r2 + r3
            int r2 = r2 + 4
            int r3 = r4.length()
            int r3 = r3 + r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r3 = r3 + 1
            r2.<init>(r3)
            java.lang.String r3 = "Expected size "
            r2.append(r3)
            r2.append(r7)
            java.lang.String r7 = " got "
            r2.append(r7)
            r2.append(r6)
            java.lang.String r6 = " (0x"
            java.lang.String r7 = ")"
            java.lang.String r6 = F9.k.c(r2, r6, r1, r7)
            r0.<init>(r6, r5)
            throw r0
    }
}
