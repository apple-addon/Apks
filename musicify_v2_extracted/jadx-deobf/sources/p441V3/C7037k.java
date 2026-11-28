package p441V3;

import android.net.Uri;
import java.io.IOException;
import p047C3.C0519d0;
import p112F3.C1239A;
import p112F3.C1254l;
import p112F3.C1256n;
import p112F3.InterfaceC1248f;
import p360R3.C4994q;

/* JADX INFO: renamed from: V3.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7037k<T> implements C7036j.d {

    /* JADX INFO: renamed from: b */
    public final C1256n f23741b;

    /* JADX INFO: renamed from: d */
    public final C1239A f23743d;

    /* JADX INFO: renamed from: e */
    public final a<? extends T> f23744e;

    /* JADX INFO: renamed from: f */
    public volatile T f23745f;

    /* JADX INFO: renamed from: c */
    public final int f23742c = 4;

    /* JADX INFO: renamed from: a */
    public final long f23740a = C4994q.f17004g.getAndIncrement();

    /* JADX INFO: renamed from: V3.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a<T> {
        /* JADX INFO: renamed from: a */
        Object mo5617a(Uri uri, C1254l c1254l) throws IOException;
    }

    public C7037k(InterfaceC1248f interfaceC1248f, C1256n c1256n, a aVar) {
        this.f23743d = new C1239A(interfaceC1248f);
        this.f23741b = c1256n;
        this.f23744e = aVar;
    }

    @Override // p441V3.C7036j.d
    public final void load() throws IOException {
        this.f23743d.f3715b = 0L;
        C1254l c1254l = new C1254l(this.f23743d, this.f23741b);
        try {
            c1254l.m2175a();
            Uri uri = this.f23743d.f3714a.getUri();
            uri.getClass();
            this.f23745f = (T) this.f23744e.mo5617a(uri, c1254l);
        } finally {
            C0519d0.m994h(c1254l);
        }
    }

    @Override // p441V3.C7036j.d
    public final void cancelLoad() {
    }
}
