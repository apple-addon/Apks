package com.apple.android.medialibrary.javanative.medialibrary.query.params;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVSortDescriptor.hpp"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Name({"SVSortDescriptor"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class SVSortDescriptor extends org.bytedeco.javacpp.Pointer {
    public SVSortDescriptor(int r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1, r2)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"SVSortDescriptor::SortDescriptorType"}) @org.bytedeco.javacpp.annotation.Const int r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"SVSortDescriptor::SortOrderingType"}) @org.bytedeco.javacpp.annotation.Const int r2);

    public native int orderingType();

    public native void setOrderingType(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"SVSortDescriptor::SortOrderingType"}) @org.bytedeco.javacpp.annotation.Const int r1);

    public native void setSortType(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"SVSortDescriptor::SortDescriptorType"}) @org.bytedeco.javacpp.annotation.Const int r1);

    public native int sortType();
}
