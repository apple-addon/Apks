package p283ne;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import p304oe.a;

/* JADX INFO: renamed from: ne.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5536k extends a {
    public static final Parcelable.Creator<C5536k> CREATOR = new B();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f66023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f66024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f66025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f66026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f66027e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f66028f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f66029g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f66030h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f66031j;

    public C5536k(int i10, int i11, int i12, long j10, long j11, String str, String str2, int i13, int i14) {
        this.f66023a = i10;
        this.f66024b = i11;
        this.f66025c = i12;
        this.f66026d = j10;
        this.f66027e = j11;
        this.f66028f = str;
        this.f66029g = str2;
        this.f66030h = i13;
        this.f66031j = i14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f66023a);
        C4609h0.w(parcel, 2, 4);
        parcel.writeInt(this.f66024b);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(this.f66025c);
        C4609h0.w(parcel, 4, 8);
        parcel.writeLong(this.f66026d);
        C4609h0.w(parcel, 5, 8);
        parcel.writeLong(this.f66027e);
        C4609h0.s(parcel, 6, this.f66028f);
        C4609h0.s(parcel, 7, this.f66029g);
        C4609h0.w(parcel, 8, 4);
        parcel.writeInt(this.f66030h);
        C4609h0.w(parcel, 9, 4);
        parcel.writeInt(this.f66031j);
        C4609h0.y(parcel, iX);
    }
}
