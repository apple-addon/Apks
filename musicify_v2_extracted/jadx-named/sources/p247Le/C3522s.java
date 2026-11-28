package p247Le;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import p329Pe.AbstractBinderC4632p;
import p329Pe.AbstractBinderC4635s;
import p329Pe.C4631o;
import p329Pe.C4634r;
import p329Pe.InterfaceC4633q;
import p329Pe.InterfaceC4636t;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Le.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3522s extends AbstractC21206a {
    public static final Parcelable.Creator<C3522s> CREATOR = new C3523t();

    /* JADX INFO: renamed from: a */
    public final int f11850a;

    /* JADX INFO: renamed from: b */
    public final C3520q f11851b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4636t f11852c;

    /* JADX INFO: renamed from: d */
    public final PendingIntent f11853d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC4633q f11854e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC3509f f11855f;

    public C3522s(int i10, C3520q c3520q, IBinder iBinder, PendingIntent pendingIntent, IBinder iBinder2, IBinder iBinder3) {
        InterfaceC4636t c4634r;
        InterfaceC4633q c4631o;
        this.f11850a = i10;
        this.f11851b = c3520q;
        InterfaceC3509f c3507d = null;
        if (iBinder == null) {
            c4634r = null;
        } else {
            int i11 = AbstractBinderC4635s.f15618f;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
            c4634r = iInterfaceQueryLocalInterface instanceof InterfaceC4636t ? (InterfaceC4636t) iInterfaceQueryLocalInterface : new C4634r(iBinder, "com.google.android.gms.location.ILocationListener");
        }
        this.f11852c = c4634r;
        this.f11853d = pendingIntent;
        if (iBinder2 == null) {
            c4631o = null;
        } else {
            int i12 = AbstractBinderC4632p.f15617f;
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
            c4631o = iInterfaceQueryLocalInterface2 instanceof InterfaceC4633q ? (InterfaceC4633q) iInterfaceQueryLocalInterface2 : new C4631o(iBinder2, "com.google.android.gms.location.ILocationCallback");
        }
        this.f11854e = c4631o;
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface3 = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            c3507d = iInterfaceQueryLocalInterface3 instanceof InterfaceC3509f ? (InterfaceC3509f) iInterfaceQueryLocalInterface3 : new C3507d(iBinder3);
        }
        this.f11855f = c3507d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f11850a);
        C17167h0.m21490r(parcel, 2, this.f11851b, i10);
        InterfaceC4636t interfaceC4636t = this.f11852c;
        C17167h0.m21485m(parcel, 3, interfaceC4636t == null ? null : interfaceC4636t.asBinder());
        C17167h0.m21490r(parcel, 4, this.f11853d, i10);
        InterfaceC4633q interfaceC4633q = this.f11854e;
        C17167h0.m21485m(parcel, 5, interfaceC4633q == null ? null : interfaceC4633q.asBinder());
        InterfaceC3509f interfaceC3509f = this.f11855f;
        C17167h0.m21485m(parcel, 6, interfaceC3509f != null ? interfaceC3509f.asBinder() : null);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
