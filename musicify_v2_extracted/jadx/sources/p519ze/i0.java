package p519ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p304oe.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i0 extends a {
    public static final Parcelable.Creator<i0> CREATOR = new C7106w();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f87476a;

    public i0(boolean z10) {
        this.f87476a = Boolean.valueOf(z10).booleanValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof i0) && this.f87476a == ((i0) obj).f87476a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f87476a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f87476a ? 1 : 0);
        C4609h0.y(parcel, iX);
    }
}
