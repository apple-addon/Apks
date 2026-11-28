package Je;

/* JADX INFO: renamed from: Je.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1514q extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f9362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f9363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f9364e;

    public C1514q(r rVar, int i10, int i11) {
        this.f9364e = rVar;
        this.f9362c = i10;
        this.f9363d = i11;
    }

    @Override // Je.AbstractC1511n
    public final int e() {
        return this.f9364e.f() + this.f9362c + this.f9363d;
    }

    @Override // Je.AbstractC1511n
    public final int f() {
        return this.f9364e.f() + this.f9362c;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C1507j.a(i10, this.f9363d);
        return this.f9364e.get(i10 + this.f9362c);
    }

    @Override // Je.AbstractC1511n
    public final Object[] n() {
        return this.f9364e.n();
    }

    @Override // Je.r, java.util.List
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final r subList(int i10, int i11) {
        C1507j.b(i10, i11, this.f9363d);
        int i12 = this.f9362c;
        return this.f9364e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9363d;
    }
}
