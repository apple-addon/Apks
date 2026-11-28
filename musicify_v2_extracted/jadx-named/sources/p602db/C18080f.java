package p602db;

import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;

/* JADX INFO: renamed from: db.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18080f {

    /* JADX INFO: renamed from: a */
    public final int f58219a;

    /* JADX INFO: renamed from: b */
    public final String f58220b;

    public C18080f(int i10, String str) {
        this.f58219a = i10;
        this.f58220b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18080f)) {
            return false;
        }
        C18080f c18080f = (C18080f) obj;
        return this.f58219a == c18080f.f58219a && C19981l.m26521c(this.f58220b, c18080f.f58220b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f58219a) * 31;
        String str = this.f58220b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProfileWriteFailure(messageRes=");
        sb2.append(this.f58219a);
        sb2.append(", suggestedHandle=");
        return C2446B.m3847a(sb2, this.f58220b, ")");
    }
}
