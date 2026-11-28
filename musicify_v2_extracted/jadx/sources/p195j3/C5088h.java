package p195j3;

import Nj.C1709l;
import Qa.b;
import Sb.C2307w1;
import kotlin.coroutines.Continuation;
import p108ei.e;
import p308oi.l;
import p308oi.p;
import p506z0.C6965e;
import p506z0.InterfaceC6983k0;

/* JADX INFO: renamed from: j3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5088h implements InterfaceC6983k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f60066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f60067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f60068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f60069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f60070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C6965e f60071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f60072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f60073h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f60074j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C1709l f60075k;

    public C5088h() {
        throw null;
    }

    public C5088h(G g10) {
        b bVar = new b(6);
        this.f60066a = g10;
        this.f60067b = 5;
        this.f60068c = 20;
        this.f60069d = 5000L;
        this.f60070e = bVar;
        this.f60071f = new C6965e(new C2307w1(this, 10));
        this.f60072g = new Object();
        this.f60073h = 5;
    }

    public final void d() {
        synchronized (this.f60072g) {
            C1709l c1709l = this.f60075k;
            if (c1709l != null) {
                c1709l.q(null);
            }
        }
    }

    @Override // p108ei.e
    public final <R> R fold(R r10, p<? super R, ? super e.a, ? extends R> pVar) {
        return pVar.invoke(r10, this);
    }

    @Override // p108ei.e
    public final <E extends e.a> E get(e.b<E> bVar) {
        return (E) e.a.C0675a.a(this, bVar);
    }

    @Override // p108ei.e
    public final e minusKey(e.b<?> bVar) {
        return e.a.C0675a.b(this, bVar);
    }

    @Override // p506z0.InterfaceC6983k0
    public final <R> Object o(l<? super Long, ? extends R> lVar, Continuation<? super R> continuation) {
        return this.f60071f.o(lVar, continuation);
    }

    @Override // p108ei.e
    public final e plus(e eVar) {
        return e.a.C0675a.c(this, eVar);
    }
}
