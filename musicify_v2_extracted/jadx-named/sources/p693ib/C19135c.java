package p693ib;

import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: ib.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C19135c {

    /* JADX INFO: renamed from: a */
    public final String f61329a;

    /* JADX INFO: renamed from: b */
    public final String f61330b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f61331c;

    public C19135c(String str, ArrayList arrayList, String str2) {
        this.f61329a = str;
        this.f61330b = str2;
        this.f61331c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19135c)) {
            return false;
        }
        C19135c c19135c = (C19135c) obj;
        return C19981l.m26521c(this.f61329a, c19135c.f61329a) && C19981l.m26521c(this.f61330b, c19135c.f61330b) && C19981l.m26521c(this.f61331c, c19135c.f61331c);
    }

    public final int hashCode() {
        String str = this.f61329a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f61330b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ArrayList arrayList = this.f61331c;
        return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        return "CreditSection(header=" + this.f61329a + ", footer=" + this.f61330b + ", creditItems=" + this.f61331c + ")";
    }
}
