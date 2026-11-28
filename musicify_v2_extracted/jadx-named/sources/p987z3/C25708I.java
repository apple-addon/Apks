package p987z3;

import android.os.Parcel;
import android.os.Parcelable;
import p047C3.C0519d0;

/* JADX INFO: renamed from: z3.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25708I implements Comparable<C25708I>, Parcelable {
    public static final Parcelable.Creator<C25708I> CREATOR = new a();

    /* JADX INFO: renamed from: d */
    public static final String f88402d;

    /* JADX INFO: renamed from: e */
    public static final String f88403e;

    /* JADX INFO: renamed from: f */
    public static final String f88404f;

    /* JADX INFO: renamed from: a */
    public final int f88405a;

    /* JADX INFO: renamed from: b */
    public final int f88406b;

    /* JADX INFO: renamed from: c */
    public final int f88407c;

    /* JADX INFO: renamed from: z3.I$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<C25708I> {
        @Override // android.os.Parcelable.Creator
        public final C25708I createFromParcel(Parcel parcel) {
            return new C25708I(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final C25708I[] newArray(int i10) {
            return new C25708I[i10];
        }
    }

    static {
        int i10 = C0519d0.f1713a;
        f88402d = Integer.toString(0, 36);
        f88403e = Integer.toString(1, 36);
        f88404f = Integer.toString(2, 36);
    }

    public C25708I(int i10, int i11, int i12) {
        this.f88405a = i10;
        this.f88406b = i11;
        this.f88407c = i12;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C25708I c25708i) {
        C25708I c25708i2 = c25708i;
        int i10 = this.f88405a - c25708i2.f88405a;
        if (i10 != 0) {
            return i10;
        }
        int i11 = this.f88406b - c25708i2.f88406b;
        return i11 == 0 ? this.f88407c - c25708i2.f88407c : i11;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C25708I.class == obj.getClass()) {
            C25708I c25708i = (C25708I) obj;
            if (this.f88405a == c25708i.f88405a && this.f88406b == c25708i.f88406b && this.f88407c == c25708i.f88407c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f88405a * 31) + this.f88406b) * 31) + this.f88407c;
    }

    public final String toString() {
        return this.f88405a + "." + this.f88406b + "." + this.f88407c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f88405a);
        parcel.writeInt(this.f88406b);
        parcel.writeInt(this.f88407c);
    }

    public C25708I(Parcel parcel) {
        this.f88405a = parcel.readInt();
        this.f88406b = parcel.readInt();
        this.f88407c = parcel.readInt();
    }
}
