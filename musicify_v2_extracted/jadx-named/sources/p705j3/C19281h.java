package p705j3;

import kotlin.coroutines.Continuation;
import p292Nj.C4111l;
import p346Qa.C4776b;
import p389Sb.C6166w1;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25577e;
import p984z0.InterfaceC25596k0;

/* JADX INFO: renamed from: j3.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19281h implements InterfaceC25596k0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19269G f61636a;

    /* JADX INFO: renamed from: b */
    public final int f61637b;

    /* JADX INFO: renamed from: c */
    public final int f61638c;

    /* JADX INFO: renamed from: d */
    public final long f61639d;

    /* JADX INFO: renamed from: e */
    public final C4776b f61640e;

    /* JADX INFO: renamed from: f */
    public final C25577e f61641f;

    /* JADX INFO: renamed from: g */
    public final Object f61642g;

    /* JADX INFO: renamed from: h */
    public int f61643h;

    /* JADX INFO: renamed from: j */
    public long f61644j;

    /* JADX INFO: renamed from: k */
    public C4111l f61645k;

    public C19281h() {
        throw null;
    }

    public C19281h(InterfaceC19269G interfaceC19269G) {
        C4776b c4776b = new C4776b(6);
        this.f61636a = interfaceC19269G;
        this.f61637b = 5;
        this.f61638c = 20;
        this.f61639d = 5000L;
        this.f61640e = c4776b;
        this.f61641f = new C25577e(new C6166w1(this, 10));
        this.f61642g = new Object();
        this.f61643h = 5;
    }

    /* JADX INFO: renamed from: d */
    public final void m25627d() {
        synchronized (this.f61642g) {
            C4111l c4111l = this.f61645k;
            if (c4111l != null) {
                c4111l.mo6231q(null);
            }
        }
    }

    @Override // p625ei.InterfaceC18310e
    public final <R> R fold(R r10, InterfaceC21237p<? super R, ? super InterfaceC18310e.a, ? extends R> interfaceC21237p) {
        return interfaceC21237p.invoke(r10, this);
    }

    @Override // p625ei.InterfaceC18310e
    public final <E extends InterfaceC18310e.a> E get(InterfaceC18310e.b<E> bVar) {
        return (E) InterfaceC18310e.a.C26213a.m24330a(this, bVar);
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e minusKey(InterfaceC18310e.b<?> bVar) {
        return InterfaceC18310e.a.C26213a.m24331b(this, bVar);
    }

    @Override // p984z0.InterfaceC25596k0
    /* JADX INFO: renamed from: o */
    public final <R> Object mo25628o(InterfaceC21233l<? super Long, ? extends R> interfaceC21233l, Continuation<? super R> continuation) {
        return this.f61641f.mo25628o(interfaceC21233l, continuation);
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e plus(InterfaceC18310e interfaceC18310e) {
        return InterfaceC18310e.a.C26213a.m24332c(this, interfaceC18310e);
    }
}
