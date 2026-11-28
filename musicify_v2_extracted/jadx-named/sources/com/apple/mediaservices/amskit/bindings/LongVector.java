package com.apple.mediaservices.amskit.bindings;

import com.google.android.exoplayer2.util.Log;
import java.util.Arrays;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Index;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"std::vector<std::uint64_t>"})
@Properties(inherit = {NativeLibraryConfig.class})
public class LongVector extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"iterator"})
    @NoOffset
    public static class Iterator extends Pointer {
        public Iterator(Pointer pointer) {
            super(pointer);
        }

        @Name({"operator =="})
        public native boolean equals(@ByRef Iterator iterator);

        @Cast({"std::uint64_t"})
        @Name({"operator *"})
        public native long get();

        @ByRef
        @Name({"operator ++"})
        public native Iterator increment();

        public Iterator() {
        }
    }

    static {
        Loader.load();
    }

    public LongVector(Pointer pointer) {
        super(pointer);
    }

    private native void allocate();

    private native void allocate(@Cast({"size_t"}) long j10);

    public long back() {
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

    public long front() {
        return get(0L);
    }

    @Cast({"std::uint64_t"})
    @Index(function = "at")
    public native long get(@Cast({"size_t"}) long j10);

    public long[] get() {
        int size = size() < 2147483647L ? (int) size() : Log.LOG_LEVEL_OFF;
        long[] jArr = new long[size];
        for (int i10 = 0; i10 < size; i10++) {
            jArr[i10] = get(i10);
        }
        return jArr;
    }

    @ByVal
    public native Iterator insert(@ByVal Iterator iterator, @Cast({"std::uint64_t"}) long j10);

    public long pop_back() {
        long size = size() - 1;
        long j10 = get(size);
        resize(size);
        return j10;
    }

    public LongVector push_back(long j10) {
        long size = size();
        resize(1 + size);
        return put(size, j10);
    }

    public LongVector put(long j10) {
        if (size() != 1) {
            resize(1L);
        }
        return put(0L, j10);
    }

    public native LongVector put(@Cast({"size_t"}) long j10, long j11);

    @ByRef
    @Name({"operator ="})
    public native LongVector put(@ByRef LongVector longVector);

    public native void resize(@Cast({"size_t"}) long j10);

    public native long size();

    @Override // org.bytedeco.javacpp.Pointer, java.lang.CharSequence
    public String toString() {
        return Arrays.toString(get());
    }

    public LongVector(long... jArr) {
        this(jArr.length);
        put(jArr);
    }

    public LongVector() {
        allocate();
    }

    public LongVector put(long... jArr) {
        if (size() != jArr.length) {
            resize(jArr.length);
        }
        for (int i10 = 0; i10 < jArr.length; i10++) {
            put(i10, jArr[i10]);
        }
        return this;
    }

    public LongVector(long j10) {
        allocate(j10);
    }
}
