package p196J4;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p047C3.C0550x;
import p118F9.C1363i;
import p217K4.C3210c;
import p217K4.C3211d;
import p217K4.RunnableC3212e;
import p217K4.RunnableC3213f;
import p434Uf.C6809l0;
import p434Uf.C6811m0;
import p533Zf.C8302v;
import p533Zf.InterfaceFutureC8297q;
import p590d.C18028b;

/* JADX INFO: renamed from: J4.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2539A extends C2754o1 {

    /* JADX INFO: renamed from: t */
    public final HashMap<AbstractServiceC2541A1.a, C3211d> f8068t;

    /* JADX INFO: renamed from: u */
    public final C2806x f8069u;

    public C2539A(Context context, C2806x c2806x, C2805w4 c2805w4, Bundle bundle, Looper looper, C2692e c2692e) {
        super(context, c2806x, c2805w4, bundle, looper, c2692e);
        this.f8068t = new HashMap<>();
        new HashMap();
        this.f8069u = c2806x;
        C6811m0 c6811m0 = C6811m0.f23115g;
    }

    @Override // p196J4.C2754o1
    /* JADX INFO: renamed from: h */
    public final C2544B mo4053h() {
        return this.f8069u;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p196J4.C2754o1, p196J4.C2544B.b
    /* JADX INFO: renamed from: l0 */
    public final C2781s4 mo4054l0() {
        if (this.f8956j == null) {
            return this.f8962p.f8970b;
        }
        C2781s4 c2781s4 = this.f8962p.f8970b;
        c2781s4.getClass();
        HashSet hashSet = new HashSet(c2781s4.f9110a);
        C6809l0 c6809l0 = C2775r4.f9093e;
        for (int i10 = 0; i10 < c6809l0.size(); i10++) {
            hashSet.add(new C2775r4(((Integer) c6809l0.get(i10)).intValue()));
        }
        return new C2781s4(hashSet);
    }

    @Override // p196J4.C2754o1, p196J4.C2544B.b
    /* JADX INFO: renamed from: p0 */
    public final InterfaceFutureC8297q<C2799v4> mo4055p0(C2775r4 c2775r4, Bundle bundle) {
        C3211d c3211d = this.f8956j;
        C2781s4 c2781s4Mo4054l0 = mo4054l0();
        c2781s4Mo4054l0.getClass();
        if (c2781s4Mo4054l0.f9110a.contains(c2775r4)) {
            return super.mo4055p0(c2775r4, bundle);
        }
        if (c3211d == null) {
            return C1363i.m2294e(-4);
        }
        C8302v c8302v = new C8302v();
        String str = c2775r4.f9098b;
        C2818z c2818z = new C2818z(this, c2775r4, bundle, c8302v);
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("action cannot be empty");
        }
        C3211d.f fVar = c3211d.f10659a;
        if (!fVar.f10668b.isConnected()) {
            throw new IllegalStateException("Cannot send a custom action (" + str + ") with extras " + bundle + " because the browser is not connected to the service.");
        }
        C3211d.i iVar = fVar.f10672f;
        if (iVar == null) {
            C0550x.m1061f("The connected service doesn't support sendCustomAction.");
            fVar.f10670d.post(new RunnableC3212e(c2818z, str, bundle));
            return c8302v;
        }
        C3211d.d dVar = new C3211d.d(str, bundle, c2818z, fVar.f10670d);
        try {
            Messenger messenger = fVar.f10673g;
            messenger.getClass();
            Bundle bundle2 = new Bundle();
            bundle2.putString("data_custom_action", str);
            bundle2.putBundle("data_custom_action_extras", bundle);
            bundle2.putParcelable("data_result_receiver", C3210c.m5062a(dVar, C18028b.CREATOR));
            iVar.m5068a(9, bundle2, messenger);
            return c8302v;
        } catch (RemoteException e10) {
            String str2 = "Remote error sending a custom action: action=" + str + ", extras=" + bundle;
            synchronized (C0550x.f1826a) {
                C0550x.m1056a(str2, e10);
                fVar.f10670d.post(new RunnableC3213f(c2818z, str, bundle));
                return c8302v;
            }
        }
    }

    @Override // p196J4.C2754o1, p196J4.C2544B.b
    public final void release() {
        HashMap<AbstractServiceC2541A1.a, C3211d> map = this.f8068t;
        Iterator<C3211d> it = map.values().iterator();
        while (it.hasNext()) {
            it.next().m5064a();
        }
        map.clear();
        super.release();
    }
}
