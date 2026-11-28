package de;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C17167h0;
import ge.C18732b;
import p799oe.AbstractC21206a;
import ve.BinderC23744b;

/* JADX INFO: renamed from: de.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18120a extends AbstractC21206a {

    /* JADX INFO: renamed from: a */
    public final String f58276a;

    /* JADX INFO: renamed from: b */
    public final String f58277b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC18106J f58278c;

    /* JADX INFO: renamed from: d */
    public final C18126g f58279d;

    /* JADX INFO: renamed from: e */
    public final boolean f58280e;

    /* JADX INFO: renamed from: f */
    public final boolean f58281f;

    /* JADX INFO: renamed from: g */
    public static final C18732b f58275g = new C18732b("CastMediaOptions", null);
    public static final Parcelable.Creator<C18120a> CREATOR = new C18128i();

    public C18120a(String str, String str2, IBinder iBinder, C18126g c18126g, boolean z10, boolean z11) {
        InterfaceC18106J c18097a;
        this.f58276a = str;
        this.f58277b = str2;
        if (iBinder == null) {
            c18097a = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            c18097a = iInterfaceQueryLocalInterface instanceof InterfaceC18106J ? (InterfaceC18106J) iInterfaceQueryLocalInterface : new C18097A(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker");
        }
        this.f58278c = c18097a;
        this.f58279d = c18126g;
        this.f58280e = z10;
        this.f58281f = z11;
    }

    /* JADX INFO: renamed from: a0 */
    public final C18122c m24088a0() {
        InterfaceC18106J interfaceC18106J = this.f58278c;
        if (interfaceC18106J == null) {
            return null;
        }
        try {
            return (C18122c) BinderC23744b.m30098j1(interfaceC18106J.mo24082e());
        } catch (RemoteException unused) {
            f58275g.m24857b("Unable to call %s on %s.", "getWrappedClientObject", InterfaceC18106J.class.getSimpleName());
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 2, this.f58276a);
        C17167h0.m21491s(parcel, 3, this.f58277b);
        InterfaceC18106J interfaceC18106J = this.f58278c;
        C17167h0.m21485m(parcel, 4, interfaceC18106J == null ? null : interfaceC18106J.asBinder());
        C17167h0.m21490r(parcel, 5, this.f58279d, i10);
        C17167h0.m21495w(parcel, 6, 4);
        parcel.writeInt(this.f58280e ? 1 : 0);
        C17167h0.m21495w(parcel, 7, 4);
        parcel.writeInt(this.f58281f ? 1 : 0);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
