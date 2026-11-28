package p283ne;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.List;
import p304oe.a;

/* JADX INFO: renamed from: ne.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5541p extends a {
    public static final Parcelable.Creator<C5541p> CREATOR = new C5543s();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f66042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f66043b;

    public C5541p(int i10, List list) {
        this.f66042a = i10;
        this.f66043b = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f66042a);
        C4609h0.v(parcel, 2, this.f66043b);
        C4609h0.y(parcel, iX);
    }
}
