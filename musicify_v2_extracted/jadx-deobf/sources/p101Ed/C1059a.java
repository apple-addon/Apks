package p101Ed;

/* JADX INFO: renamed from: Ed.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1059a<T> extends AbstractC1062d<T> {

    /* JADX INFO: renamed from: a */
    public final Integer f3366a;

    /* JADX INFO: renamed from: b */
    public final T f3367b;

    /* JADX INFO: renamed from: c */
    public final EnumC1063e f3368c;

    /* JADX INFO: renamed from: d */
    public final C1060b f3369d;

    /* JADX WARN: Multi-variable type inference failed */
    public C1059a(Integer num, Object obj, EnumC1063e enumC1063e, C1060b c1060b) {
        this.f3366a = num;
        if (obj == 0) {
            throw new NullPointerException("Null payload");
        }
        this.f3367b = obj;
        if (enumC1063e == null) {
            throw new NullPointerException("Null priority");
        }
        this.f3368c = enumC1063e;
        this.f3369d = c1060b;
    }

    @Override // p101Ed.AbstractC1062d
    /* JADX INFO: renamed from: a */
    public final Integer mo1783a() {
        return this.f3366a;
    }

    @Override // p101Ed.AbstractC1062d
    /* JADX INFO: renamed from: b */
    public final T mo1784b() {
        return this.f3367b;
    }

    @Override // p101Ed.AbstractC1062d
    /* JADX INFO: renamed from: c */
    public final EnumC1063e mo1785c() {
        return this.f3368c;
    }

    @Override // p101Ed.AbstractC1062d
    /* JADX INFO: renamed from: d */
    public final AbstractC1064f mo1786d() {
        return this.f3369d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1062d)) {
            return false;
        }
        AbstractC1062d abstractC1062d = (AbstractC1062d) obj;
        Integer num = this.f3366a;
        if (num == null) {
            if (abstractC1062d.mo1783a() != null) {
                return false;
            }
        } else if (!num.equals(abstractC1062d.mo1783a())) {
            return false;
        }
        if (!this.f3367b.equals(abstractC1062d.mo1784b()) || !this.f3368c.equals(abstractC1062d.mo1785c())) {
            return false;
        }
        C1060b c1060b = this.f3369d;
        if (c1060b == null) {
            return abstractC1062d.mo1786d() == null;
        }
        return c1060b.equals(abstractC1062d.mo1786d());
    }

    public final int hashCode() {
        Integer num = this.f3366a;
        int iHashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f3367b.hashCode()) * 1000003) ^ this.f3368c.hashCode()) * 1000003;
        C1060b c1060b = this.f3369d;
        return (iHashCode ^ (c1060b != null ? c1060b.hashCode() : 0)) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.f3366a + ", payload=" + this.f3367b + ", priority=" + this.f3368c + ", productData=" + this.f3369d + ", eventContext=null}";
    }
}
