package p120f9;

import android.content.Context;
import android.util.SparseArray;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p141g9.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends f {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final boolean f58033i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final int f58034j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f58035k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f58036l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final ArrayList f58037m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public SparseArray<CollectionItemView> f58038n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final ArrayList f58039o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final ArrayList f58040p0;

    public c(Context context, boolean z10, String str, int i10, l... lVarArr) {
        super(context, lVarArr[0], z10, true, false, str, i10);
        this.f58033i0 = true;
        this.f58028h = context;
        l lVar = lVarArr[0];
        for (l lVar2 : lVarArr) {
            if (lVar2 != null && !lVar2.h() && lVar2.getItemCount() != 0) {
                this.f58036l0++;
                lVar = lVar2;
            } else if (lVar2 != null) {
                lVar2.release();
            }
        }
        this.f58018W = (z10 && (lVar != null && lVar.getItemCount() > 0)) ? 1 : 0;
        ArrayList arrayList = new ArrayList();
        this.f58039o0 = arrayList;
        if (this.f58036l0 > 1) {
            l lVar3 = lVarArr[0];
            l lVar4 = this.f58023c;
            if (lVar4 != null && lVar4 != lVar3) {
                lVar4.release();
            }
            this.f58023c = lVar3;
            if (lVar3 != null) {
                this.f58029j = lVar3.getItemCount();
            } else {
                this.f58029j = 0;
                this.f58030k = null;
            }
            this.f58037m0 = v(lVarArr);
        } else {
            l lVar5 = this.f58023c;
            if (lVar5 != null && lVar5 != lVar) {
                lVar5.release();
            }
            this.f58023c = lVar;
            if (lVar != null) {
                this.f58029j = lVar.getItemCount();
            } else {
                this.f58029j = 0;
                this.f58030k = null;
            }
            this.f58037m0 = v(lVarArr);
            arrayList.add(this.f58023c);
        }
        this.f58034j0 = this.f58035k0 + this.f58018W;
    }

    @Override // p120f9.f, p120f9.b, com.apple.android.music.common.w0, Z6.f
    public final CollectionItemView getItemAtIndex(int i10) {
        if (this.f58025e == null && this.f58018W == 1 && i10 == 0) {
            return new a(this.f58031x, this.l, this.f58029j);
        }
        SparseArray<CollectionItemView> sparseArray = this.f58038n0;
        if (sparseArray != null && sparseArray.get(i10) != null) {
            return this.f58038n0.get(i10);
        }
        ArrayList arrayList = this.f58037m0;
        if (arrayList == null || i10 >= this.f58034j0) {
            return super.getItemAtIndex(i10);
        }
        int iBinarySearch = Collections.binarySearch(arrayList, Integer.valueOf(i10));
        if (iBinarySearch < 0) {
            iBinarySearch = Math.abs(iBinarySearch) - 1;
        }
        int i11 = iBinarySearch - 1;
        int iKeyAt = i10 - (this.f58038n0.keyAt(i11) + 1);
        ArrayList arrayList2 = this.f58040p0;
        if (arrayList2 == null) {
            ArrayList arrayList3 = this.f58039o0;
            if (iKeyAt < ((l) arrayList3.get(i11)).getItemCount()) {
                return ((l) arrayList3.get(i11)).getItemAtIndex(iKeyAt);
            }
        } else if (iKeyAt < ((List) arrayList2.get(i11)).size()) {
            return ((MediaEntity) ((List) arrayList2.get(i11)).get(iKeyAt)).toCollectionItemView(null);
        }
        return null;
    }

    @Override // p120f9.b, com.apple.android.music.common.w0
    public final void release() {
        super.release();
        ArrayList arrayList = this.f58039o0;
        if (arrayList == null) {
            this.f58036l0 = 0;
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((l) it.next()).release();
        }
        this.f58036l0 = 0;
    }

    @Override // p120f9.f, p120f9.b
    public final boolean t(int i10) {
        ArrayList arrayList;
        return (this.f58018W == 1 && i10 == 0) || (this.f58014Q && getItemAtIndex(i10).getContentType() == 2) || (((arrayList = this.f58037m0) != null && arrayList.contains(Integer.valueOf(i10))) || (!this.f58033i0 && i10 == this.f58034j0 - 1));
    }

    public final ArrayList v(l... lVarArr) {
        ArrayList arrayList = new ArrayList(lVarArr.length);
        if (this.f58038n0 == null) {
            this.f58038n0 = new SparseArray<>();
        }
        int itemCount = this.f58018W;
        for (l lVar : lVarArr) {
            if (lVar != null && !lVar.h() && lVar.getItemCount() != 0) {
                this.f58039o0.add(lVar);
                this.f58035k0 = lVar.getItemCount() + 1 + this.f58035k0;
                arrayList.add(Integer.valueOf(itemCount));
                this.f58038n0.put(itemCount, new CommonHeaderCollectionItem(x(lVar.getItemAtIndex(0).getContentType())));
                itemCount = lVar.getItemCount() + itemCount + 1;
            } else if (lVar != null) {
                lVar.release();
            }
        }
        this.f58029j = this.f58035k0;
        return arrayList;
    }

    public final ArrayList w(List... listArr) {
        ArrayList arrayList = new ArrayList(listArr.length);
        if (this.f58038n0 == null) {
            this.f58038n0 = new SparseArray<>();
        }
        int size = this.f58018W;
        for (List list : listArr) {
            if (list != null && list.size() != 0) {
                this.f58040p0.add(list);
                this.f58035k0 = list.size() + 1 + this.f58035k0;
                arrayList.add(Integer.valueOf(size));
                this.f58038n0.put(size, new CommonHeaderCollectionItem(x(((MediaEntity) list.get(0)).getContentType())));
                size = list.size() + size + 1;
            }
        }
        this.f58029j = this.f58035k0;
        return arrayList;
    }

    public final String x(int i10) {
        if (i10 == 2) {
            return this.f58028h.getString(R.string.subsection_musicvideos);
        }
        if (i10 == 3 || i10 == 5) {
            return this.f58028h.getString(R.string.albums);
        }
        if (i10 != 30) {
            return i10 != 33 ? "" : this.f58028h.getString(R.string.show_tv_shows_title_short);
        }
        return this.f58028h.getString(R.string.movies);
    }

    public c(Context context, boolean z10, String str, int i10, List... listArr) {
        super(context, (List<MediaEntity>) listArr[0], z10, true, false, str, i10);
        this.f58033i0 = true;
        this.f58028h = context;
        List list = listArr[0];
        for (List list2 : listArr) {
            if (list2 != null && list2.size() != 0) {
                this.f58036l0++;
                list = list2;
            }
        }
        this.f58018W = (z10 && (list != null && !list.isEmpty())) ? 1 : 0;
        ArrayList arrayList = new ArrayList();
        this.f58040p0 = arrayList;
        if (this.f58036l0 > 1) {
            List list3 = listArr[0];
            this.f58025e = list3;
            if (list3 != null) {
                this.f58029j = list3.size();
            } else {
                this.f58029j = 0;
                this.f58030k = null;
            }
            this.f58037m0 = w(listArr);
        } else {
            this.f58025e = list;
            if (list != null) {
                this.f58029j = list.size();
            } else {
                this.f58029j = 0;
                this.f58030k = null;
            }
            this.f58037m0 = w(listArr);
            arrayList.add(this.f58025e);
        }
        this.f58034j0 = this.f58035k0 + this.f58018W;
    }
}
