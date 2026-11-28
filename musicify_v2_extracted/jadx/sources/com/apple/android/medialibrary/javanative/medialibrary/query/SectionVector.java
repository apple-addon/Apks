package com.apple.android.medialibrary.javanative.medialibrary.query;

import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"c++_shared"})
public class SectionVector {
    static {
        Loader.load();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::vector<mlcore::Section>"})
    @Namespace("")
    public static class SectionVectorNative extends Pointer {
        public SectionVectorNative(Section.SectionNative... sectionNativeArr) {
            this();
            put(sectionNativeArr);
        }

        private native void allocate();

        public native void clear();

        @ByRef
        @Name({"operator[]"})
        public native Section.SectionNative get(@Cast({"size_t"}) long j10);

        @Name({"empty"})
        public native boolean isEmpty();

        @Name({"pop_back"})
        public native void popBack();

        @Name({"push_back"})
        public native void pushBack(@ByRef @Const Section.SectionNative sectionNative);

        public SectionVectorNative put(Section.SectionNative... sectionNativeArr) {
            for (Section.SectionNative sectionNative : sectionNativeArr) {
                pushBack(sectionNative);
            }
            return this;
        }

        public native long size();

        public SectionVectorNative() {
            allocate();
        }

        public SectionVectorNative(Pointer pointer) {
            super(pointer);
        }
    }
}
