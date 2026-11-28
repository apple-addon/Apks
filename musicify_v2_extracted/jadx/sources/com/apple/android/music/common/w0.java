package com.apple.android.music.common;

import com.apple.android.music.L1;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class w0 extends BaseCollectionItemView implements L1, Z6.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CollectionItemView f42690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f42691b;

    public w0() {
        this.f42691b = true;
    }

    public int f(int i10) {
        return 0;
    }

    public List<String> getContentIds() {
        throw new RuntimeException("Trying to use a pagination function but it hasn't been implemented for ".concat(getClass().getSimpleName()));
    }

    public List<CollectionItemView> getGroupedCollectionItemAtIndex(int i10) {
        return null;
    }

    public CollectionItemView getItemAtIndex(int i10) {
        return this.f42690a;
    }

    public int getItemCount() {
        return (!this.f42691b || this.f42690a == null) ? 0 : 1;
    }

    public int getItemPosition(CollectionItemView collectionItemView) {
        return -1;
    }

    public boolean isEnabled() {
        return this.f42691b;
    }

    @Override // Z6.f
    public boolean isGroupedCollectionItemDataSource() {
        return false;
    }

    public boolean l(int i10) {
        return this instanceof p120f9.a;
    }

    public void m(ArrayList arrayList, HashMap map) {
        throw new RuntimeException("Trying to use a pagination function but it hasn't been implemented for ".concat(getClass().getSimpleName()));
    }

    public void removeItem(int i10) {
        removeItemAt(i10);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView
    /* JADX INFO: renamed from: clone */
    public CollectionItemView mo18clone() {
        w0 w0Var = (w0) super.mo18clone();
        CollectionItemView collectionItemView = this.f42690a;
        if (collectionItemView instanceof BaseCollectionItemView) {
            w0Var.f42690a = ((BaseCollectionItemView) collectionItemView).mo18clone();
        }
        return w0Var;
    }

    public w0(BaseCollectionItemView baseCollectionItemView, boolean z10) {
        this.f42690a = baseCollectionItemView;
        this.f42691b = z10;
    }

    public void release() {
    }

    public void addObserver(Z6.f.a aVar) {
    }

    public void removeItemAt(int i10) {
    }

    public void removeObserver(Z6.f.a aVar) {
    }

    public void k(int i10, CollectionItemView collectionItemView) {
    }
}
