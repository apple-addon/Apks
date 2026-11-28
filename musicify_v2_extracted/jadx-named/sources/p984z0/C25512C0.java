package p984z0;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.C19981l;
import p195J3.C2519q;

/* JADX INFO: renamed from: z0.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C25512C0<T> extends C25621s1<T> implements Parcelable {
    public static final Parcelable.Creator<C25512C0<Object>> CREATOR = new a();

    /* JADX INFO: renamed from: z0.C0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable.ClassLoaderCreator<C25512C0<Object>> {
        /* JADX INFO: renamed from: a */
        public static C25512C0 m31678a(Parcel parcel, ClassLoader classLoader) {
            InterfaceC25624t1 interfaceC25624t1;
            if (classLoader == null) {
                classLoader = a.class.getClassLoader();
            }
            Object value = parcel.readValue(classLoader);
            int i10 = parcel.readInt();
            if (i10 == 0) {
                interfaceC25624t1 = C25629v0.f88111a;
            } else if (i10 == 1) {
                interfaceC25624t1 = C25525G1.f87792a;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException(C2519q.m4021d(i10, "Unsupported MutableState policy ", " was restored"));
                }
                interfaceC25624t1 = C25567a1.f87906a;
            }
            return new C25512C0(value, interfaceC25624t1);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public final /* bridge */ /* synthetic */ C25512C0<Object> createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return m31678a(parcel, classLoader);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i10) {
            return new C25512C0[i10];
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return m31678a(parcel, null);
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
        C25629v0 c25629v0 = C25629v0.f88111a;
        InterfaceC25624t1<T> interfaceC25624t1 = this.f88094b;
        if (C19981l.m26521c(interfaceC25624t1, c25629v0)) {
            i11 = 0;
        } else if (C19981l.m26521c(interfaceC25624t1, C25525G1.f87792a)) {
            i11 = 1;
        } else {
            if (!C19981l.m26521c(interfaceC25624t1, C25567a1.f87906a)) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i11 = 2;
        }
        parcel.writeInt(i11);
    }
}
