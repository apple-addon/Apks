package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17303B extends AbstractC17311D {

    /* JADX INFO: renamed from: c */
    public final transient int f55384c;

    /* JADX INFO: renamed from: d */
    public final transient int f55385d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC17311D f55386e;

    public C17303B(AbstractC17311D abstractC17311D, int i10, int i11) {
        Objects.requireNonNull(abstractC17311D);
        this.f55386e = abstractC17311D;
        this.f55384c = i10;
        this.f55385d = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: e */
    public final int mo21776e() {
        return this.f55386e.mo21777f() + this.f55384c + this.f55385d;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: f */
    public final int mo21777f() {
        return this.f55386e.mo21777f() + this.f55384c;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C17487r.m22146a(i10, this.f55385d);
        return this.f55386e.get(i10 + this.f55384c);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: q */
    public final boolean mo21778q() {
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: r */
    public final Object[] mo21779r() {
        return this.f55386e.mo21779r();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17311D, java.util.List
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final AbstractC17311D subList(int i10, int i11) {
        C17487r.m22148c(i10, i11, this.f55385d);
        int i12 = this.f55384c;
        return this.f55386e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55385d;
    }
}
