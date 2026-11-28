package Ak;

import Nj.C1709l;
import Ve.InterfaceC2602e;
import android.os.Bundle;
import com.google.android.gms.internal.cast.C4377d0;
import com.google.android.gms.internal.cast.C4507t3;
import com.google.android.gms.internal.cast.N2;
import com.google.android.gms.internal.cast.Z;
import p060ce.C3203c;
import p146ge.C4993b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements InterfaceC0952f, Dh.e, InterfaceC2602e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f685a;

    public /* synthetic */ s(Object obj) {
        this.f685a = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        Throwable throwable = (Throwable) obj;
        kotlin.jvm.internal.l.g(throwable, "throwable");
        p379s8.a aVar = ((E8.e) this.f685a).f3271d;
        E8.i iVar = new E8.i(A.b.e("DownloadManagerV3 ", throwable.getMessage()));
        aVar.getClass();
        iVar.getMessage();
        p080dc.c.c(iVar);
    }

    @Override // Ve.InterfaceC2602e
    public void b(Ve.k kVar) {
        C3203c c3203c;
        Z z10 = (Z) this.f685a;
        z10.getClass();
        boolean zO = kVar.o();
        C4993b c4993b = Z.f53037m;
        if (zO) {
            Bundle bundle = (Bundle) kVar.k();
            boolean z11 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            c4993b.a("The module-to-client output switcher flag %s", true != z11 ? "not existed" : "existed");
            if (z11) {
                z10.f53043k = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            }
        }
        boolean z12 = z10.f53043k;
        if (z10.f53038f == null || (c3203c = z10.f53039g) == null) {
            return;
        }
        boolean z13 = z12 && c3203c.f37255y;
        N4.q.a aVar = new N4.q.a();
        aVar.f12885b = z13;
        boolean z14 = c3203c.l;
        aVar.f12887d = z14;
        boolean z15 = c3203c.f37253k;
        aVar.f12886c = z15;
        aVar.f12888e = c3203c.f37243T;
        N4.m.l(new N4.q(aVar));
        boolean z16 = z10.f53042j;
        c4993b.c("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(z16), Boolean.valueOf(z13), Boolean.valueOf(z14), Boolean.valueOf(z15));
        C4377d0 c4377d0 = z10.f53041i;
        if (c4377d0 != null) {
            c4377d0.f53106f = z16 && z13;
        }
        if (z16 && z13) {
            C4507t3.a(N2.CAST_OUTPUT_SWITCHER_ENABLED);
        }
        if (z14) {
            C4507t3.a(N2.CAST_TRANSFER_TO_LOCAL_ENABLED);
        }
    }

    @Override // Ak.InterfaceC0952f
    public void c(InterfaceC0950d call, Throwable th2) {
        kotlin.jvm.internal.l.g(call, "call");
        ((C1709l) this.f685a).resumeWith(p020ai.r.a(th2));
    }

    @Override // Ak.InterfaceC0952f
    public void g(InterfaceC0950d call, E e10) {
        kotlin.jvm.internal.l.g(call, "call");
        ((C1709l) this.f685a).resumeWith(e10);
    }

    public s() {
        this.f685a = new L3.e(5, 1.0f, false);
    }
}
