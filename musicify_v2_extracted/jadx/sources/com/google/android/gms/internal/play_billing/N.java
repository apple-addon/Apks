package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N extends D {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f53977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f53978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f53979e;

    public N(Object[] objArr, int i10, int i11) {
        this.f53977c = objArr;
        this.f53978d = i10;
        this.f53979e = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        r.a(i10, this.f53979e);
        Object obj = this.f53977c[i10 + i10 + this.f53978d];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final boolean q() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f53979e;
    }
}
