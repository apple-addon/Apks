package ne;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ne.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20858o extends AbstractC21206a {
    public static final Parcelable.Creator<C20858o> CREATOR = new C20821O();

    /* JADX INFO: renamed from: a */
    public final int f67695a;

    /* JADX INFO: renamed from: b */
    public final boolean f67696b;

    /* JADX INFO: renamed from: c */
    public final boolean f67697c;

    /* JADX INFO: renamed from: d */
    public final int f67698d;

    /* JADX INFO: renamed from: e */
    public final int f67699e;

    public C20858o(int i10, int i11, int i12, boolean z10, boolean z11) {
        this.f67695a = i10;
        this.f67696b = z10;
        this.f67697c = z11;
        this.f67698d = i11;
        this.f67699e = i12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f67695a);
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(this.f67696b ? 1 : 0);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(this.f67697c ? 1 : 0);
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeInt(this.f67698d);
        C17167h0.m21495w(parcel, 5, 4);
        parcel.writeInt(this.f67699e);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
