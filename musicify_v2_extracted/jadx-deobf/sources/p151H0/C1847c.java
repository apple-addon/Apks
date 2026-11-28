package p151H0;

import kotlin.Unit;
import kotlin.jvm.internal.C19962D;
import p108F.C1181H;
import p151H0.C1847c.a;
import p758m2.C20564f;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25580f;

/* JADX INFO: renamed from: H0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1847c<A extends a> {

    /* JADX INFO: renamed from: b */
    public Throwable f5962b;

    /* JADX INFO: renamed from: a */
    public final Object f5961a = new Object();

    /* JADX INFO: renamed from: c */
    public final C1845a f5963c = new C1845a(0);

    /* JADX INFO: renamed from: d */
    public C1181H<A> f5964d = new C1181H<>((Object) null);

    /* JADX INFO: renamed from: e */
    public C1181H<A> f5965e = new C1181H<>((Object) null);

    /* JADX INFO: renamed from: H0.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract void mo3060a();

        /* JADX INFO: renamed from: b */
        public abstract void mo3061b(Throwable th2);
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC25580f m3058a(A a10, InterfaceC21222a<Unit> interfaceC21222a) {
        int i10;
        int i11;
        int i12;
        C19962D c19962d = new C19962D();
        c19962d.f64585a = -1;
        synchronized (this.f5961a) {
            Throwable th2 = this.f5962b;
            if (th2 != null) {
                a10.mo3061b(th2);
                return InterfaceC25580f.a.f87933a;
            }
            C1845a c1845a = this.f5963c;
            do {
                i10 = c1845a.get();
                i11 = i10 + 1;
            } while (!c1845a.compareAndSet(i10, i11));
            boolean z10 = (134217727 & i11) == 1;
            c19962d.f64585a = (i11 >>> 27) & 15;
            this.f5964d.m2024g(a10);
            if (z10 && interfaceC21222a != null) {
                try {
                    interfaceC21222a.invoke();
                } catch (Throwable th3) {
                    synchronized (this.f5961a) {
                        try {
                            if (this.f5962b == null) {
                                this.f5962b = th3;
                                C1181H<A> c1181h = this.f5964d;
                                Object[] objArr = c1181h.f3536a;
                                int i13 = c1181h.f3537b;
                                for (int i14 = 0; i14 < i13; i14++) {
                                    ((a) objArr[i14]).mo3061b(th3);
                                }
                                this.f5964d.m2027j();
                                C1845a c1845a2 = this.f5963c;
                                do {
                                    i12 = c1845a2.get();
                                } while (!c1845a2.compareAndSet(i12, ((((i12 >>> 27) & 15) + 1) & 15) << 27));
                                Unit unit = Unit.f64582a;
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
            }
            return new C20564f(new C1846b(a10, this, c19962d));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3059b(InterfaceC21233l<? super A, Unit> interfaceC21233l) {
        int i10;
        synchronized (this.f5961a) {
            try {
                C1181H<A> c1181h = this.f5964d;
                this.f5964d = this.f5965e;
                this.f5965e = c1181h;
                C1845a c1845a = this.f5963c;
                do {
                    i10 = c1845a.get();
                } while (!c1845a.compareAndSet(i10, ((((i10 >>> 27) & 15) + 1) & 15) << 27));
                int i11 = c1181h.f3537b;
                for (int i12 = 0; i12 < i11; i12++) {
                    interfaceC21233l.invoke(c1181h.m2061b(i12));
                }
                c1181h.m2027j();
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
