package com.apple.mediaservices.amskit.ageassurance;

import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;", "", "under13", "", "under18OrCountrysEquivalent", "googleAgeSignals", "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;", "<init>", "(ZZLcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;)V", "getUnder13", "()Z", "getUnder18OrCountrysEquivalent", "getGoogleAgeSignals", "()Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class AgeSignals {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final GoogleAgeSignals googleAgeSignals;
    private final boolean under13;
    private final boolean under18OrCountrysEquivalent;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals$Companion;", "", "<init>", "()V", "fromNative", "Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;", "native", "Lcom/apple/mediaservices/amskit/bindings/AgeSignals;", "googleAgeSignals", "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final AgeSignals fromNative(com.apple.mediaservices.amskit.bindings.AgeSignals ageSignals, GoogleAgeSignals googleAgeSignals) {
            C19981l.m26525g(ageSignals, "native");
            return new AgeSignals(ageSignals.under13(), ageSignals.under18OrCountrysEquivalent(), googleAgeSignals);
        }

        private Companion() {
        }
    }

    public AgeSignals(boolean z10, boolean z11, GoogleAgeSignals googleAgeSignals) {
        this.under13 = z10;
        this.under18OrCountrysEquivalent = z11;
        this.googleAgeSignals = googleAgeSignals;
    }

    public static /* synthetic */ AgeSignals copy$default(AgeSignals ageSignals, boolean z10, boolean z11, GoogleAgeSignals googleAgeSignals, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = ageSignals.under13;
        }
        if ((i10 & 2) != 0) {
            z11 = ageSignals.under18OrCountrysEquivalent;
        }
        if ((i10 & 4) != 0) {
            googleAgeSignals = ageSignals.googleAgeSignals;
        }
        return ageSignals.copy(z10, z11, googleAgeSignals);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getUnder13() {
        return this.under13;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getUnder18OrCountrysEquivalent() {
        return this.under18OrCountrysEquivalent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GoogleAgeSignals getGoogleAgeSignals() {
        return this.googleAgeSignals;
    }

    public final AgeSignals copy(boolean under13, boolean under18OrCountrysEquivalent, GoogleAgeSignals googleAgeSignals) {
        return new AgeSignals(under13, under18OrCountrysEquivalent, googleAgeSignals);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AgeSignals)) {
            return false;
        }
        AgeSignals ageSignals = (AgeSignals) other;
        return this.under13 == ageSignals.under13 && this.under18OrCountrysEquivalent == ageSignals.under18OrCountrysEquivalent && C19981l.m26521c(this.googleAgeSignals, ageSignals.googleAgeSignals);
    }

    public final GoogleAgeSignals getGoogleAgeSignals() {
        return this.googleAgeSignals;
    }

    public final boolean getUnder13() {
        return this.under13;
    }

    public final boolean getUnder18OrCountrysEquivalent() {
        return this.under18OrCountrysEquivalent;
    }

    public int hashCode() {
        int iM2296b = C1364j.m2296b(Boolean.hashCode(this.under13) * 31, 31, this.under18OrCountrysEquivalent);
        GoogleAgeSignals googleAgeSignals = this.googleAgeSignals;
        return iM2296b + (googleAgeSignals == null ? 0 : googleAgeSignals.hashCode());
    }

    public String toString() {
        return "AgeSignals(under13=" + this.under13 + ", under18OrCountrysEquivalent=" + this.under18OrCountrysEquivalent + ", googleAgeSignals=" + this.googleAgeSignals + ')';
    }
}
