package p274n4;

import J3.C;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f65722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65723c;

    public n(String str, String str2, String str3) {
        super(str);
        this.f65722b = str2;
        this.f65723c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n.class == obj.getClass()) {
            n nVar = (n) obj;
            if (this.f65708a.equals(nVar.f65708a) && Objects.equals(this.f65722b, nVar.f65722b) && Objects.equals(this.f65723c, nVar.f65723c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iA = C.a(527, 31, this.f65708a);
        String str = this.f65722b;
        int iHashCode = (iA + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f65723c;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // p274n4.h
    public final String toString() {
        return this.f65708a + ": url=" + this.f65723c;
    }
}
