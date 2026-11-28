package com.apple.android.medialibrary.javanative.medialibrary.svmodel;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"DAAPArtworkInfo.h"}, link = {"c++_shared", "androidappmusic", "medialibrarycore"})
@Namespace("")
public class SVArtworkInfo {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"ArtworkInfo"})
    @Namespace("mlcore")
    public static class SVArtworkInfoNative extends Pointer {
        @StdString
        public native String _artworkCloudToken();

        public native void _artworkCloudToken(String str);

        public native long _artworkPid();

        public native void _artworkPid(long j10);

        @StdString
        public native String _artworkURL();

        public native void _artworkURL(String str);

        @Cast({"mlcore::Artwork::VariantType"})
        public native int _variantType();

        public native void _variantType(@Cast({"mlcore::Artwork::VariantType"}) int i10);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<mlcore::ArtworkInfo>"})
    public static class SVArtworkInfoPtr extends Pointer {
        public native SVArtworkInfoNative get();
    }
}
