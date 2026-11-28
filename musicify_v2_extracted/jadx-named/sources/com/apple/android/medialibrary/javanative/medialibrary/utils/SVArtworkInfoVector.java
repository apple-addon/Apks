package com.apple.android.medialibrary.javanative.medialibrary.utils;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVArtworkInfo;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"DAAPArtworkInfo.h"}, link = {"c++_shared", "androidappmusic", "medialibrarycore"})
@Namespace("")
public class SVArtworkInfoVector {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::vector<ArtworkInfoSRef>"})
    @Namespace("")
    public static class SVArtworkInfoVectorNative extends Pointer {
        @ByRef
        @Name({"operator[]"})
        public native SVArtworkInfo.SVArtworkInfoPtr get(@Cast({"size_t"}) long j10);

        public native long size();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<std::vector<ArtworkInfoSRef>>"})
    @Namespace("")
    public static class SVArtworkInfoVectorPtr extends Pointer {
        public native SVArtworkInfoVectorNative get();
    }
}
