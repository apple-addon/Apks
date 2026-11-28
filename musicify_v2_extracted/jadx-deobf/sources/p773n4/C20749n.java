package p773n4;

import java.util.Objects;
import p195J3.C2448C;

/* JADX INFO: renamed from: n4.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20749n extends AbstractC20743h {

    /* JADX INFO: renamed from: b */
    public final String f67378b;

    /* JADX INFO: renamed from: c */
    public final String f67379c;

    public C20749n(String str, String str2, String str3) {
        super(str);
        this.f67378b = str2;
        this.f67379c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C20749n.class == obj.getClass()) {
            C20749n c20749n = (C20749n) obj;
            if (this.f67364a.equals(c20749n.f67364a) && Objects.equals(this.f67378b, c20749n.f67378b) && Objects.equals(this.f67379c, c20749n.f67379c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iM3853a = C2448C.m3853a(527, 31, this.f67364a);
        String str = this.f67378b;
        int iHashCode = (iM3853a + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f67379c;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // p773n4.AbstractC20743h
    public final String toString() {
        return this.f67364a + ": url=" + this.f67379c;
    }
}
