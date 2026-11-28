package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"std::vector<std::shared_ptr<AMSCore::IBarButtonItem> >"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class IBarButtonItemVector extends org.bytedeco.javacpp.Pointer {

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
        public native boolean equals(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.IBarButtonItemVector.Iterator r1);

        @org.bytedeco.javacpp.annotation.SharedPtr
        @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IBarButtonItem>"})
        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"operator *"})
        public native com.apple.mediaservices.amskit.bindings.IBarButtonItem get();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Name({"operator ++"})
        public native com.apple.mediaservices.amskit.bindings.IBarButtonItemVector.Iterator increment();
    }

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public IBarButtonItemVector() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public IBarButtonItemVector(long r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    public IBarButtonItemVector(com.apple.mediaservices.amskit.bindings.IBarButtonItem r3) {
            r2 = this;
            r0 = 1
            r2.<init>(r0)
            r0 = 0
            r2.put(r0, r3)
            return
    }

    public IBarButtonItemVector(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public IBarButtonItemVector(com.apple.mediaservices.amskit.bindings.IBarButtonItem... r3) {
            r2 = this;
            int r0 = r3.length
            long r0 = (long) r0
            r2.<init>(r0)
            r2.put(r3)
            return
    }

    private native void allocate();

    private native void allocate(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

    public com.apple.mediaservices.amskit.bindings.IBarButtonItem back() {
            r4 = this;
            long r0 = r4.size()
            r2 = 1
            long r0 = r0 - r2
            com.apple.mediaservices.amskit.bindings.IBarButtonItem r4 = r4.get(r0)
            return r4
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.IBarButtonItemVector.Iterator begin();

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
    public native com.apple.mediaservices.amskit.bindings.IBarButtonItemVector.Iterator end();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.IBarButtonItemVector.Iterator erase(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.IBarButtonItemVector.Iterator r1);

    public com.apple.mediaservices.amskit.bindings.IBarButtonItem front() {
            r2 = this;
            r0 = 0
            com.apple.mediaservices.amskit.bindings.IBarButtonItem r2 = r2.get(r0)
            return r2
    }

    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IBarButtonItem>"})
    @org.bytedeco.javacpp.annotation.Index(function = "at")
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.IBarButtonItem get(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

    public com.apple.mediaservices.amskit.bindings.IBarButtonItem[] get() {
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
            com.apple.mediaservices.amskit.bindings.IBarButtonItem[] r1 = new com.apple.mediaservices.amskit.bindings.IBarButtonItem[r0]
            r2 = 0
        L17:
            if (r2 >= r0) goto L23
            long r3 = (long) r2
            com.apple.mediaservices.amskit.bindings.IBarButtonItem r3 = r5.get(r3)
            r1[r2] = r3
            int r2 = r2 + 1
            goto L17
        L23:
            return r1
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.IBarButtonItemVector.Iterator insert(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.IBarButtonItemVector.Iterator r1, @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IBarButtonItem>"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IBarButtonItem r2);

    public com.apple.mediaservices.amskit.bindings.IBarButtonItem pop_back() {
            r4 = this;
            long r0 = r4.size()
            r2 = 1
            long r0 = r0 - r2
            com.apple.mediaservices.amskit.bindings.IBarButtonItem r2 = r4.get(r0)
            r4.resize(r0)
            return r2
    }

    public com.apple.mediaservices.amskit.bindings.IBarButtonItemVector push_back(com.apple.mediaservices.amskit.bindings.IBarButtonItem r5) {
            r4 = this;
            long r0 = r4.size()
            r2 = 1
            long r2 = r2 + r0
            r4.resize(r2)
            com.apple.mediaservices.amskit.bindings.IBarButtonItemVector r4 = r4.put(r0, r5)
            return r4
    }

    public native com.apple.mediaservices.amskit.bindings.IBarButtonItemVector put(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1, com.apple.mediaservices.amskit.bindings.IBarButtonItem r3);

    public com.apple.mediaservices.amskit.bindings.IBarButtonItemVector put(com.apple.mediaservices.amskit.bindings.IBarButtonItem r5) {
            r4 = this;
            long r0 = r4.size()
            r2 = 1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Ld
            r4.resize(r2)
        Ld:
            r0 = 0
            com.apple.mediaservices.amskit.bindings.IBarButtonItemVector r4 = r4.put(r0, r5)
            return r4
    }

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator ="})
    public native com.apple.mediaservices.amskit.bindings.IBarButtonItemVector put(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.IBarButtonItemVector r1);

    public com.apple.mediaservices.amskit.bindings.IBarButtonItemVector put(com.apple.mediaservices.amskit.bindings.IBarButtonItem... r5) {
            r4 = this;
            long r0 = r4.size()
            int r2 = r5.length
            long r2 = (long) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lf
            int r0 = r5.length
            long r0 = (long) r0
            r4.resize(r0)
        Lf:
            r0 = 0
        L10:
            int r1 = r5.length
            if (r0 >= r1) goto L1c
            long r1 = (long) r0
            r3 = r5[r0]
            r4.put(r1, r3)
            int r0 = r0 + 1
            goto L10
        L1c:
            return r4
    }

    public native void resize(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

    public native long size();

    @Override // org.bytedeco.javacpp.Pointer, java.lang.CharSequence
    public java.lang.String toString() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.IBarButtonItem[] r0 = r0.get()
            java.lang.String r0 = java.util.Arrays.toString(r0)
            return r0
    }
}
