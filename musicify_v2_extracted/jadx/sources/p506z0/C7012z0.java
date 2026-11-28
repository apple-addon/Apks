package p506z0;

import M0.C1639a;
import M0.g;
import M0.n;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: z0.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C7012z0 extends p1 implements Parcelable {
    public static final Parcelable.Creator<C7012z0> CREATOR = new a();

    /* JADX INFO: renamed from: z0.z0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable.Creator<C7012z0> {
        @Override // android.os.Parcelable.Creator
        public final C7012z0 createFromParcel(Parcel parcel) {
            return new C7012z0(parcel.readFloat());
        }

        @Override // android.os.Parcelable.Creator
        public final C7012z0[] newArray(int i10) {
            return new C7012z0[i10];
        }
    }

    public C7012z0(float f10) {
        g gVarJ = n.j();
        p1.a aVar = new p1.a(gVarJ.g(), f10);
        if (!(gVarJ instanceof C1639a)) {
            aVar.f11956b = new p1.a(1, f10);
        }
        this.f86119b = aVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(a());
    }
}
