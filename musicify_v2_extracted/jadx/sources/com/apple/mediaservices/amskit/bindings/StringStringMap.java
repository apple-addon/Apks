package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Index;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;
import org.bytedeco.javacpp.annotation.ValueSetter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"std::map<std::string,std::string>"})
@Properties(inherit = {NativeLibraryConfig.class})
public class StringStringMap extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"iterator"})
    @NoOffset
    public static class Iterator extends Pointer {
        public Iterator(Pointer pointer) {
            super(pointer);
        }

        @Name({"operator =="})
        public native boolean equals(@ByRef Iterator iterator);

        @MemberGetter
        @Name({"operator *().first"})
        @StdString
        public native BytePointer first();

        @ByRef
        @Name({"operator ++"})
        public native Iterator increment();

        @MemberGetter
        @Name({"operator *().second"})
        @StdString
        public native BytePointer second();

        public Iterator() {
        }
    }

    static {
        Loader.load();
    }

    public StringStringMap(Pointer pointer) {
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

    public native void erase(@ByVal Iterator iterator);

    @Index
    @StdString
    public native BytePointer get(@StdString BytePointer bytePointer);

    @ByRef
    @Name({"operator ="})
    public native StringStringMap put(@ByRef StringStringMap stringStringMap);

    @ValueSetter
    @Index
    public native StringStringMap put(@StdString BytePointer bytePointer, @StdString String str);

    public native StringStringMap put(@StdString BytePointer bytePointer, BytePointer bytePointer2);

    public native long size();

    public StringStringMap() {
        allocate();
    }
}
