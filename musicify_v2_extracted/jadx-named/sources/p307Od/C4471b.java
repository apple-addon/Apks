package p307Od;

import p163Hd.AbstractC1953p;
import p163Hd.AbstractC1958u;

/* JADX INFO: renamed from: Od.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4471b extends AbstractC4475f {

    /* JADX INFO: renamed from: a */
    public final long f15205a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1958u f15206b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1953p f15207c;

    public C4471b(long j10, AbstractC1958u abstractC1958u, AbstractC1953p abstractC1953p) {
        this.f15205a = j10;
        if (abstractC1958u == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f15206b = abstractC1958u;
        if (abstractC1953p == null) {
            throw new NullPointerException("Null event");
        }
        this.f15207c = abstractC1953p;
    }

    @Override // p307Od.AbstractC4475f
    /* JADX INFO: renamed from: a */
    public final AbstractC1953p mo6801a() {
        return this.f15207c;
    }

    @Override // p307Od.AbstractC4475f
    /* JADX INFO: renamed from: b */
    public final long mo6802b() {
        return this.f15205a;
    }

    @Override // p307Od.AbstractC4475f
    /* JADX INFO: renamed from: c */
    public final AbstractC1958u mo6803c() {
        return this.f15206b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC4475f)) {
            return false;
        }
        AbstractC4475f abstractC4475f = (AbstractC4475f) obj;
        return this.f15205a == abstractC4475f.mo6802b() && this.f15206b.equals(abstractC4475f.mo6803c()) && this.f15207c.equals(abstractC4475f.mo6801a());
    }

    public final int hashCode() {
        long j10 = this.f15205a;
        return this.f15207c.hashCode() ^ ((((((int) ((j10 >>> 32) ^ j10)) ^ 1000003) * 1000003) ^ this.f15206b.hashCode()) * 1000003);
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f15205a + ", transportContext=" + this.f15206b + ", event=" + this.f15207c + "}";
    }
}
