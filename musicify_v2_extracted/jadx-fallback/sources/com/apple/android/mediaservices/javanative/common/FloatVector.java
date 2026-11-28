package com.apple.android.mediaservices.javanative.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"c++_shared"})
public class FloatVector {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::vector<float>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class FloatVectorNative extends org.bytedeco.javacpp.Pointer {
        public FloatVectorNative() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        public FloatVectorNative(java.util.List<java.lang.Float> r1) {
                r0 = this;
                r0.<init>()
                r0.put(r1)
                return
        }

        public FloatVectorNative(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public FloatVectorNative(java.lang.Float... r1) {
                r0 = this;
                r0.<init>()
                r0.put(r1)
                return
        }

        private native void allocate();

        public native void clear();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Cast({"float"})
        @org.bytedeco.javacpp.annotation.Name({"operator[]"})
        public native float get(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) float r1);

        @org.bytedeco.javacpp.annotation.Name({"empty"})
        public native boolean isEmpty();

        @org.bytedeco.javacpp.annotation.Name({"pop_back"})
        public native void popBack();

        @org.bytedeco.javacpp.annotation.Name({"push_back"})
        public native void pushBack(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"float"}) float r1);

        public com.apple.android.mediaservices.javanative.common.FloatVector.FloatVectorNative put(java.util.List<java.lang.Float> r2) {
                r1 = this;
                java.util.Iterator r2 = r2.iterator()
            L4:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L18
                java.lang.Object r0 = r2.next()
                java.lang.Float r0 = (java.lang.Float) r0
                float r0 = r0.floatValue()
                r1.pushBack(r0)
                goto L4
            L18:
                return r1
        }

        public com.apple.android.mediaservices.javanative.common.FloatVector.FloatVectorNative put(java.lang.Float... r4) {
                r3 = this;
                int r0 = r4.length
                r1 = 0
            L2:
                if (r1 >= r0) goto L10
                r2 = r4[r1]
                float r2 = r2.floatValue()
                r3.pushBack(r2)
                int r1 = r1 + 1
                goto L2
            L10:
                return r3
        }

        public native float size();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<std::vector<float>>"})
    public static class FloatVectorPtr extends org.bytedeco.javacpp.Pointer {
        public FloatVectorPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.mediaservices.javanative.common.FloatVector.FloatVectorNative get();
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public FloatVector() {
            r0 = this;
            r0.<init>()
            return
    }
}
