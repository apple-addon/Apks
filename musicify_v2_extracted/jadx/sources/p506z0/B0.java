package p506z0;

import M0.C1639a;
import M0.g;
import M0.n;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class B0 extends r1 implements Parcelable {
    public static final Parcelable.Creator<B0> CREATOR = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable.Creator<B0> {
        @Override // android.os.Parcelable.Creator
        public final B0 createFromParcel(Parcel parcel) {
            return new B0(parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        public final B0[] newArray(int i10) {
            return new B0[i10];
        }
    }

    public B0(long j10) {
        g gVarJ = n.j();
        r1.a aVar = new r1.a(gVarJ.g(), j10);
        if (!(gVarJ instanceof C1639a)) {
            aVar.f11956b = new r1.a(1, j10);
        }
        this.f86177b = aVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(m());
    }
}
