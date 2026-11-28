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
@Name({"std::vector<AMSCore::AgeGroupContentPolicy>"})
@Properties(inherit = {NativeLibraryConfig.class})
public class AgeGroupContentPolicyVector extends Pointer {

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
        public native AgeGroupContentPolicy get();

        @ByRef
        @Name({"operator ++"})
        public native Iterator increment();

        public Iterator() {
        }
    }

    static {
        Loader.load();
    }

    public AgeGroupContentPolicyVector(Pointer pointer) {
        super(pointer);
    }

    private native void allocate();

    private native void allocate(@Cast({"size_t"}) long j10);

    public AgeGroupContentPolicy back() {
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

    public AgeGroupContentPolicy front() {
        return get(0L);
    }

    @ByRef
    @Index(function = "at")
    public native AgeGroupContentPolicy get(@Cast({"size_t"}) long j10);

    public AgeGroupContentPolicy[] get() {
        int size = size() < 2147483647L ? (int) size() : Log.LOG_LEVEL_OFF;
        AgeGroupContentPolicy[] ageGroupContentPolicyArr = new AgeGroupContentPolicy[size];
        for (int i10 = 0; i10 < size; i10++) {
            ageGroupContentPolicyArr[i10] = get(i10);
        }
        return ageGroupContentPolicyArr;
    }

    @ByVal
    public native Iterator insert(@ByVal Iterator iterator, @ByRef AgeGroupContentPolicy ageGroupContentPolicy);

    public AgeGroupContentPolicy pop_back() {
        long size = size() - 1;
        AgeGroupContentPolicy ageGroupContentPolicy = get(size);
        resize(size);
        return ageGroupContentPolicy;
    }

    public AgeGroupContentPolicyVector push_back(AgeGroupContentPolicy ageGroupContentPolicy) {
        long size = size();
        resize(1 + size);
        return put(size, ageGroupContentPolicy);
    }

    public native AgeGroupContentPolicyVector put(@Cast({"size_t"}) long j10, AgeGroupContentPolicy ageGroupContentPolicy);

    public AgeGroupContentPolicyVector put(AgeGroupContentPolicy ageGroupContentPolicy) {
        if (size() != 1) {
            resize(1L);
        }
        return put(0L, ageGroupContentPolicy);
    }

    @ByRef
    @Name({"operator ="})
    public native AgeGroupContentPolicyVector put(@ByRef AgeGroupContentPolicyVector ageGroupContentPolicyVector);

    public native void resize(@Cast({"size_t"}) long j10);

    public native long size();

    @Override // org.bytedeco.javacpp.Pointer, java.lang.CharSequence
    public String toString() {
        return Arrays.toString(get());
    }

    public AgeGroupContentPolicyVector(AgeGroupContentPolicy ageGroupContentPolicy) {
        this(1L);
        put(0L, ageGroupContentPolicy);
    }

    public AgeGroupContentPolicyVector(AgeGroupContentPolicy... ageGroupContentPolicyArr) {
        this(ageGroupContentPolicyArr.length);
        put(ageGroupContentPolicyArr);
    }

    public AgeGroupContentPolicyVector put(AgeGroupContentPolicy... ageGroupContentPolicyArr) {
        if (size() != ageGroupContentPolicyArr.length) {
            resize(ageGroupContentPolicyArr.length);
        }
        for (int i10 = 0; i10 < ageGroupContentPolicyArr.length; i10++) {
            put(i10, ageGroupContentPolicyArr[i10]);
        }
        return this;
    }

    public AgeGroupContentPolicyVector() {
        allocate();
    }

    public AgeGroupContentPolicyVector(long j10) {
        allocate(j10);
    }
}
