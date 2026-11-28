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
public final class A0 extends q1 implements Parcelable {
    public static final Parcelable.Creator<A0> CREATOR = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable.Creator<A0> {
        @Override // android.os.Parcelable.Creator
        public final A0 createFromParcel(Parcel parcel) {
            return new A0(parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final A0[] newArray(int i10) {
            return new A0[i10];
        }
    }

    public A0(int i10) {
        g gVarJ = n.j();
        q1.a aVar = new q1.a(gVarJ.g(), i10);
        if (!(gVarJ instanceof C1639a)) {
            aVar.f11956b = new q1.a(1, i10);
        }
        this.f86174b = aVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(p());
    }
}
