package p206je;

import Ie.i;
import Ie.j;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import p283ne.C5538m;
import p283ne.k0;
import p441ve.a;
import p441ve.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class u extends i implements k0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f61169g = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f61170f;

    public u(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData");
        C5538m.b(bArr.length == 25);
        this.f61170f = Arrays.hashCode(bArr);
    }

    public static byte[] j1(String str) {
        try {
            return str.getBytes(C.ISO88591_NAME);
        } catch (UnsupportedEncodingException e10) {
            throw new AssertionError(e10);
        }
    }

    public abstract byte[] A();

    @Override // p283ne.k0
    public final int d() {
        return this.f61170f;
    }

    public final boolean equals(Object obj) {
        a aVarF;
        if (!(obj instanceof k0)) {
            return false;
        }
        try {
            k0 k0Var = (k0) obj;
            if (k0Var.d() == this.f61170f && (aVarF = k0Var.f()) != null) {
                return Arrays.equals(A(), (byte[]) b.j1(aVarF));
            }
            return false;
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // p283ne.k0
    public final a f() {
        return new b(A());
    }

    public final int hashCode() {
        return this.f61170f;
    }

    @Override // Ie.i
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 == 1) {
            a aVarF = f();
            parcel2.writeNoException();
            j.b(parcel2, aVarF);
            return true;
        }
        if (i10 != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.f61170f);
        return true;
    }
}
