package p283ne;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import p304oe.a;

/* JADX INFO: renamed from: ne.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5540o extends a {
    public static final Parcelable.Creator<C5540o> CREATOR = new O();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f66037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f66038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f66039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f66040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f66041e;

    public C5540o(int i10, int i11, int i12, boolean z10, boolean z11) {
        this.f66037a = i10;
        this.f66038b = z10;
        this.f66039c = z11;
        this.f66040d = i11;
        this.f66041e = i12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f66037a);
        C4609h0.w(parcel, 2, 4);
        parcel.writeInt(this.f66038b ? 1 : 0);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(this.f66039c ? 1 : 0);
        C4609h0.w(parcel, 4, 4);
        parcel.writeInt(this.f66040d);
        C4609h0.w(parcel, 5, 4);
        parcel.writeInt(this.f66041e);
        C4609h0.y(parcel, iX);
    }
}
