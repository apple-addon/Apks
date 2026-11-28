package com.apple.mediaservices.amskit.webcontainers;

import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0006R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "", "rgbHexString", "", "getRgbHexString", "()Ljava/lang/String;", "ColorName", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface IViewColor {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IViewColor$ColorName;", "", "internal", "", "<init>", "(Ljava/lang/String;II)V", "getInternal$AMSKit_fullRelease", "()I", "DefaultPlatformBackground", "SystemBackground", "SystemBlue", "SystemClear", "SystemGroupedBackground", "SecondarySystemBackground", "SecondarySystemGroupedBackground", "TertiarySystemBackground", "TertiarySystemGroupedBackground", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum ColorName {
        DefaultPlatformBackground(0),
        SystemBackground(1),
        SystemBlue(2),
        SystemClear(3),
        SystemGroupedBackground(4),
        SecondarySystemBackground(5),
        SecondarySystemGroupedBackground(6),
        TertiarySystemBackground(7),
        TertiarySystemGroupedBackground(8);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int internal;

        ColorName(int i10) {
            this.internal = i10;
        }

        public static InterfaceC18961a<ColorName> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
        public final int getInternal() {
            return this.internal;
        }
    }

    String getRgbHexString();
}
