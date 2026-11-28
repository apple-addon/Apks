package com.apple.mediaservices.amskit.fairplay;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0005J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;", "", "getAppIntegrityToken", "Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider$AppIntegrityData;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AppIntegrityData", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IExternalAppIntegrityProvider {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider$AppIntegrityData;", "", "appIntegrityToken", "", "integrityApiContextString", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAppIntegrityToken", "()Ljava/lang/String;", "getIntegrityApiContextString", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AppIntegrityData {
        private final java.lang.String appIntegrityToken;
        private final java.lang.String integrityApiContextString;

        public AppIntegrityData(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "appIntegrityToken"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "integrityApiContextString"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.appIntegrityToken = r2
                r1.integrityApiContextString = r3
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider.AppIntegrityData copy$default(com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider.AppIntegrityData r0, java.lang.String r1, java.lang.String r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                java.lang.String r1 = r0.appIntegrityToken
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                java.lang.String r2 = r0.integrityApiContextString
            Lc:
                com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider$AppIntegrityData r0 = r0.copy(r1, r2)
                return r0
        }

        public final java.lang.String component1() {
                r0 = this;
                java.lang.String r0 = r0.appIntegrityToken
                return r0
        }

        public final java.lang.String component2() {
                r0 = this;
                java.lang.String r0 = r0.integrityApiContextString
                return r0
        }

        public final com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider.AppIntegrityData copy(java.lang.String r1, java.lang.String r2) {
                r0 = this;
                java.lang.String r0 = "appIntegrityToken"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "integrityApiContextString"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider$AppIntegrityData r0 = new com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider$AppIntegrityData
                r0.<init>(r1, r2)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider.AppIntegrityData
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider$AppIntegrityData r5 = (com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider.AppIntegrityData) r5
                java.lang.String r1 = r4.appIntegrityToken
                java.lang.String r3 = r5.appIntegrityToken
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r4 = r4.integrityApiContextString
                java.lang.String r5 = r5.integrityApiContextString
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final java.lang.String getAppIntegrityToken() {
                r0 = this;
                java.lang.String r0 = r0.appIntegrityToken
                return r0
        }

        public final java.lang.String getIntegrityApiContextString() {
                r0 = this;
                java.lang.String r0 = r0.integrityApiContextString
                return r0
        }

        public int hashCode() {
                r1 = this;
                java.lang.String r0 = r1.appIntegrityToken
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                java.lang.String r1 = r1.integrityApiContextString
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "AppIntegrityData(appIntegrityToken="
                r0.<init>(r1)
                java.lang.String r1 = r2.appIntegrityToken
                r0.append(r1)
                java.lang.String r1 = ", integrityApiContextString="
                r0.append(r1)
                java.lang.String r2 = r2.integrityApiContextString
                r1 = 41
                java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                return r2
        }
    }

    java.lang.Object getAppIntegrityToken(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider.AppIntegrityData> r1) throws java.lang.Exception;
}
