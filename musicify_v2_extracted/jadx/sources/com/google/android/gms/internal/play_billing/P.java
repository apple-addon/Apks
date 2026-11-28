package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P extends H {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object[] f54001j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final P f54002k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f54003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f54004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient Object[] f54005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f54006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient int f54007h;

    static {
        Object[] objArr = new Object[0];
        f54001j = objArr;
        f54002k = new P(0, 0, 0, objArr, objArr);
    }

    public P(int i10, int i11, int i12, Object[] objArr, Object[] objArr2) {
        this.f54003d = objArr;
        this.f54004e = i10;
        this.f54005f = objArr2;
        this.f54006g = i11;
        this.f54007h = i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f54005f;
            if (objArr.length != 0) {
                int iY = D1.c.y(obj.hashCode());
                while (true) {
                    int i10 = iY & this.f54006g;
                    Object obj2 = objArr[i10];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iY = i10 + 1;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final int d(Object[] objArr) {
        Object[] objArr2 = this.f54003d;
        int i10 = this.f54007h;
        System.arraycopy(objArr2, 0, objArr, 0, i10);
        return i10;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final int e() {
        return this.f54007h;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final int f() {
        return 0;
    }

    @Override // com.google.android.gms.internal.play_billing.H, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f54004e;
    }

    @Override // com.google.android.gms.internal.play_billing.H, com.google.android.gms.internal.play_billing.AbstractC4839z, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return g().listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    /* JADX INFO: renamed from: n */
    public final S iterator() {
        return g().listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final Object[] r() {
        return this.f54003d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f54007h;
    }

    @Override // com.google.android.gms.internal.play_billing.H
    public final D u() {
        return D.u(this.f54007h, this.f54003d);
    }
}
