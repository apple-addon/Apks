package com.airbnb.epoxy;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import com.apple.android.music.R;
import p108F.C1226u;

/* JADX INFO: renamed from: com.airbnb.epoxy.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10435m0 extends C1226u<b> implements Parcelable {
    public static final Parcelable.Creator<C10435m0> CREATOR = new a();

    /* JADX INFO: renamed from: com.airbnb.epoxy.m0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<C10435m0> {
        @Override // android.os.Parcelable.Creator
        public final C10435m0 createFromParcel(Parcel parcel) {
            int i10 = parcel.readInt();
            C10435m0 c10435m0 = new C10435m0(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                c10435m0.m2129i(parcel.readLong(), (b) parcel.readParcelable(b.class.getClassLoader()));
            }
            return c10435m0;
        }

        @Override // android.os.Parcelable.Creator
        public final C10435m0[] newArray(int i10) {
            return new C10435m0[i10];
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.m0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends SparseArray<Parcelable> implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: com.airbnb.epoxy.m0$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<b> {
            /* JADX INFO: renamed from: a */
            public static b m14960a(Parcel parcel, ClassLoader classLoader) {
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
                return m14960a(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new b[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return m14960a(parcel, null);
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

    /* JADX INFO: renamed from: m */
    public final void m14959m(C10392J c10392j) {
        c10392j.m14895s();
        if (c10392j.f37987u.mo14695y()) {
            b bVarM2125b = m2125b(c10392j.f33722e);
            if (bVarM2125b == null) {
                bVarM2125b = new b();
            }
            View view = c10392j.f33718a;
            int id2 = view.getId();
            if (view.getId() == -1) {
                view.setId(R.id.view_model_state_saving_id);
            }
            view.saveHierarchyState(bVarM2125b);
            view.setId(id2);
            m2129i(c10392j.f33722e, bVarM2125b);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM2131k = m2131k();
        parcel.writeInt(iM2131k);
        for (int i11 = 0; i11 < iM2131k; i11++) {
            parcel.writeLong(m2128h(i11));
            parcel.writeParcelable(m2132l(i11), 0);
        }
    }
}
