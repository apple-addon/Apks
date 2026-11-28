package p519ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p304oe.a;

/* JADX INFO: renamed from: ze.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7093i extends a {
    public static final Parcelable.Creator<C7093i> CREATOR = new B();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f87475a;

    public C7093i(boolean z10) {
        this.f87475a = z10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7093i) {
            return this.f87475a == ((C7093i) obj).f87475a;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f87475a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f87475a ? 1 : 0);
        C4609h0.y(parcel, iX);
    }
}
