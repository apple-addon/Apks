package com.apple.android.mediaservices.javanative.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"c++_shared"})
public class Int64Vector {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::vector<int64_t>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class Int64VectorNative extends org.bytedeco.javacpp.Pointer {
        public Int64VectorNative() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        public Int64VectorNative(java.util.List<java.lang.Long> r1) {
                r0 = this;
                r0.<init>()
                r0.put(r1)
                return
        }

        public Int64VectorNative(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public Int64VectorNative(java.lang.Long... r1) {
                r0 = this;
                r0.<init>()
                r0.put(r1)
                return
        }

        private native void allocate();

        public native void clear();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Cast({"int64_t"})
        @org.bytedeco.javacpp.annotation.Name({"operator[]"})
        public native long get(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

        @org.bytedeco.javacpp.annotation.Name({"empty"})
        public native boolean isEmpty();

        @org.bytedeco.javacpp.annotation.Name({"pop_back"})
        public native void popBack();

        @org.bytedeco.javacpp.annotation.Name({"push_back"})
        public native void pushBack(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"int64_t"}) long r1);

        public com.apple.android.mediaservices.javanative.common.Int64Vector.Int64VectorNative put(java.util.List<java.lang.Long> r3) {
                r2 = this;
                java.util.Iterator r3 = r3.iterator()
            L4:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L18
                java.lang.Object r0 = r3.next()
                java.lang.Long r0 = (java.lang.Long) r0
                long r0 = r0.longValue()
                r2.pushBack(r0)
                goto L4
            L18:
                return r2
        }

        public com.apple.android.mediaservices.javanative.common.Int64Vector.Int64VectorNative put(java.lang.Long... r5) {
                r4 = this;
                int r0 = r5.length
                r1 = 0
            L2:
                if (r1 >= r0) goto L10
                r2 = r5[r1]
                long r2 = r2.longValue()
                r4.pushBack(r2)
                int r1 = r1 + 1
                goto L2
            L10:
                return r4
        }

        public native long size();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<std::vector<int64_t>>"})
    public static class Int64VectorPtr extends org.bytedeco.javacpp.Pointer {
        public Int64VectorPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.mediaservices.javanative.common.Int64Vector.Int64VectorNative get();
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public Int64Vector() {
            r0 = this;
            r0.<init>()
            return
    }
}
