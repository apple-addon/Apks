package p143Gd;

/* JADX INFO: renamed from: Gd.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1649h extends AbstractC1659r {

    /* JADX INFO: renamed from: a */
    public final Integer f5407a;

    public C1649h(Integer num) {
        this.f5407a = num;
    }

    @Override // p143Gd.AbstractC1659r
    /* JADX INFO: renamed from: a */
    public final Integer mo2772a() {
        return this.f5407a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1659r)) {
            return false;
        }
        AbstractC1659r abstractC1659r = (AbstractC1659r) obj;
        Integer num = this.f5407a;
        if (num == null) {
            return abstractC1659r.mo2772a() == null;
        }
        return num.equals(abstractC1659r.mo2772a());
    }

    public final int hashCode() {
        Integer num = this.f5407a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f5407a + "}";
    }
}
