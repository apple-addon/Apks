package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import p118F9.C1357c;
import p118F9.C1364j;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17363Q extends AbstractC17327H {

    /* JADX INFO: renamed from: d */
    public final transient Object f55459d;

    public C17363Q(Object obj) {
        this.f55459d = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f55459d.equals(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: d */
    public final int mo21803d(Object[] objArr) {
        objArr[0] = this.f55459d;
        return 1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17327H, com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: g */
    public final AbstractC17311D mo21804g() {
        Object[] objArr = {this.f55459d};
        for (int i10 = 0; i10 < 1; i10++) {
            C17299A c17299a = AbstractC17311D.f55388b;
            if (objArr[i10] == null) {
                throw new NullPointerException(C1357c.m2282a(i10, "at index "));
            }
        }
        return AbstractC17311D.m21800u(1, objArr);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17327H, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f55459d.hashCode();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17327H, com.google.android.gms.internal.play_billing.AbstractC17520z, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return new C17331I(this.f55459d);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: n */
    public final AbstractC17370S iterator() {
        return new C17331I(this.f55459d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return C1364j.m2297c("[", this.f55459d.toString(), "]");
    }
}
