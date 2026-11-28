package p324P9;

import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;

/* JADX INFO: renamed from: P9.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4597i {

    /* JADX INFO: renamed from: a */
    public final boolean f15546a;

    /* JADX INFO: renamed from: b */
    public final boolean f15547b;

    /* JADX INFO: renamed from: c */
    public final SubscriptionStatus f15548c;

    public C4597i(boolean z10, boolean z11, SubscriptionStatus subscriptionStatus) {
        this.f15546a = z10;
        this.f15547b = z11;
        this.f15548c = subscriptionStatus;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4597i)) {
            return false;
        }
        C4597i c4597i = (C4597i) obj;
        return this.f15546a == c4597i.f15546a && this.f15547b == c4597i.f15547b && C19981l.m26521c(this.f15548c, c4597i.f15548c);
    }

    public final int hashCode() {
        return this.f15548c.hashCode() + C1364j.m2296b(Boolean.hashCode(this.f15546a) * 31, 31, this.f15547b);
    }

    public final String toString() {
        return "SubscriptionStatusData(status=" + this.f15546a + ", isStatusAltered=" + this.f15547b + ", rawData=" + this.f15548c + ")";
    }
}
