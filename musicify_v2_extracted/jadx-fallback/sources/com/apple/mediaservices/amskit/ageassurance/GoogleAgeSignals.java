package com.apple.mediaservices.amskit.ageassurance;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;", "", "LKf/b;", "accessResult", "LKf/g;", "ageSignalsResult", "<init>", "(LKf/b;LKf/g;)V", "component1", "()LKf/b;", "component2", "()LKf/g;", "copy", "(LKf/b;LKf/g;)Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "LKf/b;", "getAccessResult", "LKf/g;", "getAgeSignalsResult", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoogleAgeSignals {
    private final Kf.b accessResult;
    private final Kf.g ageSignalsResult;

    public GoogleAgeSignals(Kf.b r1, Kf.g r2) {
            r0 = this;
            r0.<init>()
            r0.accessResult = r1
            r0.ageSignalsResult = r2
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals copy$default(com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r0, Kf.b r1, Kf.g r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            Kf.b r1 = r0.accessResult
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            Kf.g r2 = r0.ageSignalsResult
        Lc:
            com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r0 = r0.copy(r1, r2)
            return r0
    }

    public final Kf.b component1() {
            r0 = this;
            Kf.b r0 = r0.accessResult
            return r0
    }

    public final Kf.g component2() {
            r0 = this;
            Kf.g r0 = r0.ageSignalsResult
            return r0
    }

    public final com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals copy(Kf.b r1, Kf.g r2) {
            r0 = this;
            com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r0 = new com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r5 = (com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals) r5
            Kf.b r1 = r4.accessResult
            Kf.b r3 = r5.accessResult
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            Kf.g r4 = r4.ageSignalsResult
            Kf.g r5 = r5.ageSignalsResult
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final Kf.b getAccessResult() {
            r0 = this;
            Kf.b r0 = r0.accessResult
            return r0
    }

    public final Kf.g getAgeSignalsResult() {
            r0 = this;
            Kf.g r0 = r0.ageSignalsResult
            return r0
    }

    public int hashCode() {
            r2 = this;
            Kf.b r0 = r2.accessResult
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            Kf.g r2 = r2.ageSignalsResult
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
            java.lang.String r1 = "GoogleAgeSignals(accessResult="
            r0.<init>(r1)
            Kf.b r1 = r2.accessResult
            r0.append(r1)
            java.lang.String r1 = ", ageSignalsResult="
            r0.append(r1)
            Kf.g r2 = r2.ageSignalsResult
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
