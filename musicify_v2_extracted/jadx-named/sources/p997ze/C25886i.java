package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ze.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25886i extends AbstractC21206a {
    public static final Parcelable.Creator<C25886i> CREATOR = new C25846B();

    /* JADX INFO: renamed from: a */
    public final boolean f89425a;

    public C25886i(boolean z10) {
        this.f89425a = z10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C25886i) {
            return this.f89425a == ((C25886i) obj).f89425a;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f89425a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f89425a ? 1 : 0);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
