package com.apple.mediaservices.amskit.ageassurance;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0003\u0004\u0005\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult;", "", "NoAgeSignals", "PlayServicesUnavailable", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult$NoAgeSignals;", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult$PlayServicesUnavailable;", "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ExternalAgeSignalsResult {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult$NoAgeSignals;", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NoAgeSignals implements com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult {
        public static final com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult.NoAgeSignals INSTANCE = null;

        static {
                com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult$NoAgeSignals r0 = new com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult$NoAgeSignals
                r0.<init>()
                com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult.NoAgeSignals.INSTANCE = r0
                return
        }

        private NoAgeSignals() {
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
                boolean r1 = r2 instanceof com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult.NoAgeSignals
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public int hashCode() {
                r0 = this;
                r0 = -714451975(0xffffffffd56a53f9, float:-1.6102899E13)
                return r0
        }

        public java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "NoAgeSignals"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult$PlayServicesUnavailable;", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PlayServicesUnavailable implements com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult {
        public static final com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult.PlayServicesUnavailable INSTANCE = null;

        static {
                com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult$PlayServicesUnavailable r0 = new com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult$PlayServicesUnavailable
                r0.<init>()
                com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult.PlayServicesUnavailable.INSTANCE = r0
                return
        }

        private PlayServicesUnavailable() {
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
                boolean r1 = r2 instanceof com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult.PlayServicesUnavailable
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public int hashCode() {
                r0 = this;
                r0 = -1736961230(0xffffffff98781332, float:-3.206294E-24)
                return r0
        }

        public java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "PlayServicesUnavailable"
                return r0
        }
    }
}
