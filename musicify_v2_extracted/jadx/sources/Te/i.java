package Te;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import p283ne.D;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends p304oe.a {
    public static final Parcelable.Creator<i> CREATOR = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D f21465b;

    public i(int i10, D d10) {
        this.f21464a = i10;
        this.f21465b = d10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f21464a);
        C4609h0.r(parcel, 2, this.f21465b, i10);
        C4609h0.y(parcel, iX);
    }
}
