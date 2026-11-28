package p525Z7;

import androidx.paging.AbstractC9315e0;
import com.apple.android.music.common.C12174w0;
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
import p174I3.C2246u;
import p174I3.C2248v;
import p524Z6.InterfaceC8239f;
import p734kb.C19898l;

/* JADX INFO: renamed from: Z7.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8245d<T> extends AbstractC9315e0<T> implements InterfaceC8239f.a {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f28641f = 0;

    /* JADX INFO: renamed from: c */
    public final InterfaceC8239f f28642c;

    /* JADX INFO: renamed from: d */
    public final int f28643d;

    /* JADX INFO: renamed from: e */
    public final HashMap<String, CollectionItemView> f28644e = new HashMap<>();

    /* JADX INFO: renamed from: Z7.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a<T> {
        /* JADX INFO: renamed from: b */
        void mo3616b(List<T> list);
    }

    public AbstractC8245d(InterfaceC8239f interfaceC8239f, int i10) {
        this.f28643d = Log.LOG_LEVEL_OFF;
        this.f28642c = interfaceC8239f;
        this.f28643d = i10;
        interfaceC8239f.addObserver(this);
        m10785n(interfaceC8239f);
        if (interfaceC8239f instanceof PageModule) {
            ((PageModule) interfaceC8239f).getTitle();
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m10778i(AbstractC8245d abstractC8245d, InterfaceC8239f interfaceC8239f, ArrayList arrayList) {
        abstractC8245d.getClass();
        if (interfaceC8239f instanceof C12174w0) {
            ((C12174w0) interfaceC8239f).mo8651m(arrayList, abstractC8245d.f28644e);
            return;
        }
        if (interfaceC8239f instanceof PageModule) {
            abstractC8245d.m10786o((PageModule) interfaceC8239f, arrayList);
            return;
        }
        for (int i10 = 0; i10 < interfaceC8239f.getItemCount(); i10++) {
            CollectionItemView itemAtIndex = interfaceC8239f.getItemAtIndex(i10);
            if (itemAtIndex instanceof ItemWrapper) {
                itemAtIndex = ((ItemWrapper) itemAtIndex).getSourceItem();
            }
            if (itemAtIndex instanceof PageModule) {
                abstractC8245d.m10786o((PageModule) itemAtIndex, arrayList);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static String m10779k(CollectionItemView collectionItemView) {
        if (collectionItemView instanceof Album) {
            return ((Album) collectionItemView).getCloudId();
        }
        if (collectionItemView instanceof Playlist) {
            return ((Playlist) collectionItemView).getCloudId();
        }
        return null;
    }

    @Override // androidx.paging.AbstractC9315e0
    /* JADX INFO: renamed from: g */
    public final void mo10780g(AbstractC9315e0.b bVar, AbstractC9315e0.a<T> aVar) {
        int iMo10784m = mo10784m();
        int i10 = bVar.f33212a;
        int i11 = bVar.f33214c;
        int i12 = bVar.f33213b;
        int iMax = Math.max(0, Math.min(((((iMo10784m - i12) + i11) - 1) / i11) * i11, (i10 / i11) * i11));
        int iMin = Math.min(iMo10784m - iMax, i12);
        int iMin2 = iMax + iMin;
        int i13 = this.f28643d;
        if (i13 != Integer.MAX_VALUE) {
            iMin2 = Math.min(i13, iMin) + iMax;
        }
        int i14 = iMin2;
        if (i14 <= iMax) {
            aVar.mo13196b(0, Collections.EMPTY_LIST);
        } else {
            m10787p(iMax, i14, new C8243b(this, iMax, i14, new C8242a(aVar), aVar), null);
        }
    }

    @Override // androidx.paging.AbstractC9315e0
    /* JADX INFO: renamed from: h */
    public final void mo10781h(AbstractC9315e0.d dVar, AbstractC9315e0.c<T> cVar) {
        int i10 = dVar.f33217b;
        int i11 = dVar.f33216a;
        m10787p(i11, Math.min(this.f28643d, i10 + i11), new C2246u(cVar), new C2248v(this, 3));
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo10782j(ArrayList arrayList, int i10, int i11);

    /* JADX INFO: renamed from: l */
    public abstract T mo10783l(int i10);

    /* JADX INFO: renamed from: m */
    public abstract int mo10784m();

    /* JADX INFO: renamed from: n */
    public final void m10785n(InterfaceC8239f interfaceC8239f) {
        for (int i10 = 0; i10 < interfaceC8239f.getItemCount(); i10++) {
            CollectionItemView itemAtIndex = interfaceC8239f.getItemAtIndex(i10);
            if (itemAtIndex instanceof ItemWrapper) {
                itemAtIndex = ((ItemWrapper) itemAtIndex).getSourceItem();
            }
            if (!(itemAtIndex instanceof PageModule)) {
                String id2 = itemAtIndex.getId();
                HashMap<String, CollectionItemView> map = this.f28644e;
                if (id2 != null) {
                    map.put(itemAtIndex.getId(), itemAtIndex);
                }
                if (m10779k(itemAtIndex) != null) {
                    map.put(m10779k(itemAtIndex), itemAtIndex);
                }
            }
        }
        for (int i11 = 0; i11 < interfaceC8239f.getItemCount(); i11++) {
            CollectionItemView itemAtIndex2 = interfaceC8239f.getItemAtIndex(i11);
            if (itemAtIndex2 instanceof ItemWrapper) {
                itemAtIndex2 = ((ItemWrapper) itemAtIndex2).getSourceItem();
            }
            if (itemAtIndex2 instanceof PageModule) {
                m10785n((PageModule) itemAtIndex2);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m10786o(PageModule pageModule, ArrayList arrayList) {
        List<String> contentIds = pageModule.getContentIds();
        if (!contentIds.isEmpty()) {
            contentIds.removeAll(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(contentIds.size());
        new ArrayList();
        for (int i10 = 0; i10 < contentIds.size(); i10++) {
            String str = contentIds.get(i10);
            HashMap<String, CollectionItemView> map = this.f28644e;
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
            m10786o(it.next(), arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d  */
    /* JADX INFO: renamed from: p */
    public final void m10787p(int i10, int i11, a aVar, C2248v c2248v) {
        ArrayList arrayListM10788q;
        ArrayList arrayList = new ArrayList();
        mo10782j(arrayList, i10, i11);
        InterfaceC8239f interfaceC8239f = this.f28642c;
        if (!(interfaceC8239f instanceof PageModule)) {
            arrayListM10788q = m10788q(arrayList);
            if (arrayListM10788q.size() == arrayList.size()) {
                aVar.mo3616b(mo10789r(i10, i11, arrayListM10788q));
                return;
            }
        } else if (((PageModule) interfaceC8239f).getChildren().size() == 0) {
            if (arrayList.size() == 0) {
                int iMin = Math.min(i11, interfaceC8239f.getItemCount());
                ArrayList arrayList2 = new ArrayList();
                while (i10 < iMin) {
                    arrayList2.add(mo10783l(i10));
                    i10++;
                }
                aVar.mo3616b(arrayList2);
                return;
            }
            arrayListM10788q = m10788q(arrayList);
            if (arrayListM10788q.size() == arrayList.size()) {
                aVar.mo3616b(mo10789r(i10, i11, arrayListM10788q));
                return;
            }
        }
        arrayList.remove(this.f28644e.keySet());
        if (arrayList.isEmpty()) {
            aVar.mo3616b(mo10789r(i10, i11, Collections.EMPTY_LIST));
        } else {
            C19898l.m26354b(arrayList).mo32290b(new C8244c(this, arrayList, aVar, i10, i11, c2248v));
        }
    }

    /* JADX INFO: renamed from: q */
    public final ArrayList m10788q(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            HashMap<String, CollectionItemView> map = this.f28644e;
            if (map.containsKey(str)) {
                arrayList2.add(map.get(str));
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: r */
    public abstract List<T> mo10789r(int i10, int i11, List<CollectionItemView> list);
}
