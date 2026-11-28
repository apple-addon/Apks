package p987z3;

import java.util.Objects;
import p047C3.C0519d0;

/* JADX INFO: renamed from: z3.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25743v {

    /* JADX INFO: renamed from: c */
    public static final String f88914c;

    /* JADX INFO: renamed from: d */
    public static final String f88915d;

    /* JADX INFO: renamed from: a */
    public final String f88916a;

    /* JADX INFO: renamed from: b */
    public final String f88917b;

    static {
        int i10 = C0519d0.f1713a;
        f88914c = Integer.toString(0, 36);
        f88915d = Integer.toString(1, 36);
    }

    public C25743v(String str, String str2) {
        this.f88916a = C0519d0.m970O(str);
        this.f88917b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C25743v.class == obj.getClass()) {
            C25743v c25743v = (C25743v) obj;
            if (Objects.equals(this.f88916a, c25743v.f88916a) && Objects.equals(this.f88917b, c25743v.f88917b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f88917b.hashCode() * 31;
        String str = this.f88916a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
