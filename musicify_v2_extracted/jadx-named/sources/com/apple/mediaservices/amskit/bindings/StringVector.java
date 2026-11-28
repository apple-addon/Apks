package com.apple.mediaservices.amskit.bindings;

import com.google.android.exoplayer2.util.Log;
import java.util.Arrays;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Index;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;
import org.bytedeco.javacpp.annotation.ValueSetter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"std::vector<std::string>"})
@Properties(inherit = {NativeLibraryConfig.class})
public class StringVector extends Pointer {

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

    public StringVector(Pointer pointer) {
        super(pointer);
    }

    private native void allocate();

    private native void allocate(@Cast({"size_t"}) long j10);

    public BytePointer back() {
        return get(size() - 1);
    }

    @ByVal
    public native Iterator begin();

    public void clear() {
        resize(0L);
    }

    public boolean empty() {
        return size() == 0;
    }

    @ByVal
    public native Iterator end();

    @ByVal
    public native Iterator erase(@ByVal Iterator iterator);

    public BytePointer front() {
        return get(0L);
    }

    @Index(function = "at")
    @StdString
    public native BytePointer get(@Cast({"size_t"}) long j10);

    public BytePointer[] get() {
        int size = size() < 2147483647L ? (int) size() : Log.LOG_LEVEL_OFF;
        BytePointer[] bytePointerArr = new BytePointer[size];
        for (int i10 = 0; i10 < size; i10++) {
            bytePointerArr[i10] = get(i10);
        }
        return bytePointerArr;
    }

    @ByVal
    public native Iterator insert(@ByVal Iterator iterator, @StdString BytePointer bytePointer);

    public BytePointer pop_back() {
        long size = size() - 1;
        BytePointer bytePointer = get(size);
        resize(size);
        return bytePointer;
    }

    public StringVector push_back(BytePointer bytePointer) {
        long size = size();
        resize(1 + size);
        return put(size, bytePointer);
    }

    @ValueSetter
    @Index(function = "at")
    public native StringVector put(@Cast({"size_t"}) long j10, @StdString String str);

    public native StringVector put(@Cast({"size_t"}) long j10, BytePointer bytePointer);

    @ByRef
    @Name({"operator ="})
    public native StringVector put(@ByRef StringVector stringVector);

    public StringVector put(BytePointer bytePointer) {
        if (size() != 1) {
            resize(1L);
        }
        return put(0L, bytePointer);
    }

    public native void resize(@Cast({"size_t"}) long j10);

    public native long size();

    @Override // org.bytedeco.javacpp.Pointer, java.lang.CharSequence
    public String toString() {
        return Arrays.toString(get());
    }

    public StringVector(BytePointer bytePointer) {
        this(1L);
        put(0L, bytePointer);
    }

    public StringVector(BytePointer... bytePointerArr) {
        this(bytePointerArr.length);
        put(bytePointerArr);
    }

    public StringVector put(BytePointer... bytePointerArr) {
        if (size() != bytePointerArr.length) {
            resize(bytePointerArr.length);
        }
        for (int i10 = 0; i10 < bytePointerArr.length; i10++) {
            put(i10, bytePointerArr[i10]);
        }
        return this;
    }

    public StringVector(String str) {
        this(1L);
        put(0L, str);
    }

    public StringVector push_back(String str) {
        long size = size();
        resize(1 + size);
        return put(size, str);
    }

    public StringVector(String... strArr) {
        this(strArr.length);
        put(strArr);
    }

    public StringVector() {
        allocate();
    }

    public StringVector put(String str) {
        if (size() != 1) {
            resize(1L);
        }
        return put(0L, str);
    }

    public StringVector(long j10) {
        allocate(j10);
    }

    public StringVector put(String... strArr) {
        if (size() != strArr.length) {
            resize(strArr.length);
        }
        for (int i10 = 0; i10 < strArr.length; i10++) {
            put(i10, strArr[i10]);
        }
        return this;
    }
}
