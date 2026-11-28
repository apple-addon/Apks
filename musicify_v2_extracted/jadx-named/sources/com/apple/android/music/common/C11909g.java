package com.apple.android.music.common;

import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import p638f9.InterfaceC18430i;
import p922w2.C24287b;

/* JADX INFO: renamed from: com.apple.android.music.common.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C11909g extends C12174w0 implements InterfaceC18430i {

    /* JADX INFO: renamed from: c */
    public ArrayList f42813c;

    @Override // com.apple.android.music.common.C12174w0, com.apple.android.music.InterfaceC10579L1
    /* JADX INFO: renamed from: f */
    public final int mo7344f(int i10) {
        C24287b<C12174w0, Integer> c24287bM16051p = m16051p(i10);
        return c24287bM16051p.f82021a.mo7344f(c24287bM16051p.f82022b.intValue());
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final CollectionItemView getItemAtIndex(int i10) {
        C24287b<C12174w0, Integer> c24287bM16051p = m16051p(i10);
        C12174w0 c12174w0 = c24287bM16051p.f82021a;
        if (c12174w0 != null) {
            return c12174w0.getItemAtIndex(c24287bM16051p.f82022b.intValue());
        }
        return null;
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final int getItemCount() {
        ArrayList<C12174w0> arrayList = this.f42813c;
        int itemCount = 0;
        if (arrayList != null) {
            for (C12174w0 c12174w0 : arrayList) {
                if (c12174w0 != null && c12174w0.isEnabled()) {
                    itemCount = c12174w0.getItemCount() + itemCount;
                }
            }
        }
        return itemCount;
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final int getItemPosition(CollectionItemView collectionItemView) {
        for (int i10 = 0; i10 < getItemCount(); i10++) {
            if (collectionItemView == getItemAtIndex(i10)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.apple.android.music.common.C12174w0
    /* JADX INFO: renamed from: k */
    public final void mo16047k(int i10, CollectionItemView collectionItemView) {
        C24287b<C12174w0, Integer> c24287bM16051p = m16051p(i10);
        c24287bM16051p.f82021a.mo16047k(c24287bM16051p.f82022b.intValue(), collectionItemView);
    }

    @Override // com.apple.android.music.common.C12174w0
    /* JADX INFO: renamed from: l */
    public final boolean mo16048l(int i10) {
        C24287b<C12174w0, Integer> c24287bM16051p = m16051p(i10);
        return c24287bM16051p.f82021a.mo16048l(c24287bM16051p.f82022b.intValue());
    }

    @Override // p638f9.InterfaceC18430i
    public final boolean moveItemToIdx(int i10, int i11) {
        if (!mo16048l(i11) || !mo16048l(i10)) {
            return false;
        }
        C24287b<C12174w0, Integer> c24287bM16051p = m16051p(i10);
        C24287b<C12174w0, Integer> c24287bM16051p2 = m16051p(i11);
        C12174w0 c12174w0 = c24287bM16051p.f82021a;
        Integer num = c24287bM16051p.f82022b;
        CollectionItemView itemAtIndex = c12174w0.getItemAtIndex(num.intValue());
        c12174w0.removeItemAt(num.intValue());
        c24287bM16051p2.f82021a.mo16047k(c24287bM16051p2.f82022b.intValue(), itemAtIndex);
        return true;
    }

    /* JADX INFO: renamed from: n */
    public final C12174w0 m16049n(int i10) {
        if (i10 < 0 || i10 >= this.f42813c.size()) {
            return null;
        }
        return (C12174w0) this.f42813c.get(i10);
    }

    /* JADX INFO: renamed from: o */
    public final int m16050o(C12174w0 c12174w0) {
        if (this.f42813c.contains(c12174w0)) {
            return this.f42813c.indexOf(c12174w0);
        }
        return -1;
    }

    /* JADX INFO: renamed from: p */
    public final C24287b<C12174w0, Integer> m16051p(int i10) {
        C12174w0 c12174w0 = null;
        int itemCount = 0;
        for (int i11 = 0; i11 < this.f42813c.size(); i11++) {
            if (this.f42813c.get(i11) != null && ((C12174w0) this.f42813c.get(i11)).isEnabled()) {
                c12174w0 = (C12174w0) this.f42813c.get(i11);
                if (i10 < c12174w0.getItemCount() + itemCount) {
                    break;
                }
                itemCount = c12174w0.getItemCount() + itemCount;
            }
        }
        return new C24287b<>(c12174w0, Integer.valueOf(i10 - itemCount));
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final void removeItemAt(int i10) {
        C24287b<C12174w0, Integer> c24287bM16051p = m16051p(i10);
        c24287bM16051p.f82021a.removeItemAt(c24287bM16051p.f82022b.intValue());
    }

    @Override // com.apple.android.music.common.C12174w0, com.apple.android.music.model.BaseCollectionItemView
    /* JADX INFO: renamed from: clone */
    public CollectionItemView mo32323clone() {
        CollectionItemView collectionItemViewMo32323clone = super.mo32323clone();
        if (collectionItemViewMo32323clone instanceof C11909g) {
            C11909g c11909g = (C11909g) collectionItemViewMo32323clone;
            ArrayList arrayList = new ArrayList();
            for (C12174w0 c12174w0 : c11909g.f42813c) {
                if (c12174w0 == null) {
                    arrayList.add(null);
                } else {
                    arrayList.add((C12174w0) c12174w0.mo32323clone());
                }
            }
            c11909g.f42813c = arrayList;
        }
        return collectionItemViewMo32323clone;
    }
}
