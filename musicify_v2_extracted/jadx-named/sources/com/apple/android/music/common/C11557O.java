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
import p394Sh.AbstractC6206b;

/* JADX INFO: renamed from: com.apple.android.music.common.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11557O extends AbstractC6206b {

    /* JADX INFO: renamed from: c */
    public final ArtworkVariantType f41785c;

    /* JADX INFO: renamed from: d */
    public final CollectionItemView f41786d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f41787e;

    /* JADX INFO: renamed from: f */
    public final TreeMap f41788f;

    /* JADX INFO: renamed from: g */
    public int f41789g;

    /* JADX INFO: renamed from: h */
    public boolean f41790h;

    public C11557O(CollectionItemView collectionItemView, ArtworkVariantType artworkVariantType) {
        super(1);
        this.f41789g = 0;
        this.f41790h = false;
        collectionItemView.getId();
        collectionItemView.getTitle();
        this.f41786d = collectionItemView;
        this.f41785c = artworkVariantType;
        this.f41787e = new ArrayList();
        this.f41788f = new TreeMap();
    }

    @Override // p1003zk.InterfaceC25950b
    /* JADX INFO: renamed from: b */
    public final void mo3780b() {
        CollectionItemView collectionItemView = this.f41786d;
        collectionItemView.getId();
        collectionItemView.getTitle();
        dispose();
    }

    @Override // p1003zk.InterfaceC25950b
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final void mo3785c(C11510K c11510k) {
        TreeMap treeMap;
        String str;
        CollectionItemView collectionItemView = this.f41786d;
        collectionItemView.getId();
        collectionItemView.getTitle();
        ArrayList arrayList = this.f41787e;
        Iterator it = arrayList.iterator();
        int i10 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            treeMap = this.f41788f;
            if (!zHasNext) {
                break;
            }
            if (((C11510K) it.next()).f41673a == c11510k.f41673a && ((str = c11510k.f41676d) != null || !c11510k.f41678f)) {
                if (str != null) {
                    treeMap.put(Integer.valueOf(i10), c11510k.f41676d);
                } else {
                    this.f41789g++;
                }
            }
            i10++;
        }
        treeMap.size();
        arrayList.size();
        if (treeMap.size() + this.f41789g == arrayList.size()) {
            Objects.toString(treeMap);
            if (treeMap.size() == 1) {
                collectionItemView.setImageUrl((String) treeMap.get(0), c11510k.f41680h);
            } else if (treeMap.isEmpty()) {
                collectionItemView.setImageUrl("error url", c11510k.f41680h);
            } else {
                collectionItemView.setImageUrls((String[]) treeMap.values().toArray(new String[0]));
            }
            dispose();
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m15834h() {
        Object item = this.f41786d;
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
            return this.f41787e.isEmpty();
        }
        return false;
    }

    @Override // p1000zh.InterfaceC25929o
    public final void onError(Throwable th2) {
        CollectionItemView collectionItemView = this.f41786d;
        collectionItemView.getId();
        collectionItemView.getTitle();
        Objects.toString(th2);
        dispose();
    }
}
