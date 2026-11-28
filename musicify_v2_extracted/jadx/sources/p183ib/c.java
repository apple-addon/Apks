package p183ib;

import java.util.ArrayList;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f59761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f59762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f59763c;

    public c(String str, ArrayList arrayList, String str2) {
        this.f59761a = str;
        this.f59762b = str2;
        this.f59763c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return l.c(this.f59761a, cVar.f59761a) && l.c(this.f59762b, cVar.f59762b) && l.c(this.f59763c, cVar.f59763c);
    }

    public final int hashCode() {
        String str = this.f59761a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f59762b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ArrayList arrayList = this.f59763c;
        return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        return "CreditSection(header=" + this.f59761a + ", footer=" + this.f59762b + ", creditItems=" + this.f59763c + ")";
    }
}
