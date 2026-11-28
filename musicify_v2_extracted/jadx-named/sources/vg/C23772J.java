package vg;

import kotlin.jvm.internal.C19981l;
import p150H.C1787a;

/* JADX INFO: renamed from: vg.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23772J {

    /* JADX INFO: renamed from: a */
    public final String f79533a;

    /* JADX INFO: renamed from: b */
    public final String f79534b;

    public C23772J(String str, String str2) {
        this.f79533a = str;
        this.f79534b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23772J)) {
            return false;
        }
        C23772J c23772j = (C23772J) obj;
        return C19981l.m26521c(this.f79533a, c23772j.f79533a) && C19981l.m26521c(this.f79534b, c23772j.f79534b);
    }

    public final int hashCode() {
        String str = this.f79533a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f79534b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FirebaseInstallationId(fid=");
        sb2.append(this.f79533a);
        sb2.append(", authToken=");
        return C1787a.m3020f(sb2, this.f79534b, ')');
    }
}
