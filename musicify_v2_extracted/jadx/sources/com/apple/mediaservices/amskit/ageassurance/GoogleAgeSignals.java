package com.apple.mediaservices.amskit.ageassurance;

import Kf.b;
import Kf.g;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;", "", "LKf/b;", "accessResult", "LKf/g;", "ageSignalsResult", "<init>", "(LKf/b;LKf/g;)V", "component1", "()LKf/b;", "component2", "()LKf/g;", "copy", "(LKf/b;LKf/g;)Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "LKf/b;", "getAccessResult", "LKf/g;", "getAgeSignalsResult", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GoogleAgeSignals {
    private final b accessResult;
    private final g ageSignalsResult;

    public GoogleAgeSignals(b bVar, g gVar) {
        this.accessResult = bVar;
        this.ageSignalsResult = gVar;
    }

    public static /* synthetic */ GoogleAgeSignals copy$default(GoogleAgeSignals googleAgeSignals, b bVar, g gVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bVar = googleAgeSignals.accessResult;
        }
        if ((i10 & 2) != 0) {
            gVar = googleAgeSignals.ageSignalsResult;
        }
        return googleAgeSignals.copy(bVar, gVar);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final b getAccessResult() {
        return this.accessResult;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final g getAgeSignalsResult() {
        return this.ageSignalsResult;
    }

    public final GoogleAgeSignals copy(b accessResult, g ageSignalsResult) {
        return new GoogleAgeSignals(accessResult, ageSignalsResult);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GoogleAgeSignals)) {
            return false;
        }
        GoogleAgeSignals googleAgeSignals = (GoogleAgeSignals) other;
        return l.c(this.accessResult, googleAgeSignals.accessResult) && l.c(this.ageSignalsResult, googleAgeSignals.ageSignalsResult);
    }

    public final b getAccessResult() {
        return this.accessResult;
    }

    public final g getAgeSignalsResult() {
        return this.ageSignalsResult;
    }

    public int hashCode() {
        b bVar = this.accessResult;
        int iHashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
        g gVar = this.ageSignalsResult;
        return iHashCode + (gVar != null ? gVar.hashCode() : 0);
    }

    public String toString() {
        return "GoogleAgeSignals(accessResult=" + this.accessResult + ", ageSignalsResult=" + this.ageSignalsResult + ')';
    }
}
