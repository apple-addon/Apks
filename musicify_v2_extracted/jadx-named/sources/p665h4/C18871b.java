package p665h4;

import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParserException;
import p047C3.C0497K;
import p047C3.C0550x;
import p195J3.C2531w;
import p434Uf.C6809l0;
import p521Z3.C8175E;
import p521Z3.C8181K;
import p521Z3.C8182L;
import p521Z3.C8196j;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8201o;
import p521Z3.InterfaceC8202p;
import p686i4.C19091b;
import p877t4.C23272g;
import p924w4.InterfaceC24308n;
import p987z3.C25700A;
import p987z3.C25701B;
import p987z3.C25739r;
import p987z3.C25747z;

/* JADX INFO: renamed from: h4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18871b implements InterfaceC8200n {

    /* JADX INFO: renamed from: b */
    public InterfaceC8202p f60598b;

    /* JADX INFO: renamed from: c */
    public int f60599c;

    /* JADX INFO: renamed from: d */
    public int f60600d;

    /* JADX INFO: renamed from: e */
    public int f60601e;

    /* JADX INFO: renamed from: g */
    public C19091b f60603g;

    /* JADX INFO: renamed from: h */
    public C8196j f60604h;

    /* JADX INFO: renamed from: i */
    public C8181K f60605i;

    /* JADX INFO: renamed from: j */
    public C23272g f60606j;

    /* JADX INFO: renamed from: a */
    public final C0497K f60597a = new C0497K(2);

    /* JADX INFO: renamed from: f */
    public long f60602f = -1;

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: a */
    public final void mo2597a(InterfaceC8202p interfaceC8202p) {
        this.f60598b = interfaceC8202p;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: b */
    public final boolean mo2598b(InterfaceC8201o interfaceC8201o) throws IOException {
        String strM903v;
        C8196j c8196j = (C8196j) interfaceC8201o;
        C0497K c0497k = this.f60597a;
        c0497k.m880K(2);
        c8196j.peekFully(c0497k.f1631a, 0, 2, false);
        if (c0497k.m877H() == 65496) {
            while (true) {
                c0497k.m880K(2);
                c8196j.peekFully(c0497k.f1631a, 0, 2, false);
                int iM877H = c0497k.m877H();
                this.f60600d = iM877H;
                if (iM877H == 65498) {
                    break;
                }
                c0497k.m880K(2);
                c8196j.peekFully(c0497k.f1631a, 0, 2, false);
                int iM877H2 = c0497k.m877H() - 2;
                if (iM877H2 < 0) {
                    break;
                }
                if (this.f60600d != 65505) {
                    c8196j.m10725c(iM877H2, false);
                } else {
                    c0497k.m880K(iM877H2);
                    c8196j.peekFully(c0497k.f1631a, 0, iM877H2, false);
                    if (Objects.equals(c0497k.m903v(), "http://ns.adobe.com/xap/1.0/") && (strM903v = c0497k.m903v()) != null) {
                        String[] strArr = C18873d.f60612a;
                        for (int i10 = 0; i10 < 4; i10++) {
                            if (strM903v.contains(strArr[i10] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0107  */
    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: c */
    public final int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws IOException {
        String strM903v;
        C18872c c18872cM25105a;
        C6809l0 c6809l0;
        int i10;
        C19091b c19091b;
        long j10;
        byte b10 = -1;
        int i11 = this.f60599c;
        C0497K c0497k = this.f60597a;
        if (i11 == 0) {
            c0497k.m880K(2);
            ((C8196j) interfaceC8201o).readFully(c0497k.f1631a, 0, 2, false);
            int iM877H = c0497k.m877H();
            this.f60600d = iM877H;
            if (iM877H == 65498) {
                if (this.f60602f != -1) {
                    this.f60599c = 4;
                    return 0;
                }
                m25104f();
                return 0;
            }
            if ((iM877H < 65488 || iM877H > 65497) && iM877H != 65281) {
                this.f60599c = 1;
            }
        } else {
            if (i11 == 1) {
                C8196j c8196j = (C8196j) interfaceC8201o;
                c0497k.m880K(2);
                c8196j.peekFully(c0497k.f1631a, 0, 2, false);
                this.f60601e = c0497k.m877H() - 2;
                c8196j.m10730h(2, false);
                this.f60599c = 2;
                return 0;
            }
            if (i11 != 2) {
                if (i11 != 4) {
                    if (i11 != 5) {
                        if (i11 == 6) {
                            return -1;
                        }
                        throw new IllegalStateException();
                    }
                    if (this.f60605i == null || interfaceC8201o != this.f60604h) {
                        C8196j c8196j2 = (C8196j) interfaceC8201o;
                        this.f60604h = c8196j2;
                        this.f60605i = new C8181K(c8196j2, this.f60602f);
                    }
                    C23272g c23272g = this.f60606j;
                    c23272g.getClass();
                    int iMo2599c = c23272g.mo2599c(this.f60605i, c8175e);
                    if (iMo2599c == 1) {
                        c8175e.f28370a += this.f60602f;
                    }
                    return iMo2599c;
                }
                long j11 = ((C8196j) interfaceC8201o).f28489d;
                long j12 = this.f60602f;
                if (j11 != j12) {
                    c8175e.f28370a = j12;
                    return 1;
                }
                C8196j c8196j3 = (C8196j) interfaceC8201o;
                if (!c8196j3.peekFully(c0497k.f1631a, 0, 1, true)) {
                    m25104f();
                    return 0;
                }
                c8196j3.f28491f = 0;
                if (this.f60606j == null) {
                    this.f60606j = new C23272g(InterfaceC24308n.a.f82060a, 8);
                }
                C8181K c8181k = new C8181K(c8196j3, this.f60602f);
                this.f60605i = c8181k;
                if (!this.f60606j.mo2598b(c8181k)) {
                    m25104f();
                    return 0;
                }
                C23272g c23272g2 = this.f60606j;
                long j13 = this.f60602f;
                InterfaceC8202p interfaceC8202p = this.f60598b;
                interfaceC8202p.getClass();
                c23272g2.mo2597a(new C8182L(j13, interfaceC8202p));
                C19091b c19091b2 = this.f60603g;
                c19091b2.getClass();
                InterfaceC8202p interfaceC8202p2 = this.f60598b;
                interfaceC8202p2.getClass();
                InterfaceC8183M interfaceC8183MTrack = interfaceC8202p2.track(1024, 4);
                C25739r.a aVar = new C25739r.a();
                aVar.f88892m = C25700A.m32069n("image/jpeg");
                aVar.f88890k = new C25747z(c19091b2);
                C2531w.m4039a(aVar, interfaceC8183MTrack);
                this.f60599c = 5;
                return 0;
            }
            if (this.f60600d == 65505) {
                C0497K c0497k2 = new C0497K(this.f60601e);
                ((C8196j) interfaceC8201o).readFully(c0497k2.f1631a, 0, this.f60601e, false);
                if (this.f60603g == null && "http://ns.adobe.com/xap/1.0/".equals(c0497k2.m903v()) && (strM903v = c0497k2.m903v()) != null) {
                    long j14 = ((C8196j) interfaceC8201o).f28488c;
                    if (j14 == -1) {
                        c19091b = null;
                    } else {
                        try {
                            c18872cM25105a = C18873d.m25105a(strM903v);
                        } catch (NumberFormatException | XmlPullParserException | C25701B unused) {
                            C0550x.m1062g("Ignoring unexpected XMP metadata");
                            c18872cM25105a = null;
                        }
                        if (c18872cM25105a != null && (i10 = (c6809l0 = c18872cM25105a.f60608b).f23114d) >= 2) {
                            int i12 = i10 - 1;
                            long j15 = -1;
                            long j16 = -1;
                            long j17 = -1;
                            long j18 = -1;
                            while (i12 >= 0) {
                                C18872c.a aVar2 = (C18872c.a) c6809l0.get(i12);
                                String str = aVar2.f60609a;
                                byte b11 = b10;
                                boolean z10 = str.equals(MimeTypes.VIDEO_MP4) || str.equals("video/quicktime");
                                if (i12 == 0) {
                                    j14 -= aVar2.f60611c;
                                    j10 = 0;
                                } else {
                                    j10 = j14 - aVar2.f60610b;
                                }
                                long j19 = j14;
                                j14 = j10;
                                if (z10 && j14 != j19) {
                                    j18 = j19 - j14;
                                    j17 = j14;
                                }
                                if (i12 == 0) {
                                    j16 = j19;
                                    j15 = j14;
                                }
                                i12--;
                                b10 = b11;
                            }
                            if (j17 == -1 || j18 == -1 || j15 == -1 || j16 == -1) {
                                c19091b = null;
                            } else {
                                c19091b = new C19091b(j15, j16, c18872cM25105a.f60607a, j17, j18);
                            }
                        } else {
                            c19091b = null;
                        }
                    }
                    this.f60603g = c19091b;
                    if (c19091b != null) {
                        this.f60602f = c19091b.f68512d;
                    }
                }
            } else {
                ((C8196j) interfaceC8201o).m10730h(this.f60601e, false);
            }
            this.f60599c = 0;
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public final void m25104f() {
        InterfaceC8202p interfaceC8202p = this.f60598b;
        interfaceC8202p.getClass();
        interfaceC8202p.endTracks();
        this.f60598b.mo5365b(new InterfaceC8176F.b(C16311C.TIME_UNSET));
        this.f60599c = 6;
    }

    @Override // p521Z3.InterfaceC8200n
    public final void release() {
        C23272g c23272g = this.f60606j;
        if (c23272g != null) {
            c23272g.getClass();
        }
    }

    @Override // p521Z3.InterfaceC8200n
    public final void seek(long j10, long j11) {
        if (j10 == 0) {
            this.f60599c = 0;
            this.f60606j = null;
        } else if (this.f60599c == 5) {
            C23272g c23272g = this.f60606j;
            c23272g.getClass();
            c23272g.seek(j10, j11);
        }
    }
}
