package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class L0 extends java.util.AbstractList implements com.google.android.gms.internal.play_billing.InterfaceC4821u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f53973a;

    public L0(boolean r1) {
            r0 = this;
            r0.<init>()
            r0.f53973a = r1
            return
    }

    public final void a() {
            r0 = this;
            boolean r0 = r0.f53973a
            if (r0 == 0) goto L5
            return
        L5:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int r1, java.util.Collection r2) {
            r0 = this;
            r0.a()
            boolean r0 = super.addAll(r1, r2)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(java.util.Collection r1) {
            r0 = this;
            r0.a()
            boolean r0 = super.addAll(r1)
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4821u1
    public final void b() {
            r1 = this;
            boolean r0 = r1.f53973a
            if (r0 == 0) goto L7
            r0 = 0
            r1.f53973a = r0
        L7:
            return
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4821u1
    public final boolean c() {
            r0 = this;
            boolean r0 = r0.f53973a
            return r0
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
            r0 = this;
            r0.a()
            super.clear()
            return
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof java.util.List
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            boolean r1 = r7 instanceof java.util.RandomAccess
            if (r1 != 0) goto L13
            boolean r6 = super.equals(r7)
            return r6
        L13:
            java.util.List r7 = (java.util.List) r7
            int r1 = r6.size()
            int r3 = r7.size()
            if (r1 != r3) goto L35
            r3 = r2
        L20:
            if (r3 >= r1) goto L34
            java.lang.Object r4 = r6.get(r3)
            java.lang.Object r5 = r7.get(r3)
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L31
            return r2
        L31:
            int r3 = r3 + 1
            goto L20
        L34:
            return r0
        L35:
            return r2
    }

    @Override // java.util.AbstractList, java.util.List
    public abstract java.lang.Object remove(int r1);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(java.lang.Object r2) {
            r1 = this;
            r1.a()
            int r2 = r1.indexOf(r2)
            r0 = -1
            if (r2 != r0) goto Lc
            r1 = 0
            return r1
        Lc:
            r1.remove(r2)
            r1 = 1
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(java.util.Collection r1) {
            r0 = this;
            r0.a()
            boolean r0 = super.removeAll(r1)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(java.util.Collection r1) {
            r0 = this;
            r0.a()
            boolean r0 = super.retainAll(r1)
            return r0
    }
}
