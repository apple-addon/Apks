package Re;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O3 extends p304oe.a {
    public static final Parcelable.Creator<O3> CREATOR = new N3();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17506c;

    public O3(int i10, long j10, String str) {
        this.f17504a = str;
        this.f17505b = j10;
        this.f17506c = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 1, this.f17504a);
        C4609h0.w(parcel, 2, 8);
        parcel.writeLong(this.f17505b);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(this.f17506c);
        C4609h0.y(parcel, iX);
    }
}
