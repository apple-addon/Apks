package com.apple.mediaservices.amskit.ageassurance;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;", "", "under13", "", "under18OrCountrysEquivalent", "googleAgeSignals", "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;", "<init>", "(ZZLcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;)V", "getUnder13", "()Z", "getUnder18OrCountrysEquivalent", "getGoogleAgeSignals", "()Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AgeSignals {
    public static final com.apple.mediaservices.amskit.ageassurance.AgeSignals.Companion Companion = null;
    private final com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals googleAgeSignals;
    private final boolean under13;
    private final boolean under18OrCountrysEquivalent;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals$Companion;", "", "<init>", "()V", "fromNative", "Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;", "native", "Lcom/apple/mediaservices/amskit/bindings/AgeSignals;", "googleAgeSignals", "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.mediaservices.amskit.ageassurance.AgeSignals fromNative(com.apple.mediaservices.amskit.bindings.AgeSignals r2, com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r3) {
                r1 = this;
                java.lang.String r1 = "native"
                kotlin.jvm.internal.l.g(r2, r1)
                com.apple.mediaservices.amskit.ageassurance.AgeSignals r1 = new com.apple.mediaservices.amskit.ageassurance.AgeSignals
                boolean r0 = r2.under13()
                boolean r2 = r2.under18OrCountrysEquivalent()
                r1.<init>(r0, r2, r3)
                return r1
        }
    }

    static {
            com.apple.mediaservices.amskit.ageassurance.AgeSignals$Companion r0 = new com.apple.mediaservices.amskit.ageassurance.AgeSignals$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.ageassurance.AgeSignals.Companion = r0
            return
    }

    public AgeSignals(boolean r1, boolean r2, com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r3) {
            r0 = this;
            r0.<init>()
            r0.under13 = r1
            r0.under18OrCountrysEquivalent = r2
            r0.googleAgeSignals = r3
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.ageassurance.AgeSignals copy$default(com.apple.mediaservices.amskit.ageassurance.AgeSignals r0, boolean r1, boolean r2, com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            boolean r1 = r0.under13
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            boolean r2 = r0.under18OrCountrysEquivalent
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r3 = r0.googleAgeSignals
        L12:
            com.apple.mediaservices.amskit.ageassurance.AgeSignals r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final boolean component1() {
            r0 = this;
            boolean r0 = r0.under13
            return r0
    }

    public final boolean component2() {
            r0 = this;
            boolean r0 = r0.under18OrCountrysEquivalent
            return r0
    }

    public final com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals component3() {
            r0 = this;
            com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r0 = r0.googleAgeSignals
            return r0
    }

    public final com.apple.mediaservices.amskit.ageassurance.AgeSignals copy(boolean r1, boolean r2, com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r3) {
            r0 = this;
            com.apple.mediaservices.amskit.ageassurance.AgeSignals r0 = new com.apple.mediaservices.amskit.ageassurance.AgeSignals
            r0.<init>(r1, r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.mediaservices.amskit.ageassurance.AgeSignals
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amskit.ageassurance.AgeSignals r5 = (com.apple.mediaservices.amskit.ageassurance.AgeSignals) r5
            boolean r1 = r4.under13
            boolean r3 = r5.under13
            if (r1 == r3) goto L13
            return r2
        L13:
            boolean r1 = r4.under18OrCountrysEquivalent
            boolean r3 = r5.under18OrCountrysEquivalent
            if (r1 == r3) goto L1a
            return r2
        L1a:
            com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r4 = r4.googleAgeSignals
            com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r5 = r5.googleAgeSignals
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L25
            return r2
        L25:
            return r0
    }

    public final com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals getGoogleAgeSignals() {
            r0 = this;
            com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r0 = r0.googleAgeSignals
            return r0
    }

    public final boolean getUnder13() {
            r0 = this;
            boolean r0 = r0.under13
            return r0
    }

    public final boolean getUnder18OrCountrysEquivalent() {
            r0 = this;
            boolean r0 = r0.under18OrCountrysEquivalent
            return r0
    }

    public int hashCode() {
            r3 = this;
            boolean r0 = r3.under13
            int r0 = java.lang.Boolean.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.under18OrCountrysEquivalent
            int r0 = F9.j.b(r0, r1, r2)
            com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r3 = r3.googleAgeSignals
            if (r3 != 0) goto L15
            r3 = 0
            goto L19
        L15:
            int r3 = r3.hashCode()
        L19:
            int r0 = r0 + r3
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AgeSignals(under13="
            r0.<init>(r1)
            boolean r1 = r2.under13
            r0.append(r1)
            java.lang.String r1 = ", under18OrCountrysEquivalent="
            r0.append(r1)
            boolean r1 = r2.under18OrCountrysEquivalent
            r0.append(r1)
            java.lang.String r1 = ", googleAgeSignals="
            r0.append(r1)
            com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r2 = r2.googleAgeSignals
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
