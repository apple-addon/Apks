package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
abstract class Raw {
    static final org.bytedeco.javacpp.indexer.Raw INSTANCE = null;

    static {
            boolean r0 = org.bytedeco.javacpp.indexer.UnsafeRaw.isAvailable()
            if (r0 == 0) goto Le
            org.bytedeco.javacpp.indexer.UnsafeRaw r0 = new org.bytedeco.javacpp.indexer.UnsafeRaw
            r0.<init>()
            org.bytedeco.javacpp.indexer.Raw.INSTANCE = r0
            return
        Le:
            r0 = 0
            org.bytedeco.javacpp.indexer.Raw.INSTANCE = r0
            return
    }

    public Raw() {
            r0 = this;
            r0.<init>()
            return
    }

    public static org.bytedeco.javacpp.indexer.Raw getInstance() {
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.Raw.INSTANCE
            return r0
    }

    public abstract boolean getBoolean(long r1);

    public abstract boolean getBoolean(byte[] r1, long r2);

    public abstract byte getByte(long r1);

    public abstract byte getByte(byte[] r1, long r2);

    public abstract char getChar(long r1);

    public abstract char getChar(byte[] r1, long r2);

    public abstract double getDouble(long r1);

    public abstract double getDouble(byte[] r1, long r2);

    public abstract float getFloat(long r1);

    public abstract float getFloat(byte[] r1, long r2);

    public abstract int getInt(long r1);

    public abstract int getInt(byte[] r1, long r2);

    public abstract long getLong(long r1);

    public abstract long getLong(byte[] r1, long r2);

    public abstract short getShort(long r1);

    public abstract short getShort(byte[] r1, long r2);

    public abstract void putBoolean(long r1, boolean r3);

    public abstract void putBoolean(byte[] r1, long r2, boolean r4);

    public abstract void putByte(long r1, byte r3);

    public abstract void putByte(byte[] r1, long r2, byte r4);

    public abstract void putChar(long r1, char r3);

    public abstract void putChar(byte[] r1, long r2, char r4);

    public abstract void putDouble(long r1, double r3);

    public abstract void putDouble(byte[] r1, long r2, double r4);

    public abstract void putFloat(long r1, float r3);

    public abstract void putFloat(byte[] r1, long r2, float r4);

    public abstract void putInt(long r1, int r3);

    public abstract void putInt(byte[] r1, long r2, int r4);

    public abstract void putLong(long r1, long r3);

    public abstract void putLong(byte[] r1, long r2, long r4);

    public abstract void putShort(long r1, short r3);

    public abstract void putShort(byte[] r1, long r2, short r4);
}
