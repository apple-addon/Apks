package org.bytedeco.javacpp;

import org.bytedeco.javacpp.Pointer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@org.bytedeco.javacpp.annotation.Properties(inherit = {org.bytedeco.javacpp.presets.javacpp.class})
public class PointerPointer<P extends org.bytedeco.javacpp.Pointer> extends org.bytedeco.javacpp.Pointer {
    private static final org.bytedeco.javacpp.tools.Logger logger = null;
    private P[] pointerArray;

    static {
            java.lang.Class<org.bytedeco.javacpp.PointerPointer> r0 = org.bytedeco.javacpp.PointerPointer.class
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.tools.Logger.create(r0)
            org.bytedeco.javacpp.PointerPointer.logger = r0
            org.bytedeco.javacpp.Loader.load()     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r0 = move-exception
            org.bytedeco.javacpp.tools.Logger r1 = org.bytedeco.javacpp.PointerPointer.logger
            boolean r1 = r1.isDebugEnabled()
            if (r1 == 0) goto L28
            org.bytedeco.javacpp.tools.Logger r1 = org.bytedeco.javacpp.PointerPointer.logger
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Could not load PointerPointer: "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.debug(r0)
        L28:
            return
    }

    public PointerPointer() {
            r0 = this;
            r0.<init>()
            return
    }

    public PointerPointer(long r5) {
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
            java.lang.String r1 = "Cannot allocate new PointerPointer("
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

    public PointerPointer(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public PointerPointer(java.lang.String... r3) {
            r2 = this;
            int r0 = r3.length
            long r0 = (long) r0
            r2.<init>(r0)
            r2.putString(r3)
            return
    }

    public PointerPointer(java.lang.String[] r3, java.lang.String r4) throws java.io.UnsupportedEncodingException {
            r2 = this;
            int r0 = r3.length
            long r0 = (long) r0
            r2.<init>(r0)
            r2.putString(r3, r4)
            return
    }

    public PointerPointer(java.lang.String[] r3, java.nio.charset.Charset r4) {
            r2 = this;
            int r0 = r3.length
            long r0 = (long) r0
            r2.<init>(r0)
            r2.putString(r3, r4)
            return
    }

    public PointerPointer(P... r3) {
            r2 = this;
            int r0 = r3.length
            long r0 = (long) r0
            r2.<init>(r0)
            r2.put(r3)
            return
    }

    public PointerPointer(byte[]... r3) {
            r2 = this;
            int r0 = r3.length
            long r0 = (long) r0
            r2.<init>(r0)
            r2.put(r3)
            return
    }

    public PointerPointer(char[]... r3) {
            r2 = this;
            int r0 = r3.length
            long r0 = (long) r0
            r2.<init>(r0)
            r2.put(r3)
            return
    }

    public PointerPointer(double[]... r3) {
            r2 = this;
            int r0 = r3.length
            long r0 = (long) r0
            r2.<init>(r0)
            r2.put(r3)
            return
    }

    public PointerPointer(float[]... r3) {
            r2 = this;
            int r0 = r3.length
            long r0 = (long) r0
            r2.<init>(r0)
            r2.put(r3)
            return
    }

    public PointerPointer(int[]... r3) {
            r2 = this;
            int r0 = r3.length
            long r0 = (long) r0
            r2.<init>(r0)
            r2.put(r3)
            return
    }

    public PointerPointer(long[]... r3) {
            r2 = this;
            int r0 = r3.length
            long r0 = (long) r0
            r2.<init>(r0)
            r2.put(r3)
            return
    }

    public PointerPointer(short[]... r3) {
            r2 = this;
            int r0 = r3.length
            long r0 = (long) r0
            r2.<init>(r0)
            r2.put(r3)
            return
    }

    private native void allocateArray(long r1);

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer capacity(long r1) {
            r0 = this;
            org.bytedeco.javacpp.PointerPointer r0 = r0.capacity(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public org.bytedeco.javacpp.PointerPointer<P> capacity(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.capacity(r1)
            org.bytedeco.javacpp.PointerPointer r0 = (org.bytedeco.javacpp.PointerPointer) r0
            return r0
    }

    public org.bytedeco.javacpp.Pointer get() {
            r2 = this;
            r0 = 0
            org.bytedeco.javacpp.Pointer r2 = r2.get(r0)
            return r2
    }

    public org.bytedeco.javacpp.Pointer get(long r2) {
            r1 = this;
            java.lang.Class<org.bytedeco.javacpp.Pointer> r0 = org.bytedeco.javacpp.Pointer.class
            org.bytedeco.javacpp.Pointer r1 = r1.get(r0, r2)
            return r1
    }

    public P get(java.lang.Class<P> r3) {
            r2 = this;
            r0 = 0
            org.bytedeco.javacpp.Pointer r2 = r2.get(r3, r0)
            return r2
    }

    public native P get(java.lang.Class<P> r1, long r2);

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
            r0 = this;
            org.bytedeco.javacpp.PointerPointer r0 = r0.getPointer(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public org.bytedeco.javacpp.PointerPointer<P> getPointer(long r2) {
            r1 = this;
            org.bytedeco.javacpp.PointerPointer r0 = new org.bytedeco.javacpp.PointerPointer
            r0.<init>(r1)
            org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
            org.bytedeco.javacpp.PointerPointer r1 = (org.bytedeco.javacpp.PointerPointer) r1
            return r1
    }

    public java.lang.String getString(long r2) {
            r1 = this;
            java.lang.Class<org.bytedeco.javacpp.BytePointer> r0 = org.bytedeco.javacpp.BytePointer.class
            org.bytedeco.javacpp.Pointer r1 = r1.get(r0, r2)
            org.bytedeco.javacpp.BytePointer r1 = (org.bytedeco.javacpp.BytePointer) r1
            if (r1 == 0) goto Lf
            java.lang.String r1 = r1.getString()
            return r1
        Lf:
            r1 = 0
            return r1
    }

    public java.lang.String getString(long r2, java.lang.String r4) throws java.io.UnsupportedEncodingException {
            r1 = this;
            java.lang.Class<org.bytedeco.javacpp.BytePointer> r0 = org.bytedeco.javacpp.BytePointer.class
            org.bytedeco.javacpp.Pointer r1 = r1.get(r0, r2)
            org.bytedeco.javacpp.BytePointer r1 = (org.bytedeco.javacpp.BytePointer) r1
            if (r1 == 0) goto Lf
            java.lang.String r1 = r1.getString(r4)
            return r1
        Lf:
            r1 = 0
            return r1
    }

    public java.lang.String getString(long r2, java.nio.charset.Charset r4) {
            r1 = this;
            java.lang.Class<org.bytedeco.javacpp.BytePointer> r0 = org.bytedeco.javacpp.BytePointer.class
            org.bytedeco.javacpp.Pointer r1 = r1.get(r0, r2)
            org.bytedeco.javacpp.BytePointer r1 = (org.bytedeco.javacpp.BytePointer) r1
            if (r1 == 0) goto Lf
            java.lang.String r1 = r1.getString(r4)
            return r1
        Lf:
            r1 = 0
            return r1
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer limit(long r1) {
            r0 = this;
            org.bytedeco.javacpp.PointerPointer r0 = r0.limit(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public org.bytedeco.javacpp.PointerPointer<P> limit(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.limit(r1)
            org.bytedeco.javacpp.PointerPointer r0 = (org.bytedeco.javacpp.PointerPointer) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
            r0 = this;
            org.bytedeco.javacpp.PointerPointer r0 = r0.position(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public org.bytedeco.javacpp.PointerPointer<P> position(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.position(r1)
            org.bytedeco.javacpp.PointerPointer r0 = (org.bytedeco.javacpp.PointerPointer) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer put(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            org.bytedeco.javacpp.PointerPointer r0 = r0.put(r1)
            return r0
    }

    public native org.bytedeco.javacpp.PointerPointer<P> put(long r1, org.bytedeco.javacpp.Pointer r3);

    @Override // org.bytedeco.javacpp.Pointer
    public org.bytedeco.javacpp.PointerPointer<P> put(org.bytedeco.javacpp.Pointer r3) {
            r2 = this;
            r0 = 0
            org.bytedeco.javacpp.PointerPointer r2 = r2.put(r0, r3)
            return r2
    }

    public org.bytedeco.javacpp.PointerPointer<P> put(P... r5) {
            r4 = this;
            r4.pointerArray = r5
            r0 = 0
        L3:
            int r1 = r5.length
            if (r0 >= r1) goto Lf
            long r1 = (long) r0
            r3 = r5[r0]
            r4.put(r1, r3)
            int r0 = r0 + 1
            goto L3
        Lf:
            return r4
    }

    public org.bytedeco.javacpp.PointerPointer<P> put(byte[]... r5) {
            r4 = this;
            int r0 = r5.length
            org.bytedeco.javacpp.BytePointer[] r0 = new org.bytedeco.javacpp.BytePointer[r0]
            r4.pointerArray = r0
            r0 = 0
        L6:
            int r1 = r5.length
            if (r0 >= r1) goto L1d
            P extends org.bytedeco.javacpp.Pointer[] r1 = r4.pointerArray
            r2 = r5[r0]
            if (r2 == 0) goto L17
            org.bytedeco.javacpp.BytePointer r2 = new org.bytedeco.javacpp.BytePointer
            r3 = r5[r0]
            r2.<init>(r3)
            goto L18
        L17:
            r2 = 0
        L18:
            r1[r0] = r2
            int r0 = r0 + 1
            goto L6
        L1d:
            P extends org.bytedeco.javacpp.Pointer[] r5 = r4.pointerArray
            org.bytedeco.javacpp.PointerPointer r4 = r4.put(r5)
            return r4
    }

    public org.bytedeco.javacpp.PointerPointer<P> put(char[]... r5) {
            r4 = this;
            int r0 = r5.length
            org.bytedeco.javacpp.CharPointer[] r0 = new org.bytedeco.javacpp.CharPointer[r0]
            r4.pointerArray = r0
            r0 = 0
        L6:
            int r1 = r5.length
            if (r0 >= r1) goto L1d
            P extends org.bytedeco.javacpp.Pointer[] r1 = r4.pointerArray
            r2 = r5[r0]
            if (r2 == 0) goto L17
            org.bytedeco.javacpp.CharPointer r2 = new org.bytedeco.javacpp.CharPointer
            r3 = r5[r0]
            r2.<init>(r3)
            goto L18
        L17:
            r2 = 0
        L18:
            r1[r0] = r2
            int r0 = r0 + 1
            goto L6
        L1d:
            P extends org.bytedeco.javacpp.Pointer[] r5 = r4.pointerArray
            org.bytedeco.javacpp.PointerPointer r4 = r4.put(r5)
            return r4
    }

    public org.bytedeco.javacpp.PointerPointer<P> put(double[]... r5) {
            r4 = this;
            int r0 = r5.length
            org.bytedeco.javacpp.DoublePointer[] r0 = new org.bytedeco.javacpp.DoublePointer[r0]
            r4.pointerArray = r0
            r0 = 0
        L6:
            int r1 = r5.length
            if (r0 >= r1) goto L1d
            P extends org.bytedeco.javacpp.Pointer[] r1 = r4.pointerArray
            r2 = r5[r0]
            if (r2 == 0) goto L17
            org.bytedeco.javacpp.DoublePointer r2 = new org.bytedeco.javacpp.DoublePointer
            r3 = r5[r0]
            r2.<init>(r3)
            goto L18
        L17:
            r2 = 0
        L18:
            r1[r0] = r2
            int r0 = r0 + 1
            goto L6
        L1d:
            P extends org.bytedeco.javacpp.Pointer[] r5 = r4.pointerArray
            org.bytedeco.javacpp.PointerPointer r4 = r4.put(r5)
            return r4
    }

    public org.bytedeco.javacpp.PointerPointer<P> put(float[]... r5) {
            r4 = this;
            int r0 = r5.length
            org.bytedeco.javacpp.FloatPointer[] r0 = new org.bytedeco.javacpp.FloatPointer[r0]
            r4.pointerArray = r0
            r0 = 0
        L6:
            int r1 = r5.length
            if (r0 >= r1) goto L1d
            P extends org.bytedeco.javacpp.Pointer[] r1 = r4.pointerArray
            r2 = r5[r0]
            if (r2 == 0) goto L17
            org.bytedeco.javacpp.FloatPointer r2 = new org.bytedeco.javacpp.FloatPointer
            r3 = r5[r0]
            r2.<init>(r3)
            goto L18
        L17:
            r2 = 0
        L18:
            r1[r0] = r2
            int r0 = r0 + 1
            goto L6
        L1d:
            P extends org.bytedeco.javacpp.Pointer[] r5 = r4.pointerArray
            org.bytedeco.javacpp.PointerPointer r4 = r4.put(r5)
            return r4
    }

    public org.bytedeco.javacpp.PointerPointer<P> put(int[]... r5) {
            r4 = this;
            int r0 = r5.length
            org.bytedeco.javacpp.IntPointer[] r0 = new org.bytedeco.javacpp.IntPointer[r0]
            r4.pointerArray = r0
            r0 = 0
        L6:
            int r1 = r5.length
            if (r0 >= r1) goto L1d
            P extends org.bytedeco.javacpp.Pointer[] r1 = r4.pointerArray
            r2 = r5[r0]
            if (r2 == 0) goto L17
            org.bytedeco.javacpp.IntPointer r2 = new org.bytedeco.javacpp.IntPointer
            r3 = r5[r0]
            r2.<init>(r3)
            goto L18
        L17:
            r2 = 0
        L18:
            r1[r0] = r2
            int r0 = r0 + 1
            goto L6
        L1d:
            P extends org.bytedeco.javacpp.Pointer[] r5 = r4.pointerArray
            org.bytedeco.javacpp.PointerPointer r4 = r4.put(r5)
            return r4
    }

    public org.bytedeco.javacpp.PointerPointer<P> put(long[]... r5) {
            r4 = this;
            int r0 = r5.length
            org.bytedeco.javacpp.LongPointer[] r0 = new org.bytedeco.javacpp.LongPointer[r0]
            r4.pointerArray = r0
            r0 = 0
        L6:
            int r1 = r5.length
            if (r0 >= r1) goto L1d
            P extends org.bytedeco.javacpp.Pointer[] r1 = r4.pointerArray
            r2 = r5[r0]
            if (r2 == 0) goto L17
            org.bytedeco.javacpp.LongPointer r2 = new org.bytedeco.javacpp.LongPointer
            r3 = r5[r0]
            r2.<init>(r3)
            goto L18
        L17:
            r2 = 0
        L18:
            r1[r0] = r2
            int r0 = r0 + 1
            goto L6
        L1d:
            P extends org.bytedeco.javacpp.Pointer[] r5 = r4.pointerArray
            org.bytedeco.javacpp.PointerPointer r4 = r4.put(r5)
            return r4
    }

    public org.bytedeco.javacpp.PointerPointer<P> put(short[]... r5) {
            r4 = this;
            int r0 = r5.length
            org.bytedeco.javacpp.ShortPointer[] r0 = new org.bytedeco.javacpp.ShortPointer[r0]
            r4.pointerArray = r0
            r0 = 0
        L6:
            int r1 = r5.length
            if (r0 >= r1) goto L1d
            P extends org.bytedeco.javacpp.Pointer[] r1 = r4.pointerArray
            r2 = r5[r0]
            if (r2 == 0) goto L17
            org.bytedeco.javacpp.ShortPointer r2 = new org.bytedeco.javacpp.ShortPointer
            r3 = r5[r0]
            r2.<init>(r3)
            goto L18
        L17:
            r2 = 0
        L18:
            r1[r0] = r2
            int r0 = r0 + 1
            goto L6
        L1d:
            P extends org.bytedeco.javacpp.Pointer[] r5 = r4.pointerArray
            org.bytedeco.javacpp.PointerPointer r4 = r4.put(r5)
            return r4
    }

    public org.bytedeco.javacpp.PointerPointer<P> putString(java.lang.String... r5) {
            r4 = this;
            int r0 = r5.length
            org.bytedeco.javacpp.BytePointer[] r0 = new org.bytedeco.javacpp.BytePointer[r0]
            r4.pointerArray = r0
            r0 = 0
        L6:
            int r1 = r5.length
            if (r0 >= r1) goto L1d
            P extends org.bytedeco.javacpp.Pointer[] r1 = r4.pointerArray
            r2 = r5[r0]
            if (r2 == 0) goto L17
            org.bytedeco.javacpp.BytePointer r2 = new org.bytedeco.javacpp.BytePointer
            r3 = r5[r0]
            r2.<init>(r3)
            goto L18
        L17:
            r2 = 0
        L18:
            r1[r0] = r2
            int r0 = r0 + 1
            goto L6
        L1d:
            P extends org.bytedeco.javacpp.Pointer[] r5 = r4.pointerArray
            org.bytedeco.javacpp.PointerPointer r4 = r4.put(r5)
            return r4
    }

    public org.bytedeco.javacpp.PointerPointer<P> putString(java.lang.String[] r5, java.lang.String r6) throws java.io.UnsupportedEncodingException {
            r4 = this;
            int r0 = r5.length
            org.bytedeco.javacpp.BytePointer[] r0 = new org.bytedeco.javacpp.BytePointer[r0]
            r4.pointerArray = r0
            r0 = 0
        L6:
            int r1 = r5.length
            if (r0 >= r1) goto L1d
            P extends org.bytedeco.javacpp.Pointer[] r1 = r4.pointerArray
            r2 = r5[r0]
            if (r2 == 0) goto L17
            org.bytedeco.javacpp.BytePointer r2 = new org.bytedeco.javacpp.BytePointer
            r3 = r5[r0]
            r2.<init>(r3, r6)
            goto L18
        L17:
            r2 = 0
        L18:
            r1[r0] = r2
            int r0 = r0 + 1
            goto L6
        L1d:
            P extends org.bytedeco.javacpp.Pointer[] r5 = r4.pointerArray
            org.bytedeco.javacpp.PointerPointer r4 = r4.put(r5)
            return r4
    }

    public org.bytedeco.javacpp.PointerPointer<P> putString(java.lang.String[] r5, java.nio.charset.Charset r6) {
            r4 = this;
            int r0 = r5.length
            org.bytedeco.javacpp.BytePointer[] r0 = new org.bytedeco.javacpp.BytePointer[r0]
            r4.pointerArray = r0
            r0 = 0
        L6:
            int r1 = r5.length
            if (r0 >= r1) goto L1d
            P extends org.bytedeco.javacpp.Pointer[] r1 = r4.pointerArray
            r2 = r5[r0]
            if (r2 == 0) goto L17
            org.bytedeco.javacpp.BytePointer r2 = new org.bytedeco.javacpp.BytePointer
            r3 = r5[r0]
            r2.<init>(r3, r6)
            goto L18
        L17:
            r2 = 0
        L18:
            r1[r0] = r2
            int r0 = r0 + 1
            goto L6
        L1d:
            P extends org.bytedeco.javacpp.Pointer[] r5 = r4.pointerArray
            org.bytedeco.javacpp.PointerPointer r4 = r4.put(r5)
            return r4
    }
}
