package p424uf;

import Ze.b;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MenuItem;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.m;
import p365rf.o;
import p433v5.C6335b;
import p433v5.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f76958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f76959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f76960c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new C0840a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public o f76962b;

        /* JADX INFO: renamed from: uf.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0840a implements Parcelable.Creator<a> {
            @Override // android.os.Parcelable.Creator
            public final a createFromParcel(Parcel parcel) {
                a aVar = new a();
                aVar.f76961a = parcel.readInt();
                aVar.f76962b = (o) parcel.readParcelable(a.class.getClassLoader());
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
            parcel.writeInt(this.f76961a);
            parcel.writeParcelable(this.f76962b, 0);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean e(androidx.appcompat.view.menu.h hVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void f(Parcelable parcelable) {
        SparseArray<Ze.a> sparseArray;
        if (parcelable instanceof a) {
            g gVar = this.f76958a;
            a aVar = (a) parcelable;
            int i10 = aVar.f76961a;
            int size = gVar.f76953j0.f29434f.size();
            for (int i11 = 0; i11 < size; i11++) {
                MenuItem item = gVar.f76953j0.getItem(i11);
                if (i10 == item.getItemId()) {
                    gVar.f76947g = i10;
                    gVar.f76949h = i11;
                    item.setChecked(true);
                    break;
                }
            }
            Context context = this.f76958a.getContext();
            o oVar = aVar.f76962b;
            SparseArray sparseArray2 = new SparseArray(oVar.size());
            for (int i12 = 0; i12 < oVar.size(); i12++) {
                int iKeyAt = oVar.keyAt(i12);
                b.a aVar2 = (b.a) oVar.valueAt(i12);
                sparseArray2.put(iKeyAt, aVar2 != null ? new Ze.a(context, aVar2) : null);
            }
            g gVar2 = this.f76958a;
            gVar2.getClass();
            int i13 = 0;
            while (true) {
                int size2 = sparseArray2.size();
                sparseArray = gVar2.f76932U;
                if (i13 >= size2) {
                    break;
                }
                int iKeyAt2 = sparseArray2.keyAt(i13);
                if (sparseArray.indexOfKey(iKeyAt2) < 0) {
                    sparseArray.append(iKeyAt2, (Ze.a) sparseArray2.get(iKeyAt2));
                }
                i13++;
            }
            d[] dVarArr = gVar2.f76945f;
            if (dVarArr != null) {
                for (d dVar : dVarArr) {
                    Ze.a aVar3 = sparseArray.get(dVar.getId());
                    if (aVar3 != null) {
                        dVar.setBadge(aVar3);
                    }
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean g(m mVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final int getId() {
        return this.f76960c;
    }

    @Override // androidx.appcompat.view.menu.j
    public final Parcelable h() {
        a aVar = new a();
        aVar.f76961a = this.f76958a.getSelectedItemId();
        SparseArray<Ze.a> badgeDrawables = this.f76958a.getBadgeDrawables();
        o oVar = new o();
        for (int i10 = 0; i10 < badgeDrawables.size(); i10++) {
            int iKeyAt = badgeDrawables.keyAt(i10);
            Ze.a aVarValueAt = badgeDrawables.valueAt(i10);
            oVar.put(iKeyAt, aVarValueAt != null ? aVarValueAt.f28336e.f28344a : null);
        }
        aVar.f76962b = oVar;
        return aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean i(androidx.appcompat.view.menu.h hVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void j(boolean z10) {
        C6335b c6335b;
        if (this.f76959b) {
            return;
        }
        if (z10) {
            this.f76958a.b();
            return;
        }
        g gVar = this.f76958a;
        f fVar = gVar.f76953j0;
        if (fVar == null || gVar.f76945f == null) {
            return;
        }
        int size = fVar.f29434f.size();
        if (size != gVar.f76945f.length) {
            gVar.b();
            return;
        }
        int i10 = gVar.f76947g;
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = gVar.f76953j0.getItem(i11);
            if (item.isChecked()) {
                gVar.f76947g = item.getItemId();
                gVar.f76949h = i11;
            }
        }
        if (i10 != gVar.f76947g && (c6335b = gVar.f76935a) != null) {
            t.a(gVar, c6335b);
        }
        int i12 = gVar.f76943e;
        boolean z11 = i12 != -1 ? i12 == 0 : gVar.f76953j0.l().size() > 3;
        for (int i13 = 0; i13 < size; i13++) {
            gVar.f76951i0.f76959b = true;
            gVar.f76945f[i13].setLabelVisibilityMode(gVar.f76943e);
            gVar.f76945f[i13].setShifting(z11);
            gVar.f76945f[i13].c((androidx.appcompat.view.menu.h) gVar.f76953j0.getItem(i13));
            gVar.f76951i0.f76959b = false;
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean k() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void l(Context context, f fVar) {
        this.f76958a.f76953j0 = fVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void c(f fVar, boolean z10) {
    }
}
