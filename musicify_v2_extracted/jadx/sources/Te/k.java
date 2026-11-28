package Te;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import p206je.C5155b;
import p283ne.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends p304oe.a {
    public static final Parcelable.Creator<k> CREATOR = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C5155b f21467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F f21468c;

    public k(int i10, C5155b c5155b, F f10) {
        this.f21466a = i10;
        this.f21467b = c5155b;
        this.f21468c = f10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f21466a);
        C4609h0.r(parcel, 2, this.f21467b, i10);
        C4609h0.r(parcel, 3, this.f21468c, i10);
        C4609h0.y(parcel, iX);
    }
}
