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
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"std::vector<std::shared_ptr<AMSCore::IBarButtonItem> >"})
@Properties(inherit = {NativeLibraryConfig.class})
public class IBarButtonItemVector extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"iterator"})
    @NoOffset
    public static class Iterator extends Pointer {
        public Iterator(Pointer pointer) {
            super(pointer);
        }

        @Name({"operator =="})
        public native boolean equals(@ByRef Iterator iterator);

        @SharedPtr
        @Cast({"", "std::shared_ptr<AMSCore::IBarButtonItem>"})
        @Const
        @Name({"operator *"})
        public native IBarButtonItem get();

        @ByRef
        @Name({"operator ++"})
        public native Iterator increment();

        public Iterator() {
        }
    }

    static {
        Loader.load();
    }

    public IBarButtonItemVector(Pointer pointer) {
        super(pointer);
    }

    private native void allocate();

    private native void allocate(@Cast({"size_t"}) long j10);

    public IBarButtonItem back() {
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

    public IBarButtonItem front() {
        return get(0L);
    }

    @Cast({"", "std::shared_ptr<AMSCore::IBarButtonItem>"})
    @Index(function = "at")
    @SharedPtr
    public native IBarButtonItem get(@Cast({"size_t"}) long j10);

    public IBarButtonItem[] get() {
        int size = size() < 2147483647L ? (int) size() : Log.LOG_LEVEL_OFF;
        IBarButtonItem[] iBarButtonItemArr = new IBarButtonItem[size];
        for (int i10 = 0; i10 < size; i10++) {
            iBarButtonItemArr[i10] = get(i10);
        }
        return iBarButtonItemArr;
    }

    @ByVal
    public native Iterator insert(@ByVal Iterator iterator, @Cast({"", "std::shared_ptr<AMSCore::IBarButtonItem>"}) @SharedPtr IBarButtonItem iBarButtonItem);

    public IBarButtonItem pop_back() {
        long size = size() - 1;
        IBarButtonItem iBarButtonItem = get(size);
        resize(size);
        return iBarButtonItem;
    }

    public IBarButtonItemVector push_back(IBarButtonItem iBarButtonItem) {
        long size = size();
        resize(1 + size);
        return put(size, iBarButtonItem);
    }

    public native IBarButtonItemVector put(@Cast({"size_t"}) long j10, IBarButtonItem iBarButtonItem);

    public IBarButtonItemVector put(IBarButtonItem iBarButtonItem) {
        if (size() != 1) {
            resize(1L);
        }
        return put(0L, iBarButtonItem);
    }

    @ByRef
    @Name({"operator ="})
    public native IBarButtonItemVector put(@ByRef IBarButtonItemVector iBarButtonItemVector);

    public native void resize(@Cast({"size_t"}) long j10);

    public native long size();

    @Override // org.bytedeco.javacpp.Pointer, java.lang.CharSequence
    public String toString() {
        return Arrays.toString(get());
    }

    public IBarButtonItemVector(IBarButtonItem iBarButtonItem) {
        this(1L);
        put(0L, iBarButtonItem);
    }

    public IBarButtonItemVector(IBarButtonItem... iBarButtonItemArr) {
        this(iBarButtonItemArr.length);
        put(iBarButtonItemArr);
    }

    public IBarButtonItemVector put(IBarButtonItem... iBarButtonItemArr) {
        if (size() != iBarButtonItemArr.length) {
            resize(iBarButtonItemArr.length);
        }
        for (int i10 = 0; i10 < iBarButtonItemArr.length; i10++) {
            put(i10, iBarButtonItemArr[i10]);
        }
        return this;
    }

    public IBarButtonItemVector() {
        allocate();
    }

    public IBarButtonItemVector(long j10) {
        allocate(j10);
    }
}
