package p699ij;

import dj.C18163b;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: ij.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19226f {

    /* JADX INFO: renamed from: a */
    public final C18163b f61471a;

    /* JADX INFO: renamed from: b */
    public final int f61472b;

    public C19226f(C18163b c18163b, int i10) {
        this.f61471a = c18163b;
        this.f61472b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19226f)) {
            return false;
        }
        C19226f c19226f = (C19226f) obj;
        return C19981l.m26521c(this.f61471a, c19226f.f61471a) && this.f61472b == c19226f.f61472b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f61472b) + (this.f61471a.hashCode() * 31);
    }

    public final String toString() {
        int i10;
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (true) {
            i10 = this.f61472b;
            if (i11 >= i10) {
                break;
            }
            sb2.append("kotlin/Array<");
            i11++;
        }
        sb2.append(this.f61471a);
        for (int i12 = 0; i12 < i10; i12++) {
            sb2.append(">");
        }
        return sb2.toString();
    }
}
