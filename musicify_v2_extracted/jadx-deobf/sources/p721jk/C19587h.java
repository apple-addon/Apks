package p721jk;

import bi.C10077p;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;
import p919vk.AbstractC23862c;

/* JADX INFO: renamed from: jk.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19587h extends AbstractC19983n implements InterfaceC21222a<List<? extends X509Certificate>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19586g f62973a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List<Certificate> f62974b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f62975c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C19587h(C19586g c19586g, List<? extends Certificate> list, String str) {
        super(0);
        this.f62973a = c19586g;
        this.f62974b = list;
        this.f62975c = str;
    }

    @Override // p803oi.InterfaceC21222a
    public final List<? extends X509Certificate> invoke() throws SSLPeerUnverifiedException {
        AbstractC23862c abstractC23862c = this.f62973a.f62972b;
        List<Certificate> listMo29676a = this.f62974b;
        if (abstractC23862c != null) {
            listMo29676a = abstractC23862c.mo29676a(this.f62975c, listMo29676a);
        }
        List<Certificate> list = listMo29676a;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
        for (Certificate certificate : list) {
            C19981l.m26523e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            arrayList.add((X509Certificate) certificate);
        }
        return arrayList;
    }
}
