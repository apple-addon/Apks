package Re;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;

/* JADX INFO: renamed from: Re.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1916g extends p304oe.a {
    public static final Parcelable.Creator<C1916g> CREATOR = new C1911f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17839c;

    public C1916g(long j10, int i10, long j11) {
        this.f17837a = j10;
        this.f17838b = i10;
        this.f17839c = j11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 8);
        parcel.writeLong(this.f17837a);
        C4609h0.w(parcel, 2, 4);
        parcel.writeInt(this.f17838b);
        C4609h0.w(parcel, 3, 8);
        parcel.writeLong(this.f17839c);
        C4609h0.y(parcel, iX);
    }
}
