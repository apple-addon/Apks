package p984z0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p274N0.C3792h;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p436Uj.C6877d;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: z0.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25587h0 implements InterfaceC25573c1, InterfaceC4046D {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18310e f87942a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> f87943b;

    /* JADX INFO: renamed from: c */
    public final C6877d f87944c;

    /* JADX INFO: renamed from: d */
    public C4059J0 f87945d;

    /* JADX WARN: Multi-variable type inference failed */
    public C25587h0(InterfaceC18310e interfaceC18310e, InterfaceC21237p<? super InterfaceC4052G, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p) {
        this.f87942a = interfaceC18310e;
        this.f87943b = interfaceC21237p;
        this.f87944c = C4054H.m6142a(interfaceC18310e.plus(this));
    }

    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: d */
    public final void mo1182d() {
        C4059J0 c4059j0 = this.f87945d;
        if (c4059j0 != null) {
            C4130u0.m6262f(c4059j0, "Old job was still running!");
        }
        this.f87945d = C4101g.m6221c(this.f87944c, null, null, this.f87943b, 3);
    }

    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: e */
    public final void mo1183e() {
        C4059J0 c4059j0 = this.f87945d;
        if (c4059j0 != null) {
            c4059j0.mo6280Q(new C25593j0());
        }
        this.f87945d = null;
    }

    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: f */
    public final void mo1184f() {
        C4059J0 c4059j0 = this.f87945d;
        if (c4059j0 != null) {
            c4059j0.mo6280Q(new C25593j0());
        }
        this.f87945d = null;
    }

    @Override // p625ei.InterfaceC18310e
    public final <R> R fold(R r10, InterfaceC21237p<? super R, ? super InterfaceC18310e.a, ? extends R> interfaceC21237p) {
        return interfaceC21237p.invoke(r10, this);
    }

    @Override // p625ei.InterfaceC18310e
    public final <E extends InterfaceC18310e.a> E get(InterfaceC18310e.b<E> bVar) {
        return (E) InterfaceC18310e.a.C26213a.m24330a(this, bVar);
    }

    @Override // p625ei.InterfaceC18310e.a
    public final InterfaceC18310e.b<?> getKey() {
        return InterfaceC4046D.a.f13735a;
    }

    @Override // p292Nj.InterfaceC4046D
    public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) throws Throwable {
        C3792h c3792h = (C3792h) interfaceC18310e.get(C3792h.f12804b);
        if (c3792h != null) {
            c3792h.mo5776e(this, th2);
        }
        InterfaceC4046D interfaceC4046D = (InterfaceC4046D) this.f87942a.get(InterfaceC4046D.a.f13735a);
        if (interfaceC4046D == null) {
            throw th2;
        }
        interfaceC4046D.handleException(interfaceC18310e, th2);
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e minusKey(InterfaceC18310e.b<?> bVar) {
        return InterfaceC18310e.a.C26213a.m24331b(this, bVar);
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e plus(InterfaceC18310e interfaceC18310e) {
        return InterfaceC18310e.a.C26213a.m24332c(this, interfaceC18310e);
    }
}
