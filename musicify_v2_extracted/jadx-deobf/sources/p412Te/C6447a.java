package p412Te;

import ae.C8492b;
import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import je.C19512b;
import ke.AbstractC19926g;
import ne.AbstractC20834b;
import ne.AbstractC20844g;
import ne.C20810D;
import ne.C20838d;
import ne.C20856m;
import p144Ge.C1668c;
import p391Se.InterfaceC6199f;
import p750le.BinderC20341O;
import p750le.RunnableC20340N;

/* JADX INFO: renamed from: Te.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6447a extends AbstractC20844g<C6452f> implements InterfaceC6199f {

    /* JADX INFO: renamed from: f0 */
    public final boolean f21721f0;

    /* JADX INFO: renamed from: g0 */
    public final C20838d f21722g0;

    /* JADX INFO: renamed from: h0 */
    public final Bundle f21723h0;

    /* JADX INFO: renamed from: i0 */
    public final Integer f21724i0;

    public C6447a(Context context, Looper looper, C20838d c20838d, Bundle bundle, AbstractC19926g.a aVar, AbstractC19926g.b bVar) {
        super(context, looper, 44, c20838d, aVar, bVar);
        this.f21721f0 = true;
        this.f21722g0 = c20838d;
        this.f21723h0 = bundle;
        this.f21724i0 = c20838d.f67631h;
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: A */
    public final String mo1500A() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: B */
    public final String mo1501B() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // p391Se.InterfaceC6199f
    /* JADX INFO: renamed from: f */
    public final void mo8462f() {
        m27403l(new AbstractC20834b.d(this));
    }

    @Override // ne.AbstractC20834b, ke.C19920a.f
    /* JADX INFO: renamed from: g */
    public final boolean mo1503g() {
        return this.f21721f0;
    }

    @Override // ne.AbstractC20834b, ke.C19920a.f
    /* JADX INFO: renamed from: m */
    public final int mo1504m() {
        return 12451000;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p391Se.InterfaceC6199f
    /* JADX INFO: renamed from: p */
    public final void mo8463p(BinderC20341O binderC20341O) {
        try {
            try {
                Account account = this.f21722g0.f67624a;
                if (account == null) {
                    account = new Account("<<default account>>", "com.google");
                }
                GoogleSignInAccount googleSignInAccountM11012b = "<<default account>>".equals(account.name) ? C8492b.m11010a(this.f67607c).m11012b() : null;
                Integer num = this.f21724i0;
                C20856m.m27427h(num);
                C20810D c20810d = new C20810D(2, account, num.intValue(), googleSignInAccountM11012b);
                C6452f c6452f = (C6452f) m27411z();
                C6455i c6455i = new C6455i(1, c20810d);
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(c6452f.f5438g);
                int i10 = C1668c.f5439a;
                parcelObtain.writeInt(1);
                c6455i.writeToParcel(parcelObtain, 0);
                parcelObtain.writeStrongBinder(binderC20341O);
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    c6452f.f5437f.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain.recycle();
                    parcelObtain2.recycle();
                }
            } catch (RemoteException unused) {
                binderC20341O.f66010g.post(new RunnableC20340N(binderC20341O, new C6457k(1, new C19512b(8, null, null), null)));
            }
        } catch (RemoteException unused2) {
        }
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: s */
    public final IInterface mo1505s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof C6452f ? (C6452f) iInterfaceQueryLocalInterface : new C6452f(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: x */
    public final Bundle mo1506x() {
        C20838d c20838d = this.f21722g0;
        boolean zEquals = this.f67607c.getPackageName().equals(c20838d.f67628e);
        Bundle bundle = this.f21723h0;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", c20838d.f67628e);
        }
        return bundle;
    }
}
