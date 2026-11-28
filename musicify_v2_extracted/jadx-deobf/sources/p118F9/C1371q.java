package p118F9;

import ai.C8541r;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.C10516c;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.C15515P0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p1000zh.AbstractC25927m;
import p259M6.C3651d;

/* JADX INFO: renamed from: F9.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1371q {

    /* JADX INFO: renamed from: a */
    public static final C1371q f4149a = new C1371q();

    /* JADX INFO: renamed from: a */
    public static a m2330a(int i10, List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (list != null) {
            int i11 = 0;
            for (Object obj : list) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                CollectionItemView collectionItemView$default = MediaEntity.toCollectionItemView$default((MediaEntity) obj, null, 1, null);
                C3651d c3651dM5646a = C3651d.m5646a(collectionItemView$default);
                if (c3651dM5646a != null && collectionItemView$default != null) {
                    arrayList2.add(collectionItemView$default);
                    if (i10 == 1) {
                        c3651dM5646a.m5651f(collectionItemView$default.getPinAction());
                        c3651dM5646a.m5652g(1);
                    } else if (i10 == 2) {
                        c3651dM5646a.m5652g(2);
                        c3651dM5646a.m5651f(collectionItemView$default.getPinAction());
                        c3651dM5646a.f12459a.get().setPinNewPosition(i11);
                    } else if (i10 == 3) {
                        c3651dM5646a.m5651f(0);
                        c3651dM5646a.m5652g(3);
                    }
                    arrayList.add(c3651dM5646a);
                }
                i11 = i12;
            }
        }
        return new a(arrayList, arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m2331b(ArrayList arrayList, List list, AbstractC18775c abstractC18775c) throws Exception {
        C1372r c1372r;
        a aVarM2330a;
        ArrayList<CollectionItemView> arrayList2;
        ArrayList<C3651d> arrayList3;
        if (abstractC18775c instanceof C1372r) {
            c1372r = (C1372r) abstractC18775c;
            int i10 = c1372r.f4154c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1372r.f4154c = i10 - Integer.MIN_VALUE;
            } else {
                c1372r = new C1372r(this, abstractC18775c);
            }
        } else {
            c1372r = new C1372r(this, abstractC18775c);
        }
        Object objM19376a = c1372r.f4152a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1372r.f4154c;
        if (i11 == 0) {
            C8541r.m11034b(objM19376a);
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
                    } while (!C19981l.m26521c(((MediaEntity) it.next()).getId(), mediaEntity.getId()));
                }
                arrayList4.add(obj);
            }
            arrayList.size();
            list.size();
            ArrayList arrayListM14428O0 = C10083v.m14428O0(arrayList);
            arrayListM14428O0.removeAll(arrayList4);
            Iterator it2 = list.iterator();
            boolean z10 = false;
            boolean z11 = false;
            int i12 = 0;
            while (it2.hasNext()) {
                int i13 = i12 + 1;
                int iIndexOf = arrayListM14428O0.indexOf(it2.next());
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
                aVarM2330a = m2330a(3, arrayList4);
            } else if (z11) {
                arrayList.size();
                list.size();
                aVarM2330a = m2330a(3, arrayList);
                ArrayList<C3651d> arrayList5 = aVarM2330a.f4150a;
                arrayList5.size();
                a aVarM2330a2 = m2330a(1, list);
                ArrayList<C3651d> arrayList6 = aVarM2330a2.f4150a;
                arrayList6.size();
                arrayList5.addAll(arrayList6);
                aVarM2330a.f4151b.addAll(aVarM2330a2.f4151b);
            } else {
                aVarM2330a = null;
            }
            if (aVarM2330a != null && (arrayList3 = aVarM2330a.f4150a) != null) {
                new Integer(arrayList3.size());
            }
            if (aVarM2330a != null && (arrayList2 = aVarM2330a.f4151b) != null) {
                new Integer(arrayList2.size());
            }
            if (aVarM2330a != null) {
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 == null) {
                    return Unit.f64582a;
                }
                AbstractC25927m<C10516c> abstractC25927mMo15095s = ((C10503a) mediaLibraryM15114d0).mo15095s(aVarM2330a.f4150a, aVarM2330a.f4151b);
                c1372r.f4154c = 1;
                objM19376a = C15515P0.m19376a(abstractC25927mMo15095s, c1372r);
                if (objM19376a == enumC18475a) {
                    return enumC18475a;
                }
            }
            return Unit.f64582a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(objM19376a);
        C19981l.m26524f(objM19376a, "toSuspendable(...)");
        Objects.toString(((C10516c) objM19376a).f38411a.code());
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: F9.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final ArrayList<C3651d> f4150a;

        /* JADX INFO: renamed from: b */
        public final ArrayList<CollectionItemView> f4151b;

        public a(ArrayList<C3651d> arrayList, ArrayList<CollectionItemView> arrayList2) {
            this.f4150a = arrayList;
            this.f4151b = arrayList2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f4150a, aVar.f4150a) && C19981l.m26521c(this.f4151b, aVar.f4151b);
        }

        public final int hashCode() {
            return this.f4151b.hashCode() + (this.f4150a.hashCode() * 31);
        }

        public final String toString() {
            return "PinsData(startListOfPinnedItemInfo=" + this.f4150a + ", starListOfPinnedCollectionItemViews=" + this.f4151b + ")";
        }

        public a() {
            this(new ArrayList(), new ArrayList());
        }
    }
}
