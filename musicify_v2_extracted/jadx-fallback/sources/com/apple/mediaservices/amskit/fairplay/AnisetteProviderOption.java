package com.apple.mediaservices.amskit.fairplay;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;", "", "BuiltInAnisetteProvider", "AnisetteProvider", "Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption$AnisetteProvider;", "Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption$BuiltInAnisetteProvider;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AnisetteProviderOption {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption$AnisetteProvider;", "Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;", "anisetteProvider", "Lcom/apple/mediaservices/amskit/fairplay/IAnisetteProvider;", "<init>", "(Lcom/apple/mediaservices/amskit/fairplay/IAnisetteProvider;)V", "getAnisetteProvider$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/fairplay/IAnisetteProvider;", "component1", "component1$AMSKit_fullRelease", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnisetteProvider implements com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption {
        private final com.apple.mediaservices.amskit.fairplay.IAnisetteProvider anisetteProvider;

        public AnisetteProvider(com.apple.mediaservices.amskit.fairplay.IAnisetteProvider r2) {
                r1 = this;
                java.lang.String r0 = "anisetteProvider"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.anisetteProvider = r2
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption.AnisetteProvider copy$default(com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption.AnisetteProvider r0, com.apple.mediaservices.amskit.fairplay.IAnisetteProvider r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                com.apple.mediaservices.amskit.fairplay.IAnisetteProvider r1 = r0.anisetteProvider
            L6:
                com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption$AnisetteProvider r0 = r0.copy(r1)
                return r0
        }

        public final com.apple.mediaservices.amskit.fairplay.IAnisetteProvider component1$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.fairplay.IAnisetteProvider r0 = r0.anisetteProvider
                return r0
        }

        public final com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption.AnisetteProvider copy(com.apple.mediaservices.amskit.fairplay.IAnisetteProvider r1) {
                r0 = this;
                java.lang.String r0 = "anisetteProvider"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption$AnisetteProvider r0 = new com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption$AnisetteProvider
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption.AnisetteProvider
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption$AnisetteProvider r4 = (com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption.AnisetteProvider) r4
                com.apple.mediaservices.amskit.fairplay.IAnisetteProvider r3 = r3.anisetteProvider
                com.apple.mediaservices.amskit.fairplay.IAnisetteProvider r4 = r4.anisetteProvider
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final com.apple.mediaservices.amskit.fairplay.IAnisetteProvider getAnisetteProvider$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.fairplay.IAnisetteProvider r0 = r0.anisetteProvider
                return r0
        }

        public int hashCode() {
                r0 = this;
                com.apple.mediaservices.amskit.fairplay.IAnisetteProvider r0 = r0.anisetteProvider
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "AnisetteProvider(anisetteProvider="
                r0.<init>(r1)
                com.apple.mediaservices.amskit.fairplay.IAnisetteProvider r2 = r2.anisetteProvider
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption$BuiltInAnisetteProvider;", "Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;", "nativeAnisette", "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;", "<init>", "(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;)V", "getNativeAnisette$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;", "component1", "component1$AMSKit_fullRelease", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BuiltInAnisetteProvider implements com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption {
        private final com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider nativeAnisette;

        public BuiltInAnisetteProvider(com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider r2) {
                r1 = this;
                java.lang.String r0 = "nativeAnisette"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.nativeAnisette = r2
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption.BuiltInAnisetteProvider copy$default(com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption.BuiltInAnisetteProvider r0, com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider r1 = r0.nativeAnisette
            L6:
                com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption$BuiltInAnisetteProvider r0 = r0.copy(r1)
                return r0
        }

        public final com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider component1$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider r0 = r0.nativeAnisette
                return r0
        }

        public final com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption.BuiltInAnisetteProvider copy(com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider r1) {
                r0 = this;
                java.lang.String r0 = "nativeAnisette"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption$BuiltInAnisetteProvider r0 = new com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption$BuiltInAnisetteProvider
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption.BuiltInAnisetteProvider
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption$BuiltInAnisetteProvider r4 = (com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption.BuiltInAnisetteProvider) r4
                com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider r3 = r3.nativeAnisette
                com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider r4 = r4.nativeAnisette
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider getNativeAnisette$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider r0 = r0.nativeAnisette
                return r0
        }

        public int hashCode() {
                r0 = this;
                com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider r0 = r0.nativeAnisette
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "BuiltInAnisetteProvider(nativeAnisette="
                r0.<init>(r1)
                com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider r2 = r2.nativeAnisette
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }
}
