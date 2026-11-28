package p060ce;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import p304oe.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O extends a {
    public static final Parcelable.Creator<O> CREATOR = new P();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f37213a;

    public O(boolean z10) {
        this.f37213a = z10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 2, 4);
        parcel.writeInt(this.f37213a ? 1 : 0);
        C4609h0.y(parcel, iX);
    }
}
