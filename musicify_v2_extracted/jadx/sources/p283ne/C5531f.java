package p283ne;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.common.api.Scope;
import p206je.C5157d;
import p304oe.a;

/* JADX INFO: renamed from: ne.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5531f extends a {
    public static final Parcelable.Creator<C5531f> CREATOR = new b0();

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final Scope[] f65993L = new Scope[0];

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final C5157d[] f65994M = new C5157d[0];

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final String f65995H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f65997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f65998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f65999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IBinder f66000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Scope[] f66001f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bundle f66002g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Account f66003h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C5157d[] f66004j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C5157d[] f66005k;
    public final boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f66006x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f66007y;

    public C5531f(int i10, int i11, int i12, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, C5157d[] c5157dArr, C5157d[] c5157dArr2, boolean z10, int i13, boolean z11, String str2) {
        scopeArr = scopeArr == null ? f65993L : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        C5157d[] c5157dArr3 = f65994M;
        c5157dArr = c5157dArr == null ? c5157dArr3 : c5157dArr;
        c5157dArr2 = c5157dArr2 == null ? c5157dArr3 : c5157dArr2;
        this.f65996a = i10;
        this.f65997b = i11;
        this.f65998c = i12;
        if ("com.google.android.gms".equals(str)) {
            this.f65999d = "com.google.android.gms";
        } else {
            this.f65999d = str;
        }
        if (i10 < 2) {
            Account accountB = null;
            if (iBinder != null) {
                int i14 = InterfaceC5534i.a.f66022f;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                InterfaceC5534i i0Var = iInterfaceQueryLocalInterface instanceof InterfaceC5534i ? (InterfaceC5534i) iInterfaceQueryLocalInterface : new i0(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
                int i15 = BinderC5526a.f65935g;
                if (i0Var != null) {
                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        accountB = i0Var.b();
                    } catch (RemoteException unused) {
                    } finally {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    }
                }
            }
            this.f66003h = accountB;
        } else {
            this.f66000e = iBinder;
            this.f66003h = account;
        }
        this.f66001f = scopeArr;
        this.f66002g = bundle;
        this.f66004j = c5157dArr;
        this.f66005k = c5157dArr2;
        this.l = z10;
        this.f66006x = i13;
        this.f66007y = z11;
        this.f65995H = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        b0.a(this, parcel, i10);
    }
}
