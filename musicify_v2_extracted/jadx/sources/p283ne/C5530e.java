package p283ne;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import p304oe.a;

/* JADX INFO: renamed from: ne.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5530e extends a {
    public static final Parcelable.Creator<C5530e> CREATOR = new a0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5540o f65986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f65987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f65988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f65989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f65990e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f65991f;

    public C5530e(C5540o c5540o, boolean z10, boolean z11, int[] iArr, int i10, int[] iArr2) {
        this.f65986a = c5540o;
        this.f65987b = z10;
        this.f65988c = z11;
        this.f65989d = iArr;
        this.f65990e = i10;
        this.f65991f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.r(parcel, 1, this.f65986a, i10);
        C4609h0.w(parcel, 2, 4);
        parcel.writeInt(this.f65987b ? 1 : 0);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(this.f65988c ? 1 : 0);
        C4609h0.n(parcel, 4, this.f65989d);
        C4609h0.w(parcel, 5, 4);
        parcel.writeInt(this.f65990e);
        C4609h0.n(parcel, 6, this.f65991f);
        C4609h0.y(parcel, iX);
    }
}
