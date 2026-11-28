package p562b4;

import java.math.RoundingMode;
import p047C3.C0519d0;
import p112F3.C1255m;
import p521Z3.C8177G;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8183M;

/* JADX INFO: renamed from: b4.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9783e {

    /* JADX INFO: renamed from: a */
    public final C9782d f35602a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8183M f35603b;

    /* JADX INFO: renamed from: c */
    public final int f35604c;

    /* JADX INFO: renamed from: d */
    public final int f35605d;

    /* JADX INFO: renamed from: e */
    public final long f35606e;

    /* JADX INFO: renamed from: f */
    public int f35607f;

    /* JADX INFO: renamed from: g */
    public int f35608g;

    /* JADX INFO: renamed from: h */
    public int f35609h;

    /* JADX INFO: renamed from: i */
    public int f35610i;

    /* JADX INFO: renamed from: j */
    public int f35611j;

    /* JADX INFO: renamed from: k */
    public int f35612k;

    /* JADX INFO: renamed from: l */
    public long f35613l;

    /* JADX INFO: renamed from: m */
    public long[] f35614m;

    /* JADX INFO: renamed from: n */
    public int[] f35615n;

    public C9783e(int i10, C9782d c9782d, InterfaceC8183M interfaceC8183M) {
        this.f35602a = c9782d;
        int iM14084a = c9782d.m14084a();
        boolean z10 = true;
        if (iM14084a != 1 && iM14084a != 2) {
            z10 = false;
        }
        C1255m.m2200n(z10);
        int i11 = (((i10 % 10) + 48) << 8) | ((i10 / 10) + 48);
        this.f35604c = (iM14084a == 2 ? 1667497984 : 1651965952) | i11;
        int i12 = c9782d.f35599d;
        long j10 = ((long) c9782d.f35597b) * 1000000;
        long j11 = c9782d.f35598c;
        int i13 = C0519d0.f1713a;
        this.f35606e = C0519d0.m977V(i12, j10, j11, RoundingMode.DOWN);
        this.f35603b = interfaceC8183M;
        this.f35605d = iM14084a == 2 ? i11 | 1650720768 : -1;
        this.f35613l = -1L;
        this.f35614m = new long[512];
        this.f35615n = new int[512];
        this.f35607f = i12;
    }

    /* JADX INFO: renamed from: a */
    public final C8177G m14085a(int i10) {
        return new C8177G(((this.f35606e * ((long) 1)) / ((long) this.f35607f)) * ((long) this.f35615n[i10]), this.f35614m[i10]);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC8176F.a m14086b(long j10) {
        if (this.f35612k == 0) {
            C8177G c8177g = new C8177G(0L, this.f35613l);
            return new InterfaceC8176F.a(c8177g, c8177g);
        }
        int i10 = (int) (j10 / ((this.f35606e * ((long) 1)) / ((long) this.f35607f)));
        int iM990e = C0519d0.m990e(this.f35615n, i10, true, true);
        if (this.f35615n[iM990e] == i10) {
            C8177G c8177gM14085a = m14085a(iM990e);
            return new InterfaceC8176F.a(c8177gM14085a, c8177gM14085a);
        }
        C8177G c8177gM14085a2 = m14085a(iM990e);
        int i11 = iM990e + 1;
        return i11 < this.f35614m.length ? new InterfaceC8176F.a(c8177gM14085a2, m14085a(i11)) : new InterfaceC8176F.a(c8177gM14085a2, c8177gM14085a2);
    }
}
