package p638f9;

import android.util.Pair;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p524Z6.InterfaceC8239f;

/* JADX INFO: renamed from: f9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18422a extends C12174w0 implements InterfaceC18430i {

    /* JADX INFO: renamed from: c */
    public final ArrayList f59552c;

    /* JADX INFO: renamed from: d */
    public ArrayList f59553d;

    public C18422a(List<CommonHeaderCollectionItem> list) {
        this.f59552c = new ArrayList(list);
    }

    @Override // com.apple.android.music.common.C12174w0, com.apple.android.music.InterfaceC10579L1
    /* JADX INFO: renamed from: f */
    public final int mo7344f(int i10) {
        return getItemAtIndex(i10).getContentType();
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final List<CollectionItemView> getGroupedCollectionItemAtIndex(int i10) {
        return null;
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final CollectionItemView getItemAtIndex(int i10) {
        return (CollectionItemView) this.f59552c.get(i10);
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final int getItemCount() {
        return this.f59552c.size();
    }

    @Override // com.apple.android.music.common.C12174w0
    public final boolean isEnabled() {
        return this.f43897b && this.f59552c.size() > 0;
    }

    @Override // com.apple.android.music.common.C12174w0
    /* JADX INFO: renamed from: k */
    public final void mo16047k(int i10, CollectionItemView collectionItemView) {
        if (collectionItemView instanceof CommonHeaderCollectionItem) {
            this.f59552c.add(i10, (CommonHeaderCollectionItem) collectionItemView);
        } else {
            Objects.toString(collectionItemView);
        }
    }

    @Override // p638f9.InterfaceC18430i
    public final boolean moveItemToIdx(int i10, int i11) {
        ArrayList arrayList = this.f59552c;
        arrayList.add(i11, (CommonHeaderCollectionItem) arrayList.remove(i10));
        return true;
    }

    /* JADX INFO: renamed from: n */
    public final ArrayList m24575n() {
        ArrayList arrayList = this.f59552c;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        this.f59553d = new ArrayList();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            arrayList2.add(new Pair(Integer.valueOf(((CommonHeaderCollectionItem) arrayList.get(i10)).getPosition()), Boolean.valueOf(((CommonHeaderCollectionItem) arrayList.get(i10)).isInLibrary())));
            if (((CommonHeaderCollectionItem) arrayList.get(i10)).isInLibrary()) {
                this.f59553d.add(Integer.valueOf(((CommonHeaderCollectionItem) arrayList.get(i10)).getPosition()));
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: o */
    public final List<Integer> m24576o() {
        if (this.f59553d == null) {
            this.f59553d = new ArrayList();
            int i10 = 0;
            while (true) {
                ArrayList arrayList = this.f59552c;
                if (i10 >= arrayList.size()) {
                    break;
                }
                if (((CommonHeaderCollectionItem) arrayList.get(i10)).isInLibrary()) {
                    this.f59553d.add(Integer.valueOf(((CommonHeaderCollectionItem) arrayList.get(i10)).getPosition()));
                }
                i10++;
            }
        }
        return this.f59553d;
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final void removeItemAt(int i10) {
        this.f59552c.remove(i10);
    }

    @Override // com.apple.android.music.common.C12174w0
    public final void release() {
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final void addObserver(InterfaceC8239f.a aVar) {
    }

    @Override // com.apple.android.music.common.C12174w0, p638f9.InterfaceC18430i
    public final void removeItem(int i10) {
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final void removeObserver(InterfaceC8239f.a aVar) {
    }
}
