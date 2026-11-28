package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"std::set<std::string>"})
@Properties(inherit = {NativeLibraryConfig.class})
public class StringSet extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"iterator"})
    @NoOffset
    public static class Iterator extends Pointer {
        public Iterator(Pointer pointer) {
            super(pointer);
        }

        @Name({"operator =="})
        public native boolean equals(@ByRef Iterator iterator);

        @Name({"operator *"})
        @StdString
        public native BytePointer get();

        @ByRef
        @Name({"operator ++"})
        public native Iterator increment();

        public Iterator() {
        }
    }

    static {
        Loader.load();
    }

    public StringSet(Pointer pointer) {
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

    public native void erase(@StdString BytePointer bytePointer);

    public BytePointer front() {
        Iterator iteratorBegin = begin();
        try {
            BytePointer bytePointer = iteratorBegin.get();
            iteratorBegin.close();
            return bytePointer;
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

    public native void insert(@StdString BytePointer bytePointer);

    @ByRef
    @Name({"operator ="})
    public native StringSet put(@ByRef StringSet stringSet);

    public native long size();

    public StringSet() {
        allocate();
    }
}
