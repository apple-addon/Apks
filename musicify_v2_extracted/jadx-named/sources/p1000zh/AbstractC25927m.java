package p1000zh;

import java.util.Objects;
import p017Ah.InterfaceC0136b;
import p039Bh.C0404b;
import p083Dh.InterfaceC0871c;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0874f;
import p083Dh.InterfaceC0875g;
import p126Fh.C1434a;
import p167Hh.C1972e;
import p167Hh.C1973f;
import p270Mh.C3754h;
import p270Mh.C3755i;
import p270Mh.C3757k;
import p270Mh.C3758l;
import p270Mh.C3759m;
import p270Mh.C3761o;
import p270Mh.C3764r;
import p374Rh.C5434f;

/* JADX INFO: renamed from: zh.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC25927m<T> implements InterfaceC25931q<T> {
    /* JADX INFO: renamed from: e */
    public static C3754h m32286e(Throwable th2) {
        return new C3754h(new C1434a.i(th2));
    }

    /* JADX INFO: renamed from: g */
    public static C3757k m32287g(Object obj) {
        Objects.requireNonNull(obj, "item is null");
        return new C3757k(obj);
    }

    /* JADX INFO: renamed from: m */
    public static AbstractC25927m m32288m(AbstractC25927m abstractC25927m, AbstractC25927m abstractC25927m2, InterfaceC0871c interfaceC0871c) {
        Objects.requireNonNull(abstractC25927m2, "source2 is null");
        return new C3764r(new InterfaceC25931q[]{abstractC25927m, abstractC25927m2}, new C1434a.a(interfaceC0871c));
    }

    /* JADX INFO: renamed from: n */
    public static AbstractC25927m m32289n(AbstractC25927m abstractC25927m, AbstractC25927m abstractC25927m2, AbstractC25927m abstractC25927m3, AbstractC25927m abstractC25927m4, InterfaceC0874f interfaceC0874f) {
        Objects.requireNonNull(abstractC25927m, "source1 is null");
        Objects.requireNonNull(abstractC25927m2, "source2 is null");
        Objects.requireNonNull(abstractC25927m3, "source3 is null");
        Objects.requireNonNull(abstractC25927m4, "source4 is null");
        return new C3764r(new InterfaceC25931q[]{abstractC25927m, abstractC25927m2, abstractC25927m3, abstractC25927m4}, new C1434a.c(interfaceC0874f));
    }

    @Override // p1000zh.InterfaceC25931q
    /* JADX INFO: renamed from: b */
    public final void mo32290b(InterfaceC25929o<? super T> interfaceC25929o) {
        Objects.requireNonNull(interfaceC25929o, "observer is null");
        try {
            mo2252k(interfaceC25929o);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            C0404b.m729j(th2);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    /* JADX INFO: renamed from: d */
    public final T m32291d() {
        C1972e c1972e = new C1972e(1);
        mo32290b(c1972e);
        if (c1972e.getCount() != 0) {
            try {
                c1972e.await();
            } catch (InterruptedException e10) {
                c1972e.f6372d = true;
                InterfaceC0136b interfaceC0136b = c1972e.f6371c;
                if (interfaceC0136b != null) {
                    interfaceC0136b.dispose();
                }
                throw C5434f.m8062c(e10);
            }
        }
        Throwable th2 = c1972e.f6370b;
        if (th2 == null) {
            return c1972e.f6369a;
        }
        throw C5434f.m8062c(th2);
    }

    /* JADX INFO: renamed from: f */
    public final C3755i m32292f(InterfaceC0875g interfaceC0875g) {
        Objects.requireNonNull(interfaceC0875g, "mapper is null");
        return new C3755i(this, interfaceC0875g);
    }

    /* JADX INFO: renamed from: h */
    public final C3758l m32293h(InterfaceC0875g interfaceC0875g) {
        Objects.requireNonNull(interfaceC0875g, "mapper is null");
        return new C3758l(this, interfaceC0875g);
    }

    /* JADX INFO: renamed from: i */
    public final C3759m m32294i(AbstractC25926l abstractC25926l) {
        Objects.requireNonNull(abstractC25926l, "scheduler is null");
        return new C3759m(this, abstractC25926l);
    }

    /* JADX INFO: renamed from: j */
    public final C1973f m32295j(InterfaceC0873e interfaceC0873e, InterfaceC0873e interfaceC0873e2) {
        Objects.requireNonNull(interfaceC0873e, "onSuccess is null");
        Objects.requireNonNull(interfaceC0873e2, "onError is null");
        C1973f c1973f = new C1973f(interfaceC0873e, interfaceC0873e2);
        mo32290b(c1973f);
        return c1973f;
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo2252k(InterfaceC25929o<? super T> interfaceC25929o);

    /* JADX INFO: renamed from: l */
    public final C3761o m32296l(AbstractC25926l abstractC25926l) {
        Objects.requireNonNull(abstractC25926l, "scheduler is null");
        return new C3761o(this, abstractC25926l);
    }
}
