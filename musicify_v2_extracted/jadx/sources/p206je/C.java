package p206je;

import D1.c;
import Re.C1906e;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import p304oe.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C extends a {
    public static final Parcelable.Creator<C> CREATOR = new D();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f61125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f61126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f61128e;

    public C(boolean z10, String str, int i10, int i11, long j10) {
        this.f61124a = z10;
        this.f61125b = str;
        this.f61126c = C1906e.f(i10) - 1;
        this.f61127d = c.z(i11) - 1;
        this.f61128e = j10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f61124a ? 1 : 0);
        C4609h0.s(parcel, 2, this.f61125b);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(this.f61126c);
        C4609h0.w(parcel, 4, 4);
        parcel.writeInt(this.f61127d);
        C4609h0.w(parcel, 5, 8);
        parcel.writeLong(this.f61128e);
        C4609h0.y(parcel, iX);
    }
}
