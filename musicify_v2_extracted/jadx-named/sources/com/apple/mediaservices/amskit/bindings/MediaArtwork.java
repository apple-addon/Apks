package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class MediaArtwork extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    public static class Color extends Pointer {
        static {
            Loader.load();
        }

        public Color() {
            super((Pointer) null);
            allocate();
        }

        private native void allocate();

        private native void allocateArray(long j10);

        @Cast({"std::uint8_t"})
        public native byte Blue();

        public native Color Blue(byte b10);

        @Cast({"std::uint8_t"})
        public native byte Green();

        public native Color Green(byte b10);

        @Cast({"std::uint8_t"})
        public native byte Red();

        public native Color Red(byte b10);

        public Color(long j10) {
            super((Pointer) null);
            allocateArray(j10);
        }

        @Override // org.bytedeco.javacpp.Pointer
        public Color getPointer(long j10) {
            return (Color) new Color(this).offsetAddress(j10);
        }

        @Override // org.bytedeco.javacpp.Pointer
        public Color position(long j10) {
            return (Color) super.position(j10);
        }

        public Color(Pointer pointer) {
            super(pointer);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class ColorKinds extends Pointer {
        static {
            Loader.load();
        }

        @ByRef
        @Cast({"const AMSCore::MediaArtwork::ColorKind*"})
        @MemberGetter
        public static native StringView Background();

        @ByRef
        @Cast({"const AMSCore::MediaArtwork::ColorKind*"})
        @MemberGetter
        public static native StringView Text1();

        @ByRef
        @Cast({"const AMSCore::MediaArtwork::ColorKind*"})
        @MemberGetter
        public static native StringView Text2();

        @ByRef
        @Cast({"const AMSCore::MediaArtwork::ColorKind*"})
        @MemberGetter
        public static native StringView Text3();

        @ByRef
        @Cast({"const AMSCore::MediaArtwork::ColorKind*"})
        @MemberGetter
        public static native StringView Text4();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class CropStyles extends Pointer {
        static {
            Loader.load();
        }

        @ByRef
        @Cast({"const AMSCore::MediaArtwork::CropStyle*"})
        @MemberGetter
        public static native StringView BoundedBox();

        @ByRef
        @Cast({"const AMSCore::MediaArtwork::CropStyle*"})
        @MemberGetter
        public static native StringView ConstrainedHeight();

        @ByRef
        @Cast({"const AMSCore::MediaArtwork::CropStyle*"})
        @MemberGetter
        public static native StringView ConstrainedWidth();

        @ByRef
        @Cast({"const AMSCore::MediaArtwork::CropStyle*"})
        @MemberGetter
        public static native StringView FCCrop270();

        @ByRef
        @Cast({"const AMSCore::MediaArtwork::CropStyle*"})
        @MemberGetter
        public static native StringView FCCrop44();

        @ByRef
        @Cast({"const AMSCore::MediaArtwork::CropStyle*"})
        @MemberGetter
        public static native StringView IconMask();

        @ByRef
        @Cast({"const AMSCore::MediaArtwork::CropStyle*"})
        @MemberGetter
        public static native StringView SourceSize();

        @ByRef
        @Cast({"const AMSCore::MediaArtwork::CropStyle*"})
        @MemberGetter
        public static native StringView SpecificRectangle();

        @ByRef
        @Cast({"const AMSCore::MediaArtwork::CropStyle*"})
        @MemberGetter
        public static native StringView SquareCenterCrop();

        @ByRef
        @Cast({"const AMSCore::MediaArtwork::CropStyle*"})
        @MemberGetter
        public static native StringView TahomaPhoneProductPage();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class Formats extends Pointer {
        static {
            Loader.load();
        }

        @ByRef
        @Cast({"const AMSCore::MediaArtwork::Format*"})
        @MemberGetter
        public static native StringView HEIC();

        @ByRef
        @Cast({"const AMSCore::MediaArtwork::Format*"})
        @MemberGetter
        public static native StringView JPG();

        @ByRef
        @Cast({"const AMSCore::MediaArtwork::Format*"})
        @MemberGetter
        public static native StringView PNG();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class Size extends Pointer {
        static {
            Loader.load();
        }

        public Size() {
            super((Pointer) null);
            allocate();
        }

        private native void allocate();

        private native void allocateArray(long j10);

        public native double PixelHeight();

        public native Size PixelHeight(double d10);

        public native double PixelWidth();

        public native Size PixelWidth(double d10);

        public Size(long j10) {
            super((Pointer) null);
            allocateArray(j10);
        }

        @Override // org.bytedeco.javacpp.Pointer
        public Size getPointer(long j10) {
            return (Size) new Size(this).offsetAddress(j10);
        }

        @Override // org.bytedeco.javacpp.Pointer
        public Size position(long j10) {
            return (Size) super.position(j10);
        }

        public Size(Pointer pointer) {
            super(pointer);
        }
    }

    static {
        Loader.load();
    }

    public MediaArtwork(Pointer pointer) {
        super(pointer);
    }

    @ByVal
    public static native ExpectedMediaArtwork make(@ByVal AMSAnyMapImpl aMSAnyMapImpl);

    @ByVal
    public native ExpectedMediaArtworkColor getColor(@ByVal @Cast({"AMSCore::MediaArtwork::ColorKind*"}) StringView stringView);

    @ByRef
    @Const
    public native AMSAnyMapImpl getMap();

    @ByRef
    @Const
    public native Size getSize();

    @ByVal
    public native ExpectedAMSURL getURL(@ByVal Size size, @ByVal @Cast({"AMSCore::MediaArtwork::CropStyle*"}) StringView stringView, @ByVal @Cast({"AMSCore::MediaArtwork::Format*"}) StringView stringView2, @Cast({"AMSCore::MediaArtwork::Quality"}) byte b10);
}
