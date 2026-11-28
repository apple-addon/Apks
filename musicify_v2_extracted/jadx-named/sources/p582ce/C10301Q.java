package p582ce;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ce.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10301Q extends AbstractC21206a {
    public static final Parcelable.Creator<C10301Q> CREATOR = new C10302S();

    /* JADX INFO: renamed from: a */
    public final int f37793a;

    public C10301Q(int i10) {
        this.f37793a = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(this.f37793a);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
