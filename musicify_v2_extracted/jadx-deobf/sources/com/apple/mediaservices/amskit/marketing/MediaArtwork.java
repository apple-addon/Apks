package com.apple.mediaservices.amskit.marketing;

import ai.C8537n;
import com.apple.android.music.playback.util.PlayerConstants;
import com.apple.mediaservices.amskit.bindings.AMSURL;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.StringView;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import ni.InterfaceC20884b;
import org.bytedeco.javacpp.BytePointer;
import p150H.C1787a;
import p195J3.C2462J;
import p195J3.C2533x;
import p279N5.C3874b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \"2\u00020\u0001:\u0007\u001c\u001d\u001e\u001f !\"B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J3\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006#"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;", "getColor", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Color;", "colorKind", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;", "getMap", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getSize", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Size;", "getUrl", "Ljava/net/URL;", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "cropStyle", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;", "format", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Format;", "quality", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Quality;", "getUrl-CeU-rY8", "(Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Size;Ljava/lang/String;Ljava/lang/String;B)Lcom/apple/mediaservices/amskit/bindings/Expected;", "Color", "ColorKind", "CropStyle", "Format", "Size", "Quality", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MediaArtwork {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final com.apple.mediaservices.amskit.bindings.MediaArtwork internal;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0005\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Color;", "", "red", "", "green", "blue", "<init>", "(BBB)V", "getRed", "()B", "getGreen", "getBlue", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class Color {
        private final byte blue;
        private final byte green;
        private final byte red;

        public Color(byte b10, byte b11, byte b12) {
            this.red = b10;
            this.green = b11;
            this.blue = b12;
        }

        public static /* synthetic */ Color copy$default(Color color, byte b10, byte b11, byte b12, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                b10 = color.red;
            }
            if ((i10 & 2) != 0) {
                b11 = color.green;
            }
            if ((i10 & 4) != 0) {
                b12 = color.blue;
            }
            return color.copy(b10, b11, b12);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte getRed() {
            return this.red;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final byte getGreen() {
            return this.green;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final byte getBlue() {
            return this.blue;
        }

        public final Color copy(byte red, byte green, byte blue) {
            return new Color(red, green, blue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Color)) {
                return false;
            }
            Color color = (Color) other;
            return this.red == color.red && this.green == color.green && this.blue == color.blue;
        }

        public final byte getBlue() {
            return this.blue;
        }

        public final byte getGreen() {
            return this.green;
        }

        public final byte getRed() {
            return this.red;
        }

        public int hashCode() {
            return Byte.hashCode(this.blue) + ((Byte.hashCode(this.green) + (Byte.hashCode(this.red) * 31)) * 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Color(red=");
            sb2.append((int) this.red);
            sb2.append(", green=");
            sb2.append((int) this.green);
            sb2.append(", blue=");
            return C2533x.m4043d(sb2, this.blue, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;", "", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class ColorKind {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final ColorKind background = new ColorKind(com.apple.mediaservices.amskit.bindings.MediaArtwork.ColorKinds.Background().getString());
        private static final ColorKind text1 = new ColorKind(com.apple.mediaservices.amskit.bindings.MediaArtwork.ColorKinds.Text1().getString());
        private static final ColorKind text2 = new ColorKind(com.apple.mediaservices.amskit.bindings.MediaArtwork.ColorKinds.Text2().getString());
        private static final ColorKind text3 = new ColorKind(com.apple.mediaservices.amskit.bindings.MediaArtwork.ColorKinds.Text3().getString());
        private static final ColorKind text4 = new ColorKind(com.apple.mediaservices.amskit.bindings.MediaArtwork.ColorKinds.Text4().getString());
        private final String value;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind$Companion;", "", "<init>", "()V", "background", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;", "getBackground", "()Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;", "text1", "getText1", "text2", "getText2", "text3", "getText3", "text4", "getText4", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final ColorKind getBackground() {
                return ColorKind.background;
            }

            public final ColorKind getText1() {
                return ColorKind.text1;
            }

            public final ColorKind getText2() {
                return ColorKind.text2;
            }

            public final ColorKind getText3() {
                return ColorKind.text3;
            }

            public final ColorKind getText4() {
                return ColorKind.text4;
            }

            private Companion() {
            }
        }

        public ColorKind(String value) {
            C19981l.m26525g(value, "value");
            this.value = value;
        }

        public static /* synthetic */ ColorKind copy$default(ColorKind colorKind, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = colorKind.value;
            }
            return colorKind.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final ColorKind copy(String value) {
            C19981l.m26525g(value, "value");
            return new ColorKind(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ColorKind) && C19981l.m26521c(this.value, ((ColorKind) other).value);
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return C1787a.m3020f(new StringBuilder("ColorKind(value="), this.value, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;", "map", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final Expected<MediaArtwork> make(AMSAnyMap map) {
            C19981l.m26525g(map, "map");
            Expected<com.apple.mediaservices.amskit.bindings.MediaArtwork> expected = com.apple.mediaservices.amskit.bindings.MediaArtwork.make(map.getInternal()).toExpected();
            if (expected instanceof Expected.Success) {
                com.apple.mediaservices.amskit.bindings.MediaArtwork mediaArtwork = (com.apple.mediaservices.amskit.bindings.MediaArtwork) ((Expected.Success) expected).getValue();
                Expected.Companion companion = Expected.INSTANCE;
                C19981l.m26522d(mediaArtwork);
                return companion.success(new MediaArtwork(mediaArtwork));
            }
            if (!(expected instanceof Expected.Failure)) {
                throw new C8537n();
            }
            return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;", "", "value", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "equals", "", "other", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", "toString", "toString-impl", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC20884b
    public static final class CropStyle {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final String boundedBox = m32535constructorimpl(com.apple.mediaservices.amskit.bindings.MediaArtwork.CropStyles.BoundedBox().getString());
        private static final String constrainedHeight = m32535constructorimpl(com.apple.mediaservices.amskit.bindings.MediaArtwork.CropStyles.ConstrainedHeight().getString());
        private static final String constrainedWidth = m32535constructorimpl(com.apple.mediaservices.amskit.bindings.MediaArtwork.CropStyles.ConstrainedWidth().getString());
        private static final String fCCrop270 = m32535constructorimpl(com.apple.mediaservices.amskit.bindings.MediaArtwork.CropStyles.FCCrop270().getString());
        private static final String fCCrop44 = m32535constructorimpl(com.apple.mediaservices.amskit.bindings.MediaArtwork.CropStyles.FCCrop44().getString());
        private static final String iconMask = m32535constructorimpl(com.apple.mediaservices.amskit.bindings.MediaArtwork.CropStyles.IconMask().getString());
        private static final String sourceSize = m32535constructorimpl(com.apple.mediaservices.amskit.bindings.MediaArtwork.CropStyles.SourceSize().getString());
        private static final String specificRectangle = m32535constructorimpl(com.apple.mediaservices.amskit.bindings.MediaArtwork.CropStyles.SpecificRectangle().getString());
        private static final String squareCenterCrop = m32535constructorimpl(com.apple.mediaservices.amskit.bindings.MediaArtwork.CropStyles.SquareCenterCrop().getString());
        private static final String tahomaPhoneProductPage = m32535constructorimpl(com.apple.mediaservices.amskit.bindings.MediaArtwork.CropStyles.TahomaPhoneProductPage().getString());
        private final String value;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u000f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0013\u0010\u0011\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0013\u0010\u0013\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0014\u0010\u0007R\u0013\u0010\u0015\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0016\u0010\u0007R\u0013\u0010\u0017\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0018\u0010\u0007R\u0013\u0010\u0019\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001a\u0010\u0007¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle$Companion;", "", "<init>", "()V", "boundedBox", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;", "getBoundedBox-PE_aFsU", "()Ljava/lang/String;", "Ljava/lang/String;", "constrainedHeight", "getConstrainedHeight-PE_aFsU", "constrainedWidth", "getConstrainedWidth-PE_aFsU", "fCCrop270", "getFCCrop270-PE_aFsU", "fCCrop44", "getFCCrop44-PE_aFsU", "iconMask", "getIconMask-PE_aFsU", "sourceSize", "getSourceSize-PE_aFsU", "specificRectangle", "getSpecificRectangle-PE_aFsU", "squareCenterCrop", "getSquareCenterCrop-PE_aFsU", "tahomaPhoneProductPage", "getTahomaPhoneProductPage-PE_aFsU", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            /* JADX INFO: renamed from: getBoundedBox-PE_aFsU, reason: not valid java name */
            public final String m32541getBoundedBoxPE_aFsU() {
                return CropStyle.boundedBox;
            }

            /* JADX INFO: renamed from: getConstrainedHeight-PE_aFsU, reason: not valid java name */
            public final String m32542getConstrainedHeightPE_aFsU() {
                return CropStyle.constrainedHeight;
            }

            /* JADX INFO: renamed from: getConstrainedWidth-PE_aFsU, reason: not valid java name */
            public final String m32543getConstrainedWidthPE_aFsU() {
                return CropStyle.constrainedWidth;
            }

            /* JADX INFO: renamed from: getFCCrop270-PE_aFsU, reason: not valid java name */
            public final String m32544getFCCrop270PE_aFsU() {
                return CropStyle.fCCrop270;
            }

            /* JADX INFO: renamed from: getFCCrop44-PE_aFsU, reason: not valid java name */
            public final String m32545getFCCrop44PE_aFsU() {
                return CropStyle.fCCrop44;
            }

            /* JADX INFO: renamed from: getIconMask-PE_aFsU, reason: not valid java name */
            public final String m32546getIconMaskPE_aFsU() {
                return CropStyle.iconMask;
            }

            /* JADX INFO: renamed from: getSourceSize-PE_aFsU, reason: not valid java name */
            public final String m32547getSourceSizePE_aFsU() {
                return CropStyle.sourceSize;
            }

            /* JADX INFO: renamed from: getSpecificRectangle-PE_aFsU, reason: not valid java name */
            public final String m32548getSpecificRectanglePE_aFsU() {
                return CropStyle.specificRectangle;
            }

            /* JADX INFO: renamed from: getSquareCenterCrop-PE_aFsU, reason: not valid java name */
            public final String m32549getSquareCenterCropPE_aFsU() {
                return CropStyle.squareCenterCrop;
            }

            /* JADX INFO: renamed from: getTahomaPhoneProductPage-PE_aFsU, reason: not valid java name */
            public final String m32550getTahomaPhoneProductPagePE_aFsU() {
                return CropStyle.tahomaPhoneProductPage;
            }

            private Companion() {
            }
        }

        private /* synthetic */ CropStyle(String str) {
            this.value = str;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ CropStyle m32534boximpl(String str) {
            return new CropStyle(str);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static String m32535constructorimpl(String value) {
            C19981l.m26525g(value, "value");
            return value;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m32536equalsimpl(String str, Object obj) {
            return (obj instanceof CropStyle) && C19981l.m26521c(str, ((CropStyle) obj).m32540unboximpl());
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m32537equalsimpl0(String str, String str2) {
            return C19981l.m26521c(str, str2);
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m32538hashCodeimpl(String str) {
            return str.hashCode();
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m32539toStringimpl(String str) {
            return C2462J.m3878c(')', "CropStyle(value=", str);
        }

        public boolean equals(Object obj) {
            return m32536equalsimpl(this.value, obj);
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return m32538hashCodeimpl(this.value);
        }

        public String toString() {
            return m32539toStringimpl(this.value);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ String m32540unboximpl() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Format;", "", "value", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "equals", "", "other", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", "toString", "toString-impl", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC20884b
    public static final class Format {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final String heic = m32552constructorimpl(com.apple.mediaservices.amskit.bindings.MediaArtwork.Formats.HEIC().getString());
        private static final String jpg = m32552constructorimpl(com.apple.mediaservices.amskit.bindings.MediaArtwork.Formats.JPG().getString());
        private static final String png = m32552constructorimpl(com.apple.mediaservices.amskit.bindings.MediaArtwork.Formats.PNG().getString());
        private final String value;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007¨\u0006\r"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Format$Companion;", "", "<init>", "()V", "heic", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Format;", "getHeic-IVk_4H0", "()Ljava/lang/String;", "Ljava/lang/String;", "jpg", "getJpg-IVk_4H0", "png", "getPng-IVk_4H0", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            /* JADX INFO: renamed from: getHeic-IVk_4H0, reason: not valid java name */
            public final String m32558getHeicIVk_4H0() {
                return Format.heic;
            }

            /* JADX INFO: renamed from: getJpg-IVk_4H0, reason: not valid java name */
            public final String m32559getJpgIVk_4H0() {
                return Format.jpg;
            }

            /* JADX INFO: renamed from: getPng-IVk_4H0, reason: not valid java name */
            public final String m32560getPngIVk_4H0() {
                return Format.png;
            }

            private Companion() {
            }
        }

        private /* synthetic */ Format(String str) {
            this.value = str;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ Format m32551boximpl(String str) {
            return new Format(str);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static String m32552constructorimpl(String value) {
            C19981l.m26525g(value, "value");
            return value;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m32553equalsimpl(String str, Object obj) {
            return (obj instanceof Format) && C19981l.m26521c(str, ((Format) obj).m32557unboximpl());
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m32554equalsimpl0(String str, String str2) {
            return C19981l.m26521c(str, str2);
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m32555hashCodeimpl(String str) {
            return str.hashCode();
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m32556toStringimpl(String str) {
            return C2462J.m3878c(')', "Format(value=", str);
        }

        public boolean equals(Object obj) {
            return m32553equalsimpl(this.value, obj);
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return m32555hashCodeimpl(this.value);
        }

        public String toString() {
            return m32556toStringimpl(this.value);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ String m32557unboximpl() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Size;", "", "pixelHeight", "", "pixelWidth", "<init>", "(DD)V", "getPixelHeight", "()D", "getPixelWidth", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class Size {
        private final double pixelHeight;
        private final double pixelWidth;

        public Size(double d10, double d11) {
            this.pixelHeight = d10;
            this.pixelWidth = d11;
        }

        public static /* synthetic */ Size copy$default(Size size, double d10, double d11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                d10 = size.pixelHeight;
            }
            if ((i10 & 2) != 0) {
                d11 = size.pixelWidth;
            }
            return size.copy(d10, d11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getPixelHeight() {
            return this.pixelHeight;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getPixelWidth() {
            return this.pixelWidth;
        }

        public final Size copy(double pixelHeight, double pixelWidth) {
            return new Size(pixelHeight, pixelWidth);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Size)) {
                return false;
            }
            Size size = (Size) other;
            return Double.compare(this.pixelHeight, size.pixelHeight) == 0 && Double.compare(this.pixelWidth, size.pixelWidth) == 0;
        }

        public final double getPixelHeight() {
            return this.pixelHeight;
        }

        public final double getPixelWidth() {
            return this.pixelWidth;
        }

        public int hashCode() {
            return Double.hashCode(this.pixelWidth) + (Double.hashCode(this.pixelHeight) * 31);
        }

        public String toString() {
            return "Size(pixelHeight=" + this.pixelHeight + ", pixelWidth=" + this.pixelWidth + ')';
        }
    }

    public MediaArtwork(com.apple.mediaservices.amskit.bindings.MediaArtwork internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    public final Expected<Color> getColor(ColorKind colorKind) throws Exception {
        C19981l.m26525g(colorKind, "colorKind");
        StringView.Companion companion = StringView.INSTANCE;
        String value = colorKind.getValue();
        BytePointer bytePointer = new BytePointer(value);
        try {
            StringView stringView = new StringView(bytePointer, value.length(), null);
            try {
                Expected<com.apple.mediaservices.amskit.bindings.MediaArtwork.Color> expected = this.internal.getColor(stringView).toExpected();
                stringView.close();
                bytePointer.close();
                if (!(expected instanceof Expected.Success)) {
                    if (!(expected instanceof Expected.Failure)) {
                        throw new C8537n();
                    }
                    return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
                }
                com.apple.mediaservices.amskit.bindings.MediaArtwork.Color color = (com.apple.mediaservices.amskit.bindings.MediaArtwork.Color) ((Expected.Success) expected).getValue();
                return Expected.INSTANCE.success(new Color(color.Red(), color.Green(), color.Blue()));
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C3874b0.m5957b(stringView, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                C3874b0.m5957b(bytePointer, th4);
                throw th5;
            }
        }
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.MediaArtwork getInternal() {
        return this.internal;
    }

    public final AMSAnyMap getMap() {
        return this.internal.getMap().wrap();
    }

    public final Size getSize() {
        com.apple.mediaservices.amskit.bindings.MediaArtwork.Size size = this.internal.getSize();
        return new Size(size.PixelHeight(), size.PixelWidth());
    }

    /* JADX INFO: renamed from: getUrl-CeU-rY8, reason: not valid java name */
    public final Expected<URL> m32533getUrlCeUrY8(Size size, String cropStyle, String format, byte quality) {
        C19981l.m26525g(size, "size");
        C19981l.m26525g(cropStyle, "cropStyle");
        C19981l.m26525g(format, "format");
        StringView.Companion companion = StringView.INSTANCE;
        BytePointer bytePointer = new BytePointer(cropStyle);
        try {
            C19976g c19976g = null;
            StringView stringView = new StringView(bytePointer, cropStyle.length(), c19976g);
            try {
                BytePointer bytePointer2 = new BytePointer(format);
                try {
                    StringView stringView2 = new StringView(bytePointer2, format.length(), c19976g);
                    try {
                        com.apple.mediaservices.amskit.bindings.MediaArtwork mediaArtwork = this.internal;
                        com.apple.mediaservices.amskit.bindings.MediaArtwork.Size size2 = new com.apple.mediaservices.amskit.bindings.MediaArtwork.Size();
                        size2.PixelWidth(size.getPixelWidth());
                        size2.PixelHeight(size.getPixelHeight());
                        Expected<AMSURL> expected = mediaArtwork.getURL(size2, stringView, stringView2, quality).toExpected();
                        stringView2.close();
                        bytePointer2.close();
                        stringView.close();
                        bytePointer.close();
                        if (expected instanceof Expected.Success) {
                            return Expected.INSTANCE.success(((AMSURL) ((Expected.Success) expected).getValue()).toURL$AMSKit_fullRelease());
                        }
                        if (!(expected instanceof Expected.Failure)) {
                            throw new C8537n();
                        }
                        return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C3874b0.m5957b(stringView2, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        C3874b0.m5957b(bytePointer2, th4);
                        throw th5;
                    }
                }
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    C3874b0.m5957b(stringView, th6);
                    throw th7;
                }
            }
        } catch (Throwable th8) {
            try {
                throw th8;
            } catch (Throwable th9) {
                C3874b0.m5957b(bytePointer, th8);
                throw th9;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Quality;", "", "value", "", "constructor-impl", "(B)B", "getValue", "()B", "equals", "", "other", "equals-impl", "(BLjava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(B)I", "toString", "", "toString-impl", "(B)Ljava/lang/String;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC20884b
    public static final class Quality {
        private final byte value;

        private /* synthetic */ Quality(byte b10) {
            this.value = b10;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ Quality m32561boximpl(byte b10) {
            return new Quality(b10);
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m32563equalsimpl(byte b10, Object obj) {
            return (obj instanceof Quality) && b10 == ((Quality) obj).m32567unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m32564equalsimpl0(byte b10, byte b11) {
            return b10 == b11;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m32565hashCodeimpl(byte b10) {
            return Byte.hashCode(b10);
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m32566toStringimpl(byte b10) {
            return "Quality(value=" + ((int) b10) + ')';
        }

        public boolean equals(Object obj) {
            return m32563equalsimpl(this.value, obj);
        }

        public final byte getValue() {
            return this.value;
        }

        public int hashCode() {
            return m32565hashCodeimpl(this.value);
        }

        public String toString() {
            return m32566toStringimpl(this.value);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ byte m32567unboximpl() {
            return this.value;
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static byte m32562constructorimpl(byte b10) {
            return b10;
        }
    }
}
