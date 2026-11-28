package p233l0;

import Ac.a;
import Ba.J;
import Ba.O;
import Ck.F;
import Ck.G;
import E1.B;
import E1.C1043b;
import E1.C1048g;
import E1.C1058q;
import E1.L;
import E1.X;
import E1.Y;
import G5.f;
import K.C1522a;
import Nj.C1727u0;
import P0.g;
import P0.m;
import P0.n;
import S.o1;
import T0.A;
import U5.V;
import android.view.autofill.AutofillValue;
import kotlin.Unit;
import p024b0.U0;
import p042bi.o;
import p291o1.AbstractC5575m;
import p291o1.G0;
import p308oi.q;
import p311p0.p0;
import p445vi.l;
import p447w1.C6546a;
import p447w1.C6561p;
import p447w1.D;
import p447w1.H;
import p447w1.K;
import p507z1.C7015c;
import p507z1.W;

/* JADX INFO: renamed from: l0.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5305t extends AbstractC5575m implements G0 {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Y f63368Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public L f63369T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public U0 f63370U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f63371V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f63372W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public B f63373X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public p0 f63374Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public C1058q f63375Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public A f63376a0;

    public static void u2(U0 u9, String str, boolean z10) {
        if (z10) {
            X x10 = u9.f34394e;
            V v9 = u9.f34410v;
            if (x10 == null) {
                int length = str.length();
                v9.invoke(new L(4, C1727u0.d(length, length), str));
            } else {
                L lA = u9.f34393d.a(o.t(new C1048g(), new C1043b(str, 1)));
                x10.a(null, lA);
                v9.invoke(lA);
            }
        }
    }

    @Override // p291o1.G0
    public final void I0(p447w1.L l) {
        int i10 = 7;
        int i11 = 6;
        int i12 = 8;
        C7015c c7015c = this.f63369T.f3071a;
        l<Object>[] lVarArr = H.f80111a;
        K<C7015c> k10 = D.f80054E;
        l<Object>[] lVarArr2 = H.f80111a;
        l<Object> lVar = lVarArr2[18];
        l.d(k10, c7015c);
        C7015c c7015c2 = this.f63368Q.f3104a;
        K<C7015c> k11 = D.f80055F;
        l<Object> lVar2 = lVarArr2[19];
        l.d(k11, c7015c2);
        long j10 = this.f63369T.f3072b;
        K<W> k12 = D.f80056G;
        l<Object> lVar3 = lVarArr2[20];
        l.d(k12, new W(j10));
        H.g(l, m.a.f15268a);
        H.j(l, new g(AutofillValue.forText(this.f63369T.f3071a)));
        H.d(l, new o1(this, i12));
        int i13 = this.f63375Z.f3151d;
        if (i13 == 6) {
            n.f15270a.getClass();
            H.i(l, n.a.f15273c);
        } else if (i13 == 7 || i13 == 8) {
            n.f15270a.getClass();
            H.i(l, n.a.f15272b);
        } else if (i13 == 4) {
            n.f15270a.getClass();
            H.i(l, n.a.f15274d);
        }
        if (!this.f63371V) {
            H.a(l);
        }
        boolean z10 = this.f63372W;
        if (z10) {
            l.d(D.f80060K, Unit.f62964a);
        }
        boolean z11 = this.f63371V;
        K<Boolean> k13 = D.f80063N;
        l<Object> lVar4 = lVarArr2[26];
        l.d(k13, Boolean.valueOf(z11));
        H.b(l, new a(this, i12));
        if (z11) {
            l.d(C6561p.f80163k, new C6546a(null, new Ba.W(this, 11)));
            l.d(C6561p.f80166o, new C6546a(null, new C1522a(this, 4, l)));
        }
        l.d(C6561p.f80162j, new C6546a(null, new q() { // from class: l0.s
            @Override // p308oi.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int iIntValue = ((Integer) obj).intValue();
                int iIntValue2 = ((Integer) obj2).intValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                C5305t c5305t = this.f63367a;
                if (!zBooleanValue) {
                    iIntValue = c5305t.f63373X.a(iIntValue);
                }
                if (!zBooleanValue) {
                    iIntValue2 = c5305t.f63373X.a(iIntValue2);
                }
                boolean z12 = false;
                if (c5305t.f63371V) {
                    long j11 = c5305t.f63369T.f3072b;
                    int i14 = W.f86328c;
                    if (iIntValue != ((int) (j11 >> 32)) || iIntValue2 != ((int) (j11 & 4294967295L))) {
                        if (Math.min(iIntValue, iIntValue2) < 0 || Math.max(iIntValue, iIntValue2) > c5305t.f63369T.f3071a.f86347b.length()) {
                            p0 p0Var = c5305t.f63374Y;
                            p0Var.t(false);
                            p0Var.q(p024b0.G0.None);
                        } else {
                            if (zBooleanValue || iIntValue == iIntValue2) {
                                p0 p0Var2 = c5305t.f63374Y;
                                p0Var2.t(false);
                                p0Var2.q(p024b0.G0.None);
                            } else {
                                c5305t.f63374Y.h(true);
                            }
                            c5305t.f63370U.f34410v.invoke(new L(c5305t.f63369T.f3071a, C1727u0.d(iIntValue, iIntValue2), (W) null));
                            z12 = true;
                        }
                    }
                }
                return Boolean.valueOf(z12);
            }
        }));
        H.e(l, this.f63375Z.f3152e, new F(this, i11));
        l.d(C6561p.f80154b, new C6546a(null, new G(this, i12)));
        l.d(C6561p.f80155c, new C6546a(null, new f(this, i12)));
        if (!W.d(this.f63369T.f3072b) && !z10) {
            l.d(C6561p.f80168q, new C6546a(null, new J(this, 10)));
            if (this.f63371V) {
                l.d(C6561p.f80169r, new C6546a(null, new Ba.K(this, i10)));
            }
        }
        if (this.f63371V) {
            l.d(C6561p.f80170s, new C6546a(null, new O(this, i11)));
        }
    }

    @Override // p291o1.G0
    public final boolean X1() {
        return true;
    }
}
