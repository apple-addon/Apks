package com.apple.mediaservices.amskit.ageassurance;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0006\u0007R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult;", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult;", "googleSignals", "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;", "getGoogleSignals", "()Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;", "Shared", "NotShared", "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$NotShared;", "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$Shared;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface GoogleAgeSignalsResult extends com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$NotShared;", "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult;", "googleSignals", "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;", "<init>", "(Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;)V", "getGoogleSignals", "()Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NotShared implements com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult {
        private final com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals googleSignals;

        public NotShared(com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r2) {
                r1 = this;
                java.lang.String r0 = "googleSignals"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.googleSignals = r2
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult.NotShared copy$default(com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult.NotShared r0, com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r1 = r0.googleSignals
            L6:
                com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult$NotShared r0 = r0.copy(r1)
                return r0
        }

        public final com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals component1() {
                r0 = this;
                com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r0 = r0.googleSignals
                return r0
        }

        public final com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult.NotShared copy(com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r1) {
                r0 = this;
                java.lang.String r0 = "googleSignals"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult$NotShared r0 = new com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult$NotShared
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult.NotShared
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult$NotShared r4 = (com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult.NotShared) r4
                com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r3 = r3.googleSignals
                com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r4 = r4.googleSignals
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        @Override // com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult
        public com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals getGoogleSignals() {
                r0 = this;
                com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r0 = r0.googleSignals
                return r0
        }

        public int hashCode() {
                r0 = this;
                com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r0 = r0.googleSignals
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "NotShared(googleSignals="
                r0.<init>(r1)
                com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r2 = r2.googleSignals
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$Shared;", "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult;", "signals", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignals;", "googleSignals", "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;", "<init>", "(Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignals;Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;)V", "getSignals", "()Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignals;", "getGoogleSignals", "()Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Shared implements com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult {
        private final com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals googleSignals;
        private final com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals signals;

        public Shared(com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals r2, com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r3) {
                r1 = this;
                java.lang.String r0 = "signals"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "googleSignals"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.signals = r2
                r1.googleSignals = r3
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult.Shared copy$default(com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult.Shared r0, com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals r1, com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals r1 = r0.signals
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r2 = r0.googleSignals
            Lc:
                com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult$Shared r0 = r0.copy(r1, r2)
                return r0
        }

        public final com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals component1() {
                r0 = this;
                com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals r0 = r0.signals
                return r0
        }

        public final com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals component2() {
                r0 = this;
                com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r0 = r0.googleSignals
                return r0
        }

        public final com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult.Shared copy(com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals r1, com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r2) {
                r0 = this;
                java.lang.String r0 = "signals"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "googleSignals"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult$Shared r0 = new com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult$Shared
                r0.<init>(r1, r2)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult.Shared
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult$Shared r5 = (com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult.Shared) r5
                com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals r1 = r4.signals
                com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals r3 = r5.signals
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r4 = r4.googleSignals
                com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r5 = r5.googleSignals
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        @Override // com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult
        public com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals getGoogleSignals() {
                r0 = this;
                com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r0 = r0.googleSignals
                return r0
        }

        public final com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals getSignals() {
                r0 = this;
                com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals r0 = r0.signals
                return r0
        }

        public int hashCode() {
                r1 = this;
                com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals r0 = r1.signals
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r1 = r1.googleSignals
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Shared(signals="
                r0.<init>(r1)
                com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals r1 = r2.signals
                r0.append(r1)
                java.lang.String r1 = ", googleSignals="
                r0.append(r1)
                com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r2 = r2.googleSignals
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals getGoogleSignals();
}
