package p196J4;

import android.os.Bundle;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p047C3.C0519d0;
import p047C3.C0538n;
import p047C3.C0550x;
import p217K4.AbstractServiceC3214g;
import p217K4.C3202A;
import p217K4.C3203B;
import p217K4.C3211d;
import p217K4.RunnableC3218k;
import p434Uf.AbstractC6772L;

/* JADX INFO: renamed from: J4.n3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ServiceC2750n3 extends AbstractServiceC3214g {

    /* JADX INFO: renamed from: j */
    public final C3203B f8936j;

    /* JADX INFO: renamed from: k */
    public final C2572G2 f8937k;

    /* JADX INFO: renamed from: l */
    public final C2728k<C3203B.b> f8938l;

    public ServiceC2750n3(C2572G2 c2572g2) {
        this.f8936j = C3203B.m5051a(c2572g2.f8173f);
        this.f8937k = c2572g2;
        this.f8938l = new C2728k<>(c2572g2);
    }

    @Override // p217K4.AbstractServiceC3214g
    /* JADX INFO: renamed from: c */
    public AbstractServiceC3214g.b mo4242c(String str, int i10, Bundle bundle) {
        C3203B.b bVar;
        AbstractServiceC3214g.f fVar = this.f10687a;
        fVar.getClass();
        AbstractServiceC3214g abstractServiceC3214g = AbstractServiceC3214g.this;
        AbstractServiceC3214g.c cVar = abstractServiceC3214g.f10692f;
        if (cVar == null) {
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }
        if (cVar == abstractServiceC3214g.f10689c) {
            AbstractServiceC3214g.d.a aVar = fVar.f10711b;
            aVar.getClass();
            bVar = new C3203B.b(aVar.getCurrentBrowserInfo());
        } else {
            bVar = cVar.f10705d;
        }
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        final C2767q2.e eVarMo4249k = mo4249k(bVar, bundle);
        final AtomicReference atomicReference = new AtomicReference();
        final C0538n c0538n = new C0538n();
        C0519d0.m974S(this.f8937k.f8179l, new Runnable() { // from class: J4.m3
            @Override // java.lang.Runnable
            public final void run() {
                atomicReference.set(this.f8853a.f8937k.m4228s(eVarMo4249k));
                c0538n.m1038d();
            }
        });
        try {
            c0538n.m1035a();
            C2767q2.c cVar2 = (C2767q2.c) atomicReference.get();
            cVar2.getClass();
            this.f8938l.m4459a(bVar, eVarMo4249k, cVar2.f9061a, cVar2.f9062b);
            return C2733k4.f8785a;
        } catch (InterruptedException e10) {
            C0550x.m1060e("Couldn't get a result from onConnect", e10);
            return null;
        }
    }

    @Override // p217K4.AbstractServiceC3214g
    /* JADX INFO: renamed from: d */
    public void mo4243d(String str, AbstractServiceC3214g.g<List<C3211d.h>> gVar) {
        gVar.m5076f(null);
    }

    /* JADX INFO: renamed from: k */
    public C2767q2.e mo4249k(C3203B.b bVar, Bundle bundle) {
        boolean zM5052b = this.f8936j.m5052b(bVar);
        AbstractC6772L<String> abstractC6772L = C2782t.f9111a;
        Math.max(0, bundle.getInt("androidx.media.utils.MediaBrowserCompat.extras.CUSTOM_BROWSER_ACTION_LIMIT", 0));
        return new C2767q2.e(bVar, 0, 0, zM5052b, null, bundle);
    }

    /* JADX INFO: renamed from: l */
    public final void m4522l(C3202A.h hVar) {
        attachBaseContext(this.f8937k.f8173f);
        onCreate();
        if (hVar == null) {
            throw new IllegalArgumentException("Session token may not be null");
        }
        if (this.f10694h != null) {
            throw new IllegalStateException("The session token has already been set");
        }
        this.f10694h = hVar;
        AbstractServiceC3214g.f fVar = this.f10687a;
        fVar.getClass();
        AbstractServiceC3214g abstractServiceC3214g = AbstractServiceC3214g.this;
        abstractServiceC3214g.f10693g.m5079a(new RunnableC3218k(fVar, hVar));
    }
}
