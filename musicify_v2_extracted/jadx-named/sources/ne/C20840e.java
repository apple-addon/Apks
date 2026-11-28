package ne;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ne.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20840e extends AbstractC21206a {
    public static final Parcelable.Creator<C20840e> CREATOR = new C20833a0();

    /* JADX INFO: renamed from: a */
    public final C20858o f67643a;

    /* JADX INFO: renamed from: b */
    public final boolean f67644b;

    /* JADX INFO: renamed from: c */
    public final boolean f67645c;

    /* JADX INFO: renamed from: d */
    public final int[] f67646d;

    /* JADX INFO: renamed from: e */
    public final int f67647e;

    /* JADX INFO: renamed from: f */
    public final int[] f67648f;

    public C20840e(C20858o c20858o, boolean z10, boolean z11, int[] iArr, int i10, int[] iArr2) {
        this.f67643a = c20858o;
        this.f67644b = z10;
        this.f67645c = z11;
        this.f67646d = iArr;
        this.f67647e = i10;
        this.f67648f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21490r(parcel, 1, this.f67643a, i10);
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(this.f67644b ? 1 : 0);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(this.f67645c ? 1 : 0);
        C17167h0.m21486n(parcel, 4, this.f67646d);
        C17167h0.m21495w(parcel, 5, 4);
        parcel.writeInt(this.f67647e);
        C17167h0.m21486n(parcel, 6, this.f67648f);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
