package je;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C17167h0;
import ne.C20851j0;
import ne.InterfaceC20853k0;
import p799oe.AbstractC21206a;
import ve.BinderC23744b;
import ve.InterfaceC23743a;

/* JADX INFO: renamed from: je.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19507E extends AbstractC21206a {
    public static final Parcelable.Creator<C19507E> CREATOR = new C19508F();

    /* JADX INFO: renamed from: a */
    public final String f62718a;

    /* JADX INFO: renamed from: b */
    public final BinderC19532v f62719b;

    /* JADX INFO: renamed from: c */
    public final boolean f62720c;

    /* JADX INFO: renamed from: d */
    public final boolean f62721d;

    public C19507E(String str, BinderC19532v binderC19532v, boolean z10, boolean z11) {
        this.f62718a = str;
        this.f62719b = binderC19532v;
        this.f62720c = z10;
        this.f62721d = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 1, this.f62718a);
        BinderC19532v binderC19532v = this.f62719b;
        if (binderC19532v == null) {
            binderC19532v = null;
        }
        C17167h0.m21485m(parcel, 2, binderC19532v);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(this.f62720c ? 1 : 0);
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeInt(this.f62721d ? 1 : 0);
        C17167h0.m21497y(parcel, iM21496x);
    }

    public C19507E(String str, IBinder iBinder, boolean z10, boolean z11) {
        this.f62718a = str;
        BinderC19532v binderC19532v = null;
        if (iBinder != null) {
            try {
                int i10 = AbstractBinderC19531u.f62758g;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
                InterfaceC23743a interfaceC23743aMo25901f = (iInterfaceQueryLocalInterface instanceof InterfaceC20853k0 ? (InterfaceC20853k0) iInterfaceQueryLocalInterface : new C20851j0(iBinder, "com.google.android.gms.common.internal.ICertData")).mo25901f();
                byte[] bArr = interfaceC23743aMo25901f == null ? null : (byte[]) BinderC23744b.m30098j1(interfaceC23743aMo25901f);
                if (bArr != null) {
                    binderC19532v = new BinderC19532v(bArr);
                }
            } catch (RemoteException unused) {
            }
        }
        this.f62719b = binderC19532v;
        this.f62720c = z10;
        this.f62721d = z11;
    }
}
