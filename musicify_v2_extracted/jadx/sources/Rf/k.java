package Rf;

import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f18277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f18278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f18279e;

    public k(l lVar, int i10, int i11) {
        Objects.requireNonNull(lVar);
        this.f18279e = lVar;
        this.f18277c = i10;
        this.f18278d = i11;
    }

    @Override // Rf.i
    public final int e() {
        return this.f18279e.f() + this.f18277c + this.f18278d;
    }

    @Override // Rf.i
    public final int f() {
        return this.f18279e.f() + this.f18277c;
    }

    @Override // Rf.i
    public final Object[] g() {
        return this.f18279e.g();
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C2021g.a(i10, this.f18278d);
        return this.f18279e.get(i10 + this.f18277c);
    }

    @Override // Rf.l, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final l subList(int i10, int i11) {
        C2021g.b(i10, i11, this.f18278d);
        int i12 = this.f18277c;
        return this.f18279e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18278d;
    }
}
