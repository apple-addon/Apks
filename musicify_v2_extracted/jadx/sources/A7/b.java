package A7;

import J3.B;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f354b;

    public b(String str, String str2) {
        this.f353a = str;
        this.f354b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return l.c(this.f353a, bVar.f353a) && l.c(this.f354b, bVar.f354b);
    }

    public final int hashCode() {
        return this.f354b.hashCode() + (this.f353a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RecordLabel(id=");
        sb2.append(this.f353a);
        sb2.append(", name=");
        return B.a(sb2, this.f354b, ")");
    }
}
