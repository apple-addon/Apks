package com.apple.android.music.download;

import android.util.LruCache;
import com.apple.android.music.common.w0;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends w0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f43043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f43044d;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends w0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList f43045c;

        public a(ArrayList arrayList) {
            this.f43045c = arrayList;
            new LruCache(100);
        }

        @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
        public final int f(int i10) {
            return 1;
        }

        @Override // com.apple.android.music.common.w0, Z6.f
        public final CollectionItemView getItemAtIndex(int i10) {
            CollectionItemView collectionItemView = (CollectionItemView) this.f43045c.get(i10);
            if (collectionItemView != null && collectionItemView.getProgress() < 0.0f) {
                collectionItemView.setProgress(0.0f);
            }
            return collectionItemView;
        }

        @Override // com.apple.android.music.common.w0, Z6.f
        public final int getItemCount() {
            ArrayList arrayList = this.f43045c;
            if (arrayList != null) {
                return arrayList.size();
            }
            return 0;
        }

        public final synchronized int n(long j10) {
            Iterator it = this.f43045c.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (((H8.b) it.next()).f6179a == j10) {
                    it.remove();
                    e.this.f43043c.getClass();
                    return i10 + 1;
                }
                i10++;
            }
            return -1;
        }

        @Override // com.apple.android.music.common.w0, Z6.f
        public final void removeItemAt(int i10) {
            ArrayList arrayList = this.f43045c;
            if (arrayList == null || i10 >= arrayList.size()) {
                return;
            }
            this.f43045c.remove(i10);
        }

        @Override // com.apple.android.music.common.w0, com.apple.android.music.model.BaseCollectionItemView
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public final CollectionItemView mo18clone() {
            a aVar = (a) super.mo18clone();
            if (this.f43045c != null) {
                aVar.f43045c = new ArrayList(this.f43045c);
                return aVar;
            }
            aVar.f43045c = new ArrayList();
            return aVar;
        }
    }

    public e() {
        throw null;
    }

    @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
    public final int f(int i10) {
        this.f43043c.getClass();
        if (i10 < 1) {
            this.f43043c.getClass();
            return 2;
        }
        a aVar = this.f43044d;
        this.f43043c.getClass();
        aVar.getClass();
        return 1;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final CollectionItemView getItemAtIndex(int i10) {
        this.f43043c.getClass();
        if (i10 < 1) {
            return this.f43043c.f43042d;
        }
        a aVar = this.f43044d;
        this.f43043c.getClass();
        CollectionItemView itemAtIndex = aVar.getItemAtIndex(i10 - 1);
        itemAtIndex.setInLibrary(true);
        return itemAtIndex;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
        this.f43043c.getClass();
        return this.f43044d.getItemCount() + 1;
    }

    public final synchronized BaseContentItem n(int i10, long j10) {
        try {
            this.f43043c.getClass();
            int i11 = i10 - 1;
            BaseContentItem baseContentItem = null;
            if (i11 < 0 || i11 >= this.f43044d.getItemCount()) {
                new Throwable().fillInStackTrace();
                return null;
            }
            BaseContentItem baseContentItem2 = (BaseContentItem) this.f43044d.getItemAtIndex(i11);
            if (baseContentItem2.getPersistentId() == j10) {
                this.f43044d.removeItemAt(i11);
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

    @Override // com.apple.android.music.common.w0, com.apple.android.music.model.BaseCollectionItemView
    /* JADX INFO: renamed from: clone */
    public final CollectionItemView mo18clone() {
        e eVar = (e) super.mo18clone();
        eVar.f43044d = (a) this.f43044d.mo18clone();
        eVar.f43043c = (d) this.f43043c.mo18clone();
        return eVar;
    }
}
