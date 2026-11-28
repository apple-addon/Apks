package p457W;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import p195J3.C2533x;

/* JADX INFO: renamed from: W.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C7322e implements Parcelable {
    public static final Parcelable.Creator<C7322e> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final int f24810a;

    /* JADX INFO: renamed from: W.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable.Creator<C7322e> {
        @Override // android.os.Parcelable.Creator
        public final C7322e createFromParcel(Parcel parcel) {
            return new C7322e(parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final C7322e[] newArray(int i10) {
            return new C7322e[i10];
        }
    }

    public C7322e(int i10) {
        this.f24810a = i10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7322e) && this.f24810a == ((C7322e) obj).f24810a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f24810a);
    }

    public final String toString() {
        return C2533x.m4043d(new StringBuilder("DefaultLazyKey(index="), this.f24810a, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f24810a);
    }
}
