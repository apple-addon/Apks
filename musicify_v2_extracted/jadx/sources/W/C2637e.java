package W;

import J3.C1366x;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: W.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C2637e implements Parcelable {
    public static final Parcelable.Creator<C2637e> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24490a;

    /* JADX INFO: renamed from: W.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable.Creator<C2637e> {
        @Override // android.os.Parcelable.Creator
        public final C2637e createFromParcel(Parcel parcel) {
            return new C2637e(parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final C2637e[] newArray(int i10) {
            return new C2637e[i10];
        }
    }

    public C2637e(int i10) {
        this.f24490a = i10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2637e) && this.f24490a == ((C2637e) obj).f24490a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f24490a);
    }

    public final String toString() {
        return C1366x.d(new StringBuilder("DefaultLazyKey(index="), this.f24490a, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f24490a);
    }
}
