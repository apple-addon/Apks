package org.bytedeco.javacpp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@org.bytedeco.javacpp.annotation.Properties(inherit = {org.bytedeco.javacpp.presets.javacpp.class})
public class DoublePointer extends org.bytedeco.javacpp.Pointer {
    private static final org.bytedeco.javacpp.tools.Logger logger = null;

    static {
            java.lang.Class<org.bytedeco.javacpp.DoublePointer> r0 = org.bytedeco.javacpp.DoublePointer.class
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.tools.Logger.create(r0)
            org.bytedeco.javacpp.DoublePointer.logger = r0
            org.bytedeco.javacpp.Loader.load()     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r0 = move-exception
            org.bytedeco.javacpp.tools.Logger r1 = org.bytedeco.javacpp.DoublePointer.logger
            boolean r1 = r1.isDebugEnabled()
            if (r1 == 0) goto L28
            org.bytedeco.javacpp.tools.Logger r1 = org.bytedeco.javacpp.DoublePointer.logger
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Could not load DoublePointer: "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.debug(r0)
        L28:
            return
    }

    public DoublePointer() {
            r0 = this;
            r0.<init>()
            return
    }

    public DoublePointer(long r5) {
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
            java.lang.String r1 = "Cannot allocate new DoublePointer("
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

    public DoublePointer(java.nio.DoubleBuffer r5) {
            r4 = this;
            r4.<init>(r5)
            if (r5 == 0) goto L3c
            boolean r0 = r5.isDirect()
            if (r0 != 0) goto L3c
            boolean r0 = r5.hasArray()
            if (r0 == 0) goto L3c
            double[] r0 = r5.array()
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

    public DoublePointer(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public DoublePointer(double... r3) {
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
            java.nio.DoubleBuffer r0 = r0.asBuffer()
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public final java.nio.DoubleBuffer asBuffer() {
            r0 = this;
            java.nio.ByteBuffer r0 = r0.asByteBuffer()
            java.nio.DoubleBuffer r0 = r0.asDoubleBuffer()
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public org.bytedeco.javacpp.DoublePointer capacity(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.capacity(r1)
            org.bytedeco.javacpp.DoublePointer r0 = (org.bytedeco.javacpp.DoublePointer) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer capacity(long r1) {
            r0 = this;
            org.bytedeco.javacpp.DoublePointer r0 = r0.capacity(r1)
            return r0
    }

    public double get() {
            r2 = this;
            r0 = 0
            double r0 = r2.get(r0)
            return r0
    }

    public native double get(long r1);

    public org.bytedeco.javacpp.DoublePointer get(double[] r3) {
            r2 = this;
            int r0 = r3.length
            r1 = 0
            org.bytedeco.javacpp.DoublePointer r2 = r2.get(r3, r1, r0)
            return r2
    }

    public native org.bytedeco.javacpp.DoublePointer get(double[] r1, int r2, int r3);

    @Override // org.bytedeco.javacpp.Pointer
    public org.bytedeco.javacpp.DoublePointer getPointer(long r2) {
            r1 = this;
            org.bytedeco.javacpp.DoublePointer r0 = new org.bytedeco.javacpp.DoublePointer
            r0.<init>(r1)
            org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
            org.bytedeco.javacpp.DoublePointer r1 = (org.bytedeco.javacpp.DoublePointer) r1
            return r1
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
            r0 = this;
            org.bytedeco.javacpp.DoublePointer r0 = r0.getPointer(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public org.bytedeco.javacpp.DoublePointer limit(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.limit(r1)
            org.bytedeco.javacpp.DoublePointer r0 = (org.bytedeco.javacpp.DoublePointer) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer limit(long r1) {
            r0 = this;
            org.bytedeco.javacpp.DoublePointer r0 = r0.limit(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public org.bytedeco.javacpp.DoublePointer position(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.position(r1)
            org.bytedeco.javacpp.DoublePointer r0 = (org.bytedeco.javacpp.DoublePointer) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
            r0 = this;
            org.bytedeco.javacpp.DoublePointer r0 = r0.position(r1)
            return r0
    }

    public org.bytedeco.javacpp.DoublePointer put(double r3) {
            r2 = this;
            r0 = 0
            org.bytedeco.javacpp.DoublePointer r2 = r2.put(r0, r3)
            return r2
    }

    public native org.bytedeco.javacpp.DoublePointer put(long r1, double r3);

    public org.bytedeco.javacpp.DoublePointer put(double... r3) {
            r2 = this;
            int r0 = r3.length
            r1 = 0
            org.bytedeco.javacpp.DoublePointer r2 = r2.put(r3, r1, r0)
            return r2
    }

    public native org.bytedeco.javacpp.DoublePointer put(double[] r1, int r2, int r3);

    @Override // org.bytedeco.javacpp.Pointer
    public int sizeof() {
            r2 = this;
            java.lang.Class r0 = r2.getClass()
            java.lang.Class<org.bytedeco.javacpp.DoublePointer> r1 = org.bytedeco.javacpp.DoublePointer.class
            if (r0 != r1) goto Lb
            r2 = 8
            return r2
        Lb:
            int r2 = super.sizeof()
            return r2
    }
}
