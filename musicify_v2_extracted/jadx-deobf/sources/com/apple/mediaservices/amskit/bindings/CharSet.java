package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"std::set<char>"})
@Properties(inherit = {NativeLibraryConfig.class})
public class CharSet extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"iterator"})
    @NoOffset
    public static class Iterator extends Pointer {
        public Iterator(Pointer pointer) {
            super(pointer);
        }

        @Name({"operator =="})
        public native boolean equals(@ByRef Iterator iterator);

        @Cast({"char"})
        @Name({"operator *"})
        public native byte get();

        @ByRef
        @Name({"operator ++"})
        public native Iterator increment();

        public Iterator() {
        }
    }

    static {
        Loader.load();
    }

    public CharSet(Pointer pointer) {
        super(pointer);
    }

    private native void allocate();

    @ByVal
    public native Iterator begin();

    public boolean empty() {
        return size() == 0;
    }

    @ByVal
    public native Iterator end();

    public native void erase(@Cast({"char"}) byte b10);

    public byte front() {
        Iterator iteratorBegin = begin();
        try {
            byte b10 = iteratorBegin.get();
            iteratorBegin.close();
            return b10;
        } catch (Throwable th2) {
            if (iteratorBegin != null) {
                try {
                    iteratorBegin.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    public native void insert(@Cast({"char"}) byte b10);

    @ByRef
    @Name({"operator ="})
    public native CharSet put(@ByRef CharSet charSet);

    public native long size();

    public CharSet() {
        allocate();
    }
}
