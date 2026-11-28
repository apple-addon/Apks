package com.apple.android.medialibrary.javanative.medialibrary.svmodel;

import B6.h;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"InitialLibraryRevisionStepsStatus.hpp"}, link = {"androidappmusic"})
@Name({"InitialLibraryRevisionStepsStatus"})
@Namespace("")
public class SVInitialLibraryRevisionStepsStatusNative extends Pointer {
    public SVInitialLibraryRevisionStepsStatusNative() {
        allocate();
    }

    private native void allocate();

    @Const
    @Name({"getItemsVersion"})
    public native int getItemsVersion();

    @Const
    @Name({"getLyricsVersion"})
    public native int getLyricsVersion();

    @Const
    @Name({"getPlaylistVersion"})
    public native int getPlaylistVersion();

    @Const
    @Name({"getTastesVersion"})
    public native int getTastesVersion();

    @Name({"setItemsVersion"})
    public native void setItemsVersion(int i10);

    @Name({"setLyricsVersion"})
    public native void setLyricsVersion(int i10);

    @Name({"setPlaylistVersion"})
    public native void setPlaylistVersion(int i10);

    @Name({"setTastesVersion"})
    public native void setTastesVersion(int i10);

    public SVInitialLibraryRevisionStepsStatusNative(h hVar) {
        allocate();
        setItemsVersion(hVar.f900a);
        setPlaylistVersion(hVar.f901b);
        setLyricsVersion(hVar.f902c);
        setTastesVersion(hVar.f903d);
    }
}
