package p509z3;

import C3.d0;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I implements Comparable<I>, Parcelable {
    public static final Parcelable.Creator<I> CREATOR = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f86483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f86484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f86485f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86488c;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<I> {
        @Override // android.os.Parcelable.Creator
        public final I createFromParcel(Parcel parcel) {
            return new I(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final I[] newArray(int i10) {
            return new I[i10];
        }
    }

    static {
        int i10 = d0.f1720a;
        f86483d = Integer.toString(0, 36);
        f86484e = Integer.toString(1, 36);
        f86485f = Integer.toString(2, 36);
    }

    public I(int i10, int i11, int i12) {
        this.f86486a = i10;
        this.f86487b = i11;
        this.f86488c = i12;
    }

    @Override // java.lang.Comparable
    public final int compareTo(I i10) {
        I i11 = i10;
        int i12 = this.f86486a - i11.f86486a;
        if (i12 != 0) {
            return i12;
        }
        int i13 = this.f86487b - i11.f86487b;
        return i13 == 0 ? this.f86488c - i11.f86488c : i13;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && I.class == obj.getClass()) {
            I i10 = (I) obj;
            if (this.f86486a == i10.f86486a && this.f86487b == i10.f86487b && this.f86488c == i10.f86488c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f86486a * 31) + this.f86487b) * 31) + this.f86488c;
    }

    public final String toString() {
        return this.f86486a + "." + this.f86487b + "." + this.f86488c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f86486a);
        parcel.writeInt(this.f86487b);
        parcel.writeInt(this.f86488c);
    }

    public I(Parcel parcel) {
        this.f86486a = parcel.readInt();
        this.f86487b = parcel.readInt();
        this.f86488c = parcel.readInt();
    }
}
