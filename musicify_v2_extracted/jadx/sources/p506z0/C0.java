package p506z0;

import J3.C1358q;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C0<T> extends s1<T> implements Parcelable {
    public static final Parcelable.Creator<C0<Object>> CREATOR = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable.ClassLoaderCreator<C0<Object>> {
        public static C0 a(Parcel parcel, ClassLoader classLoader) {
            t1 t1Var;
            if (classLoader == null) {
                classLoader = a.class.getClassLoader();
            }
            Object value = parcel.readValue(classLoader);
            int i10 = parcel.readInt();
            if (i10 == 0) {
                t1Var = C7004v0.f86196a;
            } else if (i10 == 1) {
                t1Var = G1.f85886a;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException(C1358q.d(i10, "Unsupported MutableState policy ", " was restored"));
                }
                t1Var = C6955a1.f85997a;
            }
            return new C0(value, t1Var);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public final /* bridge */ /* synthetic */ C0<Object> createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return a(parcel, classLoader);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i10) {
            return new C0[i10];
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
        int i11;
        parcel.writeValue(getValue());
        C7004v0 c7004v0 = C7004v0.f86196a;
        t1<T> t1Var = this.f86179b;
        if (l.c(t1Var, c7004v0)) {
            i11 = 0;
        } else if (l.c(t1Var, G1.f85886a)) {
            i11 = 1;
        } else {
            if (!l.c(t1Var, C6955a1.f85997a)) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i11 = 2;
        }
        parcel.writeInt(i11);
    }
}
