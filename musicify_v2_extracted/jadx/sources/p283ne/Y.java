package p283ne;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import p206je.C5157d;
import p304oe.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y extends a {
    public static final Parcelable.Creator<Y> CREATOR = new Z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bundle f65931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C5157d[] f65932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f65933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C5530e f65934d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.k(parcel, 1, this.f65931a);
        C4609h0.u(parcel, 2, this.f65932b, i10);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(this.f65933c);
        C4609h0.r(parcel, 4, this.f65934d, i10);
        C4609h0.y(parcel, iX);
    }
}
