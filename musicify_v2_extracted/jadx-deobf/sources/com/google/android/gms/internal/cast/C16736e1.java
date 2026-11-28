package com.google.android.gms.internal.cast;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.e1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16736e1 extends AbstractC16745f1 {

    /* JADX INFO: renamed from: c */
    public final transient int f54556c;

    /* JADX INFO: renamed from: d */
    public final transient int f54557d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC16745f1 f54558e;

    public C16736e1(AbstractC16745f1 abstractC16745f1, int i10, int i11) {
        Objects.requireNonNull(abstractC16745f1);
        this.f54558e = abstractC16745f1;
        this.f54556c = i10;
        this.f54557d = i11;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16718c1
    /* JADX INFO: renamed from: d */
    public final Object[] mo20498d() {
        return this.f54558e.mo20498d();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16718c1
    /* JADX INFO: renamed from: e */
    public final int mo20499e() {
        return this.f54558e.mo20499e() + this.f54556c;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16718c1
    /* JADX INFO: renamed from: f */
    public final int mo20500f() {
        return this.f54558e.mo20499e() + this.f54556c + this.f54557d;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C16667W0.m20463b(i10, this.f54557d);
        return this.f54558e.get(i10 + this.f54556c);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16745f1, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final AbstractC16745f1 subList(int i10, int i11) {
        C16667W0.m20465d(i10, i11, this.f54557d);
        int i12 = this.f54556c;
        return this.f54558e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f54557d;
    }
}
