package De;

import Wd.c;
import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.text.TextUtils;
import p227ke.g;
import p283ne.AbstractC5532g;
import p283ne.C5529d;
import p283ne.C5544t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends AbstractC5532g {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Bundle f2853f0;

    public a(Context context, Looper looper, C5529d c5529d, c cVar, g.a aVar, g.b bVar) {
        super(context, looper, 16, c5529d, aVar, bVar);
        if (cVar != null) {
            throw null;
        }
        this.f2853f0 = new Bundle();
    }

    @Override // p283ne.AbstractC5527b
    public final String A() {
        return "com.google.android.gms.auth.api.internal.IAuthService";
    }

    @Override // p283ne.AbstractC5527b
    public final String B() {
        return "com.google.android.gms.auth.service.START";
    }

    @Override // p283ne.AbstractC5527b
    public final boolean F() {
        return true;
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final boolean g() {
        C5529d c5529d = this.f66014c0;
        Account account = c5529d.f65967a;
        if (TextUtils.isEmpty(account != null ? account.name : null)) {
            return false;
        }
        if (((C5544t) c5529d.f65970d.get(Wd.b.f24999a)) == null) {
            return !c5529d.f65968b.isEmpty();
        }
        throw null;
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final int m() {
        return 12451000;
    }

    @Override // p283ne.AbstractC5527b
    public final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.internal.IAuthService");
        return iInterfaceQueryLocalInterface instanceof b ? (b) iInterfaceQueryLocalInterface : new b(iBinder);
    }

    @Override // p283ne.AbstractC5527b
    public final Bundle x() {
        return this.f2853f0;
    }
}
