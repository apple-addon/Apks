package com.apple.android.medialibrary.javanative.medialibrary.svmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"DAAPArtworkInfo.h"}, link = {"c++_shared", "androidappmusic", "medialibrarycore"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class SVArtworkInfo {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"ArtworkInfo"})
    @org.bytedeco.javacpp.annotation.Namespace("mlcore")
    public static class SVArtworkInfoNative extends org.bytedeco.javacpp.Pointer {
        public SVArtworkInfoNative() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String _artworkCloudToken();

        public native void _artworkCloudToken(java.lang.String r1);

        public native long _artworkPid();

        public native void _artworkPid(long r1);

        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String _artworkURL();

        public native void _artworkURL(java.lang.String r1);

        @org.bytedeco.javacpp.annotation.Cast({"mlcore::Artwork::VariantType"})
        public native int _variantType();

        public native void _variantType(@org.bytedeco.javacpp.annotation.Cast({"mlcore::Artwork::VariantType"}) int r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<mlcore::ArtworkInfo>"})
    public static class SVArtworkInfoPtr extends org.bytedeco.javacpp.Pointer {
        public SVArtworkInfoPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVArtworkInfo.SVArtworkInfoNative get();
    }

    public SVArtworkInfo() {
            r0 = this;
            r0.<init>()
            return
    }
}
