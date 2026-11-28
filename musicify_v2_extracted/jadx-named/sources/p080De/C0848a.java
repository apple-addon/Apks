package p080De;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.text.TextUtils;
import ke.AbstractC19926g;
import ne.AbstractC20844g;
import ne.C20838d;
import ne.C20863t;
import p471Wd.C7470b;
import p471Wd.C7471c;

/* JADX INFO: renamed from: De.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0848a extends AbstractC20844g {

    /* JADX INFO: renamed from: f0 */
    public final Bundle f2855f0;

    public C0848a(Context context, Looper looper, C20838d c20838d, C7471c c7471c, AbstractC19926g.a aVar, AbstractC19926g.b bVar) {
        super(context, looper, 16, c20838d, aVar, bVar);
        if (c7471c != null) {
            throw null;
        }
        this.f2855f0 = new Bundle();
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: A */
    public final String mo1500A() {
        return "com.google.android.gms.auth.api.internal.IAuthService";
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: B */
    public final String mo1501B() {
        return "com.google.android.gms.auth.service.START";
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: F */
    public final boolean mo1502F() {
        return true;
    }

    @Override // ne.AbstractC20834b, ke.C19920a.f
    /* JADX INFO: renamed from: g */
    public final boolean mo1503g() {
        C20838d c20838d = this.f67672c0;
        Account account = c20838d.f67624a;
        if (TextUtils.isEmpty(account != null ? account.name : null)) {
            return false;
        }
        if (((C20863t) c20838d.f67627d.get(C7470b.f25334a)) == null) {
            return !c20838d.f67625b.isEmpty();
        }
        throw null;
    }

    @Override // ne.AbstractC20834b, ke.C19920a.f
    /* JADX INFO: renamed from: m */
    public final int mo1504m() {
        return 12451000;
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: s */
    public final /* synthetic */ IInterface mo1505s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.internal.IAuthService");
        return iInterfaceQueryLocalInterface instanceof C0849b ? (C0849b) iInterfaceQueryLocalInterface : new C0849b(iBinder);
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: x */
    public final Bundle mo1506x() {
        return this.f2855f0;
    }
}
