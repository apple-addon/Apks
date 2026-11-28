package je;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import p799oe.AbstractC21206a;
import ve.BinderC23744b;
import ve.InterfaceC23743a;

/* JADX INFO: renamed from: je.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19503A extends AbstractC21206a {
    public static final Parcelable.Creator<C19503A> CREATOR = new C19504B();

    /* JADX INFO: renamed from: a */
    public final String f62706a;

    /* JADX INFO: renamed from: b */
    public final boolean f62707b;

    /* JADX INFO: renamed from: c */
    public final boolean f62708c;

    /* JADX INFO: renamed from: d */
    public final Context f62709d;

    /* JADX INFO: renamed from: e */
    public final boolean f62710e;

    /* JADX INFO: renamed from: f */
    public final boolean f62711f;

    /* JADX INFO: renamed from: g */
    public final boolean f62712g;

    public C19503A(String str, boolean z10, boolean z11, IBinder iBinder, boolean z12, boolean z13, boolean z14) {
        this.f62706a = str;
        this.f62707b = z10;
        this.f62708c = z11;
        this.f62709d = (Context) BinderC23744b.m30098j1(InterfaceC23743a.a.m30097A(iBinder));
        this.f62710e = z12;
        this.f62711f = z13;
        this.f62712g = z14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 1, this.f62706a);
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(this.f62707b ? 1 : 0);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(this.f62708c ? 1 : 0);
        C17167h0.m21485m(parcel, 4, new BinderC23744b(this.f62709d));
        C17167h0.m21495w(parcel, 5, 4);
        parcel.writeInt(this.f62710e ? 1 : 0);
        C17167h0.m21495w(parcel, 6, 4);
        parcel.writeInt(this.f62711f ? 1 : 0);
        C17167h0.m21495w(parcel, 8, 4);
        parcel.writeInt(this.f62712g ? 1 : 0);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
