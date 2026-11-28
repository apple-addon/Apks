package org.bytedeco.javacpp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@org.bytedeco.javacpp.annotation.Name({"size_t"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {org.bytedeco.javacpp.presets.javacpp.class})
public class SizeTPointer extends org.bytedeco.javacpp.Pointer {
    private static final org.bytedeco.javacpp.tools.Logger logger = null;

    static {
            java.lang.Class<org.bytedeco.javacpp.SizeTPointer> r0 = org.bytedeco.javacpp.SizeTPointer.class
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.tools.Logger.create(r0)
            org.bytedeco.javacpp.SizeTPointer.logger = r0
            org.bytedeco.javacpp.Loader.load()     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r0 = move-exception
            org.bytedeco.javacpp.tools.Logger r1 = org.bytedeco.javacpp.SizeTPointer.logger
            boolean r1 = r1.isDebugEnabled()
            if (r1 == 0) goto L28
            org.bytedeco.javacpp.tools.Logger r1 = org.bytedeco.javacpp.SizeTPointer.logger
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Could not load SizeTPointer: "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.debug(r0)
        L28:
            return
    }

    public SizeTPointer() {
            r0 = this;
            r0.<init>()
            return
    }

    public SizeTPointer(long r5) {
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
            java.lang.String r1 = "Cannot allocate new SizeTPointer("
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

    public SizeTPointer(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public SizeTPointer(long... r3) {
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
            org.bytedeco.javacpp.SizeTPointer r0 = r0.capacity(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public org.bytedeco.javacpp.SizeTPointer capacity(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.capacity(r1)
            org.bytedeco.javacpp.SizeTPointer r0 = (org.bytedeco.javacpp.SizeTPointer) r0
            return r0
    }

    public long get() {
            r2 = this;
            r0 = 0
            long r0 = r2.get(r0)
            return r0
    }

    @org.bytedeco.javacpp.annotation.Cast({"size_t"})
    public native long get(long r1);

    public org.bytedeco.javacpp.SizeTPointer get(long[] r3) {
            r2 = this;
            int r0 = r3.length
            r1 = 0
            org.bytedeco.javacpp.SizeTPointer r2 = r2.get(r3, r1, r0)
            return r2
    }

    public org.bytedeco.javacpp.SizeTPointer get(long[] r4, int r5, int r6) {
            r3 = this;
            r0 = r5
        L1:
            int r1 = r5 + r6
            if (r0 >= r1) goto Lf
            long r1 = (long) r0
            long r1 = r3.get(r1)
            r4[r0] = r1
            int r0 = r0 + 1
            goto L1
        Lf:
            return r3
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
            r0 = this;
            org.bytedeco.javacpp.SizeTPointer r0 = r0.getPointer(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public org.bytedeco.javacpp.SizeTPointer getPointer(long r2) {
            r1 = this;
            org.bytedeco.javacpp.SizeTPointer r0 = new org.bytedeco.javacpp.SizeTPointer
            r0.<init>(r1)
            org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
            org.bytedeco.javacpp.SizeTPointer r1 = (org.bytedeco.javacpp.SizeTPointer) r1
            return r1
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer limit(long r1) {
            r0 = this;
            org.bytedeco.javacpp.SizeTPointer r0 = r0.limit(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public org.bytedeco.javacpp.SizeTPointer limit(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.limit(r1)
            org.bytedeco.javacpp.SizeTPointer r0 = (org.bytedeco.javacpp.SizeTPointer) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
            r0 = this;
            org.bytedeco.javacpp.SizeTPointer r0 = r0.position(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public org.bytedeco.javacpp.SizeTPointer position(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.position(r1)
            org.bytedeco.javacpp.SizeTPointer r0 = (org.bytedeco.javacpp.SizeTPointer) r0
            return r0
    }

    public org.bytedeco.javacpp.SizeTPointer put(long r3) {
            r2 = this;
            r0 = 0
            org.bytedeco.javacpp.SizeTPointer r2 = r2.put(r0, r3)
            return r2
    }

    public native org.bytedeco.javacpp.SizeTPointer put(long r1, long r3);

    public org.bytedeco.javacpp.SizeTPointer put(long... r3) {
            r2 = this;
            int r0 = r3.length
            r1 = 0
            org.bytedeco.javacpp.SizeTPointer r2 = r2.put(r3, r1, r0)
            return r2
    }

    public org.bytedeco.javacpp.SizeTPointer put(long[] r6, int r7, int r8) {
            r5 = this;
            r0 = r7
        L1:
            int r1 = r7 + r8
            if (r0 >= r1) goto Le
            long r1 = (long) r0
            r3 = r6[r0]
            r5.put(r1, r3)
            int r0 = r0 + 1
            goto L1
        Le:
            return r5
    }
}
