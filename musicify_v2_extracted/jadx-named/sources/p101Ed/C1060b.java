package p101Ed;

/* JADX INFO: renamed from: Ed.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1060b extends AbstractC1064f {

    /* JADX INFO: renamed from: a */
    public final Integer f3370a;

    public C1060b(Integer num) {
        this.f3370a = num;
    }

    @Override // p101Ed.AbstractC1064f
    /* JADX INFO: renamed from: a */
    public final Integer mo1787a() {
        return this.f3370a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1064f)) {
            return false;
        }
        AbstractC1064f abstractC1064f = (AbstractC1064f) obj;
        Integer num = this.f3370a;
        if (num == null) {
            return abstractC1064f.mo1787a() == null;
        }
        return num.equals(abstractC1064f.mo1787a());
    }

    public final int hashCode() {
        Integer num = this.f3370a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ProductData{productId=" + this.f3370a + "}";
    }
}
