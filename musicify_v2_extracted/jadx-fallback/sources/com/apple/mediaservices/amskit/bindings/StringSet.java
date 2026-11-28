package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"std::set<std::string>"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class StringSet extends org.bytedeco.javacpp.Pointer {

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
        public native boolean equals(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.StringSet.Iterator r1);

        @org.bytedeco.javacpp.annotation.Name({"operator *"})
        @org.bytedeco.javacpp.annotation.StdString
        public native org.bytedeco.javacpp.BytePointer get();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Name({"operator ++"})
        public native com.apple.mediaservices.amskit.bindings.StringSet.Iterator increment();
    }

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public StringSet() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public StringSet(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.StringSet.Iterator begin();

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
    public native com.apple.mediaservices.amskit.bindings.StringSet.Iterator end();

    public native void erase(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1);

    public org.bytedeco.javacpp.BytePointer front() {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.StringSet$Iterator r1 = r1.begin()
            org.bytedeco.javacpp.BytePointer r0 = r1.get()     // Catch: java.lang.Throwable -> Lc
            r1.close()
            return r0
        Lc:
            r0 = move-exception
            if (r1 == 0) goto L17
            r1.close()     // Catch: java.lang.Throwable -> L13
            goto L17
        L13:
            r1 = move-exception
            r0.addSuppressed(r1)
        L17:
            throw r0
    }

    public native void insert(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator ="})
    public native com.apple.mediaservices.amskit.bindings.StringSet put(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.StringSet r1);

    public native long size();
}
