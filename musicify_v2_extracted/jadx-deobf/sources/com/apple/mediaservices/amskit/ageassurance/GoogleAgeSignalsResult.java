package com.apple.mediaservices.amskit.ageassurance;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0006\u0007R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult;", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult;", "googleSignals", "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;", "getGoogleSignals", "()Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;", "Shared", "NotShared", "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$NotShared;", "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$Shared;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface GoogleAgeSignalsResult extends ExternalAgeSignalsResult {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$NotShared;", "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult;", "googleSignals", "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;", "<init>", "(Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;)V", "getGoogleSignals", "()Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class NotShared implements GoogleAgeSignalsResult {
        private final GoogleAgeSignals googleSignals;

        public NotShared(GoogleAgeSignals googleSignals) {
            C19981l.m26525g(googleSignals, "googleSignals");
            this.googleSignals = googleSignals;
        }

        public static /* synthetic */ NotShared copy$default(NotShared notShared, GoogleAgeSignals googleAgeSignals, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                googleAgeSignals = notShared.googleSignals;
            }
            return notShared.copy(googleAgeSignals);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GoogleAgeSignals getGoogleSignals() {
            return this.googleSignals;
        }

        public final NotShared copy(GoogleAgeSignals googleSignals) {
            C19981l.m26525g(googleSignals, "googleSignals");
            return new NotShared(googleSignals);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NotShared) && C19981l.m26521c(this.googleSignals, ((NotShared) other).googleSignals);
        }

        @Override // com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult
        public GoogleAgeSignals getGoogleSignals() {
            return this.googleSignals;
        }

        public int hashCode() {
            return this.googleSignals.hashCode();
        }

        public String toString() {
            return "NotShared(googleSignals=" + this.googleSignals + ')';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$Shared;", "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult;", "signals", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignals;", "googleSignals", "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;", "<init>", "(Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignals;Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;)V", "getSignals", "()Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignals;", "getGoogleSignals", "()Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class Shared implements GoogleAgeSignalsResult {
        private final GoogleAgeSignals googleSignals;
        private final ExternalAgeSignals signals;

        public Shared(ExternalAgeSignals signals, GoogleAgeSignals googleSignals) {
            C19981l.m26525g(signals, "signals");
            C19981l.m26525g(googleSignals, "googleSignals");
            this.signals = signals;
            this.googleSignals = googleSignals;
        }

        public static /* synthetic */ Shared copy$default(Shared shared, ExternalAgeSignals externalAgeSignals, GoogleAgeSignals googleAgeSignals, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                externalAgeSignals = shared.signals;
            }
            if ((i10 & 2) != 0) {
                googleAgeSignals = shared.googleSignals;
            }
            return shared.copy(externalAgeSignals, googleAgeSignals);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ExternalAgeSignals getSignals() {
            return this.signals;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final GoogleAgeSignals getGoogleSignals() {
            return this.googleSignals;
        }

        public final Shared copy(ExternalAgeSignals signals, GoogleAgeSignals googleSignals) {
            C19981l.m26525g(signals, "signals");
            C19981l.m26525g(googleSignals, "googleSignals");
            return new Shared(signals, googleSignals);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Shared)) {
                return false;
            }
            Shared shared = (Shared) other;
            return C19981l.m26521c(this.signals, shared.signals) && C19981l.m26521c(this.googleSignals, shared.googleSignals);
        }

        @Override // com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult
        public GoogleAgeSignals getGoogleSignals() {
            return this.googleSignals;
        }

        public final ExternalAgeSignals getSignals() {
            return this.signals;
        }

        public int hashCode() {
            return this.googleSignals.hashCode() + (this.signals.hashCode() * 31);
        }

        public String toString() {
            return "Shared(signals=" + this.signals + ", googleSignals=" + this.googleSignals + ')';
        }
    }

    GoogleAgeSignals getGoogleSignals();
}
