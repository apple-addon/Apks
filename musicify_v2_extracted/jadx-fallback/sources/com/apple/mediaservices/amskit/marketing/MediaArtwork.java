package com.apple.mediaservices.amskit.marketing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \"2\u00020\u0001:\u0007\u001c\u001d\u001e\u001f !\"B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J3\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006#"}, d2 = {"Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;", "getColor", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Color;", "colorKind", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;", "getMap", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getSize", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Size;", "getUrl", "Ljava/net/URL;", "size", "cropStyle", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;", "format", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Format;", "quality", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Quality;", "getUrl-CeU-rY8", "(Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Size;Ljava/lang/String;Ljava/lang/String;B)Lcom/apple/mediaservices/amskit/bindings/Expected;", "Color", "ColorKind", "CropStyle", "Format", "Size", "Quality", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaArtwork {
    public static final com.apple.mediaservices.amskit.marketing.MediaArtwork.Companion Companion = null;
    private final com.apple.mediaservices.amskit.bindings.MediaArtwork internal;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0005\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Color;", "", "red", "", "green", "blue", "<init>", "(BBB)V", "getRed", "()B", "getGreen", "getBlue", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Color {
        private final byte blue;
        private final byte green;
        private final byte red;

        public Color(byte r1, byte r2, byte r3) {
                r0 = this;
                r0.<init>()
                r0.red = r1
                r0.green = r2
                r0.blue = r3
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.marketing.MediaArtwork.Color copy$default(com.apple.mediaservices.amskit.marketing.MediaArtwork.Color r0, byte r1, byte r2, byte r3, int r4, java.lang.Object r5) {
                r5 = r4 & 1
                if (r5 == 0) goto L6
                byte r1 = r0.red
            L6:
                r5 = r4 & 2
                if (r5 == 0) goto Lc
                byte r2 = r0.green
            Lc:
                r4 = r4 & 4
                if (r4 == 0) goto L12
                byte r3 = r0.blue
            L12:
                com.apple.mediaservices.amskit.marketing.MediaArtwork$Color r0 = r0.copy(r1, r2, r3)
                return r0
        }

        public final byte component1() {
                r0 = this;
                byte r0 = r0.red
                return r0
        }

        public final byte component2() {
                r0 = this;
                byte r0 = r0.green
                return r0
        }

        public final byte component3() {
                r0 = this;
                byte r0 = r0.blue
                return r0
        }

        public final com.apple.mediaservices.amskit.marketing.MediaArtwork.Color copy(byte r1, byte r2, byte r3) {
                r0 = this;
                com.apple.mediaservices.amskit.marketing.MediaArtwork$Color r0 = new com.apple.mediaservices.amskit.marketing.MediaArtwork$Color
                r0.<init>(r1, r2, r3)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.mediaservices.amskit.marketing.MediaArtwork.Color
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amskit.marketing.MediaArtwork$Color r5 = (com.apple.mediaservices.amskit.marketing.MediaArtwork.Color) r5
                byte r1 = r4.red
                byte r3 = r5.red
                if (r1 == r3) goto L13
                return r2
            L13:
                byte r1 = r4.green
                byte r3 = r5.green
                if (r1 == r3) goto L1a
                return r2
            L1a:
                byte r4 = r4.blue
                byte r5 = r5.blue
                if (r4 == r5) goto L21
                return r2
            L21:
                return r0
        }

        public final byte getBlue() {
                r0 = this;
                byte r0 = r0.blue
                return r0
        }

        public final byte getGreen() {
                r0 = this;
                byte r0 = r0.green
                return r0
        }

        public final byte getRed() {
                r0 = this;
                byte r0 = r0.red
                return r0
        }

        public int hashCode() {
                r2 = this;
                byte r0 = r2.red
                int r0 = java.lang.Byte.hashCode(r0)
                int r0 = r0 * 31
                byte r1 = r2.green
                int r1 = java.lang.Byte.hashCode(r1)
                int r1 = r1 + r0
                int r1 = r1 * 31
                byte r2 = r2.blue
                int r2 = java.lang.Byte.hashCode(r2)
                int r2 = r2 + r1
                return r2
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Color(red="
                r0.<init>(r1)
                byte r1 = r2.red
                r0.append(r1)
                java.lang.String r1 = ", green="
                r0.append(r1)
                byte r1 = r2.green
                r0.append(r1)
                java.lang.String r1 = ", blue="
                r0.append(r1)
                byte r2 = r2.blue
                r1 = 41
                java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;", "", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ColorKind {
        public static final com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind.Companion Companion = null;
        private static final com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind background = null;
        private static final com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind text1 = null;
        private static final com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind text2 = null;
        private static final com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind text3 = null;
        private static final com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind text4 = null;
        private final java.lang.String value;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind$Companion;", "", "<init>", "()V", "background", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;", "getBackground", "()Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;", "text1", "getText1", "text2", "getText2", "text3", "getText3", "text4", "getText4", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind getBackground() {
                    r0 = this;
                    com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind.access$getBackground$cp()
                    return r0
            }

            public final com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind getText1() {
                    r0 = this;
                    com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind.access$getText1$cp()
                    return r0
            }

            public final com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind getText2() {
                    r0 = this;
                    com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind.access$getText2$cp()
                    return r0
            }

            public final com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind getText3() {
                    r0 = this;
                    com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind.access$getText3$cp()
                    return r0
            }

            public final com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind getText4() {
                    r0 = this;
                    com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind.access$getText4$cp()
                    return r0
            }
        }

        static {
                com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind$Companion r0 = new com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind.Companion = r0
                com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind r0 = new com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind
                com.apple.mediaservices.amskit.bindings.StringView r1 = com.apple.mediaservices.amskit.bindings.MediaArtwork.ColorKinds.Background()
                java.lang.String r1 = r1.getString()
                r0.<init>(r1)
                com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind.background = r0
                com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind r0 = new com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind
                com.apple.mediaservices.amskit.bindings.StringView r1 = com.apple.mediaservices.amskit.bindings.MediaArtwork.ColorKinds.Text1()
                java.lang.String r1 = r1.getString()
                r0.<init>(r1)
                com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind.text1 = r0
                com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind r0 = new com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind
                com.apple.mediaservices.amskit.bindings.StringView r1 = com.apple.mediaservices.amskit.bindings.MediaArtwork.ColorKinds.Text2()
                java.lang.String r1 = r1.getString()
                r0.<init>(r1)
                com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind.text2 = r0
                com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind r0 = new com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind
                com.apple.mediaservices.amskit.bindings.StringView r1 = com.apple.mediaservices.amskit.bindings.MediaArtwork.ColorKinds.Text3()
                java.lang.String r1 = r1.getString()
                r0.<init>(r1)
                com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind.text3 = r0
                com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind r0 = new com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind
                com.apple.mediaservices.amskit.bindings.StringView r1 = com.apple.mediaservices.amskit.bindings.MediaArtwork.ColorKinds.Text4()
                java.lang.String r1 = r1.getString()
                r0.<init>(r1)
                com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind.text4 = r0
                return
        }

        public ColorKind(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.value = r2
                return
        }

        public static final /* synthetic */ com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind access$getBackground$cp() {
                com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind.background
                return r0
        }

        public static final /* synthetic */ com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind access$getText1$cp() {
                com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind.text1
                return r0
        }

        public static final /* synthetic */ com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind access$getText2$cp() {
                com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind.text2
                return r0
        }

        public static final /* synthetic */ com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind access$getText3$cp() {
                com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind.text3
                return r0
        }

        public static final /* synthetic */ com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind access$getText4$cp() {
                com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind.text4
                return r0
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind copy$default(com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind r0, java.lang.String r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                java.lang.String r1 = r0.value
            L6:
                com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind r0 = r0.copy(r1)
                return r0
        }

        public final java.lang.String component1() {
                r0 = this;
                java.lang.String r0 = r0.value
                return r0
        }

        public final com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind copy(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind r0 = new com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amskit.marketing.MediaArtwork$ColorKind r4 = (com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind) r4
                java.lang.String r3 = r3.value
                java.lang.String r4 = r4.value
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final java.lang.String getValue() {
                r0 = this;
                java.lang.String r0 = r0.value
                return r0
        }

        public int hashCode() {
                r0 = this;
                java.lang.String r0 = r0.value
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ColorKind(value="
                r0.<init>(r1)
                java.lang.String r2 = r2.value
                r1 = 41
                java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;", "map", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.marketing.MediaArtwork> make(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
                r1 = this;
                java.lang.String r1 = "map"
                kotlin.jvm.internal.l.g(r2, r1)
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1 = r2.getInternal$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bindings.ExpectedMediaArtwork r1 = com.apple.mediaservices.amskit.bindings.MediaArtwork.make(r1)
                com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
                boolean r2 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                if (r2 == 0) goto L2c
                com.apple.mediaservices.amskit.bindings.Expected$Success r1 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r1
                java.lang.Object r1 = r1.getValue()
                com.apple.mediaservices.amskit.bindings.MediaArtwork r1 = (com.apple.mediaservices.amskit.bindings.MediaArtwork) r1
                com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.marketing.MediaArtwork r0 = new com.apple.mediaservices.amskit.marketing.MediaArtwork
                kotlin.jvm.internal.l.d(r1)
                r0.<init>(r1)
                com.apple.mediaservices.amskit.bindings.Expected r1 = r2.success(r0)
                return r1
            L2c:
                boolean r2 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r2 == 0) goto L3d
                com.apple.mediaservices.amskit.bindings.Expected$Failure r1 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r1
                com.apple.mediaservices.amskit.AMSException r1 = r1.getException()
                com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.bindings.Expected r1 = r2.failure(r1)
                return r1
            L3d:
                ai.n r1 = new ai.n
                r1.<init>()
                throw r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;", "", "value", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "equals", "", "other", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", "toString", "toString-impl", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @p287ni.b
    public static final class CropStyle {
        public static final com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.Companion Companion = null;
        private static final java.lang.String boundedBox = null;
        private static final java.lang.String constrainedHeight = null;
        private static final java.lang.String constrainedWidth = null;
        private static final java.lang.String fCCrop270 = null;
        private static final java.lang.String fCCrop44 = null;
        private static final java.lang.String iconMask = null;
        private static final java.lang.String sourceSize = null;
        private static final java.lang.String specificRectangle = null;
        private static final java.lang.String squareCenterCrop = null;
        private static final java.lang.String tahomaPhoneProductPage = null;
        private final java.lang.String value;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u000f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0013\u0010\u0011\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0013\u0010\u0013\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0014\u0010\u0007R\u0013\u0010\u0015\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0016\u0010\u0007R\u0013\u0010\u0017\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0018\u0010\u0007R\u0013\u0010\u0019\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001a\u0010\u0007¨\u0006\u001b"}, d2 = {"Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle$Companion;", "", "<init>", "()V", "boundedBox", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;", "getBoundedBox-PE_aFsU", "()Ljava/lang/String;", "Ljava/lang/String;", "constrainedHeight", "getConstrainedHeight-PE_aFsU", "constrainedWidth", "getConstrainedWidth-PE_aFsU", "fCCrop270", "getFCCrop270-PE_aFsU", "fCCrop44", "getFCCrop44-PE_aFsU", "iconMask", "getIconMask-PE_aFsU", "sourceSize", "getSourceSize-PE_aFsU", "specificRectangle", "getSpecificRectangle-PE_aFsU", "squareCenterCrop", "getSquareCenterCrop-PE_aFsU", "tahomaPhoneProductPage", "getTahomaPhoneProductPage-PE_aFsU", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            /* JADX INFO: renamed from: getBoundedBox-PE_aFsU, reason: not valid java name */
            public final java.lang.String m236getBoundedBoxPE_aFsU() {
                    r0 = this;
                    java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.access$getBoundedBox$cp()
                    return r0
            }

            /* JADX INFO: renamed from: getConstrainedHeight-PE_aFsU, reason: not valid java name */
            public final java.lang.String m237getConstrainedHeightPE_aFsU() {
                    r0 = this;
                    java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.access$getConstrainedHeight$cp()
                    return r0
            }

            /* JADX INFO: renamed from: getConstrainedWidth-PE_aFsU, reason: not valid java name */
            public final java.lang.String m238getConstrainedWidthPE_aFsU() {
                    r0 = this;
                    java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.access$getConstrainedWidth$cp()
                    return r0
            }

            /* JADX INFO: renamed from: getFCCrop270-PE_aFsU, reason: not valid java name */
            public final java.lang.String m239getFCCrop270PE_aFsU() {
                    r0 = this;
                    java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.access$getFCCrop270$cp()
                    return r0
            }

            /* JADX INFO: renamed from: getFCCrop44-PE_aFsU, reason: not valid java name */
            public final java.lang.String m240getFCCrop44PE_aFsU() {
                    r0 = this;
                    java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.access$getFCCrop44$cp()
                    return r0
            }

            /* JADX INFO: renamed from: getIconMask-PE_aFsU, reason: not valid java name */
            public final java.lang.String m241getIconMaskPE_aFsU() {
                    r0 = this;
                    java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.access$getIconMask$cp()
                    return r0
            }

            /* JADX INFO: renamed from: getSourceSize-PE_aFsU, reason: not valid java name */
            public final java.lang.String m242getSourceSizePE_aFsU() {
                    r0 = this;
                    java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.access$getSourceSize$cp()
                    return r0
            }

            /* JADX INFO: renamed from: getSpecificRectangle-PE_aFsU, reason: not valid java name */
            public final java.lang.String m243getSpecificRectanglePE_aFsU() {
                    r0 = this;
                    java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.access$getSpecificRectangle$cp()
                    return r0
            }

            /* JADX INFO: renamed from: getSquareCenterCrop-PE_aFsU, reason: not valid java name */
            public final java.lang.String m244getSquareCenterCropPE_aFsU() {
                    r0 = this;
                    java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.access$getSquareCenterCrop$cp()
                    return r0
            }

            /* JADX INFO: renamed from: getTahomaPhoneProductPage-PE_aFsU, reason: not valid java name */
            public final java.lang.String m245getTahomaPhoneProductPagePE_aFsU() {
                    r0 = this;
                    java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.access$getTahomaPhoneProductPage$cp()
                    return r0
            }
        }

        static {
                com.apple.mediaservices.amskit.marketing.MediaArtwork$CropStyle$Companion r0 = new com.apple.mediaservices.amskit.marketing.MediaArtwork$CropStyle$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.Companion = r0
                com.apple.mediaservices.amskit.bindings.StringView r0 = com.apple.mediaservices.amskit.bindings.MediaArtwork.CropStyles.BoundedBox()
                java.lang.String r0 = r0.getString()
                java.lang.String r0 = m230constructorimpl(r0)
                com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.boundedBox = r0
                com.apple.mediaservices.amskit.bindings.StringView r0 = com.apple.mediaservices.amskit.bindings.MediaArtwork.CropStyles.ConstrainedHeight()
                java.lang.String r0 = r0.getString()
                java.lang.String r0 = m230constructorimpl(r0)
                com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.constrainedHeight = r0
                com.apple.mediaservices.amskit.bindings.StringView r0 = com.apple.mediaservices.amskit.bindings.MediaArtwork.CropStyles.ConstrainedWidth()
                java.lang.String r0 = r0.getString()
                java.lang.String r0 = m230constructorimpl(r0)
                com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.constrainedWidth = r0
                com.apple.mediaservices.amskit.bindings.StringView r0 = com.apple.mediaservices.amskit.bindings.MediaArtwork.CropStyles.FCCrop270()
                java.lang.String r0 = r0.getString()
                java.lang.String r0 = m230constructorimpl(r0)
                com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.fCCrop270 = r0
                com.apple.mediaservices.amskit.bindings.StringView r0 = com.apple.mediaservices.amskit.bindings.MediaArtwork.CropStyles.FCCrop44()
                java.lang.String r0 = r0.getString()
                java.lang.String r0 = m230constructorimpl(r0)
                com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.fCCrop44 = r0
                com.apple.mediaservices.amskit.bindings.StringView r0 = com.apple.mediaservices.amskit.bindings.MediaArtwork.CropStyles.IconMask()
                java.lang.String r0 = r0.getString()
                java.lang.String r0 = m230constructorimpl(r0)
                com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.iconMask = r0
                com.apple.mediaservices.amskit.bindings.StringView r0 = com.apple.mediaservices.amskit.bindings.MediaArtwork.CropStyles.SourceSize()
                java.lang.String r0 = r0.getString()
                java.lang.String r0 = m230constructorimpl(r0)
                com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.sourceSize = r0
                com.apple.mediaservices.amskit.bindings.StringView r0 = com.apple.mediaservices.amskit.bindings.MediaArtwork.CropStyles.SpecificRectangle()
                java.lang.String r0 = r0.getString()
                java.lang.String r0 = m230constructorimpl(r0)
                com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.specificRectangle = r0
                com.apple.mediaservices.amskit.bindings.StringView r0 = com.apple.mediaservices.amskit.bindings.MediaArtwork.CropStyles.SquareCenterCrop()
                java.lang.String r0 = r0.getString()
                java.lang.String r0 = m230constructorimpl(r0)
                com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.squareCenterCrop = r0
                com.apple.mediaservices.amskit.bindings.StringView r0 = com.apple.mediaservices.amskit.bindings.MediaArtwork.CropStyles.TahomaPhoneProductPage()
                java.lang.String r0 = r0.getString()
                java.lang.String r0 = m230constructorimpl(r0)
                com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.tahomaPhoneProductPage = r0
                return
        }

        private /* synthetic */ CropStyle(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.value = r1
                return
        }

        public static final /* synthetic */ java.lang.String access$getBoundedBox$cp() {
                java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.boundedBox
                return r0
        }

        public static final /* synthetic */ java.lang.String access$getConstrainedHeight$cp() {
                java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.constrainedHeight
                return r0
        }

        public static final /* synthetic */ java.lang.String access$getConstrainedWidth$cp() {
                java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.constrainedWidth
                return r0
        }

        public static final /* synthetic */ java.lang.String access$getFCCrop270$cp() {
                java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.fCCrop270
                return r0
        }

        public static final /* synthetic */ java.lang.String access$getFCCrop44$cp() {
                java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.fCCrop44
                return r0
        }

        public static final /* synthetic */ java.lang.String access$getIconMask$cp() {
                java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.iconMask
                return r0
        }

        public static final /* synthetic */ java.lang.String access$getSourceSize$cp() {
                java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.sourceSize
                return r0
        }

        public static final /* synthetic */ java.lang.String access$getSpecificRectangle$cp() {
                java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.specificRectangle
                return r0
        }

        public static final /* synthetic */ java.lang.String access$getSquareCenterCrop$cp() {
                java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.squareCenterCrop
                return r0
        }

        public static final /* synthetic */ java.lang.String access$getTahomaPhoneProductPage$cp() {
                java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.tahomaPhoneProductPage
                return r0
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle m229boximpl(java.lang.String r1) {
                com.apple.mediaservices.amskit.marketing.MediaArtwork$CropStyle r0 = new com.apple.mediaservices.amskit.marketing.MediaArtwork$CropStyle
                r0.<init>(r1)
                return r0
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static java.lang.String m230constructorimpl(java.lang.String r1) {
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r1, r0)
                return r1
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m231equalsimpl(java.lang.String r2, java.lang.Object r3) {
                boolean r0 = r3 instanceof com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                com.apple.mediaservices.amskit.marketing.MediaArtwork$CropStyle r3 = (com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle) r3
                java.lang.String r3 = r3.m235unboximpl()
                boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
                if (r2 != 0) goto L13
                return r1
            L13:
                r2 = 1
                return r2
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m232equalsimpl0(java.lang.String r0, java.lang.String r1) {
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                return r0
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m233hashCodeimpl(java.lang.String r0) {
                int r0 = r0.hashCode()
                return r0
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static java.lang.String m234toStringimpl(java.lang.String r2) {
                java.lang.String r0 = "CropStyle(value="
                r1 = 41
                java.lang.String r2 = J3.J.c(r1, r0, r2)
                return r2
        }

        public boolean equals(java.lang.Object r1) {
                r0 = this;
                java.lang.String r0 = r0.value
                boolean r0 = m231equalsimpl(r0, r1)
                return r0
        }

        public final java.lang.String getValue() {
                r0 = this;
                java.lang.String r0 = r0.value
                return r0
        }

        public int hashCode() {
                r0 = this;
                java.lang.String r0 = r0.value
                int r0 = m233hashCodeimpl(r0)
                return r0
        }

        public java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = r0.value
                java.lang.String r0 = m234toStringimpl(r0)
                return r0
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ java.lang.String m235unboximpl() {
                r0 = this;
                java.lang.String r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Format;", "", "value", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "equals", "", "other", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", "toString", "toString-impl", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @p287ni.b
    public static final class Format {
        public static final com.apple.mediaservices.amskit.marketing.MediaArtwork.Format.Companion Companion = null;
        private static final java.lang.String heic = null;
        private static final java.lang.String jpg = null;
        private static final java.lang.String png = null;
        private final java.lang.String value;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Format$Companion;", "", "<init>", "()V", "heic", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Format;", "getHeic-IVk_4H0", "()Ljava/lang/String;", "Ljava/lang/String;", "jpg", "getJpg-IVk_4H0", "png", "getPng-IVk_4H0", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            /* JADX INFO: renamed from: getHeic-IVk_4H0, reason: not valid java name */
            public final java.lang.String m253getHeicIVk_4H0() {
                    r0 = this;
                    java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.Format.access$getHeic$cp()
                    return r0
            }

            /* JADX INFO: renamed from: getJpg-IVk_4H0, reason: not valid java name */
            public final java.lang.String m254getJpgIVk_4H0() {
                    r0 = this;
                    java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.Format.access$getJpg$cp()
                    return r0
            }

            /* JADX INFO: renamed from: getPng-IVk_4H0, reason: not valid java name */
            public final java.lang.String m255getPngIVk_4H0() {
                    r0 = this;
                    java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.Format.access$getPng$cp()
                    return r0
            }
        }

        static {
                com.apple.mediaservices.amskit.marketing.MediaArtwork$Format$Companion r0 = new com.apple.mediaservices.amskit.marketing.MediaArtwork$Format$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.marketing.MediaArtwork.Format.Companion = r0
                com.apple.mediaservices.amskit.bindings.StringView r0 = com.apple.mediaservices.amskit.bindings.MediaArtwork.Formats.HEIC()
                java.lang.String r0 = r0.getString()
                java.lang.String r0 = m247constructorimpl(r0)
                com.apple.mediaservices.amskit.marketing.MediaArtwork.Format.heic = r0
                com.apple.mediaservices.amskit.bindings.StringView r0 = com.apple.mediaservices.amskit.bindings.MediaArtwork.Formats.JPG()
                java.lang.String r0 = r0.getString()
                java.lang.String r0 = m247constructorimpl(r0)
                com.apple.mediaservices.amskit.marketing.MediaArtwork.Format.jpg = r0
                com.apple.mediaservices.amskit.bindings.StringView r0 = com.apple.mediaservices.amskit.bindings.MediaArtwork.Formats.PNG()
                java.lang.String r0 = r0.getString()
                java.lang.String r0 = m247constructorimpl(r0)
                com.apple.mediaservices.amskit.marketing.MediaArtwork.Format.png = r0
                return
        }

        private /* synthetic */ Format(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.value = r1
                return
        }

        public static final /* synthetic */ java.lang.String access$getHeic$cp() {
                java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.Format.heic
                return r0
        }

        public static final /* synthetic */ java.lang.String access$getJpg$cp() {
                java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.Format.jpg
                return r0
        }

        public static final /* synthetic */ java.lang.String access$getPng$cp() {
                java.lang.String r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.Format.png
                return r0
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ com.apple.mediaservices.amskit.marketing.MediaArtwork.Format m246boximpl(java.lang.String r1) {
                com.apple.mediaservices.amskit.marketing.MediaArtwork$Format r0 = new com.apple.mediaservices.amskit.marketing.MediaArtwork$Format
                r0.<init>(r1)
                return r0
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static java.lang.String m247constructorimpl(java.lang.String r1) {
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r1, r0)
                return r1
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m248equalsimpl(java.lang.String r2, java.lang.Object r3) {
                boolean r0 = r3 instanceof com.apple.mediaservices.amskit.marketing.MediaArtwork.Format
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                com.apple.mediaservices.amskit.marketing.MediaArtwork$Format r3 = (com.apple.mediaservices.amskit.marketing.MediaArtwork.Format) r3
                java.lang.String r3 = r3.m252unboximpl()
                boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
                if (r2 != 0) goto L13
                return r1
            L13:
                r2 = 1
                return r2
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m249equalsimpl0(java.lang.String r0, java.lang.String r1) {
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                return r0
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m250hashCodeimpl(java.lang.String r0) {
                int r0 = r0.hashCode()
                return r0
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static java.lang.String m251toStringimpl(java.lang.String r2) {
                java.lang.String r0 = "Format(value="
                r1 = 41
                java.lang.String r2 = J3.J.c(r1, r0, r2)
                return r2
        }

        public boolean equals(java.lang.Object r1) {
                r0 = this;
                java.lang.String r0 = r0.value
                boolean r0 = m248equalsimpl(r0, r1)
                return r0
        }

        public final java.lang.String getValue() {
                r0 = this;
                java.lang.String r0 = r0.value
                return r0
        }

        public int hashCode() {
                r0 = this;
                java.lang.String r0 = r0.value
                int r0 = m250hashCodeimpl(r0)
                return r0
        }

        public java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = r0.value
                java.lang.String r0 = m251toStringimpl(r0)
                return r0
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ java.lang.String m252unboximpl() {
                r0 = this;
                java.lang.String r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0015"}, d2 = {"Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Quality;", "", "value", "", "constructor-impl", "(B)B", "getValue", "()B", "equals", "", "other", "equals-impl", "(BLjava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(B)I", "toString", "", "toString-impl", "(B)Ljava/lang/String;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @p287ni.b
    public static final class Quality {
        private final byte value;

        private /* synthetic */ Quality(byte r1) {
                r0 = this;
                r0.<init>()
                r0.value = r1
                return
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ com.apple.mediaservices.amskit.marketing.MediaArtwork.Quality m256boximpl(byte r1) {
                com.apple.mediaservices.amskit.marketing.MediaArtwork$Quality r0 = new com.apple.mediaservices.amskit.marketing.MediaArtwork$Quality
                r0.<init>(r1)
                return r0
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static byte m257constructorimpl(byte r0) {
                return r0
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m258equalsimpl(byte r2, java.lang.Object r3) {
                boolean r0 = r3 instanceof com.apple.mediaservices.amskit.marketing.MediaArtwork.Quality
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                com.apple.mediaservices.amskit.marketing.MediaArtwork$Quality r3 = (com.apple.mediaservices.amskit.marketing.MediaArtwork.Quality) r3
                byte r3 = r3.m262unboximpl()
                if (r2 == r3) goto Lf
                return r1
            Lf:
                r2 = 1
                return r2
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m259equalsimpl0(byte r0, byte r1) {
                if (r0 != r1) goto L4
                r0 = 1
                return r0
            L4:
                r0 = 0
                return r0
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m260hashCodeimpl(byte r0) {
                int r0 = java.lang.Byte.hashCode(r0)
                return r0
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static java.lang.String m261toStringimpl(byte r2) {
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Quality(value="
                r0.<init>(r1)
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }

        public boolean equals(java.lang.Object r1) {
                r0 = this;
                byte r0 = r0.value
                boolean r0 = m258equalsimpl(r0, r1)
                return r0
        }

        public final byte getValue() {
                r0 = this;
                byte r0 = r0.value
                return r0
        }

        public int hashCode() {
                r0 = this;
                byte r0 = r0.value
                int r0 = m260hashCodeimpl(r0)
                return r0
        }

        public java.lang.String toString() {
                r0 = this;
                byte r0 = r0.value
                java.lang.String r0 = m261toStringimpl(r0)
                return r0
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ byte m262unboximpl() {
                r0 = this;
                byte r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Size;", "", "pixelHeight", "", "pixelWidth", "<init>", "(DD)V", "getPixelHeight", "()D", "getPixelWidth", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Size {
        private final double pixelHeight;
        private final double pixelWidth;

        public Size(double r1, double r3) {
                r0 = this;
                r0.<init>()
                r0.pixelHeight = r1
                r0.pixelWidth = r3
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.marketing.MediaArtwork.Size copy$default(com.apple.mediaservices.amskit.marketing.MediaArtwork.Size r0, double r1, double r3, int r5, java.lang.Object r6) {
                r6 = r5 & 1
                if (r6 == 0) goto L6
                double r1 = r0.pixelHeight
            L6:
                r5 = r5 & 2
                if (r5 == 0) goto Lc
                double r3 = r0.pixelWidth
            Lc:
                com.apple.mediaservices.amskit.marketing.MediaArtwork$Size r0 = r0.copy(r1, r3)
                return r0
        }

        public final double component1() {
                r2 = this;
                double r0 = r2.pixelHeight
                return r0
        }

        public final double component2() {
                r2 = this;
                double r0 = r2.pixelWidth
                return r0
        }

        public final com.apple.mediaservices.amskit.marketing.MediaArtwork.Size copy(double r1, double r3) {
                r0 = this;
                com.apple.mediaservices.amskit.marketing.MediaArtwork$Size r0 = new com.apple.mediaservices.amskit.marketing.MediaArtwork$Size
                r0.<init>(r1, r3)
                return r0
        }

        public boolean equals(java.lang.Object r8) {
                r7 = this;
                r0 = 1
                if (r7 != r8) goto L4
                return r0
            L4:
                boolean r1 = r8 instanceof com.apple.mediaservices.amskit.marketing.MediaArtwork.Size
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amskit.marketing.MediaArtwork$Size r8 = (com.apple.mediaservices.amskit.marketing.MediaArtwork.Size) r8
                double r3 = r7.pixelHeight
                double r5 = r8.pixelHeight
                int r1 = java.lang.Double.compare(r3, r5)
                if (r1 == 0) goto L17
                return r2
            L17:
                double r3 = r7.pixelWidth
                double r7 = r8.pixelWidth
                int r7 = java.lang.Double.compare(r3, r7)
                if (r7 == 0) goto L22
                return r2
            L22:
                return r0
        }

        public final double getPixelHeight() {
                r2 = this;
                double r0 = r2.pixelHeight
                return r0
        }

        public final double getPixelWidth() {
                r2 = this;
                double r0 = r2.pixelWidth
                return r0
        }

        public int hashCode() {
                r3 = this;
                double r0 = r3.pixelHeight
                int r0 = java.lang.Double.hashCode(r0)
                int r0 = r0 * 31
                double r1 = r3.pixelWidth
                int r3 = java.lang.Double.hashCode(r1)
                int r3 = r3 + r0
                return r3
        }

        public java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Size(pixelHeight="
                r0.<init>(r1)
                double r1 = r3.pixelHeight
                r0.append(r1)
                java.lang.String r1 = ", pixelWidth="
                r0.append(r1)
                double r1 = r3.pixelWidth
                r0.append(r1)
                r3 = 41
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    static {
            com.apple.mediaservices.amskit.marketing.MediaArtwork$Companion r0 = new com.apple.mediaservices.amskit.marketing.MediaArtwork$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.marketing.MediaArtwork.Companion = r0
            return
    }

    public MediaArtwork(com.apple.mediaservices.amskit.bindings.MediaArtwork r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.marketing.MediaArtwork.Color> getColor(com.apple.mediaservices.amskit.marketing.MediaArtwork.ColorKind r4) {
            r3 = this;
            java.lang.String r0 = "colorKind"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.mediaservices.amskit.bindings.StringView$Companion r0 = com.apple.mediaservices.amskit.bindings.StringView.Companion
            java.lang.String r4 = r4.getValue()
            org.bytedeco.javacpp.BytePointer r0 = new org.bytedeco.javacpp.BytePointer
            r0.<init>(r4)
            com.apple.mediaservices.amskit.bindings.StringView r1 = new com.apple.mediaservices.amskit.bindings.StringView     // Catch: java.lang.Throwable -> L6c
            int r4 = r4.length()     // Catch: java.lang.Throwable -> L6c
            r2 = 0
            r1.<init>(r0, r4, r2)     // Catch: java.lang.Throwable -> L6c
            com.apple.mediaservices.amskit.bindings.MediaArtwork r3 = r3.internal     // Catch: java.lang.Throwable -> L65
            com.apple.mediaservices.amskit.bindings.ExpectedMediaArtworkColor r3 = r3.getColor(r1)     // Catch: java.lang.Throwable -> L65
            com.apple.mediaservices.amskit.bindings.Expected r3 = r3.toExpected()     // Catch: java.lang.Throwable -> L65
            r1.close()     // Catch: java.lang.Throwable -> L6c
            r0.close()
            boolean r4 = r3 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r4 == 0) goto L4e
            com.apple.mediaservices.amskit.bindings.Expected$Success r3 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r3
            java.lang.Object r3 = r3.getValue()
            com.apple.mediaservices.amskit.bindings.MediaArtwork$Color r3 = (com.apple.mediaservices.amskit.bindings.MediaArtwork.Color) r3
            com.apple.mediaservices.amskit.bindings.Expected$Companion r4 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            byte r0 = r3.Red()
            byte r1 = r3.Blue()
            byte r3 = r3.Green()
            com.apple.mediaservices.amskit.marketing.MediaArtwork$Color r2 = new com.apple.mediaservices.amskit.marketing.MediaArtwork$Color
            r2.<init>(r0, r3, r1)
            com.apple.mediaservices.amskit.bindings.Expected r3 = r4.success(r2)
            return r3
        L4e:
            boolean r4 = r3 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r4 == 0) goto L5f
            com.apple.mediaservices.amskit.bindings.Expected$Failure r3 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r3
            com.apple.mediaservices.amskit.AMSException r3 = r3.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r4 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r3 = r4.failure(r3)
            return r3
        L5f:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L65:
            r3 = move-exception
            throw r3     // Catch: java.lang.Throwable -> L67
        L67:
            r4 = move-exception
            N5.b0.b(r1, r3)     // Catch: java.lang.Throwable -> L6c
            throw r4     // Catch: java.lang.Throwable -> L6c
        L6c:
            r3 = move-exception
            throw r3     // Catch: java.lang.Throwable -> L6e
        L6e:
            r4 = move-exception
            N5.b0.b(r0, r3)
            throw r4
    }

    public final com.apple.mediaservices.amskit.bindings.MediaArtwork getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MediaArtwork r0 = r0.internal
            return r0
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getMap() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MediaArtwork r0 = r0.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.getMap()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
            return r0
    }

    public final com.apple.mediaservices.amskit.marketing.MediaArtwork.Size getSize() {
            r4 = this;
            com.apple.mediaservices.amskit.bindings.MediaArtwork r4 = r4.internal
            com.apple.mediaservices.amskit.bindings.MediaArtwork$Size r4 = r4.getSize()
            double r0 = r4.PixelWidth()
            double r2 = r4.PixelHeight()
            com.apple.mediaservices.amskit.marketing.MediaArtwork$Size r4 = new com.apple.mediaservices.amskit.marketing.MediaArtwork$Size
            r4.<init>(r2, r0)
            return r4
    }

    /* JADX INFO: renamed from: getUrl-CeU-rY8, reason: not valid java name */
    public final com.apple.mediaservices.amskit.bindings.Expected<java.net.URL> m228getUrlCeUrY8(com.apple.mediaservices.amskit.marketing.MediaArtwork.Size r7, java.lang.String r8, java.lang.String r9, byte r10) {
            r6 = this;
            java.lang.String r0 = "size"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "cropStyle"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "format"
            kotlin.jvm.internal.l.g(r9, r0)
            com.apple.mediaservices.amskit.bindings.StringView$Companion r0 = com.apple.mediaservices.amskit.bindings.StringView.Companion
            org.bytedeco.javacpp.BytePointer r0 = new org.bytedeco.javacpp.BytePointer
            r0.<init>(r8)
            com.apple.mediaservices.amskit.bindings.StringView r1 = new com.apple.mediaservices.amskit.bindings.StringView     // Catch: java.lang.Throwable -> L9a
            int r8 = r8.length()     // Catch: java.lang.Throwable -> L9a
            r2 = 0
            r1.<init>(r0, r8, r2)     // Catch: java.lang.Throwable -> L9a
            org.bytedeco.javacpp.BytePointer r8 = new org.bytedeco.javacpp.BytePointer     // Catch: java.lang.Throwable -> L93
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L93
            com.apple.mediaservices.amskit.bindings.StringView r3 = new com.apple.mediaservices.amskit.bindings.StringView     // Catch: java.lang.Throwable -> L8c
            int r9 = r9.length()     // Catch: java.lang.Throwable -> L8c
            r3.<init>(r8, r9, r2)     // Catch: java.lang.Throwable -> L8c
            com.apple.mediaservices.amskit.bindings.MediaArtwork r6 = r6.internal     // Catch: java.lang.Throwable -> L85
            com.apple.mediaservices.amskit.bindings.MediaArtwork$Size r9 = new com.apple.mediaservices.amskit.bindings.MediaArtwork$Size     // Catch: java.lang.Throwable -> L85
            r9.<init>()     // Catch: java.lang.Throwable -> L85
            double r4 = r7.getPixelWidth()     // Catch: java.lang.Throwable -> L85
            r9.PixelWidth(r4)     // Catch: java.lang.Throwable -> L85
            double r4 = r7.getPixelHeight()     // Catch: java.lang.Throwable -> L85
            r9.PixelHeight(r4)     // Catch: java.lang.Throwable -> L85
            com.apple.mediaservices.amskit.bindings.ExpectedAMSURL r6 = r6.getURL(r9, r1, r3, r10)     // Catch: java.lang.Throwable -> L85
            com.apple.mediaservices.amskit.bindings.Expected r6 = r6.toExpected()     // Catch: java.lang.Throwable -> L85
            r3.close()     // Catch: java.lang.Throwable -> L8c
            r8.close()     // Catch: java.lang.Throwable -> L93
            r1.close()     // Catch: java.lang.Throwable -> L9a
            r0.close()
            boolean r7 = r6 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r7 == 0) goto L6e
            com.apple.mediaservices.amskit.bindings.Expected$Success r6 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r6
            java.lang.Object r6 = r6.getValue()
            com.apple.mediaservices.amskit.bindings.AMSURL r6 = (com.apple.mediaservices.amskit.bindings.AMSURL) r6
            com.apple.mediaservices.amskit.bindings.Expected$Companion r7 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            java.net.URL r6 = r6.toURL$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.Expected r6 = r7.success(r6)
            return r6
        L6e:
            boolean r7 = r6 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r7 == 0) goto L7f
            com.apple.mediaservices.amskit.bindings.Expected$Failure r6 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r6
            com.apple.mediaservices.amskit.AMSException r6 = r6.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r7 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r6 = r7.failure(r6)
            return r6
        L7f:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
        L85:
            r6 = move-exception
            throw r6     // Catch: java.lang.Throwable -> L87
        L87:
            r7 = move-exception
            N5.b0.b(r3, r6)     // Catch: java.lang.Throwable -> L8c
            throw r7     // Catch: java.lang.Throwable -> L8c
        L8c:
            r6 = move-exception
            throw r6     // Catch: java.lang.Throwable -> L8e
        L8e:
            r7 = move-exception
            N5.b0.b(r8, r6)     // Catch: java.lang.Throwable -> L93
            throw r7     // Catch: java.lang.Throwable -> L93
        L93:
            r6 = move-exception
            throw r6     // Catch: java.lang.Throwable -> L95
        L95:
            r7 = move-exception
            N5.b0.b(r1, r6)     // Catch: java.lang.Throwable -> L9a
            throw r7     // Catch: java.lang.Throwable -> L9a
        L9a:
            r6 = move-exception
            throw r6     // Catch: java.lang.Throwable -> L9c
        L9c:
            r7 = move-exception
            N5.b0.b(r0, r6)
            throw r7
    }
}
