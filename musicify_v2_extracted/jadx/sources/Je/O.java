package Je;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O extends P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9345a;

    public O(String str) {
        this.f9345a = str;
    }

    @Override // Je.P
    public final int a() {
        return 3;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        P p8 = (P) obj;
        if (3 != p8.a()) {
            return 3 - p8.a();
        }
        String str = ((O) p8).f9345a;
        int length = str.length();
        String str2 = this.f9345a;
        if (str2.length() == length) {
            return str2.compareTo(str);
        }
        return str2.length() - str.length();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && O.class == obj.getClass()) {
            return this.f9345a.equals(((O) obj).f9345a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{3, this.f9345a});
    }

    public final String toString() {
        return J3.B.a(new StringBuilder("\""), this.f9345a, "\"");
    }
}
