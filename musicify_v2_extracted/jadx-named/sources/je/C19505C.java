package je;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import p067D1.C0748c;
import p371Re.C5266e;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: je.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19505C extends AbstractC21206a {
    public static final Parcelable.Creator<C19505C> CREATOR = new C19506D();

    /* JADX INFO: renamed from: a */
    public final boolean f62713a;

    /* JADX INFO: renamed from: b */
    public final String f62714b;

    /* JADX INFO: renamed from: c */
    public final int f62715c;

    /* JADX INFO: renamed from: d */
    public final int f62716d;

    /* JADX INFO: renamed from: e */
    public final long f62717e;

    public C19505C(boolean z10, String str, int i10, int i11, long j10) {
        this.f62713a = z10;
        this.f62714b = str;
        this.f62715c = C5266e.m7721f(i10) - 1;
        this.f62716d = C0748c.m1385z(i11) - 1;
        this.f62717e = j10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f62713a ? 1 : 0);
        C17167h0.m21491s(parcel, 2, this.f62714b);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(this.f62715c);
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeInt(this.f62716d);
        C17167h0.m21495w(parcel, 5, 8);
        parcel.writeLong(this.f62717e);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
