package P9;

import F9.j;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f15356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f15357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SubscriptionStatus f15358c;

    public i(boolean z10, boolean z11, SubscriptionStatus subscriptionStatus) {
        this.f15356a = z10;
        this.f15357b = z11;
        this.f15358c = subscriptionStatus;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f15356a == iVar.f15356a && this.f15357b == iVar.f15357b && l.c(this.f15358c, iVar.f15358c);
    }

    public final int hashCode() {
        return this.f15358c.hashCode() + j.b(Boolean.hashCode(this.f15356a) * 31, 31, this.f15357b);
    }

    public final String toString() {
        return "SubscriptionStatusData(status=" + this.f15356a + ", isStatusAltered=" + this.f15357b + ", rawData=" + this.f15358c + ")";
    }
}
