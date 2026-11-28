package p372Rf;

import java.util.Objects;

/* JADX INFO: renamed from: Rf.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5412k extends AbstractC5413l {

    /* JADX INFO: renamed from: c */
    public final transient int f18514c;

    /* JADX INFO: renamed from: d */
    public final transient int f18515d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC5413l f18516e;

    public C5412k(AbstractC5413l abstractC5413l, int i10, int i11) {
        Objects.requireNonNull(abstractC5413l);
        this.f18516e = abstractC5413l;
        this.f18514c = i10;
        this.f18515d = i11;
    }

    @Override // p372Rf.AbstractC5410i
    /* JADX INFO: renamed from: e */
    public final int mo8037e() {
        return this.f18516e.mo8038f() + this.f18514c + this.f18515d;
    }

    @Override // p372Rf.AbstractC5410i
    /* JADX INFO: renamed from: f */
    public final int mo8038f() {
        return this.f18516e.mo8038f() + this.f18514c;
    }

    @Override // p372Rf.AbstractC5410i
    /* JADX INFO: renamed from: g */
    public final Object[] mo8039g() {
        return this.f18516e.mo8039g();
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C5408g.m8031a(i10, this.f18515d);
        return this.f18516e.get(i10 + this.f18514c);
    }

    @Override // p372Rf.AbstractC5413l, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final AbstractC5413l subList(int i10, int i11) {
        C5408g.m8032b(i10, i11, this.f18515d);
        int i12 = this.f18514c;
        return this.f18516e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18515d;
    }
}
