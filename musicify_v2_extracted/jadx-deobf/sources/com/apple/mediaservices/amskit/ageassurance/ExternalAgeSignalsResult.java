package com.apple.mediaservices.amskit.ageassurance;

import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0003\u0004\u0005\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult;", "", "NoAgeSignals", "PlayServicesUnavailable", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult$NoAgeSignals;", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult$PlayServicesUnavailable;", "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface ExternalAgeSignalsResult {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult$NoAgeSignals;", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class NoAgeSignals implements ExternalAgeSignalsResult {
        public static final NoAgeSignals INSTANCE = new NoAgeSignals();

        private NoAgeSignals() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NoAgeSignals);
        }

        public int hashCode() {
            return -714451975;
        }

        public String toString() {
            return "NoAgeSignals";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult$PlayServicesUnavailable;", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class PlayServicesUnavailable implements ExternalAgeSignalsResult {
        public static final PlayServicesUnavailable INSTANCE = new PlayServicesUnavailable();

        private PlayServicesUnavailable() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PlayServicesUnavailable);
        }

        public int hashCode() {
            return -1736961230;
        }

        public String toString() {
            return "PlayServicesUnavailable";
        }
    }
}
