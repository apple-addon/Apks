package com.apple.mediaservices.amskit.fairplay;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;", "", "BuiltInAnisetteProvider", "AnisetteProvider", "Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption$AnisetteProvider;", "Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption$BuiltInAnisetteProvider;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface AnisetteProviderOption {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption$AnisetteProvider;", "Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;", "anisetteProvider", "Lcom/apple/mediaservices/amskit/fairplay/IAnisetteProvider;", "<init>", "(Lcom/apple/mediaservices/amskit/fairplay/IAnisetteProvider;)V", "getAnisetteProvider$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/fairplay/IAnisetteProvider;", "component1", "component1$AMSKit_fullRelease", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class AnisetteProvider implements AnisetteProviderOption {
        private final IAnisetteProvider anisetteProvider;

        public AnisetteProvider(IAnisetteProvider anisetteProvider) {
            C19981l.m26525g(anisetteProvider, "anisetteProvider");
            this.anisetteProvider = anisetteProvider;
        }

        public static /* synthetic */ AnisetteProvider copy$default(AnisetteProvider anisetteProvider, IAnisetteProvider iAnisetteProvider, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                iAnisetteProvider = anisetteProvider.anisetteProvider;
            }
            return anisetteProvider.copy(iAnisetteProvider);
        }

        /* JADX INFO: renamed from: component1$AMSKit_fullRelease, reason: from getter */
        public final IAnisetteProvider getAnisetteProvider() {
            return this.anisetteProvider;
        }

        public final AnisetteProvider copy(IAnisetteProvider anisetteProvider) {
            C19981l.m26525g(anisetteProvider, "anisetteProvider");
            return new AnisetteProvider(anisetteProvider);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AnisetteProvider) && C19981l.m26521c(this.anisetteProvider, ((AnisetteProvider) other).anisetteProvider);
        }

        public final IAnisetteProvider getAnisetteProvider$AMSKit_fullRelease() {
            return this.anisetteProvider;
        }

        public int hashCode() {
            return this.anisetteProvider.hashCode();
        }

        public String toString() {
            return "AnisetteProvider(anisetteProvider=" + this.anisetteProvider + ')';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption$BuiltInAnisetteProvider;", "Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;", "nativeAnisette", "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;", "<init>", "(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;)V", "getNativeAnisette$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;", "component1", "component1$AMSKit_fullRelease", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class BuiltInAnisetteProvider implements AnisetteProviderOption {
        private final INativeAnisetteProvider nativeAnisette;

        public BuiltInAnisetteProvider(INativeAnisetteProvider nativeAnisette) {
            C19981l.m26525g(nativeAnisette, "nativeAnisette");
            this.nativeAnisette = nativeAnisette;
        }

        public static /* synthetic */ BuiltInAnisetteProvider copy$default(BuiltInAnisetteProvider builtInAnisetteProvider, INativeAnisetteProvider iNativeAnisetteProvider, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                iNativeAnisetteProvider = builtInAnisetteProvider.nativeAnisette;
            }
            return builtInAnisetteProvider.copy(iNativeAnisetteProvider);
        }

        /* JADX INFO: renamed from: component1$AMSKit_fullRelease, reason: from getter */
        public final INativeAnisetteProvider getNativeAnisette() {
            return this.nativeAnisette;
        }

        public final BuiltInAnisetteProvider copy(INativeAnisetteProvider nativeAnisette) {
            C19981l.m26525g(nativeAnisette, "nativeAnisette");
            return new BuiltInAnisetteProvider(nativeAnisette);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BuiltInAnisetteProvider) && C19981l.m26521c(this.nativeAnisette, ((BuiltInAnisetteProvider) other).nativeAnisette);
        }

        public final INativeAnisetteProvider getNativeAnisette$AMSKit_fullRelease() {
            return this.nativeAnisette;
        }

        public int hashCode() {
            return this.nativeAnisette.hashCode();
        }

        public String toString() {
            return "BuiltInAnisetteProvider(nativeAnisette=" + this.nativeAnisette + ')';
        }
    }
}
