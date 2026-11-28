package p134G4;

import com.google.android.exoplayer2.C16311C;
import p003A3.C0051f;
import p047C3.C0495I;
import p047C3.C0497K;
import p047C3.C0506U;
import p047C3.C0550x;
import p521Z3.InterfaceC8202p;
import p987z3.C25701B;

/* JADX INFO: renamed from: G4.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1542x implements InterfaceC1515K {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1530l f5032a;

    /* JADX INFO: renamed from: b */
    public final C0495I f5033b = new C0495I(new byte[10], 10);

    /* JADX INFO: renamed from: c */
    public int f5034c = 0;

    /* JADX INFO: renamed from: d */
    public int f5035d;

    /* JADX INFO: renamed from: e */
    public C0506U f5036e;

    /* JADX INFO: renamed from: f */
    public boolean f5037f;

    /* JADX INFO: renamed from: g */
    public boolean f5038g;

    /* JADX INFO: renamed from: h */
    public boolean f5039h;

    /* JADX INFO: renamed from: i */
    public int f5040i;

    /* JADX INFO: renamed from: j */
    public int f5041j;

    /* JADX INFO: renamed from: k */
    public boolean f5042k;

    /* JADX INFO: renamed from: l */
    public long f5043l;

    public C1542x(InterfaceC1530l interfaceC1530l) {
        this.f5032a = interfaceC1530l;
    }

    @Override // p134G4.InterfaceC1515K
    /* JADX INFO: renamed from: a */
    public final void mo2602a(C0506U c0506u, InterfaceC8202p interfaceC8202p, InterfaceC1515K.c cVar) {
        this.f5036e = c0506u;
        this.f5032a.mo2623d(interfaceC8202p, cVar);
    }

    @Override // p134G4.InterfaceC1515K
    /* JADX INFO: renamed from: b */
    public final void mo2603b(int i10, C0497K c0497k) throws C25701B {
        this.f5036e.getClass();
        int i11 = i10 & 1;
        InterfaceC1530l interfaceC1530l = this.f5032a;
        int i12 = -1;
        int i13 = 2;
        if (i11 != 0) {
            int i14 = this.f5034c;
            if (i14 != 0 && i14 != 1) {
                if (i14 == 2) {
                    C0550x.m1062g("Unexpected start indicator reading extended header");
                } else {
                    if (i14 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f5041j != -1) {
                        C0550x.m1062g("Unexpected start indicator: expected " + this.f5041j + " more bytes");
                    }
                    interfaceC1530l.mo2622c(c0497k.f1633c == 0);
                }
            }
            this.f5034c = 1;
            this.f5035d = 0;
        }
        int i15 = i10;
        while (c0497k.m885a() > 0) {
            int i16 = this.f5034c;
            if (i16 != 0) {
                C0495I c0495i = this.f5033b;
                if (i16 != 1) {
                    if (i16 == i13) {
                        if (m2652c(c0497k, c0495i.f1623a, Math.min(10, this.f5040i)) && m2652c(c0497k, null, this.f5040i)) {
                            c0495i.m861m(0);
                            this.f5043l = C16311C.TIME_UNSET;
                            if (this.f5037f) {
                                c0495i.m863o(4);
                                long jM855g = ((long) c0495i.m855g(3)) << 30;
                                c0495i.m863o(1);
                                long jM855g2 = ((long) (c0495i.m855g(15) << 15)) | jM855g;
                                c0495i.m863o(1);
                                long jM855g3 = jM855g2 | ((long) c0495i.m855g(15));
                                c0495i.m863o(1);
                                if (!this.f5039h && this.f5038g) {
                                    c0495i.m863o(4);
                                    long jM855g4 = ((long) c0495i.m855g(3)) << 30;
                                    c0495i.m863o(1);
                                    long jM855g5 = jM855g4 | ((long) (c0495i.m855g(15) << 15));
                                    c0495i.m863o(1);
                                    long jM855g6 = jM855g5 | ((long) c0495i.m855g(15));
                                    c0495i.m863o(1);
                                    this.f5036e.m930b(jM855g6);
                                    this.f5039h = true;
                                }
                                this.f5043l = this.f5036e.m930b(jM855g3);
                            }
                            i15 |= this.f5042k ? 4 : 0;
                            interfaceC1530l.packetStarted(this.f5043l, i15);
                            this.f5034c = 3;
                            this.f5035d = 0;
                        }
                    } else {
                        if (i16 != 3) {
                            throw new IllegalStateException();
                        }
                        int iM885a = c0497k.m885a();
                        int i17 = this.f5041j;
                        int i18 = i17 == i12 ? 0 : iM885a - i17;
                        if (i18 > 0) {
                            iM885a -= i18;
                            c0497k.m882M(c0497k.f1632b + iM885a);
                        }
                        interfaceC1530l.mo2621b(c0497k);
                        int i19 = this.f5041j;
                        if (i19 != i12) {
                            int i20 = i19 - iM885a;
                            this.f5041j = i20;
                            if (i20 == 0) {
                                interfaceC1530l.mo2622c(false);
                                this.f5034c = 1;
                                this.f5035d = 0;
                            }
                        }
                    }
                } else if (m2652c(c0497k, c0495i.f1623a, 9)) {
                    this.f5034c = m2653d() ? 2 : 0;
                    this.f5035d = 0;
                }
            } else {
                c0497k.m884O(c0497k.m885a());
            }
            i12 = -1;
            i13 = 2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m2652c(C0497K c0497k, byte[] bArr, int i10) {
        int iMin = Math.min(c0497k.m885a(), i10 - this.f5035d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            c0497k.m884O(iMin);
        } else {
            c0497k.m892k(bArr, this.f5035d, iMin);
        }
        int i11 = this.f5035d + iMin;
        this.f5035d = i11;
        return i11 == i10;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m2653d() {
        C0495I c0495i = this.f5033b;
        c0495i.m861m(0);
        int iM855g = c0495i.m855g(24);
        if (iM855g != 1) {
            C0051f.m134f(iM855g, "Unexpected start code prefix: ");
            this.f5041j = -1;
            return false;
        }
        c0495i.m863o(8);
        int iM855g2 = c0495i.m855g(16);
        c0495i.m863o(5);
        this.f5042k = c0495i.m854f();
        c0495i.m863o(2);
        this.f5037f = c0495i.m854f();
        this.f5038g = c0495i.m854f();
        c0495i.m863o(6);
        int iM855g3 = c0495i.m855g(8);
        this.f5040i = iM855g3;
        if (iM855g2 == 0) {
            this.f5041j = -1;
            return true;
        }
        int i10 = (iM855g2 - 3) - iM855g3;
        this.f5041j = i10;
        if (i10 < 0) {
            C0550x.m1062g("Found negative packet payload size: " + this.f5041j);
            this.f5041j = -1;
        }
        return true;
    }

    @Override // p134G4.InterfaceC1515K
    public final void seek() {
        this.f5034c = 0;
        this.f5035d = 0;
        this.f5039h = false;
        this.f5032a.seek();
    }
}
