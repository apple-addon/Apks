package com.apple.android.music.download;

import android.util.LruCache;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.Iterator;
import p159H8.C1909b;

/* JADX INFO: renamed from: com.apple.android.music.download.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12359e extends C12174w0 {

    /* JADX INFO: renamed from: c */
    public C12358d f44254c;

    /* JADX INFO: renamed from: d */
    public a f44255d;

    /* JADX INFO: renamed from: com.apple.android.music.download.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C12174w0 {

        /* JADX INFO: renamed from: c */
        public ArrayList f44256c;

        public a(ArrayList arrayList) {
            this.f44256c = arrayList;
            new LruCache(100);
        }

        @Override // com.apple.android.music.common.C12174w0, com.apple.android.music.InterfaceC10579L1
        /* JADX INFO: renamed from: f */
        public final int mo7344f(int i10) {
            return 1;
        }

        @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
        public final CollectionItemView getItemAtIndex(int i10) {
            CollectionItemView collectionItemView = (CollectionItemView) this.f44256c.get(i10);
            if (collectionItemView != null && collectionItemView.getProgress() < 0.0f) {
                collectionItemView.setProgress(0.0f);
            }
            return collectionItemView;
        }

        @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
        public final int getItemCount() {
            ArrayList arrayList = this.f44256c;
            if (arrayList != null) {
                return arrayList.size();
            }
            return 0;
        }

        /* JADX INFO: renamed from: n */
        public final synchronized int m16327n(long j10) {
            Iterator it = this.f44256c.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (((C1909b) it.next()).f6232a == j10) {
                    it.remove();
                    C12359e.this.f44254c.getClass();
                    return i10 + 1;
                }
                i10++;
            }
            return -1;
        }

        @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
        public final void removeItemAt(int i10) {
            ArrayList arrayList = this.f44256c;
            if (arrayList == null || i10 >= arrayList.size()) {
                return;
            }
            this.f44256c.remove(i10);
        }

        @Override // com.apple.android.music.common.C12174w0, com.apple.android.music.model.BaseCollectionItemView
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public final CollectionItemView mo32323clone() {
            a aVar = (a) super.mo32323clone();
            if (this.f44256c != null) {
                aVar.f44256c = new ArrayList(this.f44256c);
                return aVar;
            }
            aVar.f44256c = new ArrayList();
            return aVar;
        }
    }

    public C12359e() {
        throw null;
    }

    @Override // com.apple.android.music.common.C12174w0, com.apple.android.music.InterfaceC10579L1
    /* JADX INFO: renamed from: f */
    public final int mo7344f(int i10) {
        this.f44254c.getClass();
        if (i10 < 1) {
            this.f44254c.getClass();
            return 2;
        }
        a aVar = this.f44255d;
        this.f44254c.getClass();
        aVar.getClass();
        return 1;
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final CollectionItemView getItemAtIndex(int i10) {
        this.f44254c.getClass();
        if (i10 < 1) {
            return this.f44254c.f44253d;
        }
        a aVar = this.f44255d;
        this.f44254c.getClass();
        CollectionItemView itemAtIndex = aVar.getItemAtIndex(i10 - 1);
        itemAtIndex.setInLibrary(true);
        return itemAtIndex;
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final int getItemCount() {
        this.f44254c.getClass();
        return this.f44255d.getItemCount() + 1;
    }

    /* JADX INFO: renamed from: n */
    public final synchronized BaseContentItem m16326n(int i10, long j10) {
        try {
            this.f44254c.getClass();
            int i11 = i10 - 1;
            BaseContentItem baseContentItem = null;
            if (i11 < 0 || i11 >= this.f44255d.getItemCount()) {
                new Throwable().fillInStackTrace();
                return null;
            }
            BaseContentItem baseContentItem2 = (BaseContentItem) this.f44255d.getItemAtIndex(i11);
            if (baseContentItem2.getPersistentId() == j10) {
                this.f44255d.removeItemAt(i11);
                baseContentItem = baseContentItem2;
            } else {
                baseContentItem2.getPersistentId();
                new Throwable().fillInStackTrace();
            }
            return baseContentItem;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.apple.android.music.common.C12174w0, com.apple.android.music.model.BaseCollectionItemView
    /* JADX INFO: renamed from: clone */
    public final CollectionItemView mo32323clone() {
        C12359e c12359e = (C12359e) super.mo32323clone();
        c12359e.f44255d = (a) this.f44255d.mo32323clone();
        c12359e.f44254c = (C12358d) this.f44254c.mo32323clone();
        return c12359e;
    }
}
