package com.airbnb.epoxy;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: com.airbnb.epoxy.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10452s0 implements Iterator<View>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public int f38126a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewGroup f38127b;

    public C10452s0(ViewGroup viewGroup) {
        this.f38127b = viewGroup;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f38126a < this.f38127b.getChildCount();
    }

    @Override // java.util.Iterator
    public final View next() {
        int i10 = this.f38126a;
        this.f38126a = i10 + 1;
        View childAt = this.f38127b.getChildAt(i10);
        if (childAt != null) {
            return childAt;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i10 = this.f38126a - 1;
        this.f38126a = i10;
        this.f38127b.removeViewAt(i10);
    }
}
