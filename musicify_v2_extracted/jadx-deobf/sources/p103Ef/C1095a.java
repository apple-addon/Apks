package p103Ef;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p108F.C1202b0;
import p132G2.AbstractC1485a;

/* JADX INFO: renamed from: Ef.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1095a extends AbstractC1485a {
    public static final Parcelable.Creator<C1095a> CREATOR = new a();

    /* JADX INFO: renamed from: c */
    public final C1202b0<String, Bundle> f3395c;

    /* JADX INFO: renamed from: Ef.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.ClassLoaderCreator<C1095a> {
        @Override // android.os.Parcelable.ClassLoaderCreator
        public final C1095a createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new C1095a(parcel, classLoader);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i10) {
            return new C1095a[i10];
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new C1095a(parcel, null);
        }
    }

    public C1095a(Parcelable parcelable) {
        super(parcelable);
        this.f3395c = new C1202b0<>();
    }

    public final String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.f3395c + "}";
    }

    @Override // p132G2.AbstractC1485a, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        C1202b0<String, Bundle> c1202b0 = this.f3395c;
        int i11 = c1202b0.f3600c;
        parcel.writeInt(i11);
        String[] strArr = new String[i11];
        Bundle[] bundleArr = new Bundle[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            strArr[i12] = c1202b0.m2095h(i12);
            bundleArr[i12] = c1202b0.m2099l(i12);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }

    public C1095a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int i10 = parcel.readInt();
        String[] strArr = new String[i10];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[i10];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f3395c = new C1202b0<>(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            this.f3395c.put(strArr[i11], bundleArr[i11]);
        }
    }
}
