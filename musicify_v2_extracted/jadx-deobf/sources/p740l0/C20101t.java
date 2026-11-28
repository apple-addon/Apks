package p740l0;

import android.view.autofill.AutofillValue;
import bi.C10076o;
import kotlin.Unit;
import p012Ac.C0114a;
import p032Ba.C0287J;
import p032Ba.C0288K;
import p032Ba.C0292O;
import p032Ba.C0299W;
import p064Ck.C0658F;
import p064Ck.C0659G;
import p089E1.C0952L;
import p089E1.C0963X;
import p089E1.C0964Y;
import p089E1.C0967b;
import p089E1.C0972g;
import p089E1.C0982q;
import p089E1.InterfaceC0942B;
import p135G5.C1550f;
import p212K.C2992a;
import p292Nj.C4130u0;
import p315P0.C4561g;
import p315P0.InterfaceC4567m;
import p315P0.InterfaceC4568n;
import p377S.C5616o1;
import p398T0.C6219A;
import p424U5.C6637V;
import p558b0.C9641U0;
import p558b0.EnumC9600G0;
import p786o1.AbstractC21012m;
import p786o1.InterfaceC20961G0;
import p803oi.InterfaceC21238q;
import p807p0.C21353p0;
import p921w1.C24245D;
import p921w1.C24249H;
import p921w1.C24252K;
import p921w1.C24260a;
import p921w1.C24275p;
import p921w1.InterfaceC24253L;
import p985z1.C25664W;
import p985z1.C25672c;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: l0.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20101t extends AbstractC21012m implements InterfaceC20961G0 {

    /* JADX INFO: renamed from: Q */
    public C0964Y f64991Q;

    /* JADX INFO: renamed from: T */
    public C0952L f64992T;

    /* JADX INFO: renamed from: U */
    public C9641U0 f64993U;

    /* JADX INFO: renamed from: V */
    public boolean f64994V;

    /* JADX INFO: renamed from: W */
    public boolean f64995W;

    /* JADX INFO: renamed from: X */
    public InterfaceC0942B f64996X;

    /* JADX INFO: renamed from: Y */
    public C21353p0 f64997Y;

    /* JADX INFO: renamed from: Z */
    public C0982q f64998Z;

    /* JADX INFO: renamed from: a0 */
    public C6219A f64999a0;

    /* JADX INFO: renamed from: u2 */
    public static void m26643u2(C9641U0 c9641u0, String str, boolean z10) {
        if (z10) {
            C0963X c0963x = c9641u0.f34921e;
            C6637V c6637v = c9641u0.f34938v;
            if (c0963x == null) {
                int length = str.length();
                c6637v.invoke(new C0952L(4, C4130u0.m6260d(length, length), str));
            } else {
                C0952L c0952lM1686a = c9641u0.f34920d.m1686a(C10076o.m14390t(new C0972g(), new C0967b(str, 1)));
                c0963x.m1683a(null, c0952lM1686a);
                c6637v.invoke(c0952lM1686a);
            }
        }
    }

    @Override // p786o1.InterfaceC20961G0
    /* JADX INFO: renamed from: I0 */
    public final void mo4787I0(InterfaceC24253L interfaceC24253L) {
        int i10 = 7;
        int i11 = 6;
        int i12 = 8;
        C25672c c25672c = this.f64992T.f3074a;
        InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
        C24252K<C25672c> c24252k = C24245D.f81877E;
        InterfaceC23823l<Object>[] interfaceC23823lArr2 = C24249H.f81936a;
        InterfaceC23823l<Object> interfaceC23823l = interfaceC23823lArr2[18];
        interfaceC24253L.mo11527d(c24252k, c25672c);
        C25672c c25672c2 = this.f64991Q.f3108a;
        C24252K<C25672c> c24252k2 = C24245D.f81878F;
        InterfaceC23823l<Object> interfaceC23823l2 = interfaceC23823lArr2[19];
        interfaceC24253L.mo11527d(c24252k2, c25672c2);
        long j10 = this.f64992T.f3075b;
        C24252K<C25664W> c24252k3 = C24245D.f81879G;
        InterfaceC23823l<Object> interfaceC23823l3 = interfaceC23823lArr2[20];
        interfaceC24253L.mo11527d(c24252k3, new C25664W(j10));
        C24249H.m30467g(interfaceC24253L, InterfaceC4567m.a.f15457a);
        C24249H.m30470j(interfaceC24253L, new C4561g(AutofillValue.forText(this.f64992T.f3074a)));
        C24249H.m30464d(interfaceC24253L, new C5616o1(this, i12));
        int i13 = this.f64998Z.f3156d;
        if (i13 == 6) {
            InterfaceC4568n.f15459a.getClass();
            C24249H.m30469i(interfaceC24253L, InterfaceC4568n.a.f15462c);
        } else if (i13 == 7 || i13 == 8) {
            InterfaceC4568n.f15459a.getClass();
            C24249H.m30469i(interfaceC24253L, InterfaceC4568n.a.f15461b);
        } else if (i13 == 4) {
            InterfaceC4568n.f15459a.getClass();
            C24249H.m30469i(interfaceC24253L, InterfaceC4568n.a.f15463d);
        }
        if (!this.f64994V) {
            C24249H.m30461a(interfaceC24253L);
        }
        boolean z10 = this.f64995W;
        if (z10) {
            interfaceC24253L.mo11527d(C24245D.f81883K, Unit.f64582a);
        }
        boolean z11 = this.f64994V;
        C24252K<Boolean> c24252k4 = C24245D.f81886N;
        InterfaceC23823l<Object> interfaceC23823l4 = interfaceC23823lArr2[26];
        interfaceC24253L.mo11527d(c24252k4, Boolean.valueOf(z11));
        C24249H.m30462b(interfaceC24253L, new C0114a(this, i12));
        if (z11) {
            interfaceC24253L.mo11527d(C24275p.f81988k, new C24260a(null, new C0299W(this, 11)));
            interfaceC24253L.mo11527d(C24275p.f81992o, new C24260a(null, new C2992a(this, 4, interfaceC24253L)));
        }
        interfaceC24253L.mo11527d(C24275p.f81987j, new C24260a(null, new InterfaceC21238q() { // from class: l0.s
            @Override // p803oi.InterfaceC21238q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int iIntValue = ((Integer) obj).intValue();
                int iIntValue2 = ((Integer) obj2).intValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                C20101t c20101t = this.f64990a;
                if (!zBooleanValue) {
                    iIntValue = c20101t.f64996X.mo1644a(iIntValue);
                }
                if (!zBooleanValue) {
                    iIntValue2 = c20101t.f64996X.mo1644a(iIntValue2);
                }
                boolean z12 = false;
                if (c20101t.f64994V) {
                    long j11 = c20101t.f64992T.f3075b;
                    int i14 = C25664W.f88246c;
                    if (iIntValue != ((int) (j11 >> 32)) || iIntValue2 != ((int) (j11 & 4294967295L))) {
                        if (Math.min(iIntValue, iIntValue2) < 0 || Math.max(iIntValue, iIntValue2) > c20101t.f64992T.f3074a.f88265b.length()) {
                            C21353p0 c21353p0 = c20101t.f64997Y;
                            c21353p0.m28127t(false);
                            c21353p0.m28124q(EnumC9600G0.None);
                        } else {
                            if (zBooleanValue || iIntValue == iIntValue2) {
                                C21353p0 c21353p1 = c20101t.f64997Y;
                                c21353p1.m28127t(false);
                                c21353p1.m28124q(EnumC9600G0.None);
                            } else {
                                c20101t.f64997Y.m28115h(true);
                            }
                            c20101t.f64993U.f34938v.invoke(new C0952L(c20101t.f64992T.f3074a, C4130u0.m6260d(iIntValue, iIntValue2), (C25664W) null));
                            z12 = true;
                        }
                    }
                }
                return Boolean.valueOf(z12);
            }
        }));
        C24249H.m30465e(interfaceC24253L, this.f64998Z.f3157e, new C0658F(this, i11));
        interfaceC24253L.mo11527d(C24275p.f81979b, new C24260a(null, new C0659G(this, i12)));
        interfaceC24253L.mo11527d(C24275p.f81980c, new C24260a(null, new C1550f(this, i12)));
        if (!C25664W.m31988d(this.f64992T.f3075b) && !z10) {
            interfaceC24253L.mo11527d(C24275p.f81994q, new C24260a(null, new C0287J(this, 10)));
            if (this.f64994V) {
                interfaceC24253L.mo11527d(C24275p.f81995r, new C24260a(null, new C0288K(this, i10)));
            }
        }
        if (this.f64994V) {
            interfaceC24253L.mo11527d(C24275p.f81996s, new C24260a(null, new C0292O(this, i11)));
        }
    }

    @Override // p786o1.InterfaceC20961G0
    /* JADX INFO: renamed from: X1 */
    public final boolean mo4828X1() {
        return true;
    }
}
