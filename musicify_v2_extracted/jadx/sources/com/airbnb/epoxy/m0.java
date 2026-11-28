package com.airbnb.epoxy;

import F.C1112u;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m0 extends C1112u<b> implements Parcelable {
    public static final Parcelable.Creator<m0> CREATOR = new a();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<m0> {
        @Override // android.os.Parcelable.Creator
        public final m0 createFromParcel(Parcel parcel) {
            int i10 = parcel.readInt();
            m0 m0Var = new m0(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                m0Var.i(parcel.readLong(), (b) parcel.readParcelable(b.class.getClassLoader()));
            }
            return m0Var;
        }

        @Override // android.os.Parcelable.Creator
        public final m0[] newArray(int i10) {
            return new m0[i10];
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends SparseArray<Parcelable> implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<b> {
            public static b a(Parcel parcel, ClassLoader classLoader) {
                int i10 = parcel.readInt();
                int[] iArr = new int[i10];
                parcel.readIntArray(iArr);
                Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
                b bVar = new b(i10);
                for (int i11 = 0; i11 < i10; i11++) {
                    bVar.put(iArr[i11], parcelableArray[i11]);
                }
                return bVar;
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final /* bridge */ /* synthetic */ b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return a(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new b[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return a(parcel, null);
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            int size = size();
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i11 = 0; i11 < size; i11++) {
                iArr[i11] = keyAt(i11);
                parcelableArr[i11] = valueAt(i11);
            }
            parcel.writeInt(size);
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i10);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void m(J j10) {
        j10.s();
        if (j10.f37401u.y()) {
            b bVarB = b(j10.f33219e);
            if (bVarB == null) {
                bVarB = new b();
            }
            View view = j10.f33215a;
            int id2 = view.getId();
            if (view.getId() == -1) {
                view.setId(R.id.view_model_state_saving_id);
            }
            view.saveHierarchyState(bVarB);
            view.setId(id2);
            i(j10.f33219e, bVarB);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iK = k();
        parcel.writeInt(iK);
        for (int i11 = 0; i11 < iK; i11++) {
            parcel.writeLong(h(i11));
            parcel.writeParcelable(l(i11), 0);
        }
    }
}
