package p900uf;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MenuItem;
import androidx.appcompat.view.menu.C8606f;
import androidx.appcompat.view.menu.C8608h;
import androidx.appcompat.view.menu.InterfaceC8610j;
import androidx.appcompat.view.menu.SubMenuC8613m;
import p532Ze.C8279a;
import p532Ze.C8280b;
import p855rf.C22975o;
import p910v5.C23645b;
import p910v5.C23663t;

/* JADX INFO: renamed from: uf.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23522h implements InterfaceC8610j {

    /* JADX INFO: renamed from: a */
    public AbstractC23521g f78714a;

    /* JADX INFO: renamed from: b */
    public boolean f78715b;

    /* JADX INFO: renamed from: c */
    public int f78716c;

    /* JADX INFO: renamed from: uf.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new C26272a();

        /* JADX INFO: renamed from: a */
        public int f78717a;

        /* JADX INFO: renamed from: b */
        public C22975o f78718b;

        /* JADX INFO: renamed from: uf.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C26272a implements Parcelable.Creator<a> {
            @Override // android.os.Parcelable.Creator
            public final a createFromParcel(Parcel parcel) {
                a aVar = new a();
                aVar.f78717a = parcel.readInt();
                aVar.f78718b = (C22975o) parcel.readParcelable(a.class.getClassLoader());
                return aVar;
            }

            @Override // android.os.Parcelable.Creator
            public final a[] newArray(int i10) {
                return new a[i10];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f78717a);
            parcel.writeParcelable(this.f78718b, 0);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: e */
    public final boolean mo11205e(C8608h c8608h) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: f */
    public final void mo11211f(Parcelable parcelable) {
        SparseArray<C8279a> sparseArray;
        if (parcelable instanceof a) {
            AbstractC23521g abstractC23521g = this.f78714a;
            a aVar = (a) parcelable;
            int i10 = aVar.f78717a;
            int size = abstractC23521g.f78708j0.f29857f.size();
            for (int i11 = 0; i11 < size; i11++) {
                MenuItem item = abstractC23521g.f78708j0.getItem(i11);
                if (i10 == item.getItemId()) {
                    abstractC23521g.f78702g = i10;
                    abstractC23521g.f78704h = i11;
                    item.setChecked(true);
                    break;
                }
            }
            Context context = this.f78714a.getContext();
            C22975o c22975o = aVar.f78718b;
            SparseArray sparseArray2 = new SparseArray(c22975o.size());
            for (int i12 = 0; i12 < c22975o.size(); i12++) {
                int iKeyAt = c22975o.keyAt(i12);
                C8280b.a aVar2 = (C8280b.a) c22975o.valueAt(i12);
                sparseArray2.put(iKeyAt, aVar2 != null ? new C8279a(context, aVar2) : null);
            }
            AbstractC23521g abstractC23521g2 = this.f78714a;
            abstractC23521g2.getClass();
            int i13 = 0;
            while (true) {
                int size2 = sparseArray2.size();
                sparseArray = abstractC23521g2.f78687U;
                if (i13 >= size2) {
                    break;
                }
                int iKeyAt2 = sparseArray2.keyAt(i13);
                if (sparseArray.indexOfKey(iKeyAt2) < 0) {
                    sparseArray.append(iKeyAt2, (C8279a) sparseArray2.get(iKeyAt2));
                }
                i13++;
            }
            AbstractC23518d[] abstractC23518dArr = abstractC23521g2.f78700f;
            if (abstractC23518dArr != null) {
                for (AbstractC23518d abstractC23518d : abstractC23518dArr) {
                    C8279a c8279a = sparseArray.get(abstractC23518d.getId());
                    if (c8279a != null) {
                        abstractC23518d.setBadge(c8279a);
                    }
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: g */
    public final boolean mo11212g(SubMenuC8613m subMenuC8613m) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    public final int getId() {
        return this.f78716c;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: h */
    public final Parcelable mo11213h() {
        a aVar = new a();
        aVar.f78717a = this.f78714a.getSelectedItemId();
        SparseArray<C8279a> badgeDrawables = this.f78714a.getBadgeDrawables();
        C22975o c22975o = new C22975o();
        for (int i10 = 0; i10 < badgeDrawables.size(); i10++) {
            int iKeyAt = badgeDrawables.keyAt(i10);
            C8279a c8279aValueAt = badgeDrawables.valueAt(i10);
            c22975o.put(iKeyAt, c8279aValueAt != null ? c8279aValueAt.f28740e.f28749a : null);
        }
        aVar.f78718b = c22975o;
        return aVar;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: i */
    public final boolean mo11206i(C8608h c8608h) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: j */
    public final void mo11214j(boolean z10) {
        C23645b c23645b;
        if (this.f78715b) {
            return;
        }
        if (z10) {
            this.f78714a.m29849b();
            return;
        }
        AbstractC23521g abstractC23521g = this.f78714a;
        C8606f c8606f = abstractC23521g.f78708j0;
        if (c8606f == null || abstractC23521g.f78700f == null) {
            return;
        }
        int size = c8606f.f29857f.size();
        if (size != abstractC23521g.f78700f.length) {
            abstractC23521g.m29849b();
            return;
        }
        int i10 = abstractC23521g.f78702g;
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = abstractC23521g.f78708j0.getItem(i11);
            if (item.isChecked()) {
                abstractC23521g.f78702g = item.getItemId();
                abstractC23521g.f78704h = i11;
            }
        }
        if (i10 != abstractC23521g.f78702g && (c23645b = abstractC23521g.f78690a) != null) {
            C23663t.m30036a(abstractC23521g, c23645b);
        }
        int i12 = abstractC23521g.f78698e;
        boolean z11 = i12 != -1 ? i12 == 0 : abstractC23521g.f78708j0.m11244l().size() > 3;
        for (int i13 = 0; i13 < size; i13++) {
            abstractC23521g.f78706i0.f78715b = true;
            abstractC23521g.f78700f[i13].setLabelVisibilityMode(abstractC23521g.f78698e);
            abstractC23521g.f78700f[i13].setShifting(z11);
            abstractC23521g.f78700f[i13].mo11198c((C8608h) abstractC23521g.f78708j0.getItem(i13));
            abstractC23521g.f78706i0.f78715b = false;
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: k */
    public final boolean mo11215k() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: l */
    public final void mo11228l(Context context, C8606f c8606f) {
        this.f78714a.f78708j0 = c8606f;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: c */
    public final void mo11209c(C8606f c8606f, boolean z10) {
    }
}
