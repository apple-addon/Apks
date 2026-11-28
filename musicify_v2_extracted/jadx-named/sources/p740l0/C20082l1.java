package p740l0;

import com.apple.android.music.library3.C12941N0;
import p048C4.C0558f;
import p295O1.C4292f;
import p419U0.C6544d;
import p497Y.C7870d;
import p757m1.InterfaceC20458A;
import p984z0.C25512C0;
import p984z0.C25629v0;
import p985z1.C25659Q;

/* JADX INFO: renamed from: l0.l1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20082l1 {

    /* JADX INFO: renamed from: a */
    public final C20073i1 f64939a;

    /* JADX INFO: renamed from: b */
    public final C20073i1 f64940b;

    /* JADX INFO: renamed from: c */
    public final C25512C0 f64941c;

    /* JADX INFO: renamed from: d */
    public final C25512C0 f64942d;

    /* JADX INFO: renamed from: e */
    public final C25512C0 f64943e;

    /* JADX INFO: renamed from: f */
    public final C25512C0 f64944f;

    /* JADX INFO: renamed from: g */
    public final C7870d f64945g;

    public C20082l1() {
        C20073i1 c20073i1 = new C20073i1();
        this.f64939a = c20073i1;
        this.f64940b = c20073i1;
        C25629v0 c25629v0 = C25629v0.f88111a;
        this.f64941c = new C25512C0(null, c25629v0);
        this.f64942d = new C25512C0(null, c25629v0);
        this.f64943e = new C25512C0(null, c25629v0);
        this.f64944f = C0558f.m1093h(new C4292f(0));
        this.f64945g = new C7870d();
    }

    /* JADX INFO: renamed from: a */
    public final long m26615a(long j10) {
        C6544d c6544dMo26996N;
        InterfaceC20458A interfaceC20458AM26619e = m26619e();
        C6544d c6544d = C6544d.f22020e;
        if (interfaceC20458AM26619e != null) {
            if (interfaceC20458AM26619e.mo26998b()) {
                InterfaceC20458A interfaceC20458AM26616b = m26616b();
                c6544dMo26996N = interfaceC20458AM26616b != null ? interfaceC20458AM26616b.mo26996N(interfaceC20458AM26619e, true) : null;
            } else {
                c6544dMo26996N = c6544d;
            }
            if (c6544dMo26996N != null) {
                c6544d = c6544dMo26996N;
            }
        }
        return C12941N0.m16657e(j10, c6544d);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC20458A m26616b() {
        return (InterfaceC20458A) this.f64943e.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final C25659Q m26617c() {
        return (C25659Q) this.f64940b.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final int m26618d(long j10, boolean z10) {
        C25659Q c25659qM26617c = m26617c();
        if (c25659qM26617c == null) {
            return -1;
        }
        if (z10) {
            j10 = m26615a(j10);
        }
        return c25659qM26617c.f88232b.m32042g(C12941N0.m16658f(this, j10));
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC20458A m26619e() {
        return (InterfaceC20458A) this.f64941c.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m26620f(long j10) {
        C25659Q c25659qM26617c = m26617c();
        if (c25659qM26617c == null) {
            return false;
        }
        long jM16658f = C12941N0.m16658f(this, m26615a(j10));
        int iM32040e = c25659qM26617c.f88232b.m32040e(Float.intBitsToFloat((int) (4294967295L & jM16658f)));
        int i10 = (int) (jM16658f >> 32);
        return Float.intBitsToFloat(i10) >= c25659qM26617c.m31975f(iM32040e) && Float.intBitsToFloat(i10) <= c25659qM26617c.m31976g(iM32040e);
    }
}
