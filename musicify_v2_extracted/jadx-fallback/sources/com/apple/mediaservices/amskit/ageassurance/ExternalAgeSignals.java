package com.apple.mediaservices.amskit.ageassurance;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignals;", "", "ageLower", "", "ageUpper", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getAgeLower", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAgeUpper", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignals;", "equals", "", "other", "hashCode", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExternalAgeSignals {
    private final java.lang.Integer ageLower;
    private final java.lang.Integer ageUpper;

    public ExternalAgeSignals(java.lang.Integer r1, java.lang.Integer r2) {
            r0 = this;
            r0.<init>()
            r0.ageLower = r1
            r0.ageUpper = r2
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals copy$default(com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals r0, java.lang.Integer r1, java.lang.Integer r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.lang.Integer r1 = r0.ageLower
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            java.lang.Integer r2 = r0.ageUpper
        Lc:
            com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals r0 = r0.copy(r1, r2)
            return r0
    }

    public final java.lang.Integer component1() {
            r0 = this;
            java.lang.Integer r0 = r0.ageLower
            return r0
    }

    public final java.lang.Integer component2() {
            r0 = this;
            java.lang.Integer r0 = r0.ageUpper
            return r0
    }

    public final com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals copy(java.lang.Integer r1, java.lang.Integer r2) {
            r0 = this;
            com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals r0 = new com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals r5 = (com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals) r5
            java.lang.Integer r1 = r4.ageLower
            java.lang.Integer r3 = r5.ageLower
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Integer r4 = r4.ageUpper
            java.lang.Integer r5 = r5.ageUpper
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final java.lang.Integer getAgeLower() {
            r0 = this;
            java.lang.Integer r0 = r0.ageLower
            return r0
    }

    public final java.lang.Integer getAgeUpper() {
            r0 = this;
            java.lang.Integer r0 = r0.ageUpper
            return r0
    }

    public int hashCode() {
            r2 = this;
            java.lang.Integer r0 = r2.ageLower
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.Integer r2 = r2.ageUpper
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r1 = r2.hashCode()
        L16:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ExternalAgeSignals(ageLower="
            r0.<init>(r1)
            java.lang.Integer r1 = r2.ageLower
            r0.append(r1)
            java.lang.String r1 = ", ageUpper="
            r0.append(r1)
            java.lang.Integer r2 = r2.ageUpper
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
