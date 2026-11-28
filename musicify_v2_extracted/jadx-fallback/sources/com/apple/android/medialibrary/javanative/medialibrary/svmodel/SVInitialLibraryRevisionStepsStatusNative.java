package com.apple.android.medialibrary.javanative.medialibrary.svmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"InitialLibraryRevisionStepsStatus.hpp"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Name({"InitialLibraryRevisionStepsStatus"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class SVInitialLibraryRevisionStepsStatusNative extends org.bytedeco.javacpp.Pointer {
    public SVInitialLibraryRevisionStepsStatusNative() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public SVInitialLibraryRevisionStepsStatusNative(B6.h r2) {
            r1 = this;
            r1.<init>()
            r1.allocate()
            int r0 = r2.f900a
            r1.setItemsVersion(r0)
            int r0 = r2.f901b
            r1.setPlaylistVersion(r0)
            int r0 = r2.f902c
            r1.setLyricsVersion(r0)
            int r2 = r2.f903d
            r1.setTastesVersion(r2)
            return
    }

    private native void allocate();

    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"getItemsVersion"})
    public native int getItemsVersion();

    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"getLyricsVersion"})
    public native int getLyricsVersion();

    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"getPlaylistVersion"})
    public native int getPlaylistVersion();

    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"getTastesVersion"})
    public native int getTastesVersion();

    @org.bytedeco.javacpp.annotation.Name({"setItemsVersion"})
    public native void setItemsVersion(int r1);

    @org.bytedeco.javacpp.annotation.Name({"setLyricsVersion"})
    public native void setLyricsVersion(int r1);

    @org.bytedeco.javacpp.annotation.Name({"setPlaylistVersion"})
    public native void setPlaylistVersion(int r1);

    @org.bytedeco.javacpp.annotation.Name({"setTastesVersion"})
    public native void setTastesVersion(int r1);
}
