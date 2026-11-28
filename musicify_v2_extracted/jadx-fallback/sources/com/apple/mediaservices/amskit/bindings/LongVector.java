package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"std::vector<std::uint64_t>"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class LongVector extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"iterator"})
    @org.bytedeco.javacpp.annotation.NoOffset
    public static class Iterator extends org.bytedeco.javacpp.Pointer {
        public Iterator() {
                r0 = this;
                r0.<init>()
                return
        }

        public Iterator(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @org.bytedeco.javacpp.annotation.Name({"operator =="})
        public native boolean equals(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.LongVector.Iterator r1);

        @org.bytedeco.javacpp.annotation.Cast({"std::uint64_t"})
        @org.bytedeco.javacpp.annotation.Name({"operator *"})
        public native long get();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Name({"operator ++"})
        public native com.apple.mediaservices.amskit.bindings.LongVector.Iterator increment();
    }

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public LongVector() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public LongVector(long r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    public LongVector(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public LongVector(long... r3) {
            r2 = this;
            int r0 = r3.length
            long r0 = (long) r0
            r2.<init>(r0)
            r2.put(r3)
            return
    }

    private native void allocate();

    private native void allocate(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

    public long back() {
            r4 = this;
            long r0 = r4.size()
            r2 = 1
            long r0 = r0 - r2
            long r0 = r4.get(r0)
            return r0
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.LongVector.Iterator begin();

    public void clear() {
            r2 = this;
            r0 = 0
            r2.resize(r0)
            return
    }

    public boolean empty() {
            r4 = this;
            long r0 = r4.size()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto Lc
            r4 = 1
            return r4
        Lc:
            r4 = 0
            return r4
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.LongVector.Iterator end();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.LongVector.Iterator erase(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.LongVector.Iterator r1);

    public long front() {
            r2 = this;
            r0 = 0
            long r0 = r2.get(r0)
            return r0
    }

    @org.bytedeco.javacpp.annotation.Cast({"std::uint64_t"})
    @org.bytedeco.javacpp.annotation.Index(function = "at")
    public native long get(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

    public long[] get() {
            r5 = this;
            long r0 = r5.size()
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L11
            long r0 = r5.size()
            int r0 = (int) r0
            goto L14
        L11:
            r0 = 2147483647(0x7fffffff, float:NaN)
        L14:
            long[] r1 = new long[r0]
            r2 = 0
        L17:
            if (r2 >= r0) goto L23
            long r3 = (long) r2
            long r3 = r5.get(r3)
            r1[r2] = r3
            int r2 = r2 + 1
            goto L17
        L23:
            return r1
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.LongVector.Iterator insert(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.LongVector.Iterator r1, @org.bytedeco.javacpp.annotation.Cast({"std::uint64_t"}) long r2);

    public long pop_back() {
            r4 = this;
            long r0 = r4.size()
            r2 = 1
            long r0 = r0 - r2
            long r2 = r4.get(r0)
            r4.resize(r0)
            return r2
    }

    public com.apple.mediaservices.amskit.bindings.LongVector push_back(long r5) {
            r4 = this;
            long r0 = r4.size()
            r2 = 1
            long r2 = r2 + r0
            r4.resize(r2)
            com.apple.mediaservices.amskit.bindings.LongVector r4 = r4.put(r0, r5)
            return r4
    }

    public com.apple.mediaservices.amskit.bindings.LongVector put(long r5) {
            r4 = this;
            long r0 = r4.size()
            r2 = 1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Ld
            r4.resize(r2)
        Ld:
            r0 = 0
            com.apple.mediaservices.amskit.bindings.LongVector r4 = r4.put(r0, r5)
            return r4
    }

    public native com.apple.mediaservices.amskit.bindings.LongVector put(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1, long r3);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator ="})
    public native com.apple.mediaservices.amskit.bindings.LongVector put(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.LongVector r1);

    public com.apple.mediaservices.amskit.bindings.LongVector put(long... r6) {
            r5 = this;
            long r0 = r5.size()
            int r2 = r6.length
            long r2 = (long) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lf
            int r0 = r6.length
            long r0 = (long) r0
            r5.resize(r0)
        Lf:
            r0 = 0
        L10:
            int r1 = r6.length
            if (r0 >= r1) goto L1c
            long r1 = (long) r0
            r3 = r6[r0]
            r5.put(r1, r3)
            int r0 = r0 + 1
            goto L10
        L1c:
            return r5
    }

    public native void resize(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

    public native long size();

    @Override // org.bytedeco.javacpp.Pointer, java.lang.CharSequence
    public java.lang.String toString() {
            r0 = this;
            long[] r0 = r0.get()
            java.lang.String r0 = java.util.Arrays.toString(r0)
            return r0
    }
}
