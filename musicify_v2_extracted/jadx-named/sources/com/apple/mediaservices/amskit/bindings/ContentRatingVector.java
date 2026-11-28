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
@Name({"std::vector<AMSCore::ContentRating>"})
@Properties(inherit = {NativeLibraryConfig.class})
public class ContentRatingVector extends Pointer {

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
        public native ContentRating get();

        @ByRef
        @Name({"operator ++"})
        public native Iterator increment();

        public Iterator() {
        }
    }

    static {
        Loader.load();
    }

    public ContentRatingVector(Pointer pointer) {
        super(pointer);
    }

    private native void allocate();

    private native void allocate(@Cast({"size_t"}) long j10);

    public ContentRating back() {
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

    public ContentRating front() {
        return get(0L);
    }

    @ByRef
    @Index(function = "at")
    public native ContentRating get(@Cast({"size_t"}) long j10);

    public ContentRating[] get() {
        int size = size() < 2147483647L ? (int) size() : Log.LOG_LEVEL_OFF;
        ContentRating[] contentRatingArr = new ContentRating[size];
        for (int i10 = 0; i10 < size; i10++) {
            contentRatingArr[i10] = get(i10);
        }
        return contentRatingArr;
    }

    @ByVal
    public native Iterator insert(@ByVal Iterator iterator, @ByRef ContentRating contentRating);

    public ContentRating pop_back() {
        long size = size() - 1;
        ContentRating contentRating = get(size);
        resize(size);
        return contentRating;
    }

    public ContentRatingVector push_back(ContentRating contentRating) {
        long size = size();
        resize(1 + size);
        return put(size, contentRating);
    }

    public native ContentRatingVector put(@Cast({"size_t"}) long j10, ContentRating contentRating);

    public ContentRatingVector put(ContentRating contentRating) {
        if (size() != 1) {
            resize(1L);
        }
        return put(0L, contentRating);
    }

    @ByRef
    @Name({"operator ="})
    public native ContentRatingVector put(@ByRef ContentRatingVector contentRatingVector);

    public native void resize(@Cast({"size_t"}) long j10);

    public native long size();

    @Override // org.bytedeco.javacpp.Pointer, java.lang.CharSequence
    public String toString() {
        return Arrays.toString(get());
    }

    public ContentRatingVector(ContentRating contentRating) {
        this(1L);
        put(0L, contentRating);
    }

    public ContentRatingVector(ContentRating... contentRatingArr) {
        this(contentRatingArr.length);
        put(contentRatingArr);
    }

    public ContentRatingVector put(ContentRating... contentRatingArr) {
        if (size() != contentRatingArr.length) {
            resize(contentRatingArr.length);
        }
        for (int i10 = 0; i10 < contentRatingArr.length; i10++) {
            put(i10, contentRatingArr[i10]);
        }
        return this;
    }

    public ContentRatingVector() {
        allocate();
    }

    public ContentRatingVector(long j10) {
        allocate(j10);
    }
}
