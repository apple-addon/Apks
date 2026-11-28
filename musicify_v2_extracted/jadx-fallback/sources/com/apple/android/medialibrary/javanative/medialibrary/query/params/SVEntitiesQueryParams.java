package com.apple.android.medialibrary.javanative.medialibrary.query.params;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Name({"std::unordered_map<int32_t, std::shared_ptr<SVMediaLibraryQueryParams>>"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class SVEntitiesQueryParams extends org.bytedeco.javacpp.Pointer {
    public SVEntitiesQueryParams() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    private native void allocate();

    @org.bytedeco.javacpp.annotation.Name({"emplace"})
    public native void add(@org.bytedeco.javacpp.annotation.ByVal int r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr r2);

    public native long size();
}
