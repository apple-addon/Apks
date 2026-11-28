package com.airbnb.epoxy;

import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends RecyclerView.t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseArray<Queue<RecyclerView.D>> f37501d = new SparseArray<>();

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public final void a() {
        this.f37501d.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public final RecyclerView.D b(int i10) {
        Queue<RecyclerView.D> queue = this.f37501d.get(i10);
        if (queue != null) {
            return queue.poll();
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public final void d(RecyclerView.D viewHolder) {
        kotlin.jvm.internal.l.g(viewHolder, "viewHolder");
        int i10 = viewHolder.f33220f;
        SparseArray<Queue<RecyclerView.D>> sparseArray = this.f37501d;
        Queue<RecyclerView.D> linkedList = sparseArray.get(i10);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
            sparseArray.put(i10, linkedList);
        }
        linkedList.add(viewHolder);
    }
}
