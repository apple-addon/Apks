package com.apple.android.music.common;

import com.apple.android.music.InterfaceC10579L1;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p524Z6.InterfaceC8239f;
import p638f9.C18422a;

/* JADX INFO: renamed from: com.apple.android.music.common.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C12174w0 extends BaseCollectionItemView implements InterfaceC10579L1, InterfaceC8239f {

    /* JADX INFO: renamed from: a */
    public CollectionItemView f43896a;

    /* JADX INFO: renamed from: b */
    public boolean f43897b;

    public C12174w0() {
        this.f43897b = true;
    }

    /* JADX INFO: renamed from: f */
    public int mo7344f(int i10) {
        return 0;
    }

    public List<String> getContentIds() {
        throw new RuntimeException("Trying to use a pagination function but it hasn't been implemented for ".concat(getClass().getSimpleName()));
    }

    public List<CollectionItemView> getGroupedCollectionItemAtIndex(int i10) {
        return null;
    }

    public CollectionItemView getItemAtIndex(int i10) {
        return this.f43896a;
    }

    public int getItemCount() {
        return (!this.f43897b || this.f43896a == null) ? 0 : 1;
    }

    public int getItemPosition(CollectionItemView collectionItemView) {
        return -1;
    }

    public boolean isEnabled() {
        return this.f43897b;
    }

    @Override // p524Z6.InterfaceC8239f
    public boolean isGroupedCollectionItemDataSource() {
        return false;
    }

    /* JADX INFO: renamed from: l */
    public boolean mo16048l(int i10) {
        return this instanceof C18422a;
    }

    /* JADX INFO: renamed from: m */
    public void mo8651m(ArrayList arrayList, HashMap map) {
        throw new RuntimeException("Trying to use a pagination function but it hasn't been implemented for ".concat(getClass().getSimpleName()));
    }

    public void removeItem(int i10) {
        removeItemAt(i10);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView
    /* JADX INFO: renamed from: clone */
    public CollectionItemView mo32323clone() {
        C12174w0 c12174w0 = (C12174w0) super.mo32323clone();
        CollectionItemView collectionItemView = this.f43896a;
        if (collectionItemView instanceof BaseCollectionItemView) {
            c12174w0.f43896a = ((BaseCollectionItemView) collectionItemView).mo32323clone();
        }
        return c12174w0;
    }

    public C12174w0(BaseCollectionItemView baseCollectionItemView, boolean z10) {
        this.f43896a = baseCollectionItemView;
        this.f43897b = z10;
    }

    public void release() {
    }

    public void addObserver(InterfaceC8239f.a aVar) {
    }

    public void removeItemAt(int i10) {
    }

    public void removeObserver(InterfaceC8239f.a aVar) {
    }

    /* JADX INFO: renamed from: k */
    public void mo16047k(int i10, CollectionItemView collectionItemView) {
    }
}
