package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class ReverseUnsafeRaw extends org.bytedeco.javacpp.indexer.UnsafeRaw {
    public ReverseUnsafeRaw() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    public char getChar(long r1) {
            r0 = this;
            char r0 = super.getChar(r1)
            char r0 = java.lang.Character.reverseBytes(r0)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    public char getChar(byte[] r1, long r2) {
            r0 = this;
            char r0 = super.getChar(r1, r2)
            char r0 = java.lang.Character.reverseBytes(r0)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    public double getDouble(long r1) {
            r0 = this;
            long r0 = super.getLong(r1)
            long r0 = java.lang.Long.reverseBytes(r0)
            double r0 = java.lang.Double.longBitsToDouble(r0)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    public double getDouble(byte[] r1, long r2) {
            r0 = this;
            long r0 = super.getLong(r1, r2)
            long r0 = java.lang.Long.reverseBytes(r0)
            double r0 = java.lang.Double.longBitsToDouble(r0)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    public float getFloat(long r1) {
            r0 = this;
            int r0 = super.getInt(r1)
            int r0 = java.lang.Integer.reverseBytes(r0)
            float r0 = java.lang.Float.intBitsToFloat(r0)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    public float getFloat(byte[] r1, long r2) {
            r0 = this;
            int r0 = super.getInt(r1, r2)
            int r0 = java.lang.Integer.reverseBytes(r0)
            float r0 = java.lang.Float.intBitsToFloat(r0)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    public int getInt(long r1) {
            r0 = this;
            int r0 = super.getInt(r1)
            int r0 = java.lang.Integer.reverseBytes(r0)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    public int getInt(byte[] r1, long r2) {
            r0 = this;
            int r0 = super.getInt(r1, r2)
            int r0 = java.lang.Integer.reverseBytes(r0)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    public long getLong(long r1) {
            r0 = this;
            long r0 = super.getLong(r1)
            long r0 = java.lang.Long.reverseBytes(r0)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    public long getLong(byte[] r1, long r2) {
            r0 = this;
            long r0 = super.getLong(r1, r2)
            long r0 = java.lang.Long.reverseBytes(r0)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    public short getShort(long r1) {
            r0 = this;
            short r0 = super.getShort(r1)
            short r0 = java.lang.Short.reverseBytes(r0)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    public short getShort(byte[] r1, long r2) {
            r0 = this;
            short r0 = super.getShort(r1, r2)
            short r0 = java.lang.Short.reverseBytes(r0)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    public void putChar(long r1, char r3) {
            r0 = this;
            char r3 = java.lang.Character.reverseBytes(r3)
            super.putChar(r1, r3)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    public void putChar(byte[] r1, long r2, char r4) {
            r0 = this;
            char r4 = java.lang.Character.reverseBytes(r4)
            super.putChar(r1, r2, r4)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    public void putDouble(long r1, double r3) {
            r0 = this;
            long r3 = java.lang.Double.doubleToRawLongBits(r3)
            long r3 = java.lang.Long.reverseBytes(r3)
            double r3 = (double) r3
            super.putDouble(r1, r3)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    public void putDouble(byte[] r7, long r8, double r10) {
            r6 = this;
            long r10 = java.lang.Double.doubleToRawLongBits(r10)
            long r10 = java.lang.Long.reverseBytes(r10)
            double r4 = (double) r10
            r0 = r6
            r1 = r7
            r2 = r8
            super.putDouble(r1, r2, r4)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    public void putFloat(long r1, float r3) {
            r0 = this;
            int r3 = java.lang.Float.floatToRawIntBits(r3)
            int r3 = java.lang.Integer.reverseBytes(r3)
            float r3 = (float) r3
            super.putFloat(r1, r3)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    public void putFloat(byte[] r1, long r2, float r4) {
            r0 = this;
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            int r4 = java.lang.Integer.reverseBytes(r4)
            float r4 = (float) r4
            super.putFloat(r1, r2, r4)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    public void putInt(long r1, int r3) {
            r0 = this;
            int r3 = java.lang.Integer.reverseBytes(r3)
            super.putInt(r1, r3)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    public void putInt(byte[] r1, long r2, int r4) {
            r0 = this;
            int r4 = java.lang.Integer.reverseBytes(r4)
            super.putInt(r1, r2, r4)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    public void putLong(long r1, long r3) {
            r0 = this;
            long r3 = java.lang.Long.reverseBytes(r3)
            super.putLong(r1, r3)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    public void putLong(byte[] r1, long r2, long r4) {
            r0 = this;
            long r4 = java.lang.Long.reverseBytes(r4)
            super.putLong(r1, r2, r4)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    public void putShort(long r1, short r3) {
            r0 = this;
            short r3 = java.lang.Short.reverseBytes(r3)
            super.putShort(r1, r3)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    public void putShort(byte[] r1, long r2, short r4) {
            r0 = this;
            short r4 = java.lang.Short.reverseBytes(r4)
            super.putShort(r1, r2, r4)
            return
    }
}
