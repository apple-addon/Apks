package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import p067D1.C0748c;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17359P extends AbstractC17327H {

    /* JADX INFO: renamed from: j */
    public static final Object[] f55446j;

    /* JADX INFO: renamed from: k */
    public static final C17359P f55447k;

    /* JADX INFO: renamed from: d */
    public final transient Object[] f55448d;

    /* JADX INFO: renamed from: e */
    public final transient int f55449e;

    /* JADX INFO: renamed from: f */
    public final transient Object[] f55450f;

    /* JADX INFO: renamed from: g */
    public final transient int f55451g;

    /* JADX INFO: renamed from: h */
    public final transient int f55452h;

    static {
        Object[] objArr = new Object[0];
        f55446j = objArr;
        f55447k = new C17359P(0, 0, 0, objArr, objArr);
    }

    public C17359P(int i10, int i11, int i12, Object[] objArr, Object[] objArr2) {
        this.f55448d = objArr;
        this.f55449e = i10;
        this.f55450f = objArr2;
        this.f55451g = i11;
        this.f55452h = i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f55450f;
            if (objArr.length != 0) {
                int iM1384y = C0748c.m1384y(obj.hashCode());
                while (true) {
                    int i10 = iM1384y & this.f55451g;
                    Object obj2 = objArr[i10];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iM1384y = i10 + 1;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: d */
    public final int mo21803d(Object[] objArr) {
        Object[] objArr2 = this.f55448d;
        int i10 = this.f55452h;
        System.arraycopy(objArr2, 0, objArr, 0, i10);
        return i10;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: e */
    public final int mo21776e() {
        return this.f55452h;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: f */
    public final int mo21777f() {
        return 0;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17327H, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f55449e;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17327H, com.google.android.gms.internal.play_billing.AbstractC17520z, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return mo21804g().listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: n */
    public final AbstractC17370S iterator() {
        return mo21804g().listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: r */
    public final Object[] mo21779r() {
        return this.f55448d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f55452h;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17327H
    /* JADX INFO: renamed from: u */
    public final AbstractC17311D mo21822u() {
        return AbstractC17311D.m21800u(this.f55452h, this.f55448d);
    }
}
