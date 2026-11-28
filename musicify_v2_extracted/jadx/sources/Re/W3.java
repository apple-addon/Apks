package Re;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W3 extends p304oe.a {
    public static final Parcelable.Creator<W3> CREATOR = new Z3();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<R3> f17669a;

    public W3(List<R3> list) {
        this.f17669a = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.v(parcel, 1, this.f17669a);
        C4609h0.y(parcel, iX);
    }
}
