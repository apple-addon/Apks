package Pc;

import Ic.i;
import Oc.j;
import Oc.r;
import Oc.s;
import Oc.v;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements r<URL, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r<j, InputStream> f15394a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements s<URL, InputStream> {
        @Override // Oc.s
        public final r<URL, InputStream> c(v vVar) {
            return new f(vVar.b(j.class, InputStream.class));
        }
    }

    public f(r<j, InputStream> rVar) {
        this.f15394a = rVar;
    }

    @Override // Oc.r
    public final /* bridge */ /* synthetic */ boolean a(URL url) {
        return true;
    }

    @Override // Oc.r
    public final r.a<InputStream> b(URL url, int i10, int i11, i iVar) {
        return this.f15394a.b(new j(url), i10, i11, iVar);
    }
}
