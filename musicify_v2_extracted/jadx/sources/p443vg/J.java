package p443vg;

import H.C1151a;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f77772b;

    public J(String str, String str2) {
        this.f77771a = str;
        this.f77772b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        J j10 = (J) obj;
        return l.c(this.f77771a, j10.f77771a) && l.c(this.f77772b, j10.f77772b);
    }

    public final int hashCode() {
        String str = this.f77771a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f77772b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FirebaseInstallationId(fid=");
        sb2.append(this.f77771a);
        sb2.append(", authToken=");
        return C1151a.f(sb2, this.f77772b, ')');
    }
}
