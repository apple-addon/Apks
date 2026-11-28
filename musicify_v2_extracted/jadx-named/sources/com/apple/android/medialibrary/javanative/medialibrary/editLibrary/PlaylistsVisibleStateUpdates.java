package com.apple.android.medialibrary.javanative.medialibrary.editLibrary;

import com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
@Name({"std::unordered_map<std::shared_ptr<ItemInfo>, uint32_t>"})
@Namespace("")
public class PlaylistsVisibleStateUpdates extends Pointer {
    public PlaylistsVisibleStateUpdates() {
        allocate();
    }

    private native void allocate();

    @Name({"emplace"})
    public native void add(@ByVal SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByVal int i10);

    public native long size();
}
