package com.apple.android.medialibrary.javanative.medialibrary.svqueryresults;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVMediaLibraryQueryResults.hpp"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Name({"std::vector<std::shared_ptr<SVMediaLibraryQueryResults> >"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class SVQueryResultsNativeVector extends org.bytedeco.javacpp.Pointer {
    public SVQueryResultsNativeVector() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"clear"})
    public native void clear();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator[]"})
    public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr get(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

    @org.bytedeco.javacpp.annotation.Name({"empty"})
    public native boolean isEmpty();

    public native long size();
}
