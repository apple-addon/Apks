package com.airbnb.epoxy;

import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.airbnb.epoxy.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10433l0 extends RecyclerView.C9419t {

    /* JADX INFO: renamed from: d */
    public final SparseArray<Queue<RecyclerView.AbstractC9399D>> f38089d = new SparseArray<>();

    @Override // androidx.recyclerview.widget.RecyclerView.C9419t
    /* JADX INFO: renamed from: a */
    public final void mo13608a() {
        this.f38089d.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.C9419t
    /* JADX INFO: renamed from: b */
    public final RecyclerView.AbstractC9399D mo13609b(int i10) {
        Queue<RecyclerView.AbstractC9399D> queue = this.f38089d.get(i10);
        if (queue != null) {
            return queue.poll();
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.C9419t
    /* JADX INFO: renamed from: d */
    public final void mo13611d(RecyclerView.AbstractC9399D viewHolder) {
        C19981l.m26525g(viewHolder, "viewHolder");
        int i10 = viewHolder.f33723f;
        SparseArray<Queue<RecyclerView.AbstractC9399D>> sparseArray = this.f38089d;
        Queue<RecyclerView.AbstractC9399D> linkedList = sparseArray.get(i10);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
            sparseArray.put(i10, linkedList);
        }
        linkedList.add(viewHolder);
    }
}
