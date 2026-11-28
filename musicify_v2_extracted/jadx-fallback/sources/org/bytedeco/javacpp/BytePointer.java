package org.bytedeco.javacpp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@org.bytedeco.javacpp.annotation.Properties(inherit = {org.bytedeco.javacpp.presets.javacpp.class})
public class BytePointer extends org.bytedeco.javacpp.Pointer {
    private static final org.bytedeco.javacpp.tools.Logger logger = null;

    static {
            java.lang.Class<org.bytedeco.javacpp.BytePointer> r0 = org.bytedeco.javacpp.BytePointer.class
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.tools.Logger.create(r0)
            org.bytedeco.javacpp.BytePointer.logger = r0
            org.bytedeco.javacpp.Loader.load()     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r0 = move-exception
            org.bytedeco.javacpp.tools.Logger r1 = org.bytedeco.javacpp.BytePointer.logger
            boolean r1 = r1.isDebugEnabled()
            if (r1 == 0) goto L28
            org.bytedeco.javacpp.tools.Logger r1 = org.bytedeco.javacpp.BytePointer.logger
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Could not load BytePointer: "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.debug(r0)
        L28:
            return
    }

    public BytePointer() {
            r0 = this;
            r0.<init>()
            return
    }

    public BytePointer(long r5) {
            r4 = this;
            r4.<init>()
            r4.allocateArray(r5)     // Catch: java.lang.OutOfMemoryError -> L1b java.lang.UnsatisfiedLinkError -> L4e
            r0 = 0
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 <= 0) goto L1d
            long r2 = r4.address     // Catch: java.lang.OutOfMemoryError -> L1b java.lang.UnsatisfiedLinkError -> L4e
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 == 0) goto L13
            goto L1d
        L13:
            java.lang.OutOfMemoryError r4 = new java.lang.OutOfMemoryError     // Catch: java.lang.OutOfMemoryError -> L1b java.lang.UnsatisfiedLinkError -> L4e
            java.lang.String r0 = "Native allocator returned address == 0"
            r4.<init>(r0)     // Catch: java.lang.OutOfMemoryError -> L1b java.lang.UnsatisfiedLinkError -> L4e
            throw r4     // Catch: java.lang.OutOfMemoryError -> L1b java.lang.UnsatisfiedLinkError -> L4e
        L1b:
            r4 = move-exception
            goto L1e
        L1d:
            return
        L1e:
            java.lang.OutOfMemoryError r0 = new java.lang.OutOfMemoryError
            java.lang.String r1 = "Cannot allocate new BytePointer("
            java.lang.String r2 = "): totalBytes = "
            java.lang.StringBuilder r5 = H.C1151a.g(r5, r1, r2)
            long r1 = org.bytedeco.javacpp.Pointer.totalBytes()
            java.lang.String r6 = org.bytedeco.javacpp.Pointer.formatBytes(r1)
            r5.append(r6)
            java.lang.String r6 = ", physicalBytes = "
            r5.append(r6)
            long r1 = org.bytedeco.javacpp.Pointer.physicalBytes()
            java.lang.String r6 = org.bytedeco.javacpp.Pointer.formatBytes(r1)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            r0.initCause(r4)
            throw r0
        L4e:
            r4 = move-exception
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r6 = "No native JavaCPP library in memory. (Has Loader.load() been called?)"
            r5.<init>(r6, r4)
            throw r5
    }

    public BytePointer(java.lang.String r3) {
            r2 = this;
            byte[] r0 = r3.getBytes()
            int r0 = r0.length
            int r0 = r0 + 1
            long r0 = (long) r0
            r2.<init>(r0)
            r2.putString(r3)
            return
    }

    public BytePointer(java.lang.String r3, java.lang.String r4) throws java.io.UnsupportedEncodingException {
            r2 = this;
            byte[] r0 = r3.getBytes(r4)
            int r0 = r0.length
            int r0 = r0 + 1
            long r0 = (long) r0
            r2.<init>(r0)
            r2.putString(r3, r4)
            return
    }

    public BytePointer(java.lang.String r3, java.nio.charset.Charset r4) {
            r2 = this;
            byte[] r0 = r3.getBytes(r4)
            int r0 = r0.length
            int r0 = r0 + 1
            long r0 = (long) r0
            r2.<init>(r0)
            r2.putString(r3, r4)
            return
    }

    public BytePointer(java.nio.ByteBuffer r5) {
            r4 = this;
            r4.<init>(r5)
            if (r5 == 0) goto L3c
            boolean r0 = r5.isDirect()
            if (r0 != 0) goto L3c
            boolean r0 = r5.hasArray()
            if (r0 == 0) goto L3c
            byte[] r0 = r5.array()
            int r1 = r0.length
            int r2 = r5.arrayOffset()
            int r1 = r1 - r2
            long r1 = (long) r1
            r4.allocateArray(r1)
            int r1 = r5.arrayOffset()
            int r2 = r0.length
            int r3 = r5.arrayOffset()
            int r2 = r2 - r3
            r4.put(r0, r1, r2)
            int r0 = r5.position()
            long r0 = (long) r0
            r4.position(r0)
            int r5 = r5.limit()
            long r0 = (long) r5
            r4.limit(r0)
        L3c:
            return
    }

    public BytePointer(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public BytePointer(byte... r3) {
            r2 = this;
            int r0 = r3.length
            long r0 = (long) r0
            r2.<init>(r0)
            r2.put(r3)
            return
    }

    private native void allocateArray(long r1);

    @org.bytedeco.javacpp.annotation.Cast({"char*"})
    public static native org.bytedeco.javacpp.BytePointer strcat(@org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r0, @org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r1);

    @org.bytedeco.javacpp.annotation.Cast({"char*"})
    public static native org.bytedeco.javacpp.BytePointer strchr(@org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r0, int r1);

    public static native int strcmp(@org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r0, @org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r1);

    public static native int strcoll(@org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r0, @org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r1);

    @org.bytedeco.javacpp.annotation.Cast({"char*"})
    public static native org.bytedeco.javacpp.BytePointer strcpy(@org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r0, @org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r1);

    @org.bytedeco.javacpp.annotation.Cast({"size_t"})
    public static native long strcspn(@org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r0, @org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r1);

    @org.bytedeco.javacpp.annotation.Cast({"char*"})
    public static native org.bytedeco.javacpp.BytePointer strerror(int r0);

    @org.bytedeco.javacpp.annotation.Cast({"size_t"})
    public static native long strlen(@org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r0);

    @org.bytedeco.javacpp.annotation.Cast({"char*"})
    public static native org.bytedeco.javacpp.BytePointer strncat(@org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r0, @org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r1, @org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r2);

    public static native int strncmp(@org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r0, @org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r1, @org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r2);

    @org.bytedeco.javacpp.annotation.Cast({"char*"})
    public static native org.bytedeco.javacpp.BytePointer strncpy(@org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r0, @org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r1, @org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r2);

    @org.bytedeco.javacpp.annotation.Cast({"char*"})
    public static native org.bytedeco.javacpp.BytePointer strpbrk(@org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r0, @org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r1);

    @org.bytedeco.javacpp.annotation.Cast({"char*"})
    public static native org.bytedeco.javacpp.BytePointer strrchr(@org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r0, int r1);

    @org.bytedeco.javacpp.annotation.Cast({"size_t"})
    public static native long strspn(@org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r0, @org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r1);

    @org.bytedeco.javacpp.annotation.Cast({"char*"})
    public static native org.bytedeco.javacpp.BytePointer strstr(@org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r0, @org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r1);

    @org.bytedeco.javacpp.annotation.Cast({"char*"})
    public static native org.bytedeco.javacpp.BytePointer strtok(@org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r0, @org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r1);

    @org.bytedeco.javacpp.annotation.Cast({"size_t"})
    public static native long strxfrm(@org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r0, @org.bytedeco.javacpp.annotation.Cast({"char*"}) org.bytedeco.javacpp.BytePointer r1, @org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r2);

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ java.nio.Buffer asBuffer() {
            r0 = this;
            java.nio.ByteBuffer r0 = r0.asBuffer()
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public final java.nio.ByteBuffer asBuffer() {
            r0 = this;
            java.nio.ByteBuffer r0 = r0.asByteBuffer()
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public org.bytedeco.javacpp.BytePointer capacity(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.capacity(r1)
            org.bytedeco.javacpp.BytePointer r0 = (org.bytedeco.javacpp.BytePointer) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer capacity(long r1) {
            r0 = this;
            org.bytedeco.javacpp.BytePointer r0 = r0.capacity(r1)
            return r0
    }

    public byte get() {
            r2 = this;
            r0 = 0
            byte r2 = r2.get(r0)
            return r2
    }

    public native byte get(long r1);

    public org.bytedeco.javacpp.BytePointer get(byte[] r3) {
            r2 = this;
            int r0 = r3.length
            r1 = 0
            org.bytedeco.javacpp.BytePointer r2 = r2.get(r3, r1, r0)
            return r2
    }

    public native org.bytedeco.javacpp.BytePointer get(byte[] r1, int r2, int r3);

    public boolean getBool() {
            r2 = this;
            r0 = 0
            boolean r2 = r2.getBool(r0)
            return r2
    }

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    @org.bytedeco.javacpp.annotation.ValueGetter
    public native boolean getBool(long r1);

    public char getChar() {
            r2 = this;
            r0 = 0
            char r2 = r2.getChar(r0)
            return r2
    }

    @org.bytedeco.javacpp.annotation.Cast({"short"})
    @org.bytedeco.javacpp.annotation.ValueGetter
    public native char getChar(long r1);

    public double getDouble() {
            r2 = this;
            r0 = 0
            double r0 = r2.getDouble(r0)
            return r0
    }

    @org.bytedeco.javacpp.annotation.Cast({"double"})
    @org.bytedeco.javacpp.annotation.ValueGetter
    public native double getDouble(long r1);

    public float getFloat() {
            r2 = this;
            r0 = 0
            float r2 = r2.getFloat(r0)
            return r2
    }

    @org.bytedeco.javacpp.annotation.Cast({"float"})
    @org.bytedeco.javacpp.annotation.ValueGetter
    public native float getFloat(long r1);

    public int getInt() {
            r2 = this;
            r0 = 0
            int r2 = r2.getInt(r0)
            return r2
    }

    @org.bytedeco.javacpp.annotation.Cast({"int"})
    @org.bytedeco.javacpp.annotation.ValueGetter
    public native int getInt(long r1);

    public long getLong() {
            r2 = this;
            r0 = 0
            long r0 = r2.getLong(r0)
            return r0
    }

    @org.bytedeco.javacpp.annotation.Cast({"long long"})
    @org.bytedeco.javacpp.annotation.ValueGetter
    public native long getLong(long r1);

    @Override // org.bytedeco.javacpp.Pointer
    public org.bytedeco.javacpp.BytePointer getPointer(long r2) {
            r1 = this;
            org.bytedeco.javacpp.BytePointer r0 = new org.bytedeco.javacpp.BytePointer
            r0.<init>(r1)
            org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
            org.bytedeco.javacpp.BytePointer r1 = (org.bytedeco.javacpp.BytePointer) r1
            return r1
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
            r0 = this;
            org.bytedeco.javacpp.BytePointer r0 = r0.getPointer(r1)
            return r0
    }

    public org.bytedeco.javacpp.Pointer getPointerValue() {
            r2 = this;
            r0 = 0
            org.bytedeco.javacpp.Pointer r2 = r2.getPointerValue(r0)
            return r2
    }

    @org.bytedeco.javacpp.annotation.Cast({"void*"})
    @org.bytedeco.javacpp.annotation.ValueGetter
    public native org.bytedeco.javacpp.Pointer getPointerValue(long r1);

    public short getShort() {
            r2 = this;
            r0 = 0
            short r2 = r2.getShort(r0)
            return r2
    }

    @org.bytedeco.javacpp.annotation.Cast({"short"})
    @org.bytedeco.javacpp.annotation.ValueGetter
    public native short getShort(long r1);

    public java.lang.String getString() {
            r1 = this;
            java.lang.String r0 = new java.lang.String
            byte[] r1 = r1.getStringBytes()
            r0.<init>(r1)
            return r0
    }

    public java.lang.String getString(java.lang.String r2) throws java.io.UnsupportedEncodingException {
            r1 = this;
            java.lang.String r0 = new java.lang.String
            byte[] r1 = r1.getStringBytes()
            r0.<init>(r1, r2)
            return r0
    }

    public java.lang.String getString(java.nio.charset.Charset r2) {
            r1 = this;
            java.lang.String r0 = new java.lang.String
            byte[] r1 = r1.getStringBytes()
            r0.<init>(r1, r2)
            return r0
    }

    public byte[] getStringBytes() {
            r4 = this;
            long r0 = r4.limit
            long r2 = r4.position
            long r0 = r0 - r2
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto Lf
            long r0 = strlen(r4)
        Lf:
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r0 = java.lang.Math.min(r0, r2)
            int r0 = (int) r0
            byte[] r0 = new byte[r0]
            r4.get(r0)
            return r0
    }

    public int getUnsigned() {
            r2 = this;
            r0 = 0
            int r2 = r2.getUnsigned(r0)
            return r2
    }

    public int getUnsigned(long r1) {
            r0 = this;
            byte r0 = r0.get(r1)
            r0 = r0 & 255(0xff, float:3.57E-43)
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public org.bytedeco.javacpp.BytePointer limit(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.limit(r1)
            org.bytedeco.javacpp.BytePointer r0 = (org.bytedeco.javacpp.BytePointer) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer limit(long r1) {
            r0 = this;
            org.bytedeco.javacpp.BytePointer r0 = r0.limit(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public org.bytedeco.javacpp.BytePointer position(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.position(r1)
            org.bytedeco.javacpp.BytePointer r0 = (org.bytedeco.javacpp.BytePointer) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
            r0 = this;
            org.bytedeco.javacpp.BytePointer r0 = r0.position(r1)
            return r0
    }

    public org.bytedeco.javacpp.BytePointer put(byte r3) {
            r2 = this;
            r0 = 0
            org.bytedeco.javacpp.BytePointer r2 = r2.put(r0, r3)
            return r2
    }

    public native org.bytedeco.javacpp.BytePointer put(long r1, byte r3);

    public org.bytedeco.javacpp.BytePointer put(byte... r3) {
            r2 = this;
            int r0 = r3.length
            r1 = 0
            org.bytedeco.javacpp.BytePointer r2 = r2.put(r3, r1, r0)
            return r2
    }

    public native org.bytedeco.javacpp.BytePointer put(byte[] r1, int r2, int r3);

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    @org.bytedeco.javacpp.annotation.ValueSetter
    public native org.bytedeco.javacpp.BytePointer putBool(long r1, boolean r3);

    public org.bytedeco.javacpp.BytePointer putBool(boolean r3) {
            r2 = this;
            r0 = 0
            org.bytedeco.javacpp.BytePointer r2 = r2.putBool(r0, r3)
            return r2
    }

    public org.bytedeco.javacpp.BytePointer putChar(char r3) {
            r2 = this;
            r0 = 0
            org.bytedeco.javacpp.BytePointer r2 = r2.putChar(r0, r3)
            return r2
    }

    @org.bytedeco.javacpp.annotation.Cast({"short"})
    @org.bytedeco.javacpp.annotation.ValueSetter
    public native org.bytedeco.javacpp.BytePointer putChar(long r1, char r3);

    public org.bytedeco.javacpp.BytePointer putDouble(double r3) {
            r2 = this;
            r0 = 0
            org.bytedeco.javacpp.BytePointer r2 = r2.putDouble(r0, r3)
            return r2
    }

    @org.bytedeco.javacpp.annotation.Cast({"double"})
    @org.bytedeco.javacpp.annotation.ValueSetter
    public native org.bytedeco.javacpp.BytePointer putDouble(long r1, double r3);

    public org.bytedeco.javacpp.BytePointer putFloat(float r3) {
            r2 = this;
            r0 = 0
            org.bytedeco.javacpp.BytePointer r2 = r2.putFloat(r0, r3)
            return r2
    }

    @org.bytedeco.javacpp.annotation.Cast({"float"})
    @org.bytedeco.javacpp.annotation.ValueSetter
    public native org.bytedeco.javacpp.BytePointer putFloat(long r1, float r3);

    public org.bytedeco.javacpp.BytePointer putInt(int r3) {
            r2 = this;
            r0 = 0
            org.bytedeco.javacpp.BytePointer r2 = r2.putInt(r0, r3)
            return r2
    }

    @org.bytedeco.javacpp.annotation.Cast({"int"})
    @org.bytedeco.javacpp.annotation.ValueSetter
    public native org.bytedeco.javacpp.BytePointer putInt(long r1, int r3);

    public org.bytedeco.javacpp.BytePointer putLong(long r3) {
            r2 = this;
            r0 = 0
            org.bytedeco.javacpp.BytePointer r2 = r2.putLong(r0, r3)
            return r2
    }

    @org.bytedeco.javacpp.annotation.Cast({"long long"})
    @org.bytedeco.javacpp.annotation.ValueSetter
    public native org.bytedeco.javacpp.BytePointer putLong(long r1, long r3);

    @org.bytedeco.javacpp.annotation.Cast({"void*"})
    @org.bytedeco.javacpp.annotation.ValueSetter
    public native org.bytedeco.javacpp.BytePointer putPointerValue(long r1, org.bytedeco.javacpp.Pointer r3);

    public org.bytedeco.javacpp.BytePointer putPointerValue(org.bytedeco.javacpp.Pointer r3) {
            r2 = this;
            r0 = 0
            org.bytedeco.javacpp.BytePointer r2 = r2.putPointerValue(r0, r3)
            return r2
    }

    @org.bytedeco.javacpp.annotation.Cast({"short"})
    @org.bytedeco.javacpp.annotation.ValueSetter
    public native org.bytedeco.javacpp.BytePointer putShort(long r1, short r3);

    public org.bytedeco.javacpp.BytePointer putShort(short r3) {
            r2 = this;
            r0 = 0
            org.bytedeco.javacpp.BytePointer r2 = r2.putShort(r0, r3)
            return r2
    }

    public org.bytedeco.javacpp.BytePointer putString(java.lang.String r4) {
            r3 = this;
            byte[] r4 = r4.getBytes()
            org.bytedeco.javacpp.BytePointer r3 = r3.put(r4)
            int r0 = r4.length
            long r0 = (long) r0
            r2 = 0
            org.bytedeco.javacpp.BytePointer r3 = r3.put(r0, r2)
            int r4 = r4.length
            long r0 = (long) r4
            org.bytedeco.javacpp.BytePointer r3 = r3.limit(r0)
            return r3
    }

    public org.bytedeco.javacpp.BytePointer putString(java.lang.String r3, java.lang.String r4) throws java.io.UnsupportedEncodingException {
            r2 = this;
            byte[] r3 = r3.getBytes(r4)
            org.bytedeco.javacpp.BytePointer r2 = r2.put(r3)
            int r4 = r3.length
            long r0 = (long) r4
            r4 = 0
            org.bytedeco.javacpp.BytePointer r2 = r2.put(r0, r4)
            int r3 = r3.length
            long r3 = (long) r3
            org.bytedeco.javacpp.BytePointer r2 = r2.limit(r3)
            return r2
    }

    public org.bytedeco.javacpp.BytePointer putString(java.lang.String r3, java.nio.charset.Charset r4) {
            r2 = this;
            byte[] r3 = r3.getBytes(r4)
            org.bytedeco.javacpp.BytePointer r2 = r2.put(r3)
            int r4 = r3.length
            long r0 = (long) r4
            r4 = 0
            org.bytedeco.javacpp.BytePointer r2 = r2.put(r0, r4)
            int r3 = r3.length
            long r3 = (long) r3
            org.bytedeco.javacpp.BytePointer r2 = r2.limit(r3)
            return r2
    }

    public org.bytedeco.javacpp.BytePointer putUnsigned(int r3) {
            r2 = this;
            r0 = 0
            org.bytedeco.javacpp.BytePointer r2 = r2.putUnsigned(r0, r3)
            return r2
    }

    public org.bytedeco.javacpp.BytePointer putUnsigned(long r1, int r3) {
            r0 = this;
            byte r3 = (byte) r3
            org.bytedeco.javacpp.BytePointer r0 = r0.put(r1, r3)
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public int sizeof() {
            r2 = this;
            java.lang.Class r0 = r2.getClass()
            java.lang.Class<org.bytedeco.javacpp.BytePointer> r1 = org.bytedeco.javacpp.BytePointer.class
            if (r0 != r1) goto La
            r2 = 1
            return r2
        La:
            int r2 = super.sizeof()
            return r2
    }
}
