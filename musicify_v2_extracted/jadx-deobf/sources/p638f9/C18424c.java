package p638f9;

import android.content.Context;
import android.util.SparseArray;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p657g9.C18693a;

/* JADX INFO: renamed from: f9.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18424c extends C18427f {

    /* JADX INFO: renamed from: i0 */
    public final boolean f59577i0;

    /* JADX INFO: renamed from: j0 */
    public final int f59578j0;

    /* JADX INFO: renamed from: k0 */
    public int f59579k0;

    /* JADX INFO: renamed from: l0 */
    public int f59580l0;

    /* JADX INFO: renamed from: m0 */
    public final ArrayList f59581m0;

    /* JADX INFO: renamed from: n0 */
    public SparseArray<CollectionItemView> f59582n0;

    /* JADX INFO: renamed from: o0 */
    public final ArrayList f59583o0;

    /* JADX INFO: renamed from: p0 */
    public final ArrayList f59584p0;

    public C18424c(Context context, boolean z10, String str, int i10, AbstractC10525l... abstractC10525lArr) {
        super(context, abstractC10525lArr[0], z10, true, false, str, i10);
        this.f59577i0 = true;
        this.f59571h = context;
        AbstractC10525l abstractC10525l = abstractC10525lArr[0];
        for (AbstractC10525l abstractC10525l2 : abstractC10525lArr) {
            if (abstractC10525l2 != null && !abstractC10525l2.m15162h() && abstractC10525l2.getItemCount() != 0) {
                this.f59580l0++;
                abstractC10525l = abstractC10525l2;
            } else if (abstractC10525l2 != null) {
                abstractC10525l2.release();
            }
        }
        this.f59561W = (z10 && (abstractC10525l != null && abstractC10525l.getItemCount() > 0)) ? 1 : 0;
        ArrayList arrayList = new ArrayList();
        this.f59583o0 = arrayList;
        if (this.f59580l0 > 1) {
            AbstractC10525l abstractC10525l3 = abstractC10525lArr[0];
            AbstractC10525l abstractC10525l4 = this.f59566c;
            if (abstractC10525l4 != null && abstractC10525l4 != abstractC10525l3) {
                abstractC10525l4.release();
            }
            this.f59566c = abstractC10525l3;
            if (abstractC10525l3 != null) {
                this.f59572j = abstractC10525l3.getItemCount();
            } else {
                this.f59572j = 0;
                this.f59573k = null;
            }
            this.f59581m0 = m24582v(abstractC10525lArr);
        } else {
            AbstractC10525l abstractC10525l5 = this.f59566c;
            if (abstractC10525l5 != null && abstractC10525l5 != abstractC10525l) {
                abstractC10525l5.release();
            }
            this.f59566c = abstractC10525l;
            if (abstractC10525l != null) {
                this.f59572j = abstractC10525l.getItemCount();
            } else {
                this.f59572j = 0;
                this.f59573k = null;
            }
            this.f59581m0 = m24582v(abstractC10525lArr);
            arrayList.add(this.f59566c);
        }
        this.f59578j0 = this.f59579k0 + this.f59561W;
    }

    @Override // p638f9.C18427f, p638f9.C18423b, com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final CollectionItemView getItemAtIndex(int i10) {
        if (this.f59568e == null && this.f59561W == 1 && i10 == 0) {
            return new C18693a(this.f59575x, this.f59574l, this.f59572j);
        }
        SparseArray<CollectionItemView> sparseArray = this.f59582n0;
        if (sparseArray != null && sparseArray.get(i10) != null) {
            return this.f59582n0.get(i10);
        }
        ArrayList arrayList = this.f59581m0;
        if (arrayList == null || i10 >= this.f59578j0) {
            return super.getItemAtIndex(i10);
        }
        int iBinarySearch = Collections.binarySearch(arrayList, Integer.valueOf(i10));
        if (iBinarySearch < 0) {
            iBinarySearch = Math.abs(iBinarySearch) - 1;
        }
        int i11 = iBinarySearch - 1;
        int iKeyAt = i10 - (this.f59582n0.keyAt(i11) + 1);
        ArrayList arrayList2 = this.f59584p0;
        if (arrayList2 == null) {
            ArrayList arrayList3 = this.f59583o0;
            if (iKeyAt < ((AbstractC10525l) arrayList3.get(i11)).getItemCount()) {
                return ((AbstractC10525l) arrayList3.get(i11)).getItemAtIndex(iKeyAt);
            }
        } else if (iKeyAt < ((List) arrayList2.get(i11)).size()) {
            return ((MediaEntity) ((List) arrayList2.get(i11)).get(iKeyAt)).toCollectionItemView(null);
        }
        return null;
    }

    @Override // p638f9.C18423b, com.apple.android.music.common.C12174w0
    public final void release() {
        super.release();
        ArrayList arrayList = this.f59583o0;
        if (arrayList == null) {
            this.f59580l0 = 0;
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC10525l) it.next()).release();
        }
        this.f59580l0 = 0;
    }

    @Override // p638f9.C18427f, p638f9.C18423b
    /* JADX INFO: renamed from: t */
    public final boolean mo24581t(int i10) {
        ArrayList arrayList;
        return (this.f59561W == 1 && i10 == 0) || (this.f59557Q && getItemAtIndex(i10).getContentType() == 2) || (((arrayList = this.f59581m0) != null && arrayList.contains(Integer.valueOf(i10))) || (!this.f59577i0 && i10 == this.f59578j0 - 1));
    }

    /* JADX INFO: renamed from: v */
    public final ArrayList m24582v(AbstractC10525l... abstractC10525lArr) {
        ArrayList arrayList = new ArrayList(abstractC10525lArr.length);
        if (this.f59582n0 == null) {
            this.f59582n0 = new SparseArray<>();
        }
        int itemCount = this.f59561W;
        for (AbstractC10525l abstractC10525l : abstractC10525lArr) {
            if (abstractC10525l != null && !abstractC10525l.m15162h() && abstractC10525l.getItemCount() != 0) {
                this.f59583o0.add(abstractC10525l);
                this.f59579k0 = abstractC10525l.getItemCount() + 1 + this.f59579k0;
                arrayList.add(Integer.valueOf(itemCount));
                this.f59582n0.put(itemCount, new CommonHeaderCollectionItem(m24584x(abstractC10525l.getItemAtIndex(0).getContentType())));
                itemCount = abstractC10525l.getItemCount() + itemCount + 1;
            } else if (abstractC10525l != null) {
                abstractC10525l.release();
            }
        }
        this.f59572j = this.f59579k0;
        return arrayList;
    }

    /* JADX INFO: renamed from: w */
    public final ArrayList m24583w(List... listArr) {
        ArrayList arrayList = new ArrayList(listArr.length);
        if (this.f59582n0 == null) {
            this.f59582n0 = new SparseArray<>();
        }
        int size = this.f59561W;
        for (List list : listArr) {
            if (list != null && list.size() != 0) {
                this.f59584p0.add(list);
                this.f59579k0 = list.size() + 1 + this.f59579k0;
                arrayList.add(Integer.valueOf(size));
                this.f59582n0.put(size, new CommonHeaderCollectionItem(m24584x(((MediaEntity) list.get(0)).getContentType())));
                size = list.size() + size + 1;
            }
        }
        this.f59572j = this.f59579k0;
        return arrayList;
    }

    /* JADX INFO: renamed from: x */
    public final String m24584x(int i10) {
        if (i10 == 2) {
            return this.f59571h.getString(R.string.subsection_musicvideos);
        }
        if (i10 == 3 || i10 == 5) {
            return this.f59571h.getString(R.string.albums);
        }
        if (i10 != 30) {
            return i10 != 33 ? "" : this.f59571h.getString(R.string.show_tv_shows_title_short);
        }
        return this.f59571h.getString(R.string.movies);
    }

    public C18424c(Context context, boolean z10, String str, int i10, List... listArr) {
        super(context, (List<MediaEntity>) listArr[0], z10, true, false, str, i10);
        this.f59577i0 = true;
        this.f59571h = context;
        List list = listArr[0];
        for (List list2 : listArr) {
            if (list2 != null && list2.size() != 0) {
                this.f59580l0++;
                list = list2;
            }
        }
        this.f59561W = (z10 && (list != null && !list.isEmpty())) ? 1 : 0;
        ArrayList arrayList = new ArrayList();
        this.f59584p0 = arrayList;
        if (this.f59580l0 > 1) {
            List list3 = listArr[0];
            this.f59568e = list3;
            if (list3 != null) {
                this.f59572j = list3.size();
            } else {
                this.f59572j = 0;
                this.f59573k = null;
            }
            this.f59581m0 = m24583w(listArr);
        } else {
            this.f59568e = list;
            if (list != null) {
                this.f59572j = list.size();
            } else {
                this.f59572j = 0;
                this.f59573k = null;
            }
            this.f59581m0 = m24583w(listArr);
            arrayList.add(this.f59568e);
        }
        this.f59578j0 = this.f59579k0 + this.f59561W;
    }
}
