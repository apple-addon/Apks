package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import ne.C20856m;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ze.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25877d0 extends AbstractC21206a {
    public static final Parcelable.Creator<C25877d0> CREATOR = new C25879e0();

    /* JADX INFO: renamed from: a */
    public final ArrayList f89418a;

    public C25877d0(ArrayList arrayList) {
        C20856m.m27427h(arrayList);
        this.f89418a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C25877d0)) {
            return false;
        }
        C25877d0 c25877d0 = (C25877d0) obj;
        ArrayList arrayList = c25877d0.f89418a;
        ArrayList arrayList2 = this.f89418a;
        return arrayList2.containsAll(arrayList) && c25877d0.f89418a.containsAll(arrayList2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{new HashSet(this.f89418a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21494v(parcel, 1, this.f89418a);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
