package com.apple.android.medialibrary.javanative.medialibrary.query;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"c++_shared"})
public class SectionVector {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::vector<mlcore::Section>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class SectionVectorNative extends org.bytedeco.javacpp.Pointer {
        public SectionVectorNative() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        public SectionVectorNative(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public SectionVectorNative(com.apple.android.medialibrary.javanative.medialibrary.query.Section.SectionNative... r1) {
                r0 = this;
                r0.<init>()
                r0.put(r1)
                return
        }

        private native void allocate();

        public native void clear();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Name({"operator[]"})
        public native com.apple.android.medialibrary.javanative.medialibrary.query.Section.SectionNative get(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

        @org.bytedeco.javacpp.annotation.Name({"empty"})
        public native boolean isEmpty();

        @org.bytedeco.javacpp.annotation.Name({"pop_back"})
        public native void popBack();

        @org.bytedeco.javacpp.annotation.Name({"push_back"})
        public native void pushBack(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.Section.SectionNative r1);

        public com.apple.android.medialibrary.javanative.medialibrary.query.SectionVector.SectionVectorNative put(com.apple.android.medialibrary.javanative.medialibrary.query.Section.SectionNative... r4) {
                r3 = this;
                int r0 = r4.length
                r1 = 0
            L2:
                if (r1 >= r0) goto Lc
                r2 = r4[r1]
                r3.pushBack(r2)
                int r1 = r1 + 1
                goto L2
            Lc:
                return r3
        }

        public native long size();
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public SectionVector() {
            r0 = this;
            r0.<init>()
            return
    }
}
