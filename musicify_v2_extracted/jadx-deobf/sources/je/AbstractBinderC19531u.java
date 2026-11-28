package je;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.exoplayer2.C16311C;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import ne.C20856m;
import ne.InterfaceC20853k0;
import p185Ie.BinderC2390i;
import p185Ie.C2391j;
import ve.BinderC23744b;
import ve.InterfaceC23743a;

/* JADX INFO: renamed from: je.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC19531u extends BinderC2390i implements InterfaceC20853k0 {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f62758g = 0;

    /* JADX INFO: renamed from: f */
    public final int f62759f;

    public AbstractBinderC19531u(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData");
        C20856m.m27421b(bArr.length == 25);
        this.f62759f = Arrays.hashCode(bArr);
    }

    /* JADX INFO: renamed from: j1 */
    public static byte[] m25898j1(String str) {
        try {
            return str.getBytes(C16311C.ISO88591_NAME);
        } catch (UnsupportedEncodingException e10) {
            throw new AssertionError(e10);
        }
    }

    /* JADX INFO: renamed from: A */
    public abstract byte[] mo25899A();

    @Override // ne.InterfaceC20853k0
    /* JADX INFO: renamed from: d */
    public final int mo25900d() {
        return this.f62759f;
    }

    public final boolean equals(Object obj) {
        InterfaceC23743a interfaceC23743aMo25901f;
        if (!(obj instanceof InterfaceC20853k0)) {
            return false;
        }
        try {
            InterfaceC20853k0 interfaceC20853k0 = (InterfaceC20853k0) obj;
            if (interfaceC20853k0.mo25900d() == this.f62759f && (interfaceC23743aMo25901f = interfaceC20853k0.mo25901f()) != null) {
                return Arrays.equals(mo25899A(), (byte[]) BinderC23744b.m30098j1(interfaceC23743aMo25901f));
            }
            return false;
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // ne.InterfaceC20853k0
    /* JADX INFO: renamed from: f */
    public final InterfaceC23743a mo25901f() {
        return new BinderC23744b(mo25899A());
    }

    public final int hashCode() {
        return this.f62759f;
    }

    @Override // p185Ie.BinderC2390i
    /* JADX INFO: renamed from: s */
    public final boolean mo3761s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 == 1) {
            InterfaceC23743a interfaceC23743aMo25901f = mo25901f();
            parcel2.writeNoException();
            C2391j.m3763b(parcel2, interfaceC23743aMo25901f);
            return true;
        }
        if (i10 != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.f62759f);
        return true;
    }
}
