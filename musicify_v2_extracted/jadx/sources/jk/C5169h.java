package jk;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: renamed from: jk.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5169h extends kotlin.jvm.internal.n implements p308oi.a<List<? extends X509Certificate>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C5168g f61380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<Certificate> f61381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f61382c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5169h(C5168g c5168g, List<? extends Certificate> list, String str) {
        super(0);
        this.f61380a = c5168g;
        this.f61381b = list;
        this.f61382c = str;
    }

    @Override // p308oi.a
    public final List<? extends X509Certificate> invoke() throws SSLPeerUnverifiedException {
        vk.c cVar = this.f61380a.f61379b;
        List<Certificate> listA = this.f61381b;
        if (cVar != null) {
            listA = cVar.a(this.f61382c, listA);
        }
        List<Certificate> list = listA;
        ArrayList arrayList = new ArrayList(p042bi.p.A(list, 10));
        for (Certificate certificate : list) {
            kotlin.jvm.internal.l.e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            arrayList.add((X509Certificate) certificate);
        }
        return arrayList;
    }
}
