package com.apple.mediaservices.amsuikit.p588ui.components;

import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import kotlin.Metadata;
import p438V0.C7017y;
import p920w0.C23871B;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\t\n\u000b\fJ\u000f\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\r\u000e\u000f\u0010¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;", "", "Lw0/B;", "getButtonColors", "(Lz0/n;I)Lw0/B;", "LV0/y;", "getTextColor", "(Lz0/n;I)J", "textColor", "Plain", "BezeledGray", "BezeledTinted", "BezeledFilled", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$BezeledFilled;", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$BezeledGray;", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$BezeledTinted;", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$Plain;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface ButtonStyle {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$BezeledFilled;", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;", "<init>", "()V", "Lw0/B;", "getButtonColors", "(Lz0/n;I)Lw0/B;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "LV0/y;", "getTextColor", "(Lz0/n;I)J", "textColor", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class BezeledFilled implements ButtonStyle {
        public static final int $stable = 0;
        public static final BezeledFilled INSTANCE = new BezeledFilled();

        private BezeledFilled() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof BezeledFilled);
        }

        @Override // com.apple.mediaservices.amsuikit.p588ui.components.ButtonStyle
        public C23871B getButtonColors(InterfaceC25604n interfaceC25604n, int i10) {
            interfaceC25604n.mo31810P(1289036209);
            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
            C23871B c23871b = new C23871B(aMSUIKitTheme.getColorScheme(interfaceC25604n, 6).m32763getTintColor0d7_KjU(), aMSUIKitTheme.getColorScheme(interfaceC25604n, 6).m32764getWhite0d7_KjU(), C7017y.m9469b(aMSUIKitTheme.getColorScheme(interfaceC25604n, 6).m32763getTintColor0d7_KjU(), 0.5f), aMSUIKitTheme.getColorScheme(interfaceC25604n, 6).m32764getWhite0d7_KjU());
            interfaceC25604n.mo31804J();
            return c23871b;
        }

        @Override // com.apple.mediaservices.amsuikit.p588ui.components.ButtonStyle
        public long getTextColor(InterfaceC25604n interfaceC25604n, int i10) {
            interfaceC25604n.mo31810P(-275698603);
            long jM32764getWhite0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(interfaceC25604n, 6).m32764getWhite0d7_KjU();
            interfaceC25604n.mo31804J();
            return jM32764getWhite0d7_KjU;
        }

        public int hashCode() {
            return 1500160332;
        }

        public String toString() {
            return "BezeledFilled";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$BezeledGray;", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;", "<init>", "()V", "Lw0/B;", "getButtonColors", "(Lz0/n;I)Lw0/B;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "LV0/y;", "getTextColor", "(Lz0/n;I)J", "textColor", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class BezeledGray implements ButtonStyle {
        public static final int $stable = 0;
        public static final BezeledGray INSTANCE = new BezeledGray();

        private BezeledGray() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof BezeledGray);
        }

        @Override // com.apple.mediaservices.amsuikit.p588ui.components.ButtonStyle
        public C23871B getButtonColors(InterfaceC25604n interfaceC25604n, int i10) {
            interfaceC25604n.mo31810P(-1384389040);
            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
            C23871B c23871b = new C23871B(aMSUIKitTheme.getColorScheme(interfaceC25604n, 6).getAppleColorScheme().m32801getFillSecondary0d7_KjU(), aMSUIKitTheme.getColorScheme(interfaceC25604n, 6).m32764getWhite0d7_KjU(), aMSUIKitTheme.getColorScheme(interfaceC25604n, 6).getAppleColorScheme().m32801getFillSecondary0d7_KjU(), aMSUIKitTheme.getColorScheme(interfaceC25604n, 6).getAppleColorScheme().m32802getFillTertiary0d7_KjU());
            interfaceC25604n.mo31804J();
            return c23871b;
        }

        @Override // com.apple.mediaservices.amsuikit.p588ui.components.ButtonStyle
        public long getTextColor(InterfaceC25604n interfaceC25604n, int i10) {
            interfaceC25604n.mo31810P(-398308876);
            long jM32763getTintColor0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(interfaceC25604n, 6).m32763getTintColor0d7_KjU();
            interfaceC25604n.mo31804J();
            return jM32763getTintColor0d7_KjU;
        }

        public int hashCode() {
            return 779251917;
        }

        public String toString() {
            return "BezeledGray";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$BezeledTinted;", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;", "<init>", "()V", "Lw0/B;", "getButtonColors", "(Lz0/n;I)Lw0/B;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "LV0/y;", "getTextColor", "(Lz0/n;I)J", "textColor", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class BezeledTinted implements ButtonStyle {
        public static final int $stable = 0;
        public static final BezeledTinted INSTANCE = new BezeledTinted();

        private BezeledTinted() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof BezeledTinted);
        }

        @Override // com.apple.mediaservices.amsuikit.p588ui.components.ButtonStyle
        public C23871B getButtonColors(InterfaceC25604n interfaceC25604n, int i10) {
            interfaceC25604n.mo31810P(1161287993);
            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
            C23871B c23871b = new C23871B(aMSUIKitTheme.getColorScheme(interfaceC25604n, 6).getAppleColorScheme().m32801getFillSecondary0d7_KjU(), aMSUIKitTheme.getColorScheme(interfaceC25604n, 6).m32764getWhite0d7_KjU(), aMSUIKitTheme.getColorScheme(interfaceC25604n, 6).getAppleColorScheme().m32801getFillSecondary0d7_KjU(), aMSUIKitTheme.getColorScheme(interfaceC25604n, 6).getAppleColorScheme().m32802getFillTertiary0d7_KjU());
            interfaceC25604n.mo31804J();
            return c23871b;
        }

        @Override // com.apple.mediaservices.amsuikit.p588ui.components.ButtonStyle
        public long getTextColor(InterfaceC25604n interfaceC25604n, int i10) {
            interfaceC25604n.mo31810P(-403446819);
            long jM32763getTintColor0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(interfaceC25604n, 6).m32763getTintColor0d7_KjU();
            interfaceC25604n.mo31804J();
            return jM32763getTintColor0d7_KjU;
        }

        public int hashCode() {
            return 1901035716;
        }

        public String toString() {
            return "BezeledTinted";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$Plain;", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;", "<init>", "()V", "Lw0/B;", "getButtonColors", "(Lz0/n;I)Lw0/B;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "LV0/y;", "getTextColor", "(Lz0/n;I)J", "textColor", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class Plain implements ButtonStyle {
        public static final int $stable = 0;
        public static final Plain INSTANCE = new Plain();

        private Plain() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Plain);
        }

        @Override // com.apple.mediaservices.amsuikit.p588ui.components.ButtonStyle
        public C23871B getButtonColors(InterfaceC25604n interfaceC25604n, int i10) {
            interfaceC25604n.mo31810P(625367462);
            long j10 = C7017y.f23611h;
            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
            C23871B c23871b = new C23871B(j10, aMSUIKitTheme.getColorScheme(interfaceC25604n, 6).m32764getWhite0d7_KjU(), j10, C7017y.m9469b(aMSUIKitTheme.getColorScheme(interfaceC25604n, 6).m32763getTintColor0d7_KjU(), 0.5f));
            interfaceC25604n.mo31804J();
            return c23871b;
        }

        @Override // com.apple.mediaservices.amsuikit.p588ui.components.ButtonStyle
        public long getTextColor(InterfaceC25604n interfaceC25604n, int i10) {
            interfaceC25604n.mo31810P(-17217462);
            long jM32763getTintColor0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(interfaceC25604n, 6).m32763getTintColor0d7_KjU();
            interfaceC25604n.mo31804J();
            return jM32763getTintColor0d7_KjU;
        }

        public int hashCode() {
            return -935468105;
        }

        public String toString() {
            return "Plain";
        }
    }

    C23871B getButtonColors(InterfaceC25604n interfaceC25604n, int i10);

    long getTextColor(InterfaceC25604n interfaceC25604n, int i10);
}
