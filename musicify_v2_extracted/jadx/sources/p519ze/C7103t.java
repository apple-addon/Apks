package p519ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p304oe.a;

/* JADX INFO: renamed from: ze.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7103t extends a {
    public static final Parcelable.Creator<C7103t> CREATOR = new V();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f87503a;

    public C7103t(boolean z10) {
        this.f87503a = z10;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C7103t) && this.f87503a == ((C7103t) obj).f87503a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f87503a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f87503a ? 1 : 0);
        C4609h0.y(parcel, iX);
    }
}
