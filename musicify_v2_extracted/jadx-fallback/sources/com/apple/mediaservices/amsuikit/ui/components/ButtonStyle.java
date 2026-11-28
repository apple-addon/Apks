package com.apple.mediaservices.amsuikit.ui.components;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\t\n\u000b\fJ\u000f\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;", "", "Lw0/B;", "getButtonColors", "(Lz0/n;I)Lw0/B;", "LV0/y;", "getTextColor", "(Lz0/n;I)J", "textColor", "Plain", "BezeledGray", "BezeledTinted", "BezeledFilled", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$BezeledFilled;", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$BezeledGray;", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$BezeledTinted;", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$Plain;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ButtonStyle {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$BezeledFilled;", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;", "<init>", "()V", "Lw0/B;", "getButtonColors", "(Lz0/n;I)Lw0/B;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "LV0/y;", "getTextColor", "(Lz0/n;I)J", "textColor", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BezeledFilled implements com.apple.mediaservices.amsuikit.ui.components.ButtonStyle {
        public static final int $stable = 0;
        public static final com.apple.mediaservices.amsuikit.ui.components.ButtonStyle.BezeledFilled INSTANCE = null;

        static {
                com.apple.mediaservices.amsuikit.ui.components.ButtonStyle$BezeledFilled r0 = new com.apple.mediaservices.amsuikit.ui.components.ButtonStyle$BezeledFilled
                r0.<init>()
                com.apple.mediaservices.amsuikit.ui.components.ButtonStyle.BezeledFilled.INSTANCE = r0
                return
        }

        private BezeledFilled() {
                r0 = this;
                r0.<init>()
                return
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof com.apple.mediaservices.amsuikit.ui.components.ButtonStyle.BezeledFilled
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.ui.components.ButtonStyle
        public p446w0.B getButtonColors(p506z0.InterfaceC6988n r11, int r12) {
                r10 = this;
                r10 = 1289036209(0x4cd521b1, float:1.11742344E8)
                r11.P(r10)
                com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r10 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
                r12 = 6
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r0 = r10.getColorScheme(r11, r12)
                long r2 = r0.m458getTintColor0d7_KjU()
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r0 = r10.getColorScheme(r11, r12)
                long r4 = r0.m459getWhite0d7_KjU()
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r0 = r10.getColorScheme(r11, r12)
                long r8 = r0.m459getWhite0d7_KjU()
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r10 = r10.getColorScheme(r11, r12)
                long r0 = r10.m458getTintColor0d7_KjU()
                r10 = 1056964608(0x3f000000, float:0.5)
                long r6 = V0.C2558y.b(r0, r10)
                w0.B r1 = new w0.B
                r1.<init>(r2, r4, r6, r8)
                r11.J()
                return r1
        }

        @Override // com.apple.mediaservices.amsuikit.ui.components.ButtonStyle
        public long getTextColor(p506z0.InterfaceC6988n r3, int r4) {
                r2 = this;
                r2 = -275698603(0xffffffffef912c55, float:-8.985784E28)
                r3.P(r2)
                com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r2 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
                r4 = 6
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r2 = r2.getColorScheme(r3, r4)
                long r0 = r2.m459getWhite0d7_KjU()
                r3.J()
                return r0
        }

        public int hashCode() {
                r0 = this;
                r0 = 1500160332(0x596aa14c, float:4.1276558E15)
                return r0
        }

        public java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "BezeledFilled"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$BezeledGray;", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;", "<init>", "()V", "Lw0/B;", "getButtonColors", "(Lz0/n;I)Lw0/B;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "LV0/y;", "getTextColor", "(Lz0/n;I)J", "textColor", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BezeledGray implements com.apple.mediaservices.amsuikit.ui.components.ButtonStyle {
        public static final int $stable = 0;
        public static final com.apple.mediaservices.amsuikit.ui.components.ButtonStyle.BezeledGray INSTANCE = null;

        static {
                com.apple.mediaservices.amsuikit.ui.components.ButtonStyle$BezeledGray r0 = new com.apple.mediaservices.amsuikit.ui.components.ButtonStyle$BezeledGray
                r0.<init>()
                com.apple.mediaservices.amsuikit.ui.components.ButtonStyle.BezeledGray.INSTANCE = r0
                return
        }

        private BezeledGray() {
                r0 = this;
                r0.<init>()
                return
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof com.apple.mediaservices.amsuikit.ui.components.ButtonStyle.BezeledGray
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.ui.components.ButtonStyle
        public p446w0.B getButtonColors(p506z0.InterfaceC6988n r11, int r12) {
                r10 = this;
                r10 = -1384389040(0xffffffffad7be650, float:-1.4318838E-11)
                r11.P(r10)
                com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r10 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
                r12 = 6
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r0 = r10.getColorScheme(r11, r12)
                com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme r0 = r0.getAppleColorScheme()
                long r2 = r0.m496getFillSecondary0d7_KjU()
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r0 = r10.getColorScheme(r11, r12)
                long r4 = r0.m459getWhite0d7_KjU()
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r0 = r10.getColorScheme(r11, r12)
                com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme r0 = r0.getAppleColorScheme()
                long r8 = r0.m497getFillTertiary0d7_KjU()
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r10 = r10.getColorScheme(r11, r12)
                com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme r10 = r10.getAppleColorScheme()
                long r6 = r10.m496getFillSecondary0d7_KjU()
                w0.B r1 = new w0.B
                r1.<init>(r2, r4, r6, r8)
                r11.J()
                return r1
        }

        @Override // com.apple.mediaservices.amsuikit.ui.components.ButtonStyle
        public long getTextColor(p506z0.InterfaceC6988n r3, int r4) {
                r2 = this;
                r2 = -398308876(0xffffffffe84249f4, float:-3.6700132E24)
                r3.P(r2)
                com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r2 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
                r4 = 6
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r2 = r2.getColorScheme(r3, r4)
                long r0 = r2.m458getTintColor0d7_KjU()
                r3.J()
                return r0
        }

        public int hashCode() {
                r0 = this;
                r0 = 779251917(0x2e7270cd, float:5.5124617E-11)
                return r0
        }

        public java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "BezeledGray"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$BezeledTinted;", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;", "<init>", "()V", "Lw0/B;", "getButtonColors", "(Lz0/n;I)Lw0/B;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "LV0/y;", "getTextColor", "(Lz0/n;I)J", "textColor", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BezeledTinted implements com.apple.mediaservices.amsuikit.ui.components.ButtonStyle {
        public static final int $stable = 0;
        public static final com.apple.mediaservices.amsuikit.ui.components.ButtonStyle.BezeledTinted INSTANCE = null;

        static {
                com.apple.mediaservices.amsuikit.ui.components.ButtonStyle$BezeledTinted r0 = new com.apple.mediaservices.amsuikit.ui.components.ButtonStyle$BezeledTinted
                r0.<init>()
                com.apple.mediaservices.amsuikit.ui.components.ButtonStyle.BezeledTinted.INSTANCE = r0
                return
        }

        private BezeledTinted() {
                r0 = this;
                r0.<init>()
                return
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof com.apple.mediaservices.amsuikit.ui.components.ButtonStyle.BezeledTinted
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.ui.components.ButtonStyle
        public p446w0.B getButtonColors(p506z0.InterfaceC6988n r11, int r12) {
                r10 = this;
                r10 = 1161287993(0x4537d939, float:2941.5764)
                r11.P(r10)
                com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r10 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
                r12 = 6
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r0 = r10.getColorScheme(r11, r12)
                com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme r0 = r0.getAppleColorScheme()
                long r2 = r0.m496getFillSecondary0d7_KjU()
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r0 = r10.getColorScheme(r11, r12)
                long r4 = r0.m459getWhite0d7_KjU()
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r0 = r10.getColorScheme(r11, r12)
                com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme r0 = r0.getAppleColorScheme()
                long r8 = r0.m497getFillTertiary0d7_KjU()
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r10 = r10.getColorScheme(r11, r12)
                com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme r10 = r10.getAppleColorScheme()
                long r6 = r10.m496getFillSecondary0d7_KjU()
                w0.B r1 = new w0.B
                r1.<init>(r2, r4, r6, r8)
                r11.J()
                return r1
        }

        @Override // com.apple.mediaservices.amsuikit.ui.components.ButtonStyle
        public long getTextColor(p506z0.InterfaceC6988n r3, int r4) {
                r2 = this;
                r2 = -403446819(0xffffffffe7f3e3dd, float:-2.3034768E24)
                r3.P(r2)
                com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r2 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
                r4 = 6
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r2 = r2.getColorScheme(r3, r4)
                long r0 = r2.m458getTintColor0d7_KjU()
                r3.J()
                return r0
        }

        public int hashCode() {
                r0 = this;
                r0 = 1901035716(0x714f80c4, float:1.02750504E30)
                return r0
        }

        public java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "BezeledTinted"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$Plain;", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;", "<init>", "()V", "Lw0/B;", "getButtonColors", "(Lz0/n;I)Lw0/B;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "LV0/y;", "getTextColor", "(Lz0/n;I)J", "textColor", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Plain implements com.apple.mediaservices.amsuikit.ui.components.ButtonStyle {
        public static final int $stable = 0;
        public static final com.apple.mediaservices.amsuikit.ui.components.ButtonStyle.Plain INSTANCE = null;

        static {
                com.apple.mediaservices.amsuikit.ui.components.ButtonStyle$Plain r0 = new com.apple.mediaservices.amsuikit.ui.components.ButtonStyle$Plain
                r0.<init>()
                com.apple.mediaservices.amsuikit.ui.components.ButtonStyle.Plain.INSTANCE = r0
                return
        }

        private Plain() {
                r0 = this;
                r0.<init>()
                return
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof com.apple.mediaservices.amsuikit.ui.components.ButtonStyle.Plain
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.ui.components.ButtonStyle
        public p446w0.B getButtonColors(p506z0.InterfaceC6988n r10, int r11) {
                r9 = this;
                r9 = 625367462(0x254659a6, float:1.7204136E-16)
                r10.P(r9)
                long r1 = V0.C2558y.f23310h
                com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r9 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
                r11 = 6
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r0 = r9.getColorScheme(r10, r11)
                long r3 = r0.m459getWhite0d7_KjU()
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r9 = r9.getColorScheme(r10, r11)
                long r5 = r9.m458getTintColor0d7_KjU()
                r9 = 1056964608(0x3f000000, float:0.5)
                long r7 = V0.C2558y.b(r5, r9)
                w0.B r0 = new w0.B
                r5 = r1
                r0.<init>(r1, r3, r5, r7)
                r10.J()
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.ui.components.ButtonStyle
        public long getTextColor(p506z0.InterfaceC6988n r3, int r4) {
                r2 = this;
                r2 = -17217462(0xfffffffffef9484a, float:-1.6567656E38)
                r3.P(r2)
                com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r2 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
                r4 = 6
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r2 = r2.getColorScheme(r3, r4)
                long r0 = r2.m458getTintColor0d7_KjU()
                r3.J()
                return r0
        }

        public int hashCode() {
                r0 = this;
                r0 = -935468105(0xffffffffc83de3b7, float:-194446.86)
                return r0
        }

        public java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Plain"
                return r0
        }
    }

    p446w0.B getButtonColors(p506z0.InterfaceC6988n r1, int r2);

    long getTextColor(p506z0.InterfaceC6988n r1, int r2);
}
