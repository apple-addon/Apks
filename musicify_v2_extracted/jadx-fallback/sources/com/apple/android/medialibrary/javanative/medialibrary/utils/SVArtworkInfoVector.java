package com.apple.android.medialibrary.javanative.medialibrary.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"DAAPArtworkInfo.h"}, link = {"c++_shared", "androidappmusic", "medialibrarycore"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class SVArtworkInfoVector {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::vector<ArtworkInfoSRef>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class SVArtworkInfoVectorNative extends org.bytedeco.javacpp.Pointer {
        public SVArtworkInfoVectorNative() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Name({"operator[]"})
        public native com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVArtworkInfo.SVArtworkInfoPtr get(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

        public native long size();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<std::vector<ArtworkInfoSRef>>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class SVArtworkInfoVectorPtr extends org.bytedeco.javacpp.Pointer {
        public SVArtworkInfoVectorPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.medialibrary.javanative.medialibrary.utils.SVArtworkInfoVector.SVArtworkInfoVectorNative get();
    }

    public SVArtworkInfoVector() {
            r0 = this;
            r0.<init>()
            return
    }
}
