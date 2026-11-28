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
@Name({"std::vector<AMSCore::RatingsStorefront>"})
@Properties(inherit = {NativeLibraryConfig.class})
public class RatingsStorefrontVector extends Pointer {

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
        public native RatingsStorefront get();

        @ByRef
        @Name({"operator ++"})
        public native Iterator increment();

        public Iterator() {
        }
    }

    static {
        Loader.load();
    }

    public RatingsStorefrontVector(Pointer pointer) {
        super(pointer);
    }

    private native void allocate();

    private native void allocate(@Cast({"size_t"}) long j10);

    public RatingsStorefront back() {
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

    public RatingsStorefront front() {
        return get(0L);
    }

    @ByRef
    @Index(function = "at")
    public native RatingsStorefront get(@Cast({"size_t"}) long j10);

    public RatingsStorefront[] get() {
        int size = size() < 2147483647L ? (int) size() : Log.LOG_LEVEL_OFF;
        RatingsStorefront[] ratingsStorefrontArr = new RatingsStorefront[size];
        for (int i10 = 0; i10 < size; i10++) {
            ratingsStorefrontArr[i10] = get(i10);
        }
        return ratingsStorefrontArr;
    }

    @ByVal
    public native Iterator insert(@ByVal Iterator iterator, @ByRef RatingsStorefront ratingsStorefront);

    public RatingsStorefront pop_back() {
        long size = size() - 1;
        RatingsStorefront ratingsStorefront = get(size);
        resize(size);
        return ratingsStorefront;
    }

    public RatingsStorefrontVector push_back(RatingsStorefront ratingsStorefront) {
        long size = size();
        resize(1 + size);
        return put(size, ratingsStorefront);
    }

    public native RatingsStorefrontVector put(@Cast({"size_t"}) long j10, RatingsStorefront ratingsStorefront);

    public RatingsStorefrontVector put(RatingsStorefront ratingsStorefront) {
        if (size() != 1) {
            resize(1L);
        }
        return put(0L, ratingsStorefront);
    }

    @ByRef
    @Name({"operator ="})
    public native RatingsStorefrontVector put(@ByRef RatingsStorefrontVector ratingsStorefrontVector);

    public native void resize(@Cast({"size_t"}) long j10);

    public native long size();

    @Override // org.bytedeco.javacpp.Pointer, java.lang.CharSequence
    public String toString() {
        return Arrays.toString(get());
    }

    public RatingsStorefrontVector(RatingsStorefront ratingsStorefront) {
        this(1L);
        put(0L, ratingsStorefront);
    }

    public RatingsStorefrontVector(RatingsStorefront... ratingsStorefrontArr) {
        this(ratingsStorefrontArr.length);
        put(ratingsStorefrontArr);
    }

    public RatingsStorefrontVector put(RatingsStorefront... ratingsStorefrontArr) {
        if (size() != ratingsStorefrontArr.length) {
            resize(ratingsStorefrontArr.length);
        }
        for (int i10 = 0; i10 < ratingsStorefrontArr.length; i10++) {
            put(i10, ratingsStorefrontArr[i10]);
        }
        return this;
    }

    public RatingsStorefrontVector() {
        allocate();
    }

    public RatingsStorefrontVector(long j10) {
        allocate(j10);
    }
}
