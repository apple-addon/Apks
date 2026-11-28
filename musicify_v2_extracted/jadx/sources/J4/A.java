package J4;

import C3.C1005x;
import K4.C1623c;
import K4.C1624d;
import K4.RunnableC1625e;
import K4.RunnableC1626f;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A extends C1441o1 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final HashMap<A1.a, C1624d> f7977t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C1483x f7978u;

    public A(Context context, C1483x c1483x, w4 w4Var, Bundle bundle, Looper looper, C1389e c1389e) {
        super(context, c1483x, w4Var, bundle, looper, c1389e);
        this.f7977t = new HashMap<>();
        new HashMap();
        this.f7978u = c1483x;
        Uf.m0 m0Var = Uf.m0.f22823g;
    }

    @Override // J4.C1441o1
    public final B h() {
        return this.f7978u;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // J4.C1441o1, J4.B.b
    public final s4 l0() {
        if (this.f8851j == null) {
            return this.f8856p.f8864b;
        }
        s4 s4Var = this.f8856p.f8864b;
        s4Var.getClass();
        HashSet hashSet = new HashSet(s4Var.f9002a);
        Uf.l0 l0Var = r4.f8985e;
        for (int i10 = 0; i10 < l0Var.size(); i10++) {
            hashSet.add(new r4(((Integer) l0Var.get(i10)).intValue()));
        }
        return new s4(hashSet);
    }

    @Override // J4.C1441o1, J4.B.b
    public final Zf.q<v4> p0(r4 r4Var, Bundle bundle) {
        C1624d c1624d = this.f8851j;
        s4 s4VarL0 = l0();
        s4VarL0.getClass();
        if (s4VarL0.f9002a.contains(r4Var)) {
            return super.p0(r4Var, bundle);
        }
        if (c1624d == null) {
            return F9.i.e(-4);
        }
        Zf.v vVar = new Zf.v();
        String str = r4Var.f8990b;
        C1493z c1493z = new C1493z(this, r4Var, bundle, vVar);
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("action cannot be empty");
        }
        C1624d.f fVar = c1624d.f10537a;
        if (!fVar.f10546b.isConnected()) {
            throw new IllegalStateException("Cannot send a custom action (" + str + ") with extras " + bundle + " because the browser is not connected to the service.");
        }
        C1624d.i iVar = fVar.f10550f;
        if (iVar == null) {
            C1005x.f("The connected service doesn't support sendCustomAction.");
            fVar.f10548d.post(new RunnableC1625e(c1493z, str, bundle));
            return vVar;
        }
        C1624d.C0091d c0091d = new C1624d.C0091d(str, bundle, c1493z, fVar.f10548d);
        try {
            Messenger messenger = fVar.f10551g;
            messenger.getClass();
            Bundle bundle2 = new Bundle();
            bundle2.putString("data_custom_action", str);
            bundle2.putBundle("data_custom_action_extras", bundle);
            bundle2.putParcelable("data_result_receiver", C1623c.a(c0091d, p067d.b.CREATOR));
            iVar.a(9, bundle2, messenger);
            return vVar;
        } catch (RemoteException e10) {
            String str2 = "Remote error sending a custom action: action=" + str + ", extras=" + bundle;
            synchronized (C1005x.f1832a) {
                C1005x.a(str2, e10);
                fVar.f10548d.post(new RunnableC1626f(c1493z, str, bundle));
                return vVar;
            }
        }
    }

    @Override // J4.C1441o1, J4.B.b
    public final void release() {
        HashMap<A1.a, C1624d> map = this.f7977t;
        Iterator<C1624d> it = map.values().iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        map.clear();
        super.release();
    }
}
