package com.apple.android.medialibrary.javanative.medialibrary.editLibrary;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Name({"std::unordered_map<std::shared_ptr<ItemInfo>, uint32_t>"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class PlaylistsVisibleStateUpdates extends org.bytedeco.javacpp.Pointer {
    public PlaylistsVisibleStateUpdates() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    private native void allocate();

    @org.bytedeco.javacpp.annotation.Name({"emplace"})
    public native void add(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByVal int r2);

    public native long size();
}
