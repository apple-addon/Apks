package com.google.android.gms.internal.play_billing;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17339K extends AbstractC17311D {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17343L f55414c;

    public C17339K(C17343L c17343l) {
        Objects.requireNonNull(c17343l);
        this.f55414c = c17343l;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        C17343L c17343l = this.f55414c;
        C17487r.m22146a(i10, c17343l.f55417f);
        int i11 = i10 + i10;
        Object[] objArr = c17343l.f55416e;
        Object obj = objArr[i11];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i11 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: q */
    public final boolean mo21778q() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55414c.f55417f;
    }
}
