package p439V1;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.ArrayList;
import java.util.Arrays;
import p439V1.C7024f.b;
import p573c2.C10110d;

/* JADX INFO: renamed from: V1.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7022d {

    /* JADX INFO: renamed from: q */
    public static boolean f23634q = false;

    /* JADX INFO: renamed from: d */
    public final C7024f f23638d;

    /* JADX INFO: renamed from: m */
    public final C7021c f23647m;

    /* JADX INFO: renamed from: p */
    public C7020b f23650p;

    /* JADX INFO: renamed from: a */
    public int f23635a = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;

    /* JADX INFO: renamed from: b */
    public boolean f23636b = false;

    /* JADX INFO: renamed from: c */
    public int f23637c = 0;

    /* JADX INFO: renamed from: e */
    public int f23639e = 32;

    /* JADX INFO: renamed from: f */
    public int f23640f = 32;

    /* JADX INFO: renamed from: h */
    public boolean f23642h = false;

    /* JADX INFO: renamed from: i */
    public boolean[] f23643i = new boolean[32];

    /* JADX INFO: renamed from: j */
    public int f23644j = 1;

    /* JADX INFO: renamed from: k */
    public int f23645k = 0;

    /* JADX INFO: renamed from: l */
    public int f23646l = 32;

    /* JADX INFO: renamed from: n */
    public C7025g[] f23648n = new C7025g[ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE];

    /* JADX INFO: renamed from: o */
    public int f23649o = 0;

    /* JADX INFO: renamed from: g */
    public C7020b[] f23641g = new C7020b[32];

    /* JADX INFO: renamed from: V1.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        C7025g mo9490a(boolean[] zArr);
    }

    public C7022d() {
        m9517s();
        C7021c c7021c = new C7021c();
        c7021c.f23631a = new C7023e();
        c7021c.f23632b = new C7023e();
        c7021c.f23633c = new C7025g[32];
        this.f23647m = c7021c;
        C7024f c7024f = new C7024f(c7021c);
        c7024f.f23653f = new C7025g[128];
        c7024f.f23654g = new C7025g[128];
        c7024f.f23655h = 0;
        c7024f.f23656i = c7024f.new b();
        this.f23638d = c7024f;
        this.f23650p = new C7020b(c7021c);
    }

    /* JADX INFO: renamed from: n */
    public static int m9499n(Object obj) {
        C7025g c7025g = ((C10110d) obj).f36965i;
        if (c7025g != null) {
            return (int) (c7025g.f23663e + 0.5f);
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public final C7025g m9500a(C7025g.a aVar) {
        C7023e c7023e = this.f23647m.f23632b;
        int i10 = c7023e.f23652b;
        Object obj = null;
        if (i10 > 0) {
            int i11 = i10 - 1;
            Object[] objArr = c7023e.f23651a;
            Object obj2 = objArr[i11];
            objArr[i11] = null;
            c7023e.f23652b = i11;
            obj = obj2;
        }
        C7025g c7025g = (C7025g) obj;
        if (c7025g == null) {
            c7025g = new C7025g(aVar);
            c7025g.f23667j = aVar;
        } else {
            c7025g.m9524g();
            c7025g.f23667j = aVar;
        }
        int i12 = this.f23649o;
        int i13 = this.f23635a;
        if (i12 >= i13) {
            int i14 = i13 * 2;
            this.f23635a = i14;
            this.f23648n = (C7025g[]) Arrays.copyOf(this.f23648n, i14);
        }
        C7025g[] c7025gArr = this.f23648n;
        int i15 = this.f23649o;
        this.f23649o = i15 + 1;
        c7025gArr[i15] = c7025g;
        return c7025g;
    }

    /* JADX INFO: renamed from: b */
    public final void m9501b(C7025g c7025g, C7025g c7025g2, int i10, float f10, C7025g c7025g3, C7025g c7025g4, int i11, int i12) {
        C7020b c7020bM9511l = m9511l();
        if (c7025g2 == c7025g3) {
            c7020bM9511l.f23629d.mo9488j(c7025g, 1.0f);
            c7020bM9511l.f23629d.mo9488j(c7025g4, 1.0f);
            c7020bM9511l.f23629d.mo9488j(c7025g2, -2.0f);
        } else if (f10 == 0.5f) {
            c7020bM9511l.f23629d.mo9488j(c7025g, 1.0f);
            c7020bM9511l.f23629d.mo9488j(c7025g2, -1.0f);
            c7020bM9511l.f23629d.mo9488j(c7025g3, -1.0f);
            c7020bM9511l.f23629d.mo9488j(c7025g4, 1.0f);
            if (i10 > 0 || i11 > 0) {
                c7020bM9511l.f23627b = (-i10) + i11;
            }
        } else if (f10 <= 0.0f) {
            c7020bM9511l.f23629d.mo9488j(c7025g, -1.0f);
            c7020bM9511l.f23629d.mo9488j(c7025g2, 1.0f);
            c7020bM9511l.f23627b = i10;
        } else if (f10 >= 1.0f) {
            c7020bM9511l.f23629d.mo9488j(c7025g4, -1.0f);
            c7020bM9511l.f23629d.mo9488j(c7025g3, 1.0f);
            c7020bM9511l.f23627b = -i11;
        } else {
            float f11 = 1.0f - f10;
            c7020bM9511l.f23629d.mo9488j(c7025g, f11 * 1.0f);
            c7020bM9511l.f23629d.mo9488j(c7025g2, f11 * (-1.0f));
            c7020bM9511l.f23629d.mo9488j(c7025g3, (-1.0f) * f10);
            c7020bM9511l.f23629d.mo9488j(c7025g4, 1.0f * f10);
            if (i10 > 0 || i11 > 0) {
                c7020bM9511l.f23627b = (i11 * f10) + ((-i10) * f11);
            }
        }
        if (i12 != 8) {
            c7020bM9511l.m9491b(this, i12);
        }
        m9502c(c7020bM9511l);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x019a  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e3  */
    /* JADX INFO: renamed from: c */
    public final void m9502c(C7020b c7020b) {
        boolean z10;
        boolean z11;
        C7025g c7025gM9495f;
        ArrayList<C7025g> arrayList;
        boolean z12 = true;
        if (this.f23645k + 1 >= this.f23646l || this.f23644j + 1 >= this.f23640f) {
            m9513o();
        }
        if (c7020b.f23630e) {
            z10 = false;
        } else {
            if (this.f23641g.length != 0) {
                boolean z13 = false;
                while (!z13) {
                    int iMo9483e = c7020b.f23629d.mo9483e();
                    int i10 = 0;
                    while (true) {
                        arrayList = c7020b.f23628c;
                        if (i10 >= iMo9483e) {
                            break;
                        }
                        C7025g c7025gMo9479a = c7020b.f23629d.mo9479a(i10);
                        if (c7025gMo9479a.f23661c != -1 || c7025gMo9479a.f23664f) {
                            arrayList.add(c7025gMo9479a);
                        }
                        i10++;
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i11 = 0; i11 < size; i11++) {
                            C7025g c7025g = arrayList.get(i11);
                            if (c7025g.f23664f) {
                                c7020b.m9497h(this, c7025g, true);
                            } else {
                                c7020b.mo9498i(this, this.f23641g[c7025g.f23661c], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z13 = true;
                    }
                }
                if (c7020b.f23626a != null && c7020b.f23629d.mo9483e() == 0) {
                    c7020b.f23630e = true;
                    this.f23636b = true;
                }
            }
            if (c7020b.mo9494e()) {
                return;
            }
            float f10 = c7020b.f23627b;
            float f11 = 0.0f;
            if (f10 < 0.0f) {
                c7020b.f23627b = f10 * (-1.0f);
                c7020b.f23629d.mo9480b();
            }
            int iMo9483e2 = c7020b.f23629d.mo9483e();
            float f12 = 0.0f;
            float f13 = 0.0f;
            C7025g c7025g2 = null;
            C7025g c7025g3 = null;
            int i12 = 0;
            boolean z14 = false;
            boolean z15 = false;
            while (i12 < iMo9483e2) {
                float fMo9485g = c7020b.f23629d.mo9485g(i12);
                C7025g c7025gMo9479a2 = c7020b.f23629d.mo9479a(i12);
                float f14 = f11;
                if (c7025gMo9479a2.f23667j == C7025g.a.UNRESTRICTED) {
                    if (c7025g2 == null) {
                        if (c7025gMo9479a2.f23670x <= 1) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        c7025g2 = c7025gMo9479a2;
                        f12 = fMo9485g;
                    } else {
                        if (f12 > fMo9485g) {
                            if (c7025gMo9479a2.f23670x > 1) {
                                z14 = false;
                            }
                            c7025g2 = c7025gMo9479a2;
                            f12 = fMo9485g;
                        } else if (z14 || c7025gMo9479a2.f23670x > 1) {
                        }
                        z14 = true;
                        c7025g2 = c7025gMo9479a2;
                        f12 = fMo9485g;
                    }
                } else if (c7025g2 == null && fMo9485g < f14) {
                    if (c7025g3 == null) {
                        if (c7025gMo9479a2.f23670x <= 1) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        c7025g3 = c7025gMo9479a2;
                        f13 = fMo9485g;
                    } else {
                        if (f13 > fMo9485g) {
                            if (c7025gMo9479a2.f23670x > 1) {
                                z15 = false;
                            }
                            c7025g3 = c7025gMo9479a2;
                            f13 = fMo9485g;
                        } else if (z15 || c7025gMo9479a2.f23670x > 1) {
                        }
                        z15 = true;
                        c7025g3 = c7025gMo9479a2;
                        f13 = fMo9485g;
                    }
                }
                i12++;
                f11 = f14;
            }
            float f15 = f11;
            if (c7025g2 == null) {
                c7025g2 = c7025g3;
            }
            if (c7025g2 == null) {
                z11 = true;
            } else {
                c7020b.m9496g(c7025g2);
                z11 = false;
            }
            if (c7020b.f23629d.mo9483e() == 0) {
                c7020b.f23630e = true;
            }
            if (z11) {
                if (this.f23644j + 1 >= this.f23640f) {
                    m9513o();
                }
                C7025g c7025gM9500a = m9500a(C7025g.a.SLACK);
                int i13 = this.f23637c + 1;
                this.f23637c = i13;
                this.f23644j++;
                c7025gM9500a.f23660b = i13;
                C7021c c7021c = this.f23647m;
                c7021c.f23633c[i13] = c7025gM9500a;
                c7020b.f23626a = c7025gM9500a;
                int i14 = this.f23645k;
                m9507h(c7020b);
                if (this.f23645k == i14 + 1) {
                    C7020b c7020b2 = this.f23650p;
                    c7020b2.getClass();
                    c7020b2.f23626a = null;
                    c7020b2.f23629d.clear();
                    for (int i15 = 0; i15 < c7020b.f23629d.mo9483e(); i15++) {
                        c7020b2.f23629d.mo9484f(c7020b.f23629d.mo9479a(i15), c7020b.f23629d.mo9485g(i15), true);
                    }
                    m9516r(this.f23650p);
                    if (c7025gM9500a.f23661c == -1) {
                        if (c7020b.f23626a == c7025gM9500a && (c7025gM9495f = c7020b.m9495f(null, c7025gM9500a)) != null) {
                            c7020b.m9496g(c7025gM9495f);
                        }
                        if (!c7020b.f23630e) {
                            c7020b.f23626a.m9526o(this, c7020b);
                        }
                        c7021c.f23631a.m9519a(c7020b);
                        this.f23645k--;
                    }
                } else {
                    z12 = false;
                }
            } else {
                z12 = false;
            }
            C7025g c7025g4 = c7020b.f23626a;
            if (c7025g4 == null) {
                return;
            }
            if (c7025g4.f23667j != C7025g.a.UNRESTRICTED && c7020b.f23627b < f15) {
                return;
            } else {
                z10 = z12;
            }
        }
        if (z10) {
            return;
        }
        m9507h(c7020b);
    }

    /* JADX INFO: renamed from: d */
    public final void m9503d(C7025g c7025g, int i10) {
        int i11 = c7025g.f23661c;
        if (i11 == -1) {
            c7025g.m9525n(this, i10);
            for (int i12 = 0; i12 < this.f23637c + 1; i12++) {
                C7025g c7025g2 = this.f23647m.f23633c[i12];
            }
            return;
        }
        if (i11 == -1) {
            C7020b c7020bM9511l = m9511l();
            c7020bM9511l.f23626a = c7025g;
            float f10 = i10;
            c7025g.f23663e = f10;
            c7020bM9511l.f23627b = f10;
            c7020bM9511l.f23630e = true;
            m9502c(c7020bM9511l);
            return;
        }
        C7020b c7020b = this.f23641g[i11];
        if (c7020b.f23630e) {
            c7020b.f23627b = i10;
            return;
        }
        if (c7020b.f23629d.mo9483e() == 0) {
            c7020b.f23630e = true;
            c7020b.f23627b = i10;
            return;
        }
        C7020b c7020bM9511l2 = m9511l();
        if (i10 < 0) {
            c7020bM9511l2.f23627b = i10 * (-1);
            c7020bM9511l2.f23629d.mo9488j(c7025g, 1.0f);
        } else {
            c7020bM9511l2.f23627b = i10;
            c7020bM9511l2.f23629d.mo9488j(c7025g, -1.0f);
        }
        m9502c(c7020bM9511l2);
    }

    /* JADX INFO: renamed from: e */
    public final void m9504e(C7025g c7025g, C7025g c7025g2, int i10, int i11) {
        if (i11 == 8 && c7025g2.f23664f && c7025g.f23661c == -1) {
            c7025g.m9525n(this, c7025g2.f23663e + i10);
            return;
        }
        C7020b c7020bM9511l = m9511l();
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            c7020bM9511l.f23627b = i10;
        }
        if (z10) {
            c7020bM9511l.f23629d.mo9488j(c7025g, 1.0f);
            c7020bM9511l.f23629d.mo9488j(c7025g2, -1.0f);
        } else {
            c7020bM9511l.f23629d.mo9488j(c7025g, -1.0f);
            c7020bM9511l.f23629d.mo9488j(c7025g2, 1.0f);
        }
        if (i11 != 8) {
            c7020bM9511l.m9491b(this, i11);
        }
        m9502c(c7020bM9511l);
    }

    /* JADX INFO: renamed from: f */
    public final void m9505f(C7025g c7025g, C7025g c7025g2, int i10, int i11) {
        C7020b c7020bM9511l = m9511l();
        C7025g c7025gM9512m = m9512m();
        c7025gM9512m.f23662d = 0;
        c7020bM9511l.m9492c(c7025g, c7025g2, c7025gM9512m, i10);
        if (i11 != 8) {
            c7020bM9511l.f23629d.mo9488j(m9509j(i11), (int) (c7020bM9511l.f23629d.mo9486h(c7025gM9512m) * (-1.0f)));
        }
        m9502c(c7020bM9511l);
    }

    /* JADX INFO: renamed from: g */
    public final void m9506g(C7025g c7025g, C7025g c7025g2, int i10, int i11) {
        C7020b c7020bM9511l = m9511l();
        C7025g c7025gM9512m = m9512m();
        c7025gM9512m.f23662d = 0;
        c7020bM9511l.m9493d(c7025g, c7025g2, c7025gM9512m, i10);
        if (i11 != 8) {
            c7020bM9511l.f23629d.mo9488j(m9509j(i11), (int) (c7020bM9511l.f23629d.mo9486h(c7025gM9512m) * (-1.0f)));
        }
        m9502c(c7020bM9511l);
    }

    /* JADX INFO: renamed from: h */
    public final void m9507h(C7020b c7020b) {
        int i10;
        if (c7020b.f23630e) {
            c7020b.f23626a.m9525n(this, c7020b.f23627b);
        } else {
            C7020b[] c7020bArr = this.f23641g;
            int i11 = this.f23645k;
            c7020bArr[i11] = c7020b;
            C7025g c7025g = c7020b.f23626a;
            c7025g.f23661c = i11;
            this.f23645k = i11 + 1;
            c7025g.m9526o(this, c7020b);
        }
        if (this.f23636b) {
            int i12 = 0;
            while (i12 < this.f23645k) {
                if (this.f23641g[i12] == null) {
                    System.out.println("WTF");
                }
                C7020b c7020b2 = this.f23641g[i12];
                if (c7020b2 != null && c7020b2.f23630e) {
                    c7020b2.f23626a.m9525n(this, c7020b2.f23627b);
                    this.f23647m.f23631a.m9519a(c7020b2);
                    this.f23641g[i12] = null;
                    int i13 = i12 + 1;
                    int i14 = i13;
                    while (true) {
                        i10 = this.f23645k;
                        if (i13 >= i10) {
                            break;
                        }
                        C7020b[] c7020bArr2 = this.f23641g;
                        int i15 = i13 - 1;
                        C7020b c7020b3 = c7020bArr2[i13];
                        c7020bArr2[i15] = c7020b3;
                        C7025g c7025g2 = c7020b3.f23626a;
                        if (c7025g2.f23661c == i13) {
                            c7025g2.f23661c = i15;
                        }
                        i14 = i13;
                        i13++;
                    }
                    if (i14 < i10) {
                        this.f23641g[i14] = null;
                    }
                    this.f23645k = i10 - 1;
                    i12--;
                }
                i12++;
            }
            this.f23636b = false;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m9508i() {
        for (int i10 = 0; i10 < this.f23645k; i10++) {
            C7020b c7020b = this.f23641g[i10];
            c7020b.f23626a.f23663e = c7020b.f23627b;
        }
    }

    /* JADX INFO: renamed from: j */
    public final C7025g m9509j(int i10) {
        if (this.f23644j + 1 >= this.f23640f) {
            m9513o();
        }
        C7025g c7025gM9500a = m9500a(C7025g.a.ERROR);
        int i11 = this.f23637c + 1;
        this.f23637c = i11;
        this.f23644j++;
        c7025gM9500a.f23660b = i11;
        c7025gM9500a.f23662d = i10;
        this.f23647m.f23633c[i11] = c7025gM9500a;
        C7024f c7024f = this.f23638d;
        c7024f.f23656i.f23657a = c7025gM9500a;
        float[] fArr = c7025gM9500a.f23666h;
        Arrays.fill(fArr, 0.0f);
        fArr[c7025gM9500a.f23662d] = 1.0f;
        c7024f.m9520j(c7025gM9500a);
        return c7025gM9500a;
    }

    /* JADX INFO: renamed from: k */
    public final C7025g m9510k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.f23644j + 1 >= this.f23640f) {
            m9513o();
        }
        if (!(obj instanceof C10110d)) {
            return null;
        }
        C10110d c10110d = (C10110d) obj;
        C7025g c7025g = c10110d.f36965i;
        if (c7025g == null) {
            c10110d.m14511k();
            c7025g = c10110d.f36965i;
        }
        int i10 = c7025g.f23660b;
        C7021c c7021c = this.f23647m;
        if (i10 != -1 && i10 <= this.f23637c && c7021c.f23633c[i10] != null) {
            return c7025g;
        }
        if (i10 != -1) {
            c7025g.m9524g();
        }
        int i11 = this.f23637c + 1;
        this.f23637c = i11;
        this.f23644j++;
        c7025g.f23660b = i11;
        c7025g.f23667j = C7025g.a.UNRESTRICTED;
        c7021c.f23633c[i11] = c7025g;
        return c7025g;
    }

    /* JADX INFO: renamed from: l */
    public final C7020b m9511l() {
        Object obj;
        C7021c c7021c = this.f23647m;
        C7023e c7023e = c7021c.f23631a;
        int i10 = c7023e.f23652b;
        if (i10 > 0) {
            int i11 = i10 - 1;
            Object[] objArr = c7023e.f23651a;
            obj = objArr[i11];
            objArr[i11] = null;
            c7023e.f23652b = i11;
        } else {
            obj = null;
        }
        C7020b c7020b = (C7020b) obj;
        if (c7020b == null) {
            return new C7020b(c7021c);
        }
        c7020b.f23626a = null;
        c7020b.f23629d.clear();
        c7020b.f23627b = 0.0f;
        c7020b.f23630e = false;
        return c7020b;
    }

    /* JADX INFO: renamed from: m */
    public final C7025g m9512m() {
        if (this.f23644j + 1 >= this.f23640f) {
            m9513o();
        }
        C7025g c7025gM9500a = m9500a(C7025g.a.SLACK);
        int i10 = this.f23637c + 1;
        this.f23637c = i10;
        this.f23644j++;
        c7025gM9500a.f23660b = i10;
        this.f23647m.f23633c[i10] = c7025gM9500a;
        return c7025gM9500a;
    }

    /* JADX INFO: renamed from: o */
    public final void m9513o() {
        int i10 = this.f23639e * 2;
        this.f23639e = i10;
        this.f23641g = (C7020b[]) Arrays.copyOf(this.f23641g, i10);
        C7021c c7021c = this.f23647m;
        c7021c.f23633c = (C7025g[]) Arrays.copyOf(c7021c.f23633c, this.f23639e);
        int i11 = this.f23639e;
        this.f23643i = new boolean[i11];
        this.f23640f = i11;
        this.f23646l = i11;
    }

    /* JADX INFO: renamed from: p */
    public final void m9514p() throws Exception {
        C7024f c7024f = this.f23638d;
        if (c7024f.mo9494e()) {
            m9508i();
            return;
        }
        if (!this.f23642h) {
            m9515q(c7024f);
            return;
        }
        for (int i10 = 0; i10 < this.f23645k; i10++) {
            if (!this.f23641g[i10].f23630e) {
                m9515q(c7024f);
                return;
            }
        }
        m9508i();
    }

    /* JADX INFO: renamed from: q */
    public final void m9515q(C7024f c7024f) throws Exception {
        for (int i10 = 0; i10 < this.f23645k; i10++) {
            C7020b c7020b = this.f23641g[i10];
            if (c7020b.f23626a.f23667j != C7025g.a.UNRESTRICTED) {
                float f10 = 0.0f;
                if (c7020b.f23627b < 0.0f) {
                    boolean z10 = false;
                    int i11 = 0;
                    while (!z10) {
                        i11++;
                        float f11 = Float.MAX_VALUE;
                        int i12 = -1;
                        int i13 = -1;
                        int i14 = 0;
                        int i15 = 0;
                        while (i14 < this.f23645k) {
                            C7020b c7020b2 = this.f23641g[i14];
                            if (c7020b2.f23626a.f23667j != C7025g.a.UNRESTRICTED && !c7020b2.f23630e && c7020b2.f23627b < f10) {
                                int iMo9483e = c7020b2.f23629d.mo9483e();
                                int i16 = 0;
                                while (i16 < iMo9483e) {
                                    C7025g c7025gMo9479a = c7020b2.f23629d.mo9479a(i16);
                                    float fMo9486h = c7020b2.f23629d.mo9486h(c7025gMo9479a);
                                    if (fMo9486h > f10) {
                                        for (int i17 = 0; i17 < 9; i17++) {
                                            float f12 = c7025gMo9479a.f23665g[i17] / fMo9486h;
                                            if ((f12 < f11 && i17 == i15) || i17 > i15) {
                                                i15 = i17;
                                                i13 = c7025gMo9479a.f23660b;
                                                i12 = i14;
                                                f11 = f12;
                                            }
                                        }
                                    }
                                    i16++;
                                    f10 = 0.0f;
                                }
                            }
                            i14++;
                            f10 = 0.0f;
                        }
                        if (i12 != -1) {
                            C7020b c7020b3 = this.f23641g[i12];
                            c7020b3.f23626a.f23661c = -1;
                            c7020b3.m9496g(this.f23647m.f23633c[i13]);
                            C7025g c7025g = c7020b3.f23626a;
                            c7025g.f23661c = i12;
                            c7025g.m9526o(this, c7020b3);
                        } else {
                            z10 = true;
                        }
                        if (i11 > this.f23644j / 2) {
                            z10 = true;
                        }
                        f10 = 0.0f;
                    }
                    break;
                }
            }
        }
        m9516r(c7024f);
        m9508i();
    }

    /* JADX INFO: renamed from: r */
    public final void m9516r(C7020b c7020b) {
        for (int i10 = 0; i10 < this.f23644j; i10++) {
            this.f23643i[i10] = false;
        }
        boolean z10 = false;
        int i11 = 0;
        while (!z10) {
            i11++;
            if (i11 >= this.f23644j * 2) {
                return;
            }
            C7025g c7025g = c7020b.f23626a;
            if (c7025g != null) {
                this.f23643i[c7025g.f23660b] = true;
            }
            C7025g c7025gMo9490a = c7020b.mo9490a(this.f23643i);
            if (c7025gMo9490a != null) {
                boolean[] zArr = this.f23643i;
                int i12 = c7025gMo9490a.f23660b;
                if (zArr[i12]) {
                    return;
                } else {
                    zArr[i12] = true;
                }
            }
            if (c7025gMo9490a != null) {
                float f10 = Float.MAX_VALUE;
                int i13 = -1;
                for (int i14 = 0; i14 < this.f23645k; i14++) {
                    C7020b c7020b2 = this.f23641g[i14];
                    if (c7020b2.f23626a.f23667j != C7025g.a.UNRESTRICTED && !c7020b2.f23630e && c7020b2.f23629d.mo9487i(c7025gMo9490a)) {
                        float fMo9486h = c7020b2.f23629d.mo9486h(c7025gMo9490a);
                        if (fMo9486h < 0.0f) {
                            float f11 = (-c7020b2.f23627b) / fMo9486h;
                            if (f11 < f10) {
                                i13 = i14;
                                f10 = f11;
                            }
                        }
                    }
                }
                if (i13 > -1) {
                    C7020b c7020b3 = this.f23641g[i13];
                    c7020b3.f23626a.f23661c = -1;
                    c7020b3.m9496g(c7025gMo9490a);
                    C7025g c7025g2 = c7020b3.f23626a;
                    c7025g2.f23661c = i13;
                    c7025g2.m9526o(this, c7020b3);
                }
            } else {
                z10 = true;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m9517s() {
        for (int i10 = 0; i10 < this.f23645k; i10++) {
            C7020b c7020b = this.f23641g[i10];
            if (c7020b != null) {
                this.f23647m.f23631a.m9519a(c7020b);
            }
            this.f23641g[i10] = null;
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m9518t() {
        C7021c c7021c;
        int i10 = 0;
        while (true) {
            c7021c = this.f23647m;
            C7025g[] c7025gArr = c7021c.f23633c;
            if (i10 >= c7025gArr.length) {
                break;
            }
            C7025g c7025g = c7025gArr[i10];
            if (c7025g != null) {
                c7025g.m9524g();
            }
            i10++;
        }
        C7023e c7023e = c7021c.f23632b;
        C7025g[] c7025gArr2 = this.f23648n;
        int length = this.f23649o;
        c7023e.getClass();
        if (length > c7025gArr2.length) {
            length = c7025gArr2.length;
        }
        for (int i11 = 0; i11 < length; i11++) {
            C7025g c7025g2 = c7025gArr2[i11];
            int i12 = c7023e.f23652b;
            Object[] objArr = c7023e.f23651a;
            if (i12 < objArr.length) {
                objArr[i12] = c7025g2;
                c7023e.f23652b = i12 + 1;
            }
        }
        this.f23649o = 0;
        Arrays.fill(c7021c.f23633c, (Object) null);
        this.f23637c = 0;
        C7024f c7024f = this.f23638d;
        c7024f.f23655h = 0;
        c7024f.f23627b = 0.0f;
        this.f23644j = 1;
        for (int i13 = 0; i13 < this.f23645k; i13++) {
            C7020b c7020b = this.f23641g[i13];
        }
        m9517s();
        this.f23645k = 0;
        this.f23650p = new C7020b(c7021c);
    }
}
