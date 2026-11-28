package com.apple.mediaservices.amskit.ageassurance;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignals;", "", "ageLower", "", "ageUpper", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getAgeLower", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAgeUpper", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignals;", "equals", "", "other", "hashCode", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class ExternalAgeSignals {
    private final Integer ageLower;
    private final Integer ageUpper;

    public ExternalAgeSignals(Integer num, Integer num2) {
        this.ageLower = num;
        this.ageUpper = num2;
    }

    public static /* synthetic */ ExternalAgeSignals copy$default(ExternalAgeSignals externalAgeSignals, Integer num, Integer num2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = externalAgeSignals.ageLower;
        }
        if ((i10 & 2) != 0) {
            num2 = externalAgeSignals.ageUpper;
        }
        return externalAgeSignals.copy(num, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getAgeLower() {
        return this.ageLower;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getAgeUpper() {
        return this.ageUpper;
    }

    public final ExternalAgeSignals copy(Integer ageLower, Integer ageUpper) {
        return new ExternalAgeSignals(ageLower, ageUpper);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExternalAgeSignals)) {
            return false;
        }
        ExternalAgeSignals externalAgeSignals = (ExternalAgeSignals) other;
        return C19981l.m26521c(this.ageLower, externalAgeSignals.ageLower) && C19981l.m26521c(this.ageUpper, externalAgeSignals.ageUpper);
    }

    public final Integer getAgeLower() {
        return this.ageLower;
    }

    public final Integer getAgeUpper() {
        return this.ageUpper;
    }

    public int hashCode() {
        Integer num = this.ageLower;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.ageUpper;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "ExternalAgeSignals(ageLower=" + this.ageLower + ", ageUpper=" + this.ageUpper + ')';
    }
}
