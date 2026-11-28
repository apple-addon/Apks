package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class AgeGroupContentPolicy extends Pointer {
    static {
        Loader.load();
    }

    public AgeGroupContentPolicy() {
        super((Pointer) null);
        allocate();
    }

    private native void allocate();

    private native void allocateArray(long j10);

    public native AgeGroupContentPolicy ageGroup(String str);

    @ByRef
    @OptionalStringAdapter
    public native String ageGroup();

    public native AgeGroupContentPolicy allowPurchases(boolean z10);

    @Cast({"bool"})
    public native boolean allowPurchases();

    @Cast({"bool"})
    @Name({"operator =="})
    public native boolean equals(@ByRef @Const AgeGroupContentPolicy ageGroupContentPolicy);

    public native AgeGroupContentPolicy identifier(BytePointer bytePointer);

    @StdString
    public native BytePointer identifier();

    public native AgeGroupContentPolicy recommendedContentRatings(ContentRatingVector contentRatingVector);

    @ByRef
    public native ContentRatingVector recommendedContentRatings();

    public AgeGroupContentPolicy(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AgeGroupContentPolicy getPointer(long j10) {
        return (AgeGroupContentPolicy) new AgeGroupContentPolicy(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AgeGroupContentPolicy position(long j10) {
        return (AgeGroupContentPolicy) super.position(j10);
    }

    public AgeGroupContentPolicy(Pointer pointer) {
        super(pointer);
    }
}
