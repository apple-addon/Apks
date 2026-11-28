package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class UnsafeRaw extends org.bytedeco.javacpp.indexer.Raw {
    protected static final sun.misc.Unsafe UNSAFE = null;
    protected static final long arrayOffset = 0;

    static {
            r0 = 0
            java.lang.String r1 = "sun.misc.Unsafe"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r2 = "theUnsafe"
            java.lang.reflect.Field r2 = r1.getDeclaredField(r2)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r3 = "getByte"
            java.lang.Class r4 = java.lang.Long.TYPE     // Catch: java.lang.Throwable -> L6c
            java.lang.Class[] r5 = new java.lang.Class[]{r4}     // Catch: java.lang.Throwable -> L6c
            r1.getDeclaredMethod(r3, r5)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r3 = "getShort"
            java.lang.Class[] r5 = new java.lang.Class[]{r4}     // Catch: java.lang.Throwable -> L6c
            r1.getDeclaredMethod(r3, r5)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r3 = "getInt"
            java.lang.Class[] r5 = new java.lang.Class[]{r4}     // Catch: java.lang.Throwable -> L6c
            r1.getDeclaredMethod(r3, r5)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r3 = "getLong"
            java.lang.Class[] r5 = new java.lang.Class[]{r4}     // Catch: java.lang.Throwable -> L6c
            r1.getDeclaredMethod(r3, r5)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r3 = "getFloat"
            java.lang.Class[] r5 = new java.lang.Class[]{r4}     // Catch: java.lang.Throwable -> L6c
            r1.getDeclaredMethod(r3, r5)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r3 = "getDouble"
            java.lang.Class[] r5 = new java.lang.Class[]{r4}     // Catch: java.lang.Throwable -> L6c
            r1.getDeclaredMethod(r3, r5)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r3 = "getChar"
            java.lang.Class[] r4 = new java.lang.Class[]{r4}     // Catch: java.lang.Throwable -> L6c
            r1.getDeclaredMethod(r3, r4)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r3 = "arrayBaseOffset"
            java.lang.Class<java.lang.Class> r4 = java.lang.Class.class
            java.lang.Class[] r4 = new java.lang.Class[]{r4}     // Catch: java.lang.Throwable -> L6c
            r1.getDeclaredMethod(r3, r4)     // Catch: java.lang.Throwable -> L6c
            r1 = 1
            r2.setAccessible(r1)     // Catch: java.lang.Throwable -> L6c
            java.lang.Object r1 = r2.get(r0)     // Catch: java.lang.Throwable -> L6c
            sun.misc.Unsafe r1 = (sun.misc.Unsafe) r1     // Catch: java.lang.Throwable -> L6c
            java.lang.Class<byte[]> r2 = byte[].class
            int r0 = r1.arrayBaseOffset(r2)     // Catch: java.lang.Throwable -> L6c
            long r2 = (long) r0
            r0 = r1
            goto L6e
        L6c:
            r2 = 0
        L6e:
            org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE = r0
            org.bytedeco.javacpp.indexer.UnsafeRaw.arrayOffset = r2
            return
    }

    public UnsafeRaw() {
            r0 = this;
            r0.<init>()
            return
    }

    public static boolean isAvailable() {
            sun.misc.Unsafe r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public boolean getBoolean(long r1) {
            r0 = this;
            sun.misc.Unsafe r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            byte r0 = r0.getByte(r1)
            if (r0 == 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public boolean getBoolean(byte[] r3, long r4) {
            r2 = this;
            sun.misc.Unsafe r2 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            long r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.arrayOffset
            long r0 = r0 + r4
            boolean r2 = r2.getBoolean(r3, r0)
            return r2
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public byte getByte(long r1) {
            r0 = this;
            sun.misc.Unsafe r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            byte r0 = r0.getByte(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public byte getByte(byte[] r3, long r4) {
            r2 = this;
            sun.misc.Unsafe r2 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            long r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.arrayOffset
            long r0 = r0 + r4
            byte r2 = r2.getByte(r3, r0)
            return r2
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public char getChar(long r1) {
            r0 = this;
            sun.misc.Unsafe r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            char r0 = r0.getChar(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public char getChar(byte[] r3, long r4) {
            r2 = this;
            sun.misc.Unsafe r2 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            long r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.arrayOffset
            long r0 = r0 + r4
            char r2 = r2.getChar(r3, r0)
            return r2
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public double getDouble(long r1) {
            r0 = this;
            sun.misc.Unsafe r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            double r0 = r0.getDouble(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public double getDouble(byte[] r3, long r4) {
            r2 = this;
            sun.misc.Unsafe r2 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            long r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.arrayOffset
            long r0 = r0 + r4
            double r2 = r2.getDouble(r3, r0)
            return r2
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public float getFloat(long r1) {
            r0 = this;
            sun.misc.Unsafe r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            float r0 = r0.getFloat(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public float getFloat(byte[] r3, long r4) {
            r2 = this;
            sun.misc.Unsafe r2 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            long r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.arrayOffset
            long r0 = r0 + r4
            float r2 = r2.getFloat(r3, r0)
            return r2
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public int getInt(long r1) {
            r0 = this;
            sun.misc.Unsafe r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            int r0 = r0.getInt(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public int getInt(byte[] r3, long r4) {
            r2 = this;
            sun.misc.Unsafe r2 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            long r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.arrayOffset
            long r0 = r0 + r4
            int r2 = r2.getInt(r3, r0)
            return r2
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public long getLong(long r1) {
            r0 = this;
            sun.misc.Unsafe r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            long r0 = r0.getLong(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public long getLong(byte[] r3, long r4) {
            r2 = this;
            sun.misc.Unsafe r2 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            long r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.arrayOffset
            long r0 = r0 + r4
            long r2 = r2.getLong(r3, r0)
            return r2
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public short getShort(long r1) {
            r0 = this;
            sun.misc.Unsafe r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            short r0 = r0.getShort(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public short getShort(byte[] r3, long r4) {
            r2 = this;
            sun.misc.Unsafe r2 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            long r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.arrayOffset
            long r0 = r0 + r4
            short r2 = r2.getShort(r3, r0)
            return r2
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public void putBoolean(long r1, boolean r3) {
            r0 = this;
            sun.misc.Unsafe r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            r0.putByte(r1, r3)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public void putBoolean(byte[] r3, long r4, boolean r6) {
            r2 = this;
            sun.misc.Unsafe r2 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            long r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.arrayOffset
            long r0 = r0 + r4
            r2.putBoolean(r3, r0, r6)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public void putByte(long r1, byte r3) {
            r0 = this;
            sun.misc.Unsafe r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            r0.putByte(r1, r3)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public void putByte(byte[] r3, long r4, byte r6) {
            r2 = this;
            sun.misc.Unsafe r2 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            long r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.arrayOffset
            long r0 = r0 + r4
            r2.putByte(r3, r0, r6)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public void putChar(long r1, char r3) {
            r0 = this;
            sun.misc.Unsafe r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            r0.putChar(r1, r3)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public void putChar(byte[] r3, long r4, char r6) {
            r2 = this;
            sun.misc.Unsafe r2 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            long r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.arrayOffset
            long r0 = r0 + r4
            r2.putChar(r3, r0, r6)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public void putDouble(long r1, double r3) {
            r0 = this;
            sun.misc.Unsafe r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            r0.putDouble(r1, r3)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public void putDouble(byte[] r3, long r4, double r6) {
            r2 = this;
            sun.misc.Unsafe r2 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            long r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.arrayOffset
            long r4 = r4 + r0
            r2.putDouble(r3, r4, r6)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public void putFloat(long r1, float r3) {
            r0 = this;
            sun.misc.Unsafe r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            r0.putFloat(r1, r3)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public void putFloat(byte[] r3, long r4, float r6) {
            r2 = this;
            sun.misc.Unsafe r2 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            long r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.arrayOffset
            long r0 = r0 + r4
            r2.putFloat(r3, r0, r6)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public void putInt(long r1, int r3) {
            r0 = this;
            sun.misc.Unsafe r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            r0.putInt(r1, r3)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public void putInt(byte[] r3, long r4, int r6) {
            r2 = this;
            sun.misc.Unsafe r2 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            long r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.arrayOffset
            long r0 = r0 + r4
            r2.putInt(r3, r0, r6)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public void putLong(long r1, long r3) {
            r0 = this;
            sun.misc.Unsafe r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            r0.putLong(r1, r3)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public void putLong(byte[] r3, long r4, long r6) {
            r2 = this;
            sun.misc.Unsafe r2 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            long r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.arrayOffset
            long r4 = r4 + r0
            r2.putLong(r3, r4, r6)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public void putShort(long r1, short r3) {
            r0 = this;
            sun.misc.Unsafe r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            r0.putShort(r1, r3)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    public void putShort(byte[] r3, long r4, short r6) {
            r2 = this;
            sun.misc.Unsafe r2 = org.bytedeco.javacpp.indexer.UnsafeRaw.UNSAFE
            long r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.arrayOffset
            long r0 = r0 + r4
            r2.putShort(r3, r0, r6)
            return
    }
}
