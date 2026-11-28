package com.apple.mediaservices.amskit.bindings;

import com.google.android.exoplayer2.util.Log;
import java.util.Arrays;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Index;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"std::vector<AMSCore::RatingSystem>"})
@Properties(inherit = {NativeLibraryConfig.class})
public class RatingSystemVector extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"iterator"})
    @NoOffset
    public static class Iterator extends Pointer {
        public Iterator(Pointer pointer) {
            super(pointer);
        }

        @Name({"operator =="})
        public native boolean equals(@ByRef Iterator iterator);

        @ByRef
        @Const
        @Name({"operator *"})
        public native RatingSystem get();

        @ByRef
        @Name({"operator ++"})
        public native Iterator increment();

        public Iterator() {
        }
    }

    static {
        Loader.load();
    }

    public RatingSystemVector(Pointer pointer) {
        super(pointer);
    }

    private native void allocate();

    private native void allocate(@Cast({"size_t"}) long j10);

    public RatingSystem back() {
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

    public RatingSystem front() {
        return get(0L);
    }

    @ByRef
    @Index(function = "at")
    public native RatingSystem get(@Cast({"size_t"}) long j10);

    public RatingSystem[] get() {
        int size = size() < 2147483647L ? (int) size() : Log.LOG_LEVEL_OFF;
        RatingSystem[] ratingSystemArr = new RatingSystem[size];
        for (int i10 = 0; i10 < size; i10++) {
            ratingSystemArr[i10] = get(i10);
        }
        return ratingSystemArr;
    }

    @ByVal
    public native Iterator insert(@ByVal Iterator iterator, @ByRef RatingSystem ratingSystem);

    public RatingSystem pop_back() {
        long size = size() - 1;
        RatingSystem ratingSystem = get(size);
        resize(size);
        return ratingSystem;
    }

    public RatingSystemVector push_back(RatingSystem ratingSystem) {
        long size = size();
        resize(1 + size);
        return put(size, ratingSystem);
    }

    public native RatingSystemVector put(@Cast({"size_t"}) long j10, RatingSystem ratingSystem);

    public RatingSystemVector put(RatingSystem ratingSystem) {
        if (size() != 1) {
            resize(1L);
        }
        return put(0L, ratingSystem);
    }

    @ByRef
    @Name({"operator ="})
    public native RatingSystemVector put(@ByRef RatingSystemVector ratingSystemVector);

    public native void resize(@Cast({"size_t"}) long j10);

    public native long size();

    @Override // org.bytedeco.javacpp.Pointer, java.lang.CharSequence
    public String toString() {
        return Arrays.toString(get());
    }

    public RatingSystemVector(RatingSystem ratingSystem) {
        this(1L);
        put(0L, ratingSystem);
    }

    public RatingSystemVector(RatingSystem... ratingSystemArr) {
        this(ratingSystemArr.length);
        put(ratingSystemArr);
    }

    public RatingSystemVector put(RatingSystem... ratingSystemArr) {
        if (size() != ratingSystemArr.length) {
            resize(ratingSystemArr.length);
        }
        for (int i10 = 0; i10 < ratingSystemArr.length; i10++) {
            put(i10, ratingSystemArr[i10]);
        }
        return this;
    }

    public RatingSystemVector() {
        allocate();
    }

    public RatingSystemVector(long j10) {
        allocate(j10);
    }
}
