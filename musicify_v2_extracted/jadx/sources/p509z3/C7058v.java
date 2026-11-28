package p509z3;

import C3.d0;
import java.util.Objects;

/* JADX INFO: renamed from: z3.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7058v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f86979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f86980d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f86981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f86982b;

    static {
        int i10 = d0.f1720a;
        f86979c = Integer.toString(0, 36);
        f86980d = Integer.toString(1, 36);
    }

    public C7058v(String str, String str2) {
        this.f86981a = d0.O(str);
        this.f86982b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7058v.class == obj.getClass()) {
            C7058v c7058v = (C7058v) obj;
            if (Objects.equals(this.f86981a, c7058v.f86981a) && Objects.equals(this.f86982b, c7058v.f86982b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f86982b.hashCode() * 31;
        String str = this.f86981a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
