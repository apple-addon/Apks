package p024b0;

import Ba.a0;
import C4.f;
import Ck.H;
import E1.C1053l;
import E1.C1054m;
import E1.L;
import E1.X;
import S.z1;
import U5.V;
import V0.C2543i;
import V0.C2544j;
import V0.C2558y;
import kotlin.Unit;
import p252m1.A;
import p308oi.l;
import p312p1.InterfaceC5645a1;
import p506z0.C0;
import p506z0.Q0;
import p507z1.C7015c;
import p507z1.C7017e;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final C0 f34388A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final C0 f34389B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3018k1 f34390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q0 f34391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC5645a1 f34392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1053l f34393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public X f34394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0 f34395f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0 f34396g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public A f34397h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0 f34398i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C7015c f34399j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0 f34400k;
    public final C0 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0 f34401m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0 f34402n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0 f34403o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f34404p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C0 f34405q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Q0 f34406r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C0 f34407s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0 f34408t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public l<? super L, Unit> f34409u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final V f34410v;
    public final a0 w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final H f34411x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final C2543i f34412y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f34413z;

    public U0(C3018k1 c3018k1, Q0 q2, InterfaceC5645a1 interfaceC5645a1) {
        this.f34390a = c3018k1;
        this.f34391b = q2;
        this.f34392c = interfaceC5645a1;
        C1053l c1053l = new C1053l();
        C7015c c7015c = C7017e.f86361a;
        long j10 = W.f86327b;
        L l = new L(c7015c, j10, (W) null);
        c1053l.f3135a = l;
        c1053l.f3136b = new C1054m(c7015c, l.f3072b);
        this.f34393d = c1053l;
        Boolean bool = Boolean.FALSE;
        this.f34395f = f.h(bool);
        this.f34396g = f.h(new O1.f(0));
        this.f34398i = f.h(null);
        this.f34400k = f.h(G0.None);
        this.l = f.h(bool);
        this.f34401m = f.h(bool);
        this.f34402n = f.h(bool);
        this.f34403o = f.h(bool);
        this.f34404p = true;
        this.f34405q = f.h(Boolean.TRUE);
        this.f34406r = new Q0(interfaceC5645a1);
        this.f34407s = f.h(bool);
        this.f34408t = f.h(bool);
        this.f34409u = new z1(3);
        int i10 = 2;
        this.f34410v = new V(this, i10);
        this.w = new a0(this, i10);
        this.f34411x = new H(this, i10);
        this.f34412y = C2544j.a();
        this.f34413z = C2558y.f23311i;
        this.f34388A = f.h(new W(j10));
        this.f34389B = f.h(new W(j10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final G0 a() {
        return (G0) this.f34400k.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean b() {
        return ((Boolean) this.f34395f.getValue()).booleanValue();
    }

    public final A c() {
        A a10 = this.f34397h;
        if (a10 == null || !a10.b()) {
            return null;
        }
        return a10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final O1 d() {
        return (O1) this.f34398i.getValue();
    }

    public final void e(long j10) {
        this.f34389B.setValue(new W(j10));
    }

    public final void f(long j10) {
        this.f34388A.setValue(new W(j10));
    }
}
