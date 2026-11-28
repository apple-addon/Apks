package Ie;

import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f7621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f7622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f7623e;

    public e(f fVar, int i10, int i11) {
        Objects.requireNonNull(fVar);
        this.f7623e = fVar;
        this.f7621c = i10;
        this.f7622d = i11;
    }

    @Override // Ie.b
    public final Object[] d() {
        return this.f7623e.d();
    }

    @Override // Ie.b
    public final int e() {
        return this.f7623e.e() + this.f7621c;
    }

    @Override // Ie.b
    public final int f() {
        return this.f7623e.e() + this.f7621c + this.f7622d;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        l.a(i10, this.f7622d);
        return this.f7623e.get(i10 + this.f7621c);
    }

    @Override // Ie.f, java.util.List
    /* JADX INFO: renamed from: q */
    public final f subList(int i10, int i11) {
        l.b(i10, i11, this.f7622d);
        int i12 = this.f7621c;
        return this.f7623e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7622d;
    }
}
