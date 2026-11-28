package D1;

import Nj.H;
import Nj.L0;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bi.e f2506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1041a f2507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f2508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f2509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f2510e;

    public i(Bi.e eVar, C1041a c1041a) {
        z zVar = j.f2511a;
        z zVar2 = j.f2511a;
        p108ei.f fVar = p108ei.f.f57341a;
        m mVar = new m();
        H.a(m.f2512a.plus(H1.j.f6001a).plus(fVar).plus(new L0(null)));
        t tVar = new t();
        this.f2506a = eVar;
        this.f2507b = c1041a;
        this.f2508c = zVar;
        this.f2509d = mVar;
        this.f2510e = tVar;
        new g(this, 0);
    }

    @Override // D1.f.a
    public final A a(f fVar, p pVar, int i10, int i11) {
        C1041a c1041a = this.f2507b;
        c1041a.getClass();
        int i12 = c1041a.f2494a;
        p pVar2 = (i12 == 0 || i12 == Integer.MAX_VALUE) ? pVar : new p(p425ui.j.h(pVar.f2521a + i12, 1, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE));
        this.f2506a.getClass();
        return b(new x(fVar, pVar2, i10, i11, null));
    }

    public final A b(x xVar) {
        z zVar = this.f2508c;
        int i10 = 0;
        h hVar = new h(this, i10, xVar);
        synchronized (zVar.f2537a) {
            A aC = zVar.f2538b.c(xVar);
            if (aC != null) {
                if (aC.c()) {
                    return aC;
                }
                zVar.f2538b.e(xVar);
            }
            try {
                A a10 = (A) hVar.invoke(new y(zVar, i10, xVar));
                synchronized (zVar.f2537a) {
                    try {
                        if (zVar.f2538b.c(xVar) == null && a10.c()) {
                            zVar.f2538b.d(xVar, a10);
                        }
                        Unit unit = Unit.f62964a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return a10;
            } catch (Exception e10) {
                throw new IllegalStateException("Could not load font", e10);
            }
        }
    }
}
