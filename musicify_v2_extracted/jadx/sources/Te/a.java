package Te;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import p206je.C5155b;
import p245le.N;
import p245le.O;
import p283ne.AbstractC5527b;
import p283ne.AbstractC5532g;
import p283ne.C5529d;
import p283ne.C5538m;
import p283ne.D;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends AbstractC5532g<f> implements Se.f {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final boolean f21455f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final C5529d f21456g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final Bundle f21457h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final Integer f21458i0;

    public a(Context context, Looper looper, C5529d c5529d, Bundle bundle, ke.g.a aVar, ke.g.b bVar) {
        super(context, looper, 44, c5529d, aVar, bVar);
        this.f21455f0 = true;
        this.f21456g0 = c5529d;
        this.f21457h0 = bundle;
        this.f21458i0 = c5529d.f65974h;
    }

    @Override // p283ne.AbstractC5527b
    public final String A() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // p283ne.AbstractC5527b
    public final String B() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // Se.f
    public final void f() {
        l(new AbstractC5527b.d(this));
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final boolean g() {
        return this.f21455f0;
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final int m() {
        return 12451000;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Se.f
    public final void p(O o10) {
        try {
            try {
                Account account = this.f21456g0.f65967a;
                if (account == null) {
                    account = new Account("<<default account>>", "com.google");
                }
                GoogleSignInAccount googleSignInAccountB = "<<default account>>".equals(account.name) ? p016ae.b.a(this.f65951c).b() : null;
                Integer num = this.f21458i0;
                C5538m.h(num);
                D d10 = new D(2, account, num.intValue(), googleSignInAccountB);
                f fVar = (f) z();
                i iVar = new i(1, d10);
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(fVar.f5397g);
                int i10 = Ge.c.f5398a;
                parcelObtain.writeInt(1);
                iVar.writeToParcel(parcelObtain, 0);
                parcelObtain.writeStrongBinder(o10);
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    fVar.f5396f.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain.recycle();
                    parcelObtain2.recycle();
                }
            } catch (RemoteException unused) {
                o10.f64368g.post(new N(o10, new k(1, new C5155b(8, null, null), null)));
            }
        } catch (RemoteException unused2) {
        }
    }

    @Override // p283ne.AbstractC5527b
    public final IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof f ? (f) iInterfaceQueryLocalInterface : new f(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    @Override // p283ne.AbstractC5527b
    public final Bundle x() {
        C5529d c5529d = this.f21456g0;
        boolean zEquals = this.f65951c.getPackageName().equals(c5529d.f65971e);
        Bundle bundle = this.f21457h0;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", c5529d.f65971e);
        }
        return bundle;
    }
}
