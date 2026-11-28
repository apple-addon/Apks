package p388Sa;

import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;
import p195J3.C2448C;

/* JADX INFO: renamed from: Sa.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5798e0 {

    /* JADX INFO: renamed from: a */
    public final String f19530a;

    /* JADX INFO: renamed from: b */
    public final String f19531b;

    /* JADX INFO: renamed from: c */
    public final String f19532c;

    public C5798e0(String str, String str2, String str3) {
        this.f19530a = str;
        this.f19531b = str2;
        this.f19532c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5798e0)) {
            return false;
        }
        C5798e0 c5798e0 = (C5798e0) obj;
        return C19981l.m26521c(this.f19530a, c5798e0.f19530a) && C19981l.m26521c(this.f19531b, c5798e0.f19531b) && C19981l.m26521c(this.f19532c, c5798e0.f19532c);
    }

    public final int hashCode() {
        String str = this.f19530a;
        int iM3853a = C2448C.m3853a((str == null ? 0 : str.hashCode()) * 31, 31, this.f19531b);
        String str2 = this.f19532c;
        return iM3853a + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SubscriptionListItem(subscriptionId=");
        sb2.append(this.f19530a);
        sb2.append(", title=");
        sb2.append(this.f19531b);
        sb2.append(", subtitle=");
        return C2446B.m3847a(sb2, this.f19532c, ")");
    }
}
