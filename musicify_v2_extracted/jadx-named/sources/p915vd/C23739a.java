package p915vd;

import java.io.Serializable;
import p195J3.C2446B;
import p195J3.C2460I;

/* JADX INFO: renamed from: vd.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23739a implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    public final Class<?> f79419a;

    /* JADX INFO: renamed from: b */
    public final int f79420b;

    /* JADX INFO: renamed from: c */
    public final String f79421c;

    public C23739a(Class<?> cls, String str) {
        this.f79419a = cls;
        this.f79420b = cls.getName().hashCode();
        this.f79421c = (str == null || str.length() == 0) ? null : str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == C23739a.class) {
            return this.f79419a == ((C23739a) obj).f79419a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f79420b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[NamedType, class ");
        C2460I.m3874b(this.f79419a, sb2, ", name: ");
        return C2446B.m3847a(sb2, this.f79421c == null ? "null" : C2446B.m3847a(new StringBuilder("'"), this.f79421c, "'"), "]");
    }
}
