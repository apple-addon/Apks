package p794o9;

import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p138G8.C1592m;
import p170I.C2084W;
import p195J3.C2448C;

/* JADX INFO: renamed from: o9.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21143f {

    /* JADX INFO: renamed from: a */
    public final String f68780a;

    /* JADX INFO: renamed from: b */
    public final String f68781b;

    /* JADX INFO: renamed from: c */
    public final int f68782c;

    /* JADX INFO: renamed from: d */
    public final long f68783d;

    /* JADX INFO: renamed from: e */
    public final int f68784e;

    public C21143f(String id2, String jsonValue, int i10, long j10, int i11) {
        C19981l.m26525g(id2, "id");
        C19981l.m26525g(jsonValue, "jsonValue");
        this.f68780a = id2;
        this.f68781b = jsonValue;
        this.f68782c = i10;
        this.f68783d = j10;
        this.f68784e = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21143f)) {
            return false;
        }
        C21143f c21143f = (C21143f) obj;
        return C19981l.m26521c(this.f68780a, c21143f.f68780a) && C19981l.m26521c(this.f68781b, c21143f.f68781b) && this.f68782c == c21143f.f68782c && this.f68783d == c21143f.f68783d && this.f68784e == c21143f.f68784e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f68784e) + C1362h.m2292b(C2084W.m3470a(this.f68782c, C2448C.m3853a(this.f68780a.hashCode() * 31, 31, this.f68781b), 31), 31, this.f68783d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CachedAudioAnalysis(id=");
        sb2.append(this.f68780a);
        sb2.append(", jsonValue=");
        sb2.append(this.f68781b);
        sb2.append(", source=");
        sb2.append(this.f68782c);
        sb2.append(", timestamp=");
        sb2.append(this.f68783d);
        sb2.append(", hasFades=");
        return C1592m.m2677b(this.f68784e, ")", sb2);
    }
}
