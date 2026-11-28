package p550ab;

import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;
import p195J3.C2448C;

/* JADX INFO: renamed from: ab.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C8468b {

    /* JADX INFO: renamed from: a */
    public final String f29350a;

    /* JADX INFO: renamed from: b */
    public final String f29351b;

    /* JADX INFO: renamed from: c */
    public final String f29352c;

    /* JADX INFO: renamed from: d */
    public final String f29353d;

    public C8468b(String str, String str2, String str3, String str4) {
        this.f29350a = str;
        this.f29351b = str2;
        this.f29352c = str3;
        this.f29353d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8468b)) {
            return false;
        }
        C8468b c8468b = (C8468b) obj;
        return C19981l.m26521c(this.f29350a, c8468b.f29350a) && C19981l.m26521c(this.f29351b, c8468b.f29351b) && C19981l.m26521c(this.f29352c, c8468b.f29352c) && C19981l.m26521c(this.f29353d, c8468b.f29353d);
    }

    public final int hashCode() {
        int iM3853a = C2448C.m3853a(this.f29350a.hashCode() * 31, 31, this.f29351b);
        String str = this.f29352c;
        int iHashCode = (iM3853a + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f29353d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PlaylistItem(id=");
        sb2.append(this.f29350a);
        sb2.append(", title=");
        sb2.append(this.f29351b);
        sb2.append(", subtitle=");
        sb2.append(this.f29352c);
        sb2.append(", imageUrl=");
        return C2446B.m3847a(sb2, this.f29353d, ")");
    }
}
