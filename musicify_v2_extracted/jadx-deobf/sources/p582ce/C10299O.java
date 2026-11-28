package p582ce;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ce.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10299O extends AbstractC21206a {
    public static final Parcelable.Creator<C10299O> CREATOR = new C10300P();

    /* JADX INFO: renamed from: a */
    public final boolean f37792a;

    public C10299O(boolean z10) {
        this.f37792a = z10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(this.f37792a ? 1 : 0);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
