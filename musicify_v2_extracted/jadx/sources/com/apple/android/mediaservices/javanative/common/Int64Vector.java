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
public class Int64Vector {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<std::vector<int64_t>>"})
    public static class Int64VectorPtr extends Pointer {
        public native Int64VectorNative get();
    }

    static {
        Loader.load();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::vector<int64_t>"})
    @Namespace("")
    public static class Int64VectorNative extends Pointer {
        public Int64VectorNative(Long... lArr) {
            this();
            put(lArr);
        }

        private native void allocate();

        public native void clear();

        @ByRef
        @Cast({"int64_t"})
        @Name({"operator[]"})
        public native long get(@Cast({"size_t"}) long j10);

        @Name({"empty"})
        public native boolean isEmpty();

        @Name({"pop_back"})
        public native void popBack();

        @Name({"push_back"})
        public native void pushBack(@ByRef @Cast({"int64_t"}) long j10);

        public Int64VectorNative put(Long... lArr) {
            for (Long l : lArr) {
                pushBack(l.longValue());
            }
            return this;
        }

        public native long size();

        public Int64VectorNative(List<Long> list) {
            this();
            put(list);
        }

        public Int64VectorNative put(List<Long> list) {
            Iterator<Long> it = list.iterator();
            while (it.hasNext()) {
                pushBack(it.next().longValue());
            }
            return this;
        }

        public Int64VectorNative() {
            allocate();
        }

        public Int64VectorNative(Pointer pointer) {
            super(pointer);
        }
    }
}
