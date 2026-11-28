package J4;

import C3.C0996n;
import C3.C1005x;
import K4.C1624d;
import android.os.Bundle;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: J4.n3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ServiceC1438n3 extends K4.g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final K4.B f8832j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final G2 f8833k;
    public final C1419k<K4.B.b> l;

    public ServiceC1438n3(G2 g10) {
        this.f8832j = K4.B.a(g10.f8082f);
        this.f8833k = g10;
        this.l = new C1419k<>(g10);
    }

    @Override // K4.g
    public K4.g.b c(String str, int i10, Bundle bundle) {
        K4.B.b bVar;
        K4.g.f fVar = this.f10565a;
        fVar.getClass();
        K4.g gVar = K4.g.this;
        K4.g.c cVar = gVar.f10570f;
        if (cVar == null) {
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }
        if (cVar == gVar.f10567c) {
            K4.g.d.a aVar = fVar.f10589b;
            aVar.getClass();
            bVar = new K4.B.b(aVar.getCurrentBrowserInfo());
        } else {
            bVar = cVar.f10583d;
        }
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        final C1452q2.e eVarK = k(bVar, bundle);
        final AtomicReference atomicReference = new AtomicReference();
        final C0996n c0996n = new C0996n();
        C3.d0.S(this.f8833k.l, new Runnable() { // from class: J4.m3
            @Override // java.lang.Runnable
            public final void run() {
                atomicReference.set(this.f8751a.f8833k.s(eVarK));
                c0996n.d();
            }
        });
        try {
            c0996n.a();
            C1452q2.c cVar2 = (C1452q2.c) atomicReference.get();
            cVar2.getClass();
            this.l.a(bVar, eVarK, cVar2.f8953a, cVar2.f8954b);
            return k4.f8686a;
        } catch (InterruptedException e10) {
            C1005x.e("Couldn't get a result from onConnect", e10);
            return null;
        }
    }

    @Override // K4.g
    public void d(String str, K4.g.C0092g<List<C1624d.h>> c0092g) {
        c0092g.f(null);
    }

    public C1452q2.e k(K4.B.b bVar, Bundle bundle) {
        boolean zB = this.f8832j.b(bVar);
        Uf.L<String> l = C1463t.f9003a;
        Math.max(0, bundle.getInt("androidx.media.utils.MediaBrowserCompat.extras.CUSTOM_BROWSER_ACTION_LIMIT", 0));
        return new C1452q2.e(bVar, 0, 0, zB, null, bundle);
    }

    public final void l(K4.A.h hVar) {
        attachBaseContext(this.f8833k.f8082f);
        onCreate();
        if (hVar == null) {
            throw new IllegalArgumentException("Session token may not be null");
        }
        if (this.f10572h != null) {
            throw new IllegalStateException("The session token has already been set");
        }
        this.f10572h = hVar;
        K4.g.f fVar = this.f10565a;
        fVar.getClass();
        K4.g gVar = K4.g.this;
        gVar.f10571g.a(new K4.k(fVar, hVar));
    }
}
