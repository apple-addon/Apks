package p519ze;

import Je.J;
import Je.K;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p283ne.C5537l;
import p283ne.C5538m;
import p304oe.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 extends a {
    public static final Parcelable.Creator<b0> CREATOR = new c0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f87453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f87454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J f87455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J f87456d;

    public b0(long j10, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        C5538m.h(bArr);
        J jS = K.s(bArr.length, bArr);
        C5538m.h(bArr2);
        J jS2 = K.s(bArr2.length, bArr2);
        C5538m.h(bArr3);
        J jS3 = K.s(bArr3.length, bArr3);
        this.f87453a = j10;
        this.f87454b = jS;
        this.f87455c = jS2;
        this.f87456d = jS3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f87453a == b0Var.f87453a && C5537l.a(this.f87454b, b0Var.f87454b) && C5537l.a(this.f87455c, b0Var.f87455c) && C5537l.a(this.f87456d, b0Var.f87456d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f87453a), this.f87454b, this.f87455c, this.f87456d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 8);
        parcel.writeLong(this.f87453a);
        C4609h0.l(parcel, 2, this.f87454b.u());
        C4609h0.l(parcel, 3, this.f87455c.u());
        C4609h0.l(parcel, 4, this.f87456d.u());
        C4609h0.y(parcel, iX);
    }
}
