package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class MediaArtwork extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    public static class Color extends org.bytedeco.javacpp.Pointer {
        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public Color() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocate()
                return
        }

        public Color(long r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocateArray(r2)
                return
        }

        public Color(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private native void allocate();

        private native void allocateArray(long r1);

        @org.bytedeco.javacpp.annotation.Cast({"std::uint8_t"})
        public native byte Blue();

        public native com.apple.mediaservices.amskit.bindings.MediaArtwork.Color Blue(byte r1);

        @org.bytedeco.javacpp.annotation.Cast({"std::uint8_t"})
        public native byte Green();

        public native com.apple.mediaservices.amskit.bindings.MediaArtwork.Color Green(byte r1);

        @org.bytedeco.javacpp.annotation.Cast({"std::uint8_t"})
        public native byte Red();

        public native com.apple.mediaservices.amskit.bindings.MediaArtwork.Color Red(byte r1);

        @Override // org.bytedeco.javacpp.Pointer
        public com.apple.mediaservices.amskit.bindings.MediaArtwork.Color getPointer(long r2) {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.MediaArtwork$Color r0 = new com.apple.mediaservices.amskit.bindings.MediaArtwork$Color
                r0.<init>(r1)
                org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
                com.apple.mediaservices.amskit.bindings.MediaArtwork$Color r1 = (com.apple.mediaservices.amskit.bindings.MediaArtwork.Color) r1
                return r1
        }

        @Override // org.bytedeco.javacpp.Pointer
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.MediaArtwork$Color r0 = r0.getPointer(r1)
                return r0
        }

        @Override // org.bytedeco.javacpp.Pointer
        public com.apple.mediaservices.amskit.bindings.MediaArtwork.Color position(long r1) {
                r0 = this;
                org.bytedeco.javacpp.Pointer r0 = super.position(r1)
                com.apple.mediaservices.amskit.bindings.MediaArtwork$Color r0 = (com.apple.mediaservices.amskit.bindings.MediaArtwork.Color) r0
                return r0
        }

        @Override // org.bytedeco.javacpp.Pointer
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.MediaArtwork$Color r0 = r0.position(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class ColorKinds extends org.bytedeco.javacpp.Pointer {
        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public ColorKinds() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::MediaArtwork::ColorKind*"})
        @org.bytedeco.javacpp.annotation.MemberGetter
        public static native com.apple.mediaservices.amskit.bindings.StringView Background();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::MediaArtwork::ColorKind*"})
        @org.bytedeco.javacpp.annotation.MemberGetter
        public static native com.apple.mediaservices.amskit.bindings.StringView Text1();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::MediaArtwork::ColorKind*"})
        @org.bytedeco.javacpp.annotation.MemberGetter
        public static native com.apple.mediaservices.amskit.bindings.StringView Text2();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::MediaArtwork::ColorKind*"})
        @org.bytedeco.javacpp.annotation.MemberGetter
        public static native com.apple.mediaservices.amskit.bindings.StringView Text3();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::MediaArtwork::ColorKind*"})
        @org.bytedeco.javacpp.annotation.MemberGetter
        public static native com.apple.mediaservices.amskit.bindings.StringView Text4();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class CropStyles extends org.bytedeco.javacpp.Pointer {
        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public CropStyles() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::MediaArtwork::CropStyle*"})
        @org.bytedeco.javacpp.annotation.MemberGetter
        public static native com.apple.mediaservices.amskit.bindings.StringView BoundedBox();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::MediaArtwork::CropStyle*"})
        @org.bytedeco.javacpp.annotation.MemberGetter
        public static native com.apple.mediaservices.amskit.bindings.StringView ConstrainedHeight();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::MediaArtwork::CropStyle*"})
        @org.bytedeco.javacpp.annotation.MemberGetter
        public static native com.apple.mediaservices.amskit.bindings.StringView ConstrainedWidth();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::MediaArtwork::CropStyle*"})
        @org.bytedeco.javacpp.annotation.MemberGetter
        public static native com.apple.mediaservices.amskit.bindings.StringView FCCrop270();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::MediaArtwork::CropStyle*"})
        @org.bytedeco.javacpp.annotation.MemberGetter
        public static native com.apple.mediaservices.amskit.bindings.StringView FCCrop44();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::MediaArtwork::CropStyle*"})
        @org.bytedeco.javacpp.annotation.MemberGetter
        public static native com.apple.mediaservices.amskit.bindings.StringView IconMask();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::MediaArtwork::CropStyle*"})
        @org.bytedeco.javacpp.annotation.MemberGetter
        public static native com.apple.mediaservices.amskit.bindings.StringView SourceSize();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::MediaArtwork::CropStyle*"})
        @org.bytedeco.javacpp.annotation.MemberGetter
        public static native com.apple.mediaservices.amskit.bindings.StringView SpecificRectangle();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::MediaArtwork::CropStyle*"})
        @org.bytedeco.javacpp.annotation.MemberGetter
        public static native com.apple.mediaservices.amskit.bindings.StringView SquareCenterCrop();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::MediaArtwork::CropStyle*"})
        @org.bytedeco.javacpp.annotation.MemberGetter
        public static native com.apple.mediaservices.amskit.bindings.StringView TahomaPhoneProductPage();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class Formats extends org.bytedeco.javacpp.Pointer {
        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public Formats() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::MediaArtwork::Format*"})
        @org.bytedeco.javacpp.annotation.MemberGetter
        public static native com.apple.mediaservices.amskit.bindings.StringView HEIC();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::MediaArtwork::Format*"})
        @org.bytedeco.javacpp.annotation.MemberGetter
        public static native com.apple.mediaservices.amskit.bindings.StringView JPG();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::MediaArtwork::Format*"})
        @org.bytedeco.javacpp.annotation.MemberGetter
        public static native com.apple.mediaservices.amskit.bindings.StringView PNG();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class Size extends org.bytedeco.javacpp.Pointer {
        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public Size() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocate()
                return
        }

        public Size(long r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocateArray(r2)
                return
        }

        public Size(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private native void allocate();

        private native void allocateArray(long r1);

        public native double PixelHeight();

        public native com.apple.mediaservices.amskit.bindings.MediaArtwork.Size PixelHeight(double r1);

        public native double PixelWidth();

        public native com.apple.mediaservices.amskit.bindings.MediaArtwork.Size PixelWidth(double r1);

        @Override // org.bytedeco.javacpp.Pointer
        public com.apple.mediaservices.amskit.bindings.MediaArtwork.Size getPointer(long r2) {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.MediaArtwork$Size r0 = new com.apple.mediaservices.amskit.bindings.MediaArtwork$Size
                r0.<init>(r1)
                org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
                com.apple.mediaservices.amskit.bindings.MediaArtwork$Size r1 = (com.apple.mediaservices.amskit.bindings.MediaArtwork.Size) r1
                return r1
        }

        @Override // org.bytedeco.javacpp.Pointer
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.MediaArtwork$Size r0 = r0.getPointer(r1)
                return r0
        }

        @Override // org.bytedeco.javacpp.Pointer
        public com.apple.mediaservices.amskit.bindings.MediaArtwork.Size position(long r1) {
                r0 = this;
                org.bytedeco.javacpp.Pointer r0 = super.position(r1)
                com.apple.mediaservices.amskit.bindings.MediaArtwork$Size r0 = (com.apple.mediaservices.amskit.bindings.MediaArtwork.Size) r0
                return r0
        }

        @Override // org.bytedeco.javacpp.Pointer
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.MediaArtwork$Size r0 = r0.position(r1)
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public MediaArtwork(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.mediaservices.amskit.bindings.ExpectedMediaArtwork make(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0);

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.ExpectedMediaArtworkColor getColor(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::MediaArtwork::ColorKind*"}) com.apple.mediaservices.amskit.bindings.StringView r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl getMap();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.MediaArtwork.Size getSize();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.ExpectedAMSURL getURL(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.MediaArtwork.Size r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::MediaArtwork::CropStyle*"}) com.apple.mediaservices.amskit.bindings.StringView r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::MediaArtwork::Format*"}) com.apple.mediaservices.amskit.bindings.StringView r3, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::MediaArtwork::Quality"}) byte r4);
}
