package p783nk;

import bi.C10077p;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p721jk.C19598s;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: nk.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20917i extends AbstractC19983n implements InterfaceC21222a<List<? extends X509Certificate>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20915g f67886a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20917i(C20915g c20915g) {
        super(0);
        this.f67886a = c20915g;
    }

    @Override // p803oi.InterfaceC21222a
    public final List<? extends X509Certificate> invoke() {
        C19598s c19598s = this.f67886a.f67869e;
        C19981l.m26522d(c19598s);
        List<Certificate> listM26020a = c19598s.m26020a();
        ArrayList arrayList = new ArrayList(C10077p.m14397A(listM26020a, 10));
        for (Certificate certificate : listM26020a) {
            C19981l.m26523e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            arrayList.add((X509Certificate) certificate);
        }
        return arrayList;
    }
}
