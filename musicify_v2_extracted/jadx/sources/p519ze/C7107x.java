package p519ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p304oe.a;

/* JADX INFO: renamed from: ze.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7107x extends a {
    public static final Parcelable.Creator<C7107x> CREATOR = new C7108y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f87504a;

    public C7107x(long j10) {
        this.f87504a = Long.valueOf(j10).longValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C7107x) && this.f87504a == ((C7107x) obj).f87504a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f87504a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 8);
        parcel.writeLong(this.f87504a);
        C4609h0.y(parcel, iX);
    }
}
