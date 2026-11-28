package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4505t1 extends com.google.android.gms.internal.cast.AbstractC4418i1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient java.lang.Object f53291d;

    public C4505t1(java.lang.Object r1) {
            r0 = this;
            r0.<init>()
            r0.f53291d = r1
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f53291d
            boolean r0 = r0.equals(r1)
            return r0
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4370c1
    public final int g(java.lang.Object[] r2) {
            r1 = this;
            r0 = 0
            java.lang.Object r1 = r1.f53291d
            r2[r0] = r1
            r1 = 1
            return r1
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4418i1, java.util.Collection, java.util.Set
    public final int hashCode() {
            r0 = this;
            java.lang.Object r0 = r0.f53291d
            int r0 = r0.hashCode()
            return r0
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4418i1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ java.util.Iterator iterator() {
            r1 = this;
            com.google.android.gms.internal.cast.k1 r0 = new com.google.android.gms.internal.cast.k1
            java.lang.Object r1 = r1.f53291d
            r0.<init>(r1)
            return r0
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4418i1
    public final com.google.android.gms.internal.cast.AbstractC4513u1 n() {
            r1 = this;
            com.google.android.gms.internal.cast.k1 r0 = new com.google.android.gms.internal.cast.k1
            java.lang.Object r1 = r1.f53291d
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // java.util.AbstractCollection
    public final java.lang.String toString() {
            r3 = this;
            java.lang.Object r3 = r3.f53291d
            java.lang.String r3 = r3.toString()
            java.lang.String r0 = java.lang.String.valueOf(r3)
            int r0 = r0.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r0 + 2
            r1.<init>(r0)
            java.lang.String r0 = "["
            java.lang.String r2 = "]"
            java.lang.String r3 = F9.k.c(r1, r0, r3, r2)
            return r3
    }
}
