package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B extends D {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f53939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f53940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D f53941e;

    public B(D d10, int i10, int i11) {
        Objects.requireNonNull(d10);
        this.f53941e = d10;
        this.f53939c = i10;
        this.f53940d = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final int e() {
        return this.f53941e.f() + this.f53939c + this.f53940d;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final int f() {
        return this.f53941e.f() + this.f53939c;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        r.a(i10, this.f53940d);
        return this.f53941e.get(i10 + this.f53939c);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final boolean q() {
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final Object[] r() {
        return this.f53941e.r();
    }

    @Override // com.google.android.gms.internal.play_billing.D, java.util.List
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final D subList(int i10, int i11) {
        r.c(i10, i11, this.f53940d);
        int i12 = this.f53939c;
        return this.f53941e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f53940d;
    }
}
