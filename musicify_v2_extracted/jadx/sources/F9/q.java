package F9;

import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.P0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f4134a = new q();

    public static a a(int i10, List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (list != null) {
            int i11 = 0;
            for (Object obj : list) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    p042bi.o.z();
                    throw null;
                }
                CollectionItemView collectionItemView$default = MediaEntity.toCollectionItemView$default((MediaEntity) obj, null, 1, null);
                M6.d dVarA = M6.d.a(collectionItemView$default);
                if (dVarA != null && collectionItemView$default != null) {
                    arrayList2.add(collectionItemView$default);
                    if (i10 == 1) {
                        dVarA.f(collectionItemView$default.getPinAction());
                        dVarA.g(1);
                    } else if (i10 == 2) {
                        dVarA.g(2);
                        dVarA.f(collectionItemView$default.getPinAction());
                        dVarA.f12307a.get().setPinNewPosition(i11);
                    } else if (i10 == 3) {
                        dVarA.f(0);
                        dVarA.g(3);
                    }
                    arrayList.add(dVarA);
                }
                i11 = i12;
            }
        }
        return new a(arrayList, arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ArrayList arrayList, List list, p150gi.c cVar) throws Exception {
        r rVar;
        a aVarA;
        ArrayList<CollectionItemView> arrayList2;
        ArrayList<M6.d> arrayList3;
        if (cVar instanceof r) {
            rVar = (r) cVar;
            int i10 = rVar.f4139c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rVar.f4139c = i10 - Integer.MIN_VALUE;
            } else {
                rVar = new r(this, cVar);
            }
        } else {
            rVar = new r(this, cVar);
        }
        Object objA = rVar.f4137a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = rVar.f4139c;
        if (i11 == 0) {
            p020ai.r.b(objA);
            arrayList.size();
            list.size();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : arrayList) {
                MediaEntity mediaEntity = (MediaEntity) obj;
                List list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (!kotlin.jvm.internal.l.c(((MediaEntity) it.next()).getId(), mediaEntity.getId()));
                }
                arrayList4.add(obj);
            }
            arrayList.size();
            list.size();
            ArrayList arrayListO0 = v.O0(arrayList);
            arrayListO0.removeAll(arrayList4);
            Iterator it2 = list.iterator();
            boolean z10 = false;
            boolean z11 = false;
            int i12 = 0;
            while (it2.hasNext()) {
                int i13 = i12 + 1;
                int iIndexOf = arrayListO0.indexOf(it2.next());
                if (iIndexOf != -1 && iIndexOf != i12) {
                    z11 = true;
                }
                i12 = i13;
            }
            arrayList4.size();
            if (!arrayList4.isEmpty() && !z11) {
                z10 = true;
            }
            arrayList4.isEmpty();
            arrayList.size();
            list.size();
            if (z10) {
                aVarA = a(3, arrayList4);
            } else if (z11) {
                arrayList.size();
                list.size();
                aVarA = a(3, arrayList);
                ArrayList<M6.d> arrayList5 = aVarA.f4135a;
                arrayList5.size();
                a aVarA2 = a(1, list);
                ArrayList<M6.d> arrayList6 = aVarA2.f4135a;
                arrayList6.size();
                arrayList5.addAll(arrayList6);
                aVarA.f4136b.addAll(aVarA2.f4136b);
            } else {
                aVarA = null;
            }
            if (aVarA != null && (arrayList3 = aVarA.f4135a) != null) {
                new Integer(arrayList3.size());
            }
            if (aVarA != null && (arrayList2 = aVarA.f4136b) != null) {
                new Integer(arrayList2.size());
            }
            if (aVarA != null) {
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 == null) {
                    return Unit.f62964a;
                }
                p522zh.m<com.apple.android.medialibrary.results.c> mVarS = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).s(aVarA.f4135a, aVarA.f4136b);
                rVar.f4139c = 1;
                objA = P0.a(mVarS, rVar);
                if (objA == aVar) {
                    return aVar;
                }
            }
            return Unit.f62964a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p020ai.r.b(objA);
        kotlin.jvm.internal.l.f(objA, "toSuspendable(...)");
        Objects.toString(((com.apple.android.medialibrary.results.c) objA).f37816a.code());
        return Unit.f62964a;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList<M6.d> f4135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<CollectionItemView> f4136b;

        public a(ArrayList<M6.d> arrayList, ArrayList<CollectionItemView> arrayList2) {
            this.f4135a = arrayList;
            this.f4136b = arrayList2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.c(this.f4135a, aVar.f4135a) && kotlin.jvm.internal.l.c(this.f4136b, aVar.f4136b);
        }

        public final int hashCode() {
            return this.f4136b.hashCode() + (this.f4135a.hashCode() * 31);
        }

        public final String toString() {
            return "PinsData(startListOfPinnedItemInfo=" + this.f4135a + ", starListOfPinnedCollectionItemViews=" + this.f4136b + ")";
        }

        public a() {
            this(new ArrayList(), new ArrayList());
        }
    }
}
