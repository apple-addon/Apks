package p520Z2;

/* JADX INFO: renamed from: Z2.l1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8135l1 {

    /* JADX INFO: renamed from: a */
    public final EnumC8058E0 f28204a;

    /* JADX INFO: renamed from: b */
    public final EnumC8058E0 f28205b;

    public C8135l1(EnumC8058E0 enumC8058E0, EnumC8058E0 enumC8058E1) {
        this.f28204a = enumC8058E0;
        this.f28205b = enumC8058E1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8135l1)) {
            return false;
        }
        C8135l1 c8135l1 = (C8135l1) obj;
        return this.f28204a == c8135l1.f28204a && this.f28205b == c8135l1.f28205b;
    }

    public final int hashCode() {
        return this.f28205b.hashCode() + (this.f28204a.hashCode() * 31);
    }

    public final String toString() {
        return "SizeSelector(width=" + this.f28204a + ", height=" + this.f28205b + ')';
    }
}
