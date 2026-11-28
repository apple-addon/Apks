package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import V0.C2558y;
import com.apple.mediaservices.amskit.webcontainers.IViewColor;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\n\u000bJ\u000f\u0010\u0005\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0002\f\r¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "LV0/y;", "toAndroidColor-WaAFU9c", "(Lz0/n;I)J", "toAndroidColor", "", "getRgbHexString", "()Ljava/lang/String;", "rgbHexString", "Name", "Color", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Color;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Name;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface UIKitColor extends IViewColor {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Color;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;", "LV0/y;", TtmlNode.ATTR_TTS_COLOR, "<init>", "(JLkotlin/jvm/internal/g;)V", "component1-0d7_KjU", "()J", "component1", "copy-8_81llA", "(J)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Color;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getColor-0d7_KjU", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Color implements UIKitColor {
        public static final int $stable = 0;
        private final long color;

        public /* synthetic */ Color(long j10, C5263g c5263g) {
            this(j10);
        }

        /* JADX INFO: renamed from: copy-8_81llA$default, reason: not valid java name */
        public static /* synthetic */ Color m405copy8_81llA$default(Color color, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = color.color;
            }
            return color.m407copy8_81llA(j10);
        }

        /* JADX INFO: renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
        public final long getColor() {
            return this.color;
        }

        /* JADX INFO: renamed from: copy-8_81llA, reason: not valid java name */
        public final Color m407copy8_81llA(long color) {
            return new Color(color, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Color) && C2558y.c(this.color, ((Color) other).color);
        }

        /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
        public final long m408getColor0d7_KjU() {
            return this.color;
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor, com.apple.mediaservices.amskit.webcontainers.IViewColor
        public String getRgbHexString() {
            return DefaultImpls.getRgbHexString(this);
        }

        public int hashCode() {
            long j10 = this.color;
            int i10 = C2558y.f23312j;
            return Long.hashCode(j10);
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor
        /* JADX INFO: renamed from: toAndroidColor-WaAFU9c */
        public long mo404toAndroidColorWaAFU9c(InterfaceC6988n interfaceC6988n, int i10) {
            return DefaultImpls.m409toAndroidColorWaAFU9c(this, interfaceC6988n, i10);
        }

        public String toString() {
            return "Color(color=" + ((Object) C2558y.i(this.color)) + ')';
        }

        private Color(long j10) {
            this.color = j10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static String getRgbHexString(UIKitColor uIKitColor) {
            long jM503getSystemBackgroundPrimary0d7_KjU;
            if (uIKitColor instanceof Color) {
                jM503getSystemBackgroundPrimary0d7_KjU = ((Color) uIKitColor).m408getColor0d7_KjU();
            } else {
                if (!(uIKitColor instanceof Name)) {
                    throw new p020ai.n();
                }
                AppleColorScheme darkColors = AppleColorScheme.INSTANCE.getDarkColors();
                switch (WhenMappings.$EnumSwitchMapping$0[((Name) uIKitColor).getColorName().ordinal()]) {
                    case 1:
                        jM503getSystemBackgroundPrimary0d7_KjU = darkColors.m503getSystemBackgroundPrimary0d7_KjU();
                        break;
                    case 2:
                        jM503getSystemBackgroundPrimary0d7_KjU = darkColors.m503getSystemBackgroundPrimary0d7_KjU();
                        break;
                    case 3:
                        jM503getSystemBackgroundPrimary0d7_KjU = darkColors.m506getSystemBlue0d7_KjU();
                        break;
                    case 4:
                        int i10 = C2558y.f23312j;
                        jM503getSystemBackgroundPrimary0d7_KjU = C2558y.f23310h;
                        break;
                    case 5:
                        jM503getSystemBackgroundPrimary0d7_KjU = darkColors.m504getSystemBackgroundSecondary0d7_KjU();
                        break;
                    case 6:
                        jM503getSystemBackgroundPrimary0d7_KjU = darkColors.m504getSystemBackgroundSecondary0d7_KjU();
                        break;
                    case 7:
                        jM503getSystemBackgroundPrimary0d7_KjU = darkColors.m504getSystemBackgroundSecondary0d7_KjU();
                        break;
                    case 8:
                        jM503getSystemBackgroundPrimary0d7_KjU = darkColors.m505getSystemBackgroundTertiary0d7_KjU();
                        break;
                    case 9:
                        jM503getSystemBackgroundPrimary0d7_KjU = darkColors.m505getSystemBackgroundTertiary0d7_KjU();
                        break;
                    default:
                        throw new p020ai.n();
                }
            }
            return UIKitColorKt.m410toAMSCoreRGBHex8_81llA(jM503getSystemBackgroundPrimary0d7_KjU);
        }

        /* JADX INFO: renamed from: toAndroidColor-WaAFU9c, reason: not valid java name */
        public static long m409toAndroidColorWaAFU9c(UIKitColor uIKitColor, InterfaceC6988n interfaceC6988n, int i10) {
            long jM503getSystemBackgroundPrimary0d7_KjU;
            interfaceC6988n.P(-654680221);
            if (uIKitColor instanceof Color) {
                jM503getSystemBackgroundPrimary0d7_KjU = ((Color) uIKitColor).m408getColor0d7_KjU();
            } else {
                if (!(uIKitColor instanceof Name)) {
                    throw new p020ai.n();
                }
                AppleColorScheme appleColorScheme = AMSUIKitTheme.INSTANCE.getColorScheme(interfaceC6988n, 6).getAppleColorScheme();
                switch (WhenMappings.$EnumSwitchMapping$0[((Name) uIKitColor).getColorName().ordinal()]) {
                    case 1:
                        jM503getSystemBackgroundPrimary0d7_KjU = appleColorScheme.m503getSystemBackgroundPrimary0d7_KjU();
                        break;
                    case 2:
                        jM503getSystemBackgroundPrimary0d7_KjU = appleColorScheme.m503getSystemBackgroundPrimary0d7_KjU();
                        break;
                    case 3:
                        jM503getSystemBackgroundPrimary0d7_KjU = appleColorScheme.m506getSystemBlue0d7_KjU();
                        break;
                    case 4:
                        jM503getSystemBackgroundPrimary0d7_KjU = C2558y.f23310h;
                        break;
                    case 5:
                        jM503getSystemBackgroundPrimary0d7_KjU = appleColorScheme.m504getSystemBackgroundSecondary0d7_KjU();
                        break;
                    case 6:
                        jM503getSystemBackgroundPrimary0d7_KjU = appleColorScheme.m504getSystemBackgroundSecondary0d7_KjU();
                        break;
                    case 7:
                        jM503getSystemBackgroundPrimary0d7_KjU = appleColorScheme.m504getSystemBackgroundSecondary0d7_KjU();
                        break;
                    case 8:
                        jM503getSystemBackgroundPrimary0d7_KjU = appleColorScheme.m505getSystemBackgroundTertiary0d7_KjU();
                        break;
                    case 9:
                        jM503getSystemBackgroundPrimary0d7_KjU = appleColorScheme.m505getSystemBackgroundTertiary0d7_KjU();
                        break;
                    default:
                        throw new p020ai.n();
                }
            }
            interfaceC6988n.J();
            return jM503getSystemBackgroundPrimary0d7_KjU;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Name;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;", "colorName", "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor$ColorName;", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor$ColorName;)V", "getColorName", "()Lcom/apple/mediaservices/amskit/webcontainers/IViewColor$ColorName;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Name implements UIKitColor {
        public static final int $stable = 0;
        private final IViewColor.ColorName colorName;

        public Name(IViewColor.ColorName colorName) {
            kotlin.jvm.internal.l.g(colorName, "colorName");
            this.colorName = colorName;
        }

        public static /* synthetic */ Name copy$default(Name name, IViewColor.ColorName colorName, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                colorName = name.colorName;
            }
            return name.copy(colorName);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final IViewColor.ColorName getColorName() {
            return this.colorName;
        }

        public final Name copy(IViewColor.ColorName colorName) {
            kotlin.jvm.internal.l.g(colorName, "colorName");
            return new Name(colorName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Name) && this.colorName == ((Name) other).colorName;
        }

        public final IViewColor.ColorName getColorName() {
            return this.colorName;
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor, com.apple.mediaservices.amskit.webcontainers.IViewColor
        public String getRgbHexString() {
            return DefaultImpls.getRgbHexString(this);
        }

        public int hashCode() {
            return this.colorName.hashCode();
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor
        /* JADX INFO: renamed from: toAndroidColor-WaAFU9c */
        public long mo404toAndroidColorWaAFU9c(InterfaceC6988n interfaceC6988n, int i10) {
            return DefaultImpls.m409toAndroidColorWaAFU9c(this, interfaceC6988n, i10);
        }

        public String toString() {
            return "Name(colorName=" + this.colorName + ')';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IViewColor.ColorName.values().length];
            try {
                iArr[IViewColor.ColorName.DefaultPlatformBackground.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IViewColor.ColorName.SystemBackground.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IViewColor.ColorName.SystemBlue.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IViewColor.ColorName.SystemClear.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[IViewColor.ColorName.SystemGroupedBackground.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[IViewColor.ColorName.SecondarySystemBackground.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[IViewColor.ColorName.SecondarySystemGroupedBackground.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[IViewColor.ColorName.TertiarySystemBackground.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[IViewColor.ColorName.TertiarySystemGroupedBackground.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewColor
    String getRgbHexString();

    /* JADX INFO: renamed from: toAndroidColor-WaAFU9c, reason: not valid java name */
    long mo404toAndroidColorWaAFU9c(InterfaceC6988n interfaceC6988n, int i10);
}
