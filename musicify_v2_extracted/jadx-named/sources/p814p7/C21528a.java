package p814p7;

import ai.C8538o;
import android.os.Bundle;
import bi.C10085x;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p118F9.C1357c;
import p524Z6.InterfaceC8239f;

/* JADX INFO: renamed from: p7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21528a implements InterfaceC8239f {

    /* JADX INFO: renamed from: a */
    public final MediaEntity[] f69802a;

    /* JADX INFO: renamed from: b */
    public final Bundle f69803b;

    /* JADX INFO: renamed from: c */
    public final MediaEntity f69804c;

    /* JADX INFO: renamed from: d */
    public final CollectionItemView[] f69805d;

    public C21528a(MediaEntity[] mediaEntityArr, Bundle bundle, MediaEntity mediaEntity) {
        this.f69802a = mediaEntityArr;
        this.f69803b = bundle;
        this.f69804c = mediaEntity;
        this.f69805d = new CollectionItemView[mediaEntityArr != null ? mediaEntityArr.length : 0];
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m32875clone() {
        mo32323clone();
        throw null;
    }

    @Override // p524Z6.InterfaceC8239f
    public final List<CollectionItemView> getGroupedCollectionItemAtIndex(int i10) {
        return C10085x.f36819a;
    }

    @Override // p524Z6.InterfaceC8239f
    public final CollectionItemView getItemAtIndex(int i10) {
        MediaEntity mediaEntity;
        CollectionItemView[] collectionItemViewArr = this.f69805d;
        CollectionItemView collectionItemView = collectionItemViewArr[i10];
        if (collectionItemView != null) {
            return collectionItemView;
        }
        MediaEntity[] mediaEntityArr = this.f69802a;
        CollectionItemView collectionItemView2 = (mediaEntityArr == null || (mediaEntity = mediaEntityArr[i10]) == null) ? null : mediaEntity.toCollectionItemView(this.f69803b);
        collectionItemViewArr[i10] = collectionItemView2;
        if (collectionItemView2 != null) {
            return collectionItemView2;
        }
        throw new RuntimeException(C1357c.m2282a(i10, "Error invalid item at index: "));
    }

    @Override // p524Z6.InterfaceC8239f
    public final int getItemCount() {
        MediaEntity[] mediaEntityArr = this.f69802a;
        if (mediaEntityArr != null) {
            return mediaEntityArr.length;
        }
        return 0;
    }

    @Override // p524Z6.InterfaceC8239f
    public final int getItemPosition(CollectionItemView collectionItemView) {
        MediaEntity[] mediaEntityArr = this.f69802a;
        if (mediaEntityArr != null) {
            int length = mediaEntityArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (C19981l.m26521c(mediaEntityArr[i10].getId(), collectionItemView != null ? collectionItemView.getId() : null)) {
                    return i10;
                }
            }
        }
        return -1;
    }

    @Override // p524Z6.InterfaceC8239f
    public final boolean isGroupedCollectionItemDataSource() {
        return false;
    }

    @Override // p524Z6.InterfaceC8239f
    /* JADX INFO: renamed from: clone */
    public final CollectionItemView mo32323clone() {
        throw new C8538o("An operation is not implemented: Not yet implemented");
    }

    @Override // p524Z6.InterfaceC8239f
    public final void addObserver(InterfaceC8239f.a aVar) {
    }

    @Override // p524Z6.InterfaceC8239f
    public final void removeItemAt(int i10) {
    }

    @Override // p524Z6.InterfaceC8239f
    public final void removeObserver(InterfaceC8239f.a aVar) {
    }
}
