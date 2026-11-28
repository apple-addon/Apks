package p190ij;

import kotlin.jvm.internal.l;
import p087dj.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f59903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f59904b;

    public f(b bVar, int i10) {
        this.f59903a = bVar;
        this.f59904b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return l.c(this.f59903a, fVar.f59903a) && this.f59904b == fVar.f59904b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f59904b) + (this.f59903a.hashCode() * 31);
    }

    public final String toString() {
        int i10;
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (true) {
            i10 = this.f59904b;
            if (i11 >= i10) {
                break;
            }
            sb2.append("kotlin/Array<");
            i11++;
        }
        sb2.append(this.f59903a);
        for (int i12 = 0; i12 < i10; i12++) {
            sb2.append(">");
        }
        return sb2.toString();
    }
}
