package com.apple.android.music.common;

import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.apple.android.music.common.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C3466g extends w0 implements p120f9.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f41620c;

    @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
    public final int f(int i10) {
        p448w2.b<w0, Integer> bVarP = p(i10);
        return bVarP.f80194a.f(bVarP.f80195b.intValue());
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final CollectionItemView getItemAtIndex(int i10) {
        p448w2.b<w0, Integer> bVarP = p(i10);
        w0 w0Var = bVarP.f80194a;
        if (w0Var != null) {
            return w0Var.getItemAtIndex(bVarP.f80195b.intValue());
        }
        return null;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
        ArrayList<w0> arrayList = this.f41620c;
        int itemCount = 0;
        if (arrayList != null) {
            for (w0 w0Var : arrayList) {
                if (w0Var != null && w0Var.isEnabled()) {
                    itemCount = w0Var.getItemCount() + itemCount;
                }
            }
        }
        return itemCount;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemPosition(CollectionItemView collectionItemView) {
        for (int i10 = 0; i10 < getItemCount(); i10++) {
            if (collectionItemView == getItemAtIndex(i10)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.apple.android.music.common.w0
    public final void k(int i10, CollectionItemView collectionItemView) {
        p448w2.b<w0, Integer> bVarP = p(i10);
        bVarP.f80194a.k(bVarP.f80195b.intValue(), collectionItemView);
    }

    @Override // com.apple.android.music.common.w0
    public final boolean l(int i10) {
        p448w2.b<w0, Integer> bVarP = p(i10);
        return bVarP.f80194a.l(bVarP.f80195b.intValue());
    }

    @Override // p120f9.i
    public final boolean moveItemToIdx(int i10, int i11) {
        if (!l(i11) || !l(i10)) {
            return false;
        }
        p448w2.b<w0, Integer> bVarP = p(i10);
        p448w2.b<w0, Integer> bVarP2 = p(i11);
        w0 w0Var = bVarP.f80194a;
        Integer num = bVarP.f80195b;
        CollectionItemView itemAtIndex = w0Var.getItemAtIndex(num.intValue());
        w0Var.removeItemAt(num.intValue());
        bVarP2.f80194a.k(bVarP2.f80195b.intValue(), itemAtIndex);
        return true;
    }

    public final w0 n(int i10) {
        if (i10 < 0 || i10 >= this.f41620c.size()) {
            return null;
        }
        return (w0) this.f41620c.get(i10);
    }

    public final int o(w0 w0Var) {
        if (this.f41620c.contains(w0Var)) {
            return this.f41620c.indexOf(w0Var);
        }
        return -1;
    }

    public final p448w2.b<w0, Integer> p(int i10) {
        w0 w0Var = null;
        int itemCount = 0;
        for (int i11 = 0; i11 < this.f41620c.size(); i11++) {
            if (this.f41620c.get(i11) != null && ((w0) this.f41620c.get(i11)).isEnabled()) {
                w0Var = (w0) this.f41620c.get(i11);
                if (i10 < w0Var.getItemCount() + itemCount) {
                    break;
                }
                itemCount = w0Var.getItemCount() + itemCount;
            }
        }
        return new p448w2.b<>(w0Var, Integer.valueOf(i10 - itemCount));
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final void removeItemAt(int i10) {
        p448w2.b<w0, Integer> bVarP = p(i10);
        bVarP.f80194a.removeItemAt(bVarP.f80195b.intValue());
    }

    @Override // com.apple.android.music.common.w0, com.apple.android.music.model.BaseCollectionItemView
    /* JADX INFO: renamed from: clone */
    public CollectionItemView mo18clone() {
        CollectionItemView collectionItemViewMo18clone = super.mo18clone();
        if (collectionItemViewMo18clone instanceof C3466g) {
            C3466g c3466g = (C3466g) collectionItemViewMo18clone;
            ArrayList arrayList = new ArrayList();
            for (w0 w0Var : c3466g.f41620c) {
                if (w0Var == null) {
                    arrayList.add(null);
                } else {
                    arrayList.add((w0) w0Var.mo18clone());
                }
            }
            c3466g.f41620c = arrayList;
        }
        return collectionItemViewMo18clone;
    }
}
