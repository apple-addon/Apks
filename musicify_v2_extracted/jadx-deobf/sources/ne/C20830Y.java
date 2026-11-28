package ne;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import je.C19514d;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ne.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20830Y extends AbstractC21206a {
    public static final Parcelable.Creator<C20830Y> CREATOR = new C20831Z();

    /* JADX INFO: renamed from: a */
    public Bundle f67587a;

    /* JADX INFO: renamed from: b */
    public C19514d[] f67588b;

    /* JADX INFO: renamed from: c */
    public int f67589c;

    /* JADX INFO: renamed from: d */
    public C20840e f67590d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21483k(parcel, 1, this.f67587a);
        C17167h0.m21493u(parcel, 2, this.f67588b, i10);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(this.f67589c);
        C17167h0.m21490r(parcel, 4, this.f67590d, i10);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
