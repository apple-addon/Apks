package com.apple.android.music.player.mediarouter.cast;

import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.queue.LookupType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import p020ai.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00152\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001c\u0010\rJ\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b!\u0010\"R\u001e\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010#¨\u0006$"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastItemsDataSource;", "LZ6/f;", "", "Lcom/apple/android/music/model/CollectionItemView;", "items", "<init>", "([Lcom/apple/android/music/model/CollectionItemView;)V", "clone", "()Lcom/apple/android/music/model/CollectionItemView;", "LZ6/f$a;", "observer", "", "addObserver", "(LZ6/f$a;)V", "", "index", "getItemAtIndex", "(I)Lcom/apple/android/music/model/CollectionItemView;", "", "isGroupedCollectionItemDataSource", "()Z", "", "getGroupedCollectionItemAtIndex", "(I)Ljava/util/List;", "getItemCount", "()I", "release", "()V", "removeObserver", "position", "removeItemAt", "(I)V", LookupType.ITEM, "getItemPosition", "(Lcom/apple/android/music/model/CollectionItemView;)I", "[Lcom/apple/android/music/model/CollectionItemView;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CastItemsDataSource implements Z6.f {
    public static final int $stable = 8;
    private final CollectionItemView[] items;

    public CastItemsDataSource(CollectionItemView[] collectionItemViewArr) {
        this.items = collectionItemViewArr;
    }

    @Override // Z6.f
    public List<CollectionItemView> getGroupedCollectionItemAtIndex(int index) {
        return new ArrayList();
    }

    @Override // Z6.f
    public CollectionItemView getItemAtIndex(int index) {
        CollectionItemView collectionItemView;
        CollectionItemView[] collectionItemViewArr = this.items;
        if (collectionItemViewArr == null || (collectionItemView = collectionItemViewArr[index]) == null) {
            throw new RuntimeException(F9.c.a(index, "Error invalid item at index: "));
        }
        return collectionItemView;
    }

    @Override // Z6.f
    public int getItemCount() {
        CollectionItemView[] collectionItemViewArr = this.items;
        if (collectionItemViewArr != null) {
            return collectionItemViewArr.length;
        }
        return -1;
    }

    @Override // Z6.f
    public int getItemPosition(CollectionItemView item) {
        return -1;
    }

    @Override // Z6.f
    public boolean isGroupedCollectionItemDataSource() {
        return false;
    }

    @Override // Z6.f
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public CollectionItemView m25clone() {
        throw new o("An operation is not implemented: Not yet implemented");
    }

    public void release() {
    }

    @Override // Z6.f
    public void addObserver(Z6.f.a observer) {
    }

    @Override // Z6.f
    public void removeItemAt(int position) {
    }

    @Override // Z6.f
    public void removeObserver(Z6.f.a observer) {
    }
}
