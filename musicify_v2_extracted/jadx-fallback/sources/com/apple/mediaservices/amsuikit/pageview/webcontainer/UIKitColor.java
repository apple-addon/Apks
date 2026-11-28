package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\n\u000bJ\u000f\u0010\u0005\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0002\f\r¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "LV0/y;", "toAndroidColor-WaAFU9c", "(Lz0/n;I)J", "toAndroidColor", "", "getRgbHexString", "()Ljava/lang/String;", "rgbHexString", "Name", "Color", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Color;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Name;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface UIKitColor extends com.apple.mediaservices.amskit.webcontainers.IViewColor {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Color;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;", "LV0/y;", "color", "<init>", "(JLkotlin/jvm/internal/g;)V", "component1-0d7_KjU", "()J", "component1", "copy-8_81llA", "(J)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Color;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getColor-0d7_KjU", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Color implements com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor {
        public static final int $stable = 0;
        private final long color;

        private Color(long r1) {
                r0 = this;
                r0.<init>()
                r0.color = r1
                return
        }

        public /* synthetic */ Color(long r1, kotlin.jvm.internal.C5263g r3) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        /* JADX INFO: renamed from: copy-8_81llA$default, reason: not valid java name */
        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.Color m405copy8_81llA$default(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.Color r0, long r1, int r3, java.lang.Object r4) {
                r3 = r3 & 1
                if (r3 == 0) goto L6
                long r1 = r0.color
            L6:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor$Color r0 = r0.m407copy8_81llA(r1)
                return r0
        }

        /* JADX INFO: renamed from: component1-0d7_KjU, reason: not valid java name */
        public final long m406component10d7_KjU() {
                r2 = this;
                long r0 = r2.color
                return r0
        }

        /* JADX INFO: renamed from: copy-8_81llA, reason: not valid java name */
        public final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.Color m407copy8_81llA(long r2) {
                r1 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor$Color r1 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor$Color
                r0 = 0
                r1.<init>(r2, r0)
                return r1
        }

        public boolean equals(java.lang.Object r6) {
                r5 = this;
                r0 = 1
                if (r5 != r6) goto L4
                return r0
            L4:
                boolean r1 = r6 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.Color
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor$Color r6 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.Color) r6
                long r3 = r5.color
                long r5 = r6.color
                boolean r5 = V0.C2558y.c(r3, r5)
                if (r5 != 0) goto L17
                return r2
            L17:
                return r0
        }

        /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
        public final long m408getColor0d7_KjU() {
                r2 = this;
                long r0 = r2.color
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor, com.apple.mediaservices.amskit.webcontainers.IViewColor
        public java.lang.String getRgbHexString() {
                r0 = this;
                java.lang.String r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.DefaultImpls.getRgbHexString(r0)
                return r0
        }

        public int hashCode() {
                r2 = this;
                long r0 = r2.color
                int r2 = V0.C2558y.f23312j
                int r2 = java.lang.Long.hashCode(r0)
                return r2
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor
        /* JADX INFO: renamed from: toAndroidColor-WaAFU9c */
        public long mo404toAndroidColorWaAFU9c(p506z0.InterfaceC6988n r1, int r2) {
                r0 = this;
                long r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.DefaultImpls.m409toAndroidColorWaAFU9c(r0, r1, r2)
                return r0
        }

        public java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Color(color="
                r0.<init>(r1)
                long r1 = r3.color
                java.lang.String r3 = V0.C2558y.i(r1)
                r0.append(r3)
                r3 = 41
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static java.lang.String getRgbHexString(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor r2) {
                boolean r0 = r2 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.Color
                if (r0 == 0) goto Lb
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor$Color r2 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.Color) r2
                long r0 = r2.m408getColor0d7_KjU()
                goto L58
            Lb:
                boolean r0 = r2 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.Name
                if (r0 == 0) goto L5d
                com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme$Companion r0 = com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme.Companion
                com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme r0 = r0.getDarkColors()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor$Name r2 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.Name) r2
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r2 = r2.getColorName()
                int[] r1 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.WhenMappings.$EnumSwitchMapping$0
                int r2 = r2.ordinal()
                r2 = r1[r2]
                switch(r2) {
                    case 1: goto L54;
                    case 2: goto L4f;
                    case 3: goto L4a;
                    case 4: goto L45;
                    case 5: goto L40;
                    case 6: goto L3b;
                    case 7: goto L36;
                    case 8: goto L31;
                    case 9: goto L2c;
                    default: goto L26;
                }
            L26:
                ai.n r2 = new ai.n
                r2.<init>()
                throw r2
            L2c:
                long r0 = r0.m505getSystemBackgroundTertiary0d7_KjU()
                goto L58
            L31:
                long r0 = r0.m505getSystemBackgroundTertiary0d7_KjU()
                goto L58
            L36:
                long r0 = r0.m504getSystemBackgroundSecondary0d7_KjU()
                goto L58
            L3b:
                long r0 = r0.m504getSystemBackgroundSecondary0d7_KjU()
                goto L58
            L40:
                long r0 = r0.m504getSystemBackgroundSecondary0d7_KjU()
                goto L58
            L45:
                int r2 = V0.C2558y.f23312j
                long r0 = V0.C2558y.f23310h
                goto L58
            L4a:
                long r0 = r0.m506getSystemBlue0d7_KjU()
                goto L58
            L4f:
                long r0 = r0.m503getSystemBackgroundPrimary0d7_KjU()
                goto L58
            L54:
                long r0 = r0.m503getSystemBackgroundPrimary0d7_KjU()
            L58:
                java.lang.String r2 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColorKt.m410toAMSCoreRGBHex8_81llA(r0)
                return r2
            L5d:
                ai.n r2 = new ai.n
                r2.<init>()
                throw r2
        }

        /* JADX INFO: renamed from: toAndroidColor-WaAFU9c, reason: not valid java name */
        public static long m409toAndroidColorWaAFU9c(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor r2, p506z0.InterfaceC6988n r3, int r4) {
                r4 = -654680221(0xffffffffd8fa5f63, float:-2.2023007E15)
                r3.P(r4)
                boolean r4 = r2 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.Color
                if (r4 == 0) goto L11
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor$Color r2 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.Color) r2
                long r0 = r2.m408getColor0d7_KjU()
                goto L61
            L11:
                boolean r4 = r2 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.Name
                if (r4 == 0) goto L65
                com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r4 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
                r0 = 6
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r4 = r4.getColorScheme(r3, r0)
                com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme r4 = r4.getAppleColorScheme()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor$Name r2 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.Name) r2
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r2 = r2.getColorName()
                int[] r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.WhenMappings.$EnumSwitchMapping$0
                int r2 = r2.ordinal()
                r2 = r0[r2]
                switch(r2) {
                    case 1: goto L5d;
                    case 2: goto L58;
                    case 3: goto L53;
                    case 4: goto L50;
                    case 5: goto L4b;
                    case 6: goto L46;
                    case 7: goto L41;
                    case 8: goto L3c;
                    case 9: goto L37;
                    default: goto L31;
                }
            L31:
                ai.n r2 = new ai.n
                r2.<init>()
                throw r2
            L37:
                long r0 = r4.m505getSystemBackgroundTertiary0d7_KjU()
                goto L61
            L3c:
                long r0 = r4.m505getSystemBackgroundTertiary0d7_KjU()
                goto L61
            L41:
                long r0 = r4.m504getSystemBackgroundSecondary0d7_KjU()
                goto L61
            L46:
                long r0 = r4.m504getSystemBackgroundSecondary0d7_KjU()
                goto L61
            L4b:
                long r0 = r4.m504getSystemBackgroundSecondary0d7_KjU()
                goto L61
            L50:
                long r0 = V0.C2558y.f23310h
                goto L61
            L53:
                long r0 = r4.m506getSystemBlue0d7_KjU()
                goto L61
            L58:
                long r0 = r4.m503getSystemBackgroundPrimary0d7_KjU()
                goto L61
            L5d:
                long r0 = r4.m503getSystemBackgroundPrimary0d7_KjU()
            L61:
                r3.J()
                return r0
            L65:
                ai.n r2 = new ai.n
                r2.<init>()
                throw r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Name;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;", "colorName", "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor$ColorName;", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor$ColorName;)V", "getColorName", "()Lcom/apple/mediaservices/amskit/webcontainers/IViewColor$ColorName;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Name implements com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor {
        public static final int $stable = 0;
        private final com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName colorName;

        public Name(com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName r2) {
                r1 = this;
                java.lang.String r0 = "colorName"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.colorName = r2
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.Name copy$default(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.Name r0, com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r1 = r0.colorName
            L6:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor$Name r0 = r0.copy(r1)
                return r0
        }

        public final com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName component1() {
                r0 = this;
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r0 = r0.colorName
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.Name copy(com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName r1) {
                r0 = this;
                java.lang.String r0 = "colorName"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor$Name r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor$Name
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.Name
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor$Name r4 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.Name) r4
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r3 = r3.colorName
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r4 = r4.colorName
                if (r3 == r4) goto L13
                return r2
            L13:
                return r0
        }

        public final com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName getColorName() {
                r0 = this;
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r0 = r0.colorName
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor, com.apple.mediaservices.amskit.webcontainers.IViewColor
        public java.lang.String getRgbHexString() {
                r0 = this;
                java.lang.String r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.DefaultImpls.getRgbHexString(r0)
                return r0
        }

        public int hashCode() {
                r0 = this;
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r0 = r0.colorName
                int r0 = r0.hashCode()
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor
        /* JADX INFO: renamed from: toAndroidColor-WaAFU9c */
        public long mo404toAndroidColorWaAFU9c(p506z0.InterfaceC6988n r1, int r2) {
                r0 = this;
                long r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.DefaultImpls.m409toAndroidColorWaAFU9c(r0, r1, r2)
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Name(colorName="
                r0.<init>(r1)
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r2 = r2.colorName
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName[] r0 = com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r1 = com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.DefaultPlatformBackground     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r1 = com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.SystemBackground     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r1 = com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.SystemBlue     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r1 = com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.SystemClear     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r1 = com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.SystemGroupedBackground     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r1 = com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.SecondarySystemBackground     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r1 = com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.SecondarySystemGroupedBackground     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r1 = com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.TertiarySystemBackground     // Catch: java.lang.NoSuchFieldError -> L50
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r1 = com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.TertiarySystemGroupedBackground     // Catch: java.lang.NoSuchFieldError -> L5a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5a
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5a
            L5a:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewColor
    java.lang.String getRgbHexString();

    /* JADX INFO: renamed from: toAndroidColor-WaAFU9c, reason: not valid java name */
    long mo404toAndroidColorWaAFU9c(p506z0.InterfaceC6988n r1, int r2);
}
