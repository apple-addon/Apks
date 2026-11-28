package p327Pc;

import java.io.InputStream;
import java.net.URL;
import p183Ic.C2364i;
import p306Oc.C4453j;
import p306Oc.C4465v;
import p306Oc.InterfaceC4461r;
import p306Oc.InterfaceC4462s;

/* JADX INFO: renamed from: Pc.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4610f implements InterfaceC4461r<URL, InputStream> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4461r<C4453j, InputStream> f15585a;

    /* JADX INFO: renamed from: Pc.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC4462s<URL, InputStream> {
        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<URL, InputStream> mo6762c(C4465v c4465v) {
            return new C4610f(c4465v.m6792b(C4453j.class, InputStream.class));
        }
    }

    public C4610f(InterfaceC4461r<C4453j, InputStream> interfaceC4461r) {
        this.f15585a = interfaceC4461r;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo6759a(URL url) {
        return true;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: b */
    public final InterfaceC4461r.a<InputStream> mo6760b(URL url, int i10, int i11, C2364i c2364i) {
        return this.f15585a.mo6760b(new C4453j(url), i10, i11, c2364i);
    }
}
