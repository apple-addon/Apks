package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ze.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25881f0 extends AbstractC21206a {
    public static final Parcelable.Creator<C25881f0> CREATOR = new C25883g0();

    public final boolean equals(Object obj) {
        return obj instanceof C25881f0;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.FALSE});
    }

    public final String toString() {
        return "DevicePublicKeyExtension{devicePublicKey=false}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(0);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
