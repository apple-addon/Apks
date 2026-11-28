package com.airbnb.epoxy;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s0 implements Iterator<View>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f37538b;

    public s0(ViewGroup viewGroup) {
        this.f37538b = viewGroup;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f37537a < this.f37538b.getChildCount();
    }

    @Override // java.util.Iterator
    public final View next() {
        int i10 = this.f37537a;
        this.f37537a = i10 + 1;
        View childAt = this.f37538b.getChildAt(i10);
        if (childAt != null) {
            return childAt;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i10 = this.f37537a - 1;
        this.f37537a = i10;
        this.f37538b.removeViewAt(i10);
    }
}
