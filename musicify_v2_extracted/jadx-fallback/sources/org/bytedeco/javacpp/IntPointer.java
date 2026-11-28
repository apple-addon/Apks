package org.bytedeco.javacpp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@org.bytedeco.javacpp.annotation.Properties(inherit = {org.bytedeco.javacpp.presets.javacpp.class})
public class IntPointer extends org.bytedeco.javacpp.Pointer {
    private static final org.bytedeco.javacpp.tools.Logger logger = null;

    static {
            java.lang.Class<org.bytedeco.javacpp.IntPointer> r0 = org.bytedeco.javacpp.IntPointer.class
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.tools.Logger.create(r0)
            org.bytedeco.javacpp.IntPointer.logger = r0
            org.bytedeco.javacpp.Loader.load()     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r0 = move-exception
            org.bytedeco.javacpp.tools.Logger r1 = org.bytedeco.javacpp.IntPointer.logger
            boolean r1 = r1.isDebugEnabled()
            if (r1 == 0) goto L28
            org.bytedeco.javacpp.tools.Logger r1 = org.bytedeco.javacpp.IntPointer.logger
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Could not load IntPointer: "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.debug(r0)
        L28:
            return
    }

    public IntPointer() {
            r0 = this;
            r0.<init>()
            return
    }

    public IntPointer(long r5) {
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
            java.lang.String r1 = "Cannot allocate new IntPointer("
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

    public IntPointer(java.lang.String r3) {
            r2 = this;
            int r0 = r3.length()
            int r0 = r0 + 1
            long r0 = (long) r0
            r2.<init>(r0)
            r2.putString(r3)
            return
    }

    public IntPointer(java.nio.IntBuffer r5) {
            r4 = this;
            r4.<init>(r5)
            if (r5 == 0) goto L3c
            boolean r0 = r5.isDirect()
            if (r0 != 0) goto L3c
            boolean r0 = r5.hasArray()
            if (r0 == 0) goto L3c
            int[] r0 = r5.array()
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

    public IntPointer(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public IntPointer(int... r3) {
            r2 = this;
            int r0 = r3.length
            long r0 = (long) r0
            r2.<init>(r0)
            r2.put(r3)
            return
    }

    private native void allocateArray(long r1);

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ java.nio.Buffer asBuffer() {
            r0 = this;
            java.nio.IntBuffer r0 = r0.asBuffer()
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public final java.nio.IntBuffer asBuffer() {
            r0 = this;
            java.nio.ByteBuffer r0 = r0.asByteBuffer()
            java.nio.IntBuffer r0 = r0.asIntBuffer()
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public org.bytedeco.javacpp.IntPointer capacity(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.capacity(r1)
            org.bytedeco.javacpp.IntPointer r0 = (org.bytedeco.javacpp.IntPointer) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer capacity(long r1) {
            r0 = this;
            org.bytedeco.javacpp.IntPointer r0 = r0.capacity(r1)
            return r0
    }

    public int get() {
            r2 = this;
            r0 = 0
            int r2 = r2.get(r0)
            return r2
    }

    public native int get(long r1);

    public org.bytedeco.javacpp.IntPointer get(int[] r3) {
            r2 = this;
            int r0 = r3.length
            r1 = 0
            org.bytedeco.javacpp.IntPointer r2 = r2.get(r3, r1, r0)
            return r2
    }

    public native org.bytedeco.javacpp.IntPointer get(int[] r1, int r2, int r3);

    @Override // org.bytedeco.javacpp.Pointer
    public org.bytedeco.javacpp.IntPointer getPointer(long r2) {
            r1 = this;
            org.bytedeco.javacpp.IntPointer r0 = new org.bytedeco.javacpp.IntPointer
            r0.<init>(r1)
            org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
            org.bytedeco.javacpp.IntPointer r1 = (org.bytedeco.javacpp.IntPointer) r1
            return r1
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
            r0 = this;
            org.bytedeco.javacpp.IntPointer r0 = r0.getPointer(r1)
            return r0
    }

    public java.lang.String getString() {
            r3 = this;
            int[] r3 = r3.getStringCodePoints()
            java.lang.String r0 = new java.lang.String
            int r1 = r3.length
            r2 = 0
            r0.<init>(r3, r2, r1)
            return r0
    }

    public int[] getStringCodePoints() {
            r5 = this;
            long r0 = r5.limit
            long r2 = r5.position
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L17
            long r0 = r0 - r2
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r0 = java.lang.Math.min(r0, r2)
            int r0 = (int) r0
            int[] r0 = new int[r0]
            r5.get(r0)
            return r0
        L17:
            r0 = 16
            int[] r0 = new int[r0]
            r1 = 0
            r2 = r1
        L1d:
            long r3 = (long) r2
            int r3 = r5.get(r3)
            r0[r2] = r3
            if (r3 == 0) goto L36
            int r2 = r2 + 1
            int r3 = r0.length
            if (r2 < r3) goto L1d
            int r3 = r0.length
            int r3 = r3 * 2
            int[] r3 = new int[r3]
            int r4 = r0.length
            java.lang.System.arraycopy(r0, r1, r3, r1, r4)
            r0 = r3
            goto L1d
        L36:
            int[] r5 = new int[r2]
            java.lang.System.arraycopy(r0, r1, r5, r1, r2)
            return r5
    }

    @Override // org.bytedeco.javacpp.Pointer
    public org.bytedeco.javacpp.IntPointer limit(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.limit(r1)
            org.bytedeco.javacpp.IntPointer r0 = (org.bytedeco.javacpp.IntPointer) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer limit(long r1) {
            r0 = this;
            org.bytedeco.javacpp.IntPointer r0 = r0.limit(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public org.bytedeco.javacpp.IntPointer position(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.position(r1)
            org.bytedeco.javacpp.IntPointer r0 = (org.bytedeco.javacpp.IntPointer) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
            r0 = this;
            org.bytedeco.javacpp.IntPointer r0 = r0.position(r1)
            return r0
    }

    public org.bytedeco.javacpp.IntPointer put(int r3) {
            r2 = this;
            r0 = 0
            org.bytedeco.javacpp.IntPointer r2 = r2.put(r0, r3)
            return r2
    }

    public native org.bytedeco.javacpp.IntPointer put(long r1, int r3);

    public org.bytedeco.javacpp.IntPointer put(int... r3) {
            r2 = this;
            int r0 = r3.length
            r1 = 0
            org.bytedeco.javacpp.IntPointer r2 = r2.put(r3, r1, r0)
            return r2
    }

    public native org.bytedeco.javacpp.IntPointer put(int[] r1, int r2, int r3);

    public org.bytedeco.javacpp.IntPointer putString(java.lang.String r6) {
            r5 = this;
            int r0 = r6.length()
            int[] r1 = new int[r0]
            r2 = 0
            r3 = r2
        L8:
            if (r3 >= r0) goto L13
            int r4 = r6.codePointAt(r3)
            r1[r3] = r4
            int r3 = r3 + 1
            goto L8
        L13:
            org.bytedeco.javacpp.IntPointer r5 = r5.put(r1)
            long r0 = (long) r0
            org.bytedeco.javacpp.IntPointer r5 = r5.put(r0, r2)
            org.bytedeco.javacpp.IntPointer r5 = r5.limit(r0)
            return r5
    }

    @Override // org.bytedeco.javacpp.Pointer
    public int sizeof() {
            r2 = this;
            java.lang.Class r0 = r2.getClass()
            java.lang.Class<org.bytedeco.javacpp.IntPointer> r1 = org.bytedeco.javacpp.IntPointer.class
            if (r0 != r1) goto La
            r2 = 4
            return r2
        La:
            int r2 = super.sizeof()
            return r2
    }
}
