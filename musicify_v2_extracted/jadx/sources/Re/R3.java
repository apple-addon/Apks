package Re;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class R3 extends p304oe.a {
    public static final Parcelable.Creator<R3> CREATOR = new V3();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f17610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f17612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f17614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f17615g;

    public R3(long j10, byte[] bArr, String str, Bundle bundle, int i10, long j11, String str2) {
        this.f17609a = j10;
        this.f17610b = bArr;
        this.f17611c = str;
        this.f17612d = bundle;
        this.f17613e = i10;
        this.f17614f = j11;
        this.f17615g = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 8);
        parcel.writeLong(this.f17609a);
        C4609h0.l(parcel, 2, this.f17610b);
        C4609h0.s(parcel, 3, this.f17611c);
        C4609h0.k(parcel, 4, this.f17612d);
        C4609h0.w(parcel, 5, 4);
        parcel.writeInt(this.f17613e);
        C4609h0.w(parcel, 6, 8);
        parcel.writeLong(this.f17614f);
        C4609h0.s(parcel, 7, this.f17615g);
        C4609h0.y(parcel, iX);
    }
}
