package p903uj;

/* JADX INFO: renamed from: uj.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC23574e0 implements InterfaceC23572d0 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC23572d0)) {
            return false;
        }
        InterfaceC23572d0 interfaceC23572d0 = (InterfaceC23572d0) obj;
        return mo29882b() == interfaceC23572d0.mo29882b() && mo29883c() == interfaceC23572d0.mo29883c() && getType().equals(interfaceC23572d0.getType());
    }

    public final int hashCode() {
        int iHashCode = mo29883c().hashCode();
        if (C23590m0.m29955m(getType())) {
            return (iHashCode * 31) + 19;
        }
        return (iHashCode * 31) + (mo29882b() ? 17 : getType().hashCode());
    }

    public final String toString() {
        if (mo29882b()) {
            return "*";
        }
        if (mo29883c() == EnumC23596p0.INVARIANT) {
            return getType().toString();
        }
        return mo29883c() + " " + getType();
    }
}
