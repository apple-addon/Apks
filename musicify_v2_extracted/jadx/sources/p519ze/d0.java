package p519ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import p283ne.C5538m;
import p304oe.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 extends a {
    public static final Parcelable.Creator<d0> CREATOR = new e0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f87468a;

    public d0(ArrayList arrayList) {
        C5538m.h(arrayList);
        this.f87468a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        ArrayList arrayList = d0Var.f87468a;
        ArrayList arrayList2 = this.f87468a;
        return arrayList2.containsAll(arrayList) && d0Var.f87468a.containsAll(arrayList2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{new HashSet(this.f87468a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.v(parcel, 1, this.f87468a);
        C4609h0.y(parcel, iX);
    }
}
