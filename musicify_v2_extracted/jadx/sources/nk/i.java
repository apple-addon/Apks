package nk;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import jk.s;
import kotlin.jvm.internal.n;
import p042bi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends n implements p308oi.a<List<? extends X509Certificate>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f66223a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(g gVar) {
        super(0);
        this.f66223a = gVar;
    }

    @Override // p308oi.a
    public final List<? extends X509Certificate> invoke() {
        s sVar = this.f66223a.f66207e;
        kotlin.jvm.internal.l.d(sVar);
        List<Certificate> listA = sVar.a();
        ArrayList arrayList = new ArrayList(p.A(listA, 10));
        for (Certificate certificate : listA) {
            kotlin.jvm.internal.l.e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            arrayList.add((X509Certificate) certificate);
        }
        return arrayList;
    }
}
