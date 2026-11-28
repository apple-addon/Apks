package p174I3;

import androidx.media3.exoplayer.InterfaceC9234j;
import p112F3.C1255m;
import p318P3.C4578b;
import p360R3.InterfaceC4966J;
import p401T3.C6281e;
import p422U3.C6606w;
import p422U3.InterfaceC6600q;
import p987z3.C25739r;

/* JADX INFO: renamed from: I3.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2253x0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9234j f7255a;

    /* JADX INFO: renamed from: b */
    public final int f7256b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC9234j f7257c;

    /* JADX INFO: renamed from: d */
    public int f7258d = 0;

    /* JADX INFO: renamed from: e */
    public boolean f7259e = false;

    /* JADX INFO: renamed from: f */
    public boolean f7260f = false;

    public C2253x0(InterfaceC9234j interfaceC9234j, InterfaceC9234j interfaceC9234j2, int i10) {
        this.f7255a = interfaceC9234j;
        this.f7256b = i10;
        this.f7257c = interfaceC9234j2;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m3619g(InterfaceC9234j interfaceC9234j) {
        return interfaceC9234j.getState() != 0;
    }

    /* JADX INFO: renamed from: k */
    public static void m3620k(InterfaceC9234j interfaceC9234j, long j10) {
        interfaceC9234j.setCurrentStreamFinal();
        if (interfaceC9234j instanceof C6281e) {
            C6281e c6281e = (C6281e) interfaceC9234j;
            C1255m.m2211y(c6281e.f32110H);
            c6281e.f21099m0 = j10;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3621a(InterfaceC9234j interfaceC9234j, C2220h c2220h) {
        C1255m.m2211y(this.f7255a == interfaceC9234j || this.f7257c == interfaceC9234j);
        if (m3619g(interfaceC9234j)) {
            if (interfaceC9234j == c2220h.f7150c) {
                c2220h.f7151d = null;
                c2220h.f7150c = null;
                c2220h.f7152e = true;
            }
            if (interfaceC9234j.getState() == 2) {
                interfaceC9234j.stop();
            }
            interfaceC9234j.disable();
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m3622b() {
        boolean zM3619g = m3619g(this.f7255a);
        InterfaceC9234j interfaceC9234j = this.f7257c;
        return (zM3619g ? 1 : 0) + ((interfaceC9234j == null || !m3619g(interfaceC9234j)) ? 0 : 1);
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC9234j m3623c(C2213d0 c2213d0) {
        if (c2213d0 == null) {
            return null;
        }
        InterfaceC4966J[] interfaceC4966JArr = c2213d0.f7089c;
        int i10 = this.f7256b;
        if (interfaceC4966JArr[i10] == null) {
            return null;
        }
        InterfaceC9234j interfaceC9234j = this.f7255a;
        if (interfaceC9234j.getStream() == interfaceC4966JArr[i10]) {
            return interfaceC9234j;
        }
        InterfaceC9234j interfaceC9234j2 = this.f7257c;
        if (interfaceC9234j2 == null || interfaceC9234j2.getStream() != interfaceC4966JArr[i10]) {
            return null;
        }
        return interfaceC9234j2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    /* JADX INFO: renamed from: d */
    public final boolean m3624d(C2213d0 c2213d0, InterfaceC9234j interfaceC9234j) {
        C2213d0 c2213d1;
        if (interfaceC9234j != null) {
            InterfaceC4966J[] interfaceC4966JArr = c2213d0.f7089c;
            int i10 = this.f7256b;
            InterfaceC4966J interfaceC4966J = interfaceC4966JArr[i10];
            if (interfaceC9234j.getStream() != null) {
                if (interfaceC9234j.getStream() != interfaceC4966J) {
                    c2213d1 = c2213d0.f7099m;
                    if (c2213d1 != null || c2213d1.f7089c[i10] != interfaceC9234j.getStream()) {
                    }
                } else if (interfaceC4966J != null && !interfaceC9234j.hasReadStreamToEnd()) {
                    C2213d0 c2213d2 = c2213d0.f7099m;
                    if (!c2213d0.f7093g.f7122h || c2213d2 == null || !c2213d2.f7091e || (!(interfaceC9234j instanceof C6281e) && !(interfaceC9234j instanceof C4578b) && interfaceC9234j.getReadingPositionUs() < c2213d2.m3585e())) {
                        c2213d1 = c2213d0.f7099m;
                        return c2213d1 != null ? false : false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3625e() {
        int i10 = this.f7258d;
        return i10 == 2 || i10 == 4 || i10 == 3;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m3626f() {
        int i10 = this.f7258d;
        if (i10 == 0 || i10 == 2 || i10 == 4) {
            return m3619g(this.f7255a);
        }
        InterfaceC9234j interfaceC9234j = this.f7257c;
        interfaceC9234j.getClass();
        return interfaceC9234j.getState() != 0;
    }

    /* JADX INFO: renamed from: h */
    public final void m3627h(boolean z10) {
        if (z10) {
            if (this.f7259e) {
                this.f7255a.reset();
                this.f7259e = false;
                return;
            }
            return;
        }
        if (this.f7260f) {
            InterfaceC9234j interfaceC9234j = this.f7257c;
            interfaceC9234j.getClass();
            interfaceC9234j.reset();
            this.f7260f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public final int m3628i(InterfaceC9234j interfaceC9234j, C2213d0 c2213d0, C6606w c6606w, C2220h c2220h) throws C2226k {
        InterfaceC9234j interfaceC9234j2;
        int i10;
        if (interfaceC9234j == null || interfaceC9234j.getState() == 0 || (interfaceC9234j == (interfaceC9234j2 = this.f7255a) && ((i10 = this.f7258d) == 2 || i10 == 4))) {
            return 1;
        }
        if (interfaceC9234j == this.f7257c && this.f7258d == 3) {
            return 1;
        }
        InterfaceC4966J stream = interfaceC9234j.getStream();
        InterfaceC4966J[] interfaceC4966JArr = c2213d0.f7089c;
        int i11 = this.f7256b;
        Object[] objArr = stream != interfaceC4966JArr[i11];
        boolean zM8959b = c6606w.m8959b(i11);
        if (!zM8959b || objArr != false) {
            if (!interfaceC9234j.isCurrentStreamFinal()) {
                InterfaceC6600q interfaceC6600q = c6606w.f22336c[i11];
                int length = interfaceC6600q != null ? interfaceC6600q.length() : 0;
                C25739r[] c25739rArr = new C25739r[length];
                for (int i12 = 0; i12 < length; i12++) {
                    interfaceC6600q.getClass();
                    c25739rArr[i12] = interfaceC6600q.getFormat(i12);
                }
                InterfaceC4966J interfaceC4966J = c2213d0.f7089c[i11];
                interfaceC4966J.getClass();
                interfaceC9234j.mo12831f(c25739rArr, interfaceC4966J, c2213d0.m3585e(), c2213d0.f7102p, c2213d0.f7093g.f7115a);
                return 3;
            }
            if (!interfaceC9234j.isEnded()) {
                return 0;
            }
            m3621a(interfaceC9234j, c2220h);
            if (!zM8959b || m3625e()) {
                m3627h(interfaceC9234j == interfaceC9234j2);
                return 1;
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: j */
    public final void m3629j() {
        if (!m3619g(this.f7255a)) {
            m3627h(true);
        }
        InterfaceC9234j interfaceC9234j = this.f7257c;
        if (interfaceC9234j == null || interfaceC9234j.getState() != 0) {
            return;
        }
        m3627h(false);
    }

    /* JADX INFO: renamed from: l */
    public final void m3630l() throws C2226k {
        InterfaceC9234j interfaceC9234j = this.f7255a;
        if (interfaceC9234j.getState() == 1 && this.f7258d != 4) {
            interfaceC9234j.start();
            return;
        }
        InterfaceC9234j interfaceC9234j2 = this.f7257c;
        if (interfaceC9234j2 == null || interfaceC9234j2.getState() != 1 || this.f7258d == 3) {
            return;
        }
        interfaceC9234j2.start();
    }
}
