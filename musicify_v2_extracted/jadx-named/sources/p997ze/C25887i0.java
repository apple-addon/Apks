package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ze.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25887i0 extends AbstractC21206a {
    public static final Parcelable.Creator<C25887i0> CREATOR = new C25901w();

    /* JADX INFO: renamed from: a */
    public final boolean f89426a;

    public C25887i0(boolean z10) {
        this.f89426a = Boolean.valueOf(z10).booleanValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C25887i0) && this.f89426a == ((C25887i0) obj).f89426a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f89426a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f89426a ? 1 : 0);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
