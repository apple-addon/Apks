package p082de;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C4609h0;
import p146ge.C4993b;
import p304oe.a;
import p441ve.b;

/* JADX INFO: renamed from: de.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4922a extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f56771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J f56772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4928g f56773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f56774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f56775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C4993b f56769g = new C4993b("CastMediaOptions", null);
    public static final Parcelable.Creator<C4922a> CREATOR = new C4930i();

    public C4922a(String str, String str2, IBinder iBinder, C4928g c4928g, boolean z10, boolean z11) {
        J a10;
        this.f56770a = str;
        this.f56771b = str2;
        if (iBinder == null) {
            a10 = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            a10 = iInterfaceQueryLocalInterface instanceof J ? (J) iInterfaceQueryLocalInterface : new A(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker");
        }
        this.f56772c = a10;
        this.f56773d = c4928g;
        this.f56774e = z10;
        this.f56775f = z11;
    }

    public final C4924c a0() {
        J j10 = this.f56772c;
        if (j10 == null) {
            return null;
        }
        try {
            return (C4924c) b.j1(j10.e());
        } catch (RemoteException unused) {
            f56769g.b("Unable to call %s on %s.", "getWrappedClientObject", J.class.getSimpleName());
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 2, this.f56770a);
        C4609h0.s(parcel, 3, this.f56771b);
        J j10 = this.f56772c;
        C4609h0.m(parcel, 4, j10 == null ? null : j10.asBinder());
        C4609h0.r(parcel, 5, this.f56773d, i10);
        C4609h0.w(parcel, 6, 4);
        parcel.writeInt(this.f56774e ? 1 : 0);
        C4609h0.w(parcel, 7, 4);
        parcel.writeInt(this.f56775f ? 1 : 0);
        C4609h0.y(parcel, iX);
    }
}
