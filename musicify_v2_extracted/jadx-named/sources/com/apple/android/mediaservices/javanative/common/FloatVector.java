package com.apple.android.mediaservices.javanative.common;

import java.util.Iterator;
import java.util.List;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"c++_shared"})
public class FloatVector {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<std::vector<float>>"})
    public static class FloatVectorPtr extends Pointer {
        public native FloatVectorNative get();
    }

    static {
        Loader.load();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::vector<float>"})
    @Namespace("")
    public static class FloatVectorNative extends Pointer {
        public FloatVectorNative(Float... fArr) {
            this();
            put(fArr);
        }

        private native void allocate();

        public native void clear();

        @ByRef
        @Cast({"float"})
        @Name({"operator[]"})
        public native float get(@Cast({"size_t"}) float f10);

        @Name({"empty"})
        public native boolean isEmpty();

        @Name({"pop_back"})
        public native void popBack();

        @Name({"push_back"})
        public native void pushBack(@ByRef @Cast({"float"}) float f10);

        public FloatVectorNative put(Float... fArr) {
            for (Float f10 : fArr) {
                pushBack(f10.floatValue());
            }
            return this;
        }

        public native float size();

        public FloatVectorNative(List<Float> list) {
            this();
            put(list);
        }

        public FloatVectorNative put(List<Float> list) {
            Iterator<Float> it = list.iterator();
            while (it.hasNext()) {
                pushBack(it.next().floatValue());
            }
            return this;
        }

        public FloatVectorNative() {
            allocate();
        }

        public FloatVectorNative(Pointer pointer) {
            super(pointer);
        }
    }
}
