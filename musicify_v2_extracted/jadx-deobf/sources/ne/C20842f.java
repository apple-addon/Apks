package ne;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.common.api.Scope;
import je.C19514d;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ne.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20842f extends AbstractC21206a {
    public static final Parcelable.Creator<C20842f> CREATOR = new C20835b0();

    /* JADX INFO: renamed from: L */
    public static final Scope[] f67650L = new Scope[0];

    /* JADX INFO: renamed from: M */
    public static final C19514d[] f67651M = new C19514d[0];

    /* JADX INFO: renamed from: H */
    public final String f67652H;

    /* JADX INFO: renamed from: a */
    public final int f67653a;

    /* JADX INFO: renamed from: b */
    public final int f67654b;

    /* JADX INFO: renamed from: c */
    public final int f67655c;

    /* JADX INFO: renamed from: d */
    public String f67656d;

    /* JADX INFO: renamed from: e */
    public IBinder f67657e;

    /* JADX INFO: renamed from: f */
    public Scope[] f67658f;

    /* JADX INFO: renamed from: g */
    public Bundle f67659g;

    /* JADX INFO: renamed from: h */
    public Account f67660h;

    /* JADX INFO: renamed from: j */
    public C19514d[] f67661j;

    /* JADX INFO: renamed from: k */
    public C19514d[] f67662k;

    /* JADX INFO: renamed from: l */
    public final boolean f67663l;

    /* JADX INFO: renamed from: x */
    public final int f67664x;

    /* JADX INFO: renamed from: y */
    public boolean f67665y;

    public C20842f(int i10, int i11, int i12, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, C19514d[] c19514dArr, C19514d[] c19514dArr2, boolean z10, int i13, boolean z11, String str2) {
        scopeArr = scopeArr == null ? f67650L : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        C19514d[] c19514dArr3 = f67651M;
        c19514dArr = c19514dArr == null ? c19514dArr3 : c19514dArr;
        c19514dArr2 = c19514dArr2 == null ? c19514dArr3 : c19514dArr2;
        this.f67653a = i10;
        this.f67654b = i11;
        this.f67655c = i12;
        if ("com.google.android.gms".equals(str)) {
            this.f67656d = "com.google.android.gms";
        } else {
            this.f67656d = str;
        }
        if (i10 < 2) {
            Account accountMo27417b = null;
            if (iBinder != null) {
                int i14 = InterfaceC20848i.a.f67680f;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                InterfaceC20848i c20849i0 = iInterfaceQueryLocalInterface instanceof InterfaceC20848i ? (InterfaceC20848i) iInterfaceQueryLocalInterface : new C20849i0(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
                int i15 = BinderC20832a.f67591g;
                if (c20849i0 != null) {
                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        accountMo27417b = c20849i0.mo27417b();
                    } catch (RemoteException unused) {
                    } finally {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    }
                }
            }
            this.f67660h = accountMo27417b;
        } else {
            this.f67657e = iBinder;
            this.f67660h = account;
        }
        this.f67658f = scopeArr;
        this.f67659g = bundle;
        this.f67661j = c19514dArr;
        this.f67662k = c19514dArr2;
        this.f67663l = z10;
        this.f67664x = i13;
        this.f67665y = z11;
        this.f67652H = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        C20835b0.m27412a(this, parcel, i10);
    }
}
