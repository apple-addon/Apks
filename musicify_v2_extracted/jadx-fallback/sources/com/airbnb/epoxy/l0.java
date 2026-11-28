package com.airbnb.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends androidx.recyclerview.widget.RecyclerView.t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.util.SparseArray<java.util.Queue<androidx.recyclerview.widget.RecyclerView.D>> f37501d;

    public l0() {
            r1 = this;
            r1.<init>()
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            r1.f37501d = r0
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public final void a() {
            r0 = this;
            android.util.SparseArray<java.util.Queue<androidx.recyclerview.widget.RecyclerView$D>> r0 = r0.f37501d
            r0.clear()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public final androidx.recyclerview.widget.RecyclerView.D b(int r1) {
            r0 = this;
            android.util.SparseArray<java.util.Queue<androidx.recyclerview.widget.RecyclerView$D>> r0 = r0.f37501d
            java.lang.Object r0 = r0.get(r1)
            java.util.Queue r0 = (java.util.Queue) r0
            if (r0 == 0) goto L11
            java.lang.Object r0 = r0.poll()
            androidx.recyclerview.widget.RecyclerView$D r0 = (androidx.recyclerview.widget.RecyclerView.D) r0
            return r0
        L11:
            r0 = 0
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public final void d(androidx.recyclerview.widget.RecyclerView.D r3) {
            r2 = this;
            java.lang.String r0 = "viewHolder"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r3.f33220f
            android.util.SparseArray<java.util.Queue<androidx.recyclerview.widget.RecyclerView$D>> r2 = r2.f37501d
            java.lang.Object r1 = r2.get(r0)
            java.util.Queue r1 = (java.util.Queue) r1
            if (r1 != 0) goto L19
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            r2.put(r0, r1)
        L19:
            r1.add(r3)
            return
    }
}
