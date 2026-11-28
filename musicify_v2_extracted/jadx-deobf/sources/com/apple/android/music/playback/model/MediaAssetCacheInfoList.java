package com.apple.android.music.playback.model;

import com.apple.android.music.playback.util.PlayerConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.C19975f;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p819pi.InterfaceC21667c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0007\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0096\u0001J\u0019\u0010\u0006\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0002H\u0096\u0001J\u0017\u0010\f\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0096\u0001J\u001f\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0096\u0001J\t\u0010\u000f\u001a\u00020\tH\u0096\u0001J\u0011\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0096\u0003J\u0017\u0010\u0011\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0096\u0001J\u0011\u0010\u0012\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0096\u0003J\u0011\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0002H\u0096\u0001J\t\u0010\u0014\u001a\u00020\u0007H\u0096\u0001J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0096\u0003J\u0011\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0002H\u0096\u0001J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0096\u0001J\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u00192\u0006\u0010\n\u001a\u00020\u000bH\u0096\u0001J\u0011\u0010\u001a\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0096\u0001J\u0017\u0010\u001b\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0096\u0001J\u0011\u0010\u001c\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0096\u0001J\u0017\u0010\u001d\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0096\u0001J\u0019\u0010\u001e\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0002H\u0096\u0003J\u001f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000bH\u0096\u0001R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\t\u0010\"\u001a\u00020\u000bX\u0096\u0005¨\u0006#"}, m26487d2 = {"Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;", "", "Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;", "cacheInfoList", "<init>", "(Ljava/util/List;)V", "add", "", "element", "", "index", "", "addAll", "elements", "", "clear", "contains", "containsAll", "get", "indexOf", "isEmpty", "iterator", "", "lastIndexOf", "listIterator", "", "remove", "removeAll", "removeAt", "retainAll", "set", "subList", "fromIndex", "toIndex", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MediaAssetCacheInfoList implements List<MediaAssetCacheInfo>, InterfaceC21667c {
    private final List<MediaAssetCacheInfo> cacheInfoList;

    /* JADX WARN: Multi-variable type inference failed */
    public MediaAssetCacheInfoList() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // java.util.List
    public void add(int index, MediaAssetCacheInfo element) {
        C19981l.m26525g(element, "element");
        this.cacheInfoList.add(index, element);
    }

    @Override // java.util.List
    public boolean addAll(int index, Collection<? extends MediaAssetCacheInfo> elements) {
        C19981l.m26525g(elements, "elements");
        return this.cacheInfoList.addAll(index, elements);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.cacheInfoList.clear();
    }

    public boolean contains(MediaAssetCacheInfo element) {
        C19981l.m26525g(element, "element");
        return this.cacheInfoList.contains(element);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<? extends Object> elements) {
        C19981l.m26525g(elements, "elements");
        return this.cacheInfoList.containsAll(elements);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.List
    public MediaAssetCacheInfo get(int index) {
        return this.cacheInfoList.get(index);
    }

    public int getSize() {
        return this.cacheInfoList.size();
    }

    public int indexOf(MediaAssetCacheInfo element) {
        C19981l.m26525g(element, "element");
        return this.cacheInfoList.indexOf(element);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.cacheInfoList.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<MediaAssetCacheInfo> iterator() {
        return this.cacheInfoList.iterator();
    }

    public int lastIndexOf(MediaAssetCacheInfo element) {
        C19981l.m26525g(element, "element");
        return this.cacheInfoList.lastIndexOf(element);
    }

    @Override // java.util.List
    public ListIterator<MediaAssetCacheInfo> listIterator() {
        return this.cacheInfoList.listIterator();
    }

    public boolean remove(MediaAssetCacheInfo element) {
        C19981l.m26525g(element, "element");
        return this.cacheInfoList.remove(element);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<? extends Object> elements) {
        C19981l.m26525g(elements, "elements");
        return this.cacheInfoList.removeAll(elements);
    }

    public MediaAssetCacheInfo removeAt(int index) {
        return this.cacheInfoList.remove(index);
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<? extends Object> elements) {
        C19981l.m26525g(elements, "elements");
        return this.cacheInfoList.retainAll(elements);
    }

    @Override // java.util.List
    public MediaAssetCacheInfo set(int index, MediaAssetCacheInfo element) {
        C19981l.m26525g(element, "element");
        return this.cacheInfoList.set(index, element);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.List
    public List<MediaAssetCacheInfo> subList(int fromIndex, int toIndex) {
        return this.cacheInfoList.subList(fromIndex, toIndex);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return C19975f.m26517a(this);
    }

    public MediaAssetCacheInfoList(List<MediaAssetCacheInfo> cacheInfoList) {
        C19981l.m26525g(cacheInfoList, "cacheInfoList");
        this.cacheInfoList = cacheInfoList;
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(MediaAssetCacheInfo element) {
        C19981l.m26525g(element, "element");
        return this.cacheInfoList.add(element);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends MediaAssetCacheInfo> elements) {
        C19981l.m26525g(elements, "elements");
        return this.cacheInfoList.addAll(elements);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof MediaAssetCacheInfo) {
            return contains((MediaAssetCacheInfo) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof MediaAssetCacheInfo) {
            return indexOf((MediaAssetCacheInfo) obj);
        }
        return -1;
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof MediaAssetCacheInfo) {
            return lastIndexOf((MediaAssetCacheInfo) obj);
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator<MediaAssetCacheInfo> listIterator(int index) {
        return this.cacheInfoList.listIterator(index);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.List
    public final /* bridge */ MediaAssetCacheInfo remove(int i10) {
        return removeAt(i10);
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] array) {
        C19981l.m26525g(array, "array");
        return (T[]) C19975f.m26518b(this, array);
    }

    public /* synthetic */ MediaAssetCacheInfoList(List list, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? new ArrayList() : list);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof MediaAssetCacheInfo) {
            return remove((MediaAssetCacheInfo) obj);
        }
        return false;
    }
}
