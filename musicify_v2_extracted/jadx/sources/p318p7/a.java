package p318p7;

import F9.c;
import Z6.f;
import android.os.Bundle;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import java.util.List;
import kotlin.jvm.internal.l;
import p020ai.o;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaEntity[] f68115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f68116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MediaEntity f68117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CollectionItemView[] f68118d;

    public a(MediaEntity[] mediaEntityArr, Bundle bundle, MediaEntity mediaEntity) {
        this.f68115a = mediaEntityArr;
        this.f68116b = bundle;
        this.f68117c = mediaEntity;
        this.f68118d = new CollectionItemView[mediaEntityArr != null ? mediaEntityArr.length : 0];
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m573clone() {
        mo18clone();
        throw null;
    }

    @Override // Z6.f
    public final List<CollectionItemView> getGroupedCollectionItemAtIndex(int i10) {
        return x.f36258a;
    }

    @Override // Z6.f
    public final CollectionItemView getItemAtIndex(int i10) {
        MediaEntity mediaEntity;
        CollectionItemView[] collectionItemViewArr = this.f68118d;
        CollectionItemView collectionItemView = collectionItemViewArr[i10];
        if (collectionItemView != null) {
            return collectionItemView;
        }
        MediaEntity[] mediaEntityArr = this.f68115a;
        CollectionItemView collectionItemView2 = (mediaEntityArr == null || (mediaEntity = mediaEntityArr[i10]) == null) ? null : mediaEntity.toCollectionItemView(this.f68116b);
        collectionItemViewArr[i10] = collectionItemView2;
        if (collectionItemView2 != null) {
            return collectionItemView2;
        }
        throw new RuntimeException(c.a(i10, "Error invalid item at index: "));
    }

    @Override // Z6.f
    public final int getItemCount() {
        MediaEntity[] mediaEntityArr = this.f68115a;
        if (mediaEntityArr != null) {
            return mediaEntityArr.length;
        }
        return 0;
    }

    @Override // Z6.f
    public final int getItemPosition(CollectionItemView collectionItemView) {
        MediaEntity[] mediaEntityArr = this.f68115a;
        if (mediaEntityArr != null) {
            int length = mediaEntityArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (l.c(mediaEntityArr[i10].getId(), collectionItemView != null ? collectionItemView.getId() : null)) {
                    return i10;
                }
            }
        }
        return -1;
    }

    @Override // Z6.f
    public final boolean isGroupedCollectionItemDataSource() {
        return false;
    }

    @Override // Z6.f
    /* JADX INFO: renamed from: clone */
    public final CollectionItemView mo18clone() {
        throw new o("An operation is not implemented: Not yet implemented");
    }

    @Override // Z6.f
    public final void addObserver(f.a aVar) {
    }

    @Override // Z6.f
    public final void removeItemAt(int i10) {
    }

    @Override // Z6.f
    public final void removeObserver(f.a aVar) {
    }
}
