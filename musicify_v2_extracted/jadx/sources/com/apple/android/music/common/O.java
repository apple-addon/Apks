package com.apple.android.music.common;

import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.model.extensions.Delegator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.TreeMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O extends Sh.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArtworkVariantType f40599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CollectionItemView f40600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f40601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TreeMap f40602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f40603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f40604h;

    public O(CollectionItemView collectionItemView, ArtworkVariantType artworkVariantType) {
        super(1);
        this.f40603g = 0;
        this.f40604h = false;
        collectionItemView.getId();
        collectionItemView.getTitle();
        this.f40600d = collectionItemView;
        this.f40599c = artworkVariantType;
        this.f40601e = new ArrayList();
        this.f40602f = new TreeMap();
    }

    @Override // zk.b
    public final void b() {
        CollectionItemView collectionItemView = this.f40600d;
        collectionItemView.getId();
        collectionItemView.getTitle();
        dispose();
    }

    @Override // zk.b
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final void c(K k10) {
        TreeMap treeMap;
        String str;
        CollectionItemView collectionItemView = this.f40600d;
        collectionItemView.getId();
        collectionItemView.getTitle();
        ArrayList arrayList = this.f40601e;
        Iterator it = arrayList.iterator();
        int i10 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            treeMap = this.f40602f;
            if (!zHasNext) {
                break;
            }
            if (((K) it.next()).f40487a == k10.f40487a && ((str = k10.f40490d) != null || !k10.f40492f)) {
                if (str != null) {
                    treeMap.put(Integer.valueOf(i10), k10.f40490d);
                } else {
                    this.f40603g++;
                }
            }
            i10++;
        }
        treeMap.size();
        arrayList.size();
        if (treeMap.size() + this.f40603g == arrayList.size()) {
            Objects.toString(treeMap);
            if (treeMap.size() == 1) {
                collectionItemView.setImageUrl((String) treeMap.get(0), k10.f40494h);
            } else if (treeMap.isEmpty()) {
                collectionItemView.setImageUrl("error url", k10.f40494h);
            } else {
                collectionItemView.setImageUrls((String[]) treeMap.values().toArray(new String[0]));
            }
            dispose();
        }
    }

    public final boolean h() {
        Object item = this.f40600d;
        if (item instanceof Delegator) {
            item = ((Delegator) item).getItem();
        }
        if (item instanceof PlaylistCollectionItem) {
            PlaylistCollectionItem playlistCollectionItem = (PlaylistCollectionItem) item;
            if (playlistCollectionItem.isOwner() && playlistCollectionItem.isHasCloudArtwork()) {
                return false;
            }
        }
        if (!(item instanceof AlbumCollectionItem) || ((AlbumCollectionItem) item).getRepresentativeItemPersistentID() == 0) {
            return this.f40601e.isEmpty();
        }
        return false;
    }

    @Override // p522zh.o
    public final void onError(Throwable th2) {
        CollectionItemView collectionItemView = this.f40600d;
        collectionItemView.getId();
        collectionItemView.getTitle();
        Objects.toString(th2);
        dispose();
    }
}
