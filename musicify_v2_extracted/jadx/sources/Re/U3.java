package Re;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U3 extends p304oe.a {
    public static final Parcelable.Creator<U3> CREATOR = new X3();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f17653a;

    public U3(ArrayList arrayList) {
        this.f17653a = arrayList;
    }

    public static U3 a0(B2... b2Arr) {
        ArrayList arrayList = new ArrayList(b2Arr.length);
        for (B2 b10 : b2Arr) {
            arrayList.add(Integer.valueOf(b10.a()));
        }
        return new U3(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.o(parcel, 1, this.f17653a);
        C4609h0.y(parcel, iX);
    }
}
