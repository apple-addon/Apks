package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ze.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25904z extends AbstractC21206a {
    public static final Parcelable.Creator<C25904z> CREATOR = new C25845A();

    /* JADX INFO: renamed from: a */
    public final boolean f89456a;

    public C25904z(boolean z10) {
        this.f89456a = Boolean.valueOf(z10).booleanValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C25904z) && this.f89456a == ((C25904z) obj).f89456a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f89456a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f89456a ? 1 : 0);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
