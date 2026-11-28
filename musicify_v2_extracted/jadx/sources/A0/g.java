package A0;

import Ve.InterfaceC2599b;
import Ve.k;
import android.app.AlertDialog;
import android.os.Bundle;
import java.util.List;
import p042bi.v;
import p186ie.B;
import p186ie.C;
import p186ie.C5065c;
import p245le.b0;
import p506z0.o1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements e, InterfaceC2599b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f105b;

    public /* synthetic */ g(Object obj, Object obj2) {
        this.f104a = obj;
        this.f105b = obj2;
    }

    @Override // Ve.InterfaceC2599b
    public Object c(k kVar) {
        Bundle bundle;
        C5065c c5065c = (C5065c) this.f104a;
        c5065c.getClass();
        return (kVar.o() && (bundle = (Bundle) kVar.k()) != null && bundle.containsKey("google.messenger")) ? c5065c.a((Bundle) this.f105b).q(C.f59786a, B.f59785a) : kVar;
    }

    @Override // A0.e
    public List d(Integer num) {
        List<N0.d> listD = ((e) this.f104a).d(null);
        o1 o1Var = (o1) this.f105b;
        int i10 = o1Var.f86107v;
        if (i10 < 0) {
            return listD;
        }
        return v.u0(listD, N0.c.a(o1Var, num, i10, Integer.valueOf(o1Var.G(i10, o1Var.f86088b))));
    }

    public g(b0 b0Var, AlertDialog alertDialog) {
        this.f104a = alertDialog;
        this.f105b = b0Var;
    }
}
