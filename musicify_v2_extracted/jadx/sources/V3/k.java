package V3;

import C3.d0;
import F3.A;
import R3.C1867q;
import android.net.Uri;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k<T> implements j.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F3.n f23437b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A f23439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a<? extends T> f23440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile T f23441f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23438c = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f23436a = C1867q.f16792g.getAndIncrement();

    /* JADX INFO: compiled from: MusicApp */
    public interface a<T> {
        Object a(Uri uri, F3.l lVar) throws IOException;
    }

    public k(F3.f fVar, F3.n nVar, a aVar) {
        this.f23439d = new A(fVar);
        this.f23437b = nVar;
        this.f23440e = aVar;
    }

    @Override // V3.j.d
    public final void load() throws IOException {
        this.f23439d.f3705b = 0L;
        F3.l lVar = new F3.l(this.f23439d, this.f23437b);
        try {
            lVar.a();
            Uri uri = this.f23439d.f3704a.getUri();
            uri.getClass();
            this.f23441f = (T) this.f23440e.a(uri, lVar);
        } finally {
            d0.h(lVar);
        }
    }

    @Override // V3.j.d
    public final void cancelLoad() {
    }
}
