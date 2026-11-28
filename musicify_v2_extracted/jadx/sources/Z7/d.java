package Z7;

import I3.C1299u;
import I3.C1300v;
import androidx.paging.e0;
import com.apple.android.music.common.w0;
import com.apple.android.music.model.Album;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ItemWrapper;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.model.TopChartsPageModule;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p224kb.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d<T> extends e0<T> implements Z6.f.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f28239f = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Z6.f f28240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap<String, CollectionItemView> f28242e = new HashMap<>();

    /* JADX INFO: compiled from: MusicApp */
    public interface a<T> {
        void b(List<T> list);
    }

    public d(Z6.f fVar, int i10) {
        this.f28241d = Log.LOG_LEVEL_OFF;
        this.f28240c = fVar;
        this.f28241d = i10;
        fVar.addObserver(this);
        n(fVar);
        if (fVar instanceof PageModule) {
            ((PageModule) fVar).getTitle();
        }
    }

    public static void i(d dVar, Z6.f fVar, ArrayList arrayList) {
        dVar.getClass();
        if (fVar instanceof w0) {
            ((w0) fVar).m(arrayList, dVar.f28242e);
            return;
        }
        if (fVar instanceof PageModule) {
            dVar.o((PageModule) fVar, arrayList);
            return;
        }
        for (int i10 = 0; i10 < fVar.getItemCount(); i10++) {
            CollectionItemView itemAtIndex = fVar.getItemAtIndex(i10);
            if (itemAtIndex instanceof ItemWrapper) {
                itemAtIndex = ((ItemWrapper) itemAtIndex).getSourceItem();
            }
            if (itemAtIndex instanceof PageModule) {
                dVar.o((PageModule) itemAtIndex, arrayList);
            }
        }
    }

    public static String k(CollectionItemView collectionItemView) {
        if (collectionItemView instanceof Album) {
            return ((Album) collectionItemView).getCloudId();
        }
        if (collectionItemView instanceof Playlist) {
            return ((Playlist) collectionItemView).getCloudId();
        }
        return null;
    }

    @Override // androidx.paging.e0
    public final void g(e0.b bVar, e0.a<T> aVar) {
        int iM = m();
        int i10 = bVar.f32715a;
        int i11 = bVar.f32717c;
        int i12 = bVar.f32716b;
        int iMax = Math.max(0, Math.min(((((iM - i12) + i11) - 1) / i11) * i11, (i10 / i11) * i11));
        int iMin = Math.min(iM - iMax, i12);
        int iMin2 = iMax + iMin;
        int i13 = this.f28241d;
        if (i13 != Integer.MAX_VALUE) {
            iMin2 = Math.min(i13, iMin) + iMax;
        }
        int i14 = iMin2;
        if (i14 <= iMax) {
            aVar.b(0, Collections.EMPTY_LIST);
        } else {
            p(iMax, i14, new b(this, iMax, i14, new Z7.a(aVar), aVar), null);
        }
    }

    @Override // androidx.paging.e0
    public final void h(e0.d dVar, e0.c<T> cVar) {
        int i10 = dVar.f32720b;
        int i11 = dVar.f32719a;
        p(i11, Math.min(this.f28241d, i10 + i11), new C1299u(cVar), new C1300v(this, 3));
    }

    public abstract void j(ArrayList arrayList, int i10, int i11);

    public abstract T l(int i10);

    public abstract int m();

    public final void n(Z6.f fVar) {
        for (int i10 = 0; i10 < fVar.getItemCount(); i10++) {
            CollectionItemView itemAtIndex = fVar.getItemAtIndex(i10);
            if (itemAtIndex instanceof ItemWrapper) {
                itemAtIndex = ((ItemWrapper) itemAtIndex).getSourceItem();
            }
            if (!(itemAtIndex instanceof PageModule)) {
                String id2 = itemAtIndex.getId();
                HashMap<String, CollectionItemView> map = this.f28242e;
                if (id2 != null) {
                    map.put(itemAtIndex.getId(), itemAtIndex);
                }
                if (k(itemAtIndex) != null) {
                    map.put(k(itemAtIndex), itemAtIndex);
                }
            }
        }
        for (int i11 = 0; i11 < fVar.getItemCount(); i11++) {
            CollectionItemView itemAtIndex2 = fVar.getItemAtIndex(i11);
            if (itemAtIndex2 instanceof ItemWrapper) {
                itemAtIndex2 = ((ItemWrapper) itemAtIndex2).getSourceItem();
            }
            if (itemAtIndex2 instanceof PageModule) {
                n((PageModule) itemAtIndex2);
            }
        }
    }

    public final void o(PageModule pageModule, ArrayList arrayList) {
        List<String> contentIds = pageModule.getContentIds();
        if (!contentIds.isEmpty()) {
            contentIds.removeAll(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(contentIds.size());
        new ArrayList();
        for (int i10 = 0; i10 < contentIds.size(); i10++) {
            String str = contentIds.get(i10);
            HashMap<String, CollectionItemView> map = this.f28242e;
            if (map.containsKey(str)) {
                CollectionItemView collectionItemView = map.get(str);
                arrayList2.add(collectionItemView);
                if ((pageModule instanceof TopChartsPageModule) && (!(collectionItemView instanceof PlaylistCollectionItem) || !((PlaylistCollectionItem) collectionItemView).isChart())) {
                    collectionItemView.setPositionInPlaylist(i10 + 1);
                }
            }
        }
        pageModule.setContentItems(arrayList2);
        Iterator<PageModule> it = pageModule.getChildren().iterator();
        while (it.hasNext()) {
            o(it.next(), arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d  */
    public final void p(int i10, int i11, a aVar, C1300v c1300v) {
        ArrayList arrayListQ;
        ArrayList arrayList = new ArrayList();
        j(arrayList, i10, i11);
        Z6.f fVar = this.f28240c;
        if (!(fVar instanceof PageModule)) {
            arrayListQ = q(arrayList);
            if (arrayListQ.size() == arrayList.size()) {
                aVar.b(r(i10, i11, arrayListQ));
                return;
            }
        } else if (((PageModule) fVar).getChildren().size() == 0) {
            if (arrayList.size() == 0) {
                int iMin = Math.min(i11, fVar.getItemCount());
                ArrayList arrayList2 = new ArrayList();
                while (i10 < iMin) {
                    arrayList2.add(l(i10));
                    i10++;
                }
                aVar.b(arrayList2);
                return;
            }
            arrayListQ = q(arrayList);
            if (arrayListQ.size() == arrayList.size()) {
                aVar.b(r(i10, i11, arrayListQ));
                return;
            }
        }
        arrayList.remove(this.f28242e.keySet());
        if (arrayList.isEmpty()) {
            aVar.b(r(i10, i11, Collections.EMPTY_LIST));
        } else {
            l.b(arrayList).b(new c(this, arrayList, aVar, i10, i11, c1300v));
        }
    }

    public final ArrayList q(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            HashMap<String, CollectionItemView> map = this.f28242e;
            if (map.containsKey(str)) {
                arrayList2.add(map.get(str));
            }
        }
        return arrayList2;
    }

    public abstract List<T> r(int i10, int i11, List<CollectionItemView> list);
}
