package com.google.android.gms.internal.cast;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4386e1 extends AbstractC4394f1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f53117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f53118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractC4394f1 f53119e;

    public C4386e1(AbstractC4394f1 abstractC4394f1, int i10, int i11) {
        Objects.requireNonNull(abstractC4394f1);
        this.f53119e = abstractC4394f1;
        this.f53117c = i10;
        this.f53118d = i11;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4370c1
    public final Object[] d() {
        return this.f53119e.d();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4370c1
    public final int e() {
        return this.f53119e.e() + this.f53117c;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4370c1
    public final int f() {
        return this.f53119e.e() + this.f53117c + this.f53118d;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        W0.b(i10, this.f53118d);
        return this.f53119e.get(i10 + this.f53117c);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4394f1, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final AbstractC4394f1 subList(int i10, int i11) {
        W0.d(i10, i11, this.f53118d);
        int i12 = this.f53117c;
        return this.f53119e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f53118d;
    }
}
