package p593d2;

import java.util.ArrayList;
import p573c2.C10110d;
import p573c2.C10111e;
import p573c2.InterfaceC10115i;

/* JADX INFO: renamed from: d2.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18043l extends AbstractC18047p {

    /* JADX INFO: renamed from: k */
    public static final int[] f58046k = new int[2];

    /* JADX INFO: renamed from: d2.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f58047a;

        static {
            int[] iArr = new int[AbstractC18047p.b.values().length];
            f58047a = iArr;
            try {
                iArr[AbstractC18047p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f58047a[AbstractC18047p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f58047a[AbstractC18047p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m24051m(int[] iArr, int i10, int i11, int i12, int i13, float f10, int i14) {
        int i15 = i11 - i10;
        int i16 = i13 - i12;
        if (i14 != -1) {
            if (i14 == 0) {
                iArr[0] = (int) ((i16 * f10) + 0.5f);
                iArr[1] = i16;
                return;
            } else {
                if (i14 != 1) {
                    return;
                }
                iArr[0] = i15;
                iArr[1] = (int) ((i15 * f10) + 0.5f);
                return;
            }
        }
        int i17 = (int) ((i16 * f10) + 0.5f);
        int i18 = (int) ((i15 / f10) + 0.5f);
        if (i17 <= i15) {
            iArr[0] = i17;
            iArr[1] = i16;
        } else if (i18 <= i16) {
            iArr[0] = i15;
            iArr[1] = i18;
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0262  */
    /* JADX WARN: Code duplicated, block: B:117:0x0271  */
    @Override // p593d2.AbstractC18047p, p593d2.InterfaceC18035d
    /* JADX INFO: renamed from: a */
    public final void mo24022a(InterfaceC18035d interfaceC18035d) {
        int iM24063g;
        int i10;
        int iM24063g2;
        float f10;
        float f11;
        float f12;
        int i11;
        if (a.f58047a[this.f58068j.ordinal()] == 3) {
            C10111e c10111e = this.f58060b;
            m24064l(c10111e.f36976K, c10111e.f36978M, 0);
            return;
        }
        C18038g c18038g = this.f58063e;
        boolean z10 = c18038g.f58041j;
        C18037f c18037f = this.f58066h;
        C18037f c18037f2 = this.f58067i;
        if (!z10 && this.f58062d == C10111e.b.MATCH_CONSTRAINT) {
            C10111e c10111e2 = this.f58060b;
            int i12 = c10111e2.f37028s;
            if (i12 == 2) {
                C10111e c10111e3 = c10111e2.f36988W;
                if (c10111e3 != null) {
                    C18038g c18038g2 = c10111e3.f36998d.f58063e;
                    if (c18038g2.f58041j) {
                        c18038g.mo24039d((int) ((c18038g2.f58038g * c10111e2.f37036x) + 0.5f));
                    }
                }
            } else if (i12 == 3) {
                int i13 = c10111e2.f37030t;
                if (i13 == 0 || i13 == 3) {
                    C18045n c18045n = c10111e2.f37000e;
                    C18037f c18037f3 = c18045n.f58066h;
                    C18037f c18037f4 = c18045n.f58067i;
                    boolean z11 = c10111e2.f36976K.f36962f != null;
                    boolean z12 = c10111e2.f36977L.f36962f != null;
                    boolean z13 = c10111e2.f36978M.f36962f != null;
                    boolean z14 = c10111e2.f36979N.f36962f != null;
                    int i14 = c10111e2.f36993a0;
                    if (z11 && z12 && z13 && z14) {
                        float f13 = c10111e2.f36991Z;
                        boolean z15 = c18037f3.f58041j;
                        int[] iArr = f58046k;
                        if (z15 && c18037f4.f58041j) {
                            if (c18037f.f58034c && c18037f2.f58034c) {
                                m24051m(iArr, ((C18037f) c18037f.f58043l.get(0)).f58038g + c18037f.f58037f, ((C18037f) c18037f2.f58043l.get(0)).f58038g - c18037f2.f58037f, c18037f3.f58038g + c18037f3.f58037f, c18037f4.f58038g - c18037f4.f58037f, f13, i14);
                                c18038g.mo24039d(iArr[0]);
                                this.f58060b.f37000e.f58063e.mo24039d(iArr[1]);
                                return;
                            }
                            return;
                        }
                        boolean z16 = c18037f.f58041j;
                        ArrayList arrayList = c18037f3.f58043l;
                        if (z16 && c18037f2.f58041j) {
                            if (!c18037f3.f58034c || !c18037f4.f58034c) {
                                return;
                            }
                            m24051m(iArr, c18037f.f58038g + c18037f.f58037f, c18037f2.f58038g - c18037f2.f58037f, ((C18037f) arrayList.get(0)).f58038g + c18037f3.f58037f, ((C18037f) c18037f4.f58043l.get(0)).f58038g - c18037f4.f58037f, f13, i14);
                            c18038g.mo24039d(iArr[0]);
                            this.f58060b.f37000e.f58063e.mo24039d(iArr[1]);
                        }
                        if (!c18037f.f58034c || !c18037f2.f58034c || !c18037f3.f58034c || !c18037f4.f58034c) {
                            return;
                        }
                        m24051m(iArr, ((C18037f) c18037f.f58043l.get(0)).f58038g + c18037f.f58037f, ((C18037f) c18037f2.f58043l.get(0)).f58038g - c18037f2.f58037f, ((C18037f) arrayList.get(0)).f58038g + c18037f3.f58037f, ((C18037f) c18037f4.f58043l.get(0)).f58038g - c18037f4.f58037f, f13, i14);
                        c18038g.mo24039d(iArr[0]);
                        this.f58060b.f37000e.f58063e.mo24039d(iArr[1]);
                    } else if (z11 && z13) {
                        if (!c18037f.f58034c || !c18037f2.f58034c) {
                            return;
                        }
                        float f14 = c10111e2.f36991Z;
                        int i15 = ((C18037f) c18037f.f58043l.get(0)).f58038g + c18037f.f58037f;
                        int i16 = ((C18037f) c18037f2.f58043l.get(0)).f58038g - c18037f2.f58037f;
                        if (i14 == -1 || i14 == 0) {
                            int iM24063g3 = m24063g(i16 - i15, 0);
                            int i17 = (int) ((iM24063g3 * f14) + 0.5f);
                            int iM24063g4 = m24063g(i17, 1);
                            if (i17 != iM24063g4) {
                                iM24063g3 = (int) ((iM24063g4 / f14) + 0.5f);
                            }
                            c18038g.mo24039d(iM24063g3);
                            this.f58060b.f37000e.f58063e.mo24039d(iM24063g4);
                        } else if (i14 == 1) {
                            int iM24063g5 = m24063g(i16 - i15, 0);
                            int i18 = (int) ((iM24063g5 / f14) + 0.5f);
                            int iM24063g6 = m24063g(i18, 1);
                            if (i18 != iM24063g6) {
                                iM24063g5 = (int) ((iM24063g6 * f14) + 0.5f);
                            }
                            c18038g.mo24039d(iM24063g5);
                            this.f58060b.f37000e.f58063e.mo24039d(iM24063g6);
                        }
                    } else if (z12 && z14) {
                        if (!c18037f3.f58034c || !c18037f4.f58034c) {
                            return;
                        }
                        float f15 = c10111e2.f36991Z;
                        int i19 = ((C18037f) c18037f3.f58043l.get(0)).f58038g + c18037f3.f58037f;
                        int i20 = ((C18037f) c18037f4.f58043l.get(0)).f58038g - c18037f4.f58037f;
                        if (i14 == -1) {
                            iM24063g = m24063g(i20 - i19, 1);
                            i10 = (int) ((iM24063g / f15) + 0.5f);
                            iM24063g2 = m24063g(i10, 0);
                            if (i10 != iM24063g2) {
                                iM24063g = (int) ((iM24063g2 * f15) + 0.5f);
                            }
                            c18038g.mo24039d(iM24063g2);
                            this.f58060b.f37000e.f58063e.mo24039d(iM24063g);
                        } else if (i14 == 0) {
                            int iM24063g7 = m24063g(i20 - i19, 1);
                            int i21 = (int) ((iM24063g7 * f15) + 0.5f);
                            int iM24063g8 = m24063g(i21, 0);
                            if (i21 != iM24063g8) {
                                iM24063g7 = (int) ((iM24063g8 / f15) + 0.5f);
                            }
                            c18038g.mo24039d(iM24063g8);
                            this.f58060b.f37000e.f58063e.mo24039d(iM24063g7);
                        } else if (i14 == 1) {
                            iM24063g = m24063g(i20 - i19, 1);
                            i10 = (int) ((iM24063g / f15) + 0.5f);
                            iM24063g2 = m24063g(i10, 0);
                            if (i10 != iM24063g2) {
                                iM24063g = (int) ((iM24063g2 * f15) + 0.5f);
                            }
                            c18038g.mo24039d(iM24063g2);
                            this.f58060b.f37000e.f58063e.mo24039d(iM24063g);
                        }
                    }
                } else {
                    int i22 = c10111e2.f36993a0;
                    if (i22 != -1) {
                        if (i22 == 0) {
                            f12 = c10111e2.f37000e.f58063e.f58038g / c10111e2.f36991Z;
                            i11 = (int) (f12 + 0.5f);
                        } else if (i22 != 1) {
                            i11 = 0;
                        } else {
                            f10 = c10111e2.f37000e.f58063e.f58038g;
                            f11 = c10111e2.f36991Z;
                        }
                        c18038g.mo24039d(i11);
                    } else {
                        f10 = c10111e2.f37000e.f58063e.f58038g;
                        f11 = c10111e2.f36991Z;
                    }
                    f12 = f10 * f11;
                    i11 = (int) (f12 + 0.5f);
                    c18038g.mo24039d(i11);
                }
            }
        }
        if (c18037f.f58034c && c18037f2.f58034c) {
            if (c18037f.f58041j && c18037f2.f58041j && c18038g.f58041j) {
                return;
            }
            if (!c18038g.f58041j && this.f58062d == C10111e.b.MATCH_CONSTRAINT) {
                C10111e c10111e4 = this.f58060b;
                if (c10111e4.f37028s == 0 && !c10111e4.m14519C()) {
                    C18037f c18037f5 = (C18037f) c18037f.f58043l.get(0);
                    C18037f c18037f6 = (C18037f) c18037f2.f58043l.get(0);
                    int i23 = c18037f5.f58038g + c18037f.f58037f;
                    int i24 = c18037f6.f58038g + c18037f2.f58037f;
                    c18037f.mo24039d(i23);
                    c18037f2.mo24039d(i24);
                    c18038g.mo24039d(i24 - i23);
                    return;
                }
            }
            if (!c18038g.f58041j && this.f58062d == C10111e.b.MATCH_CONSTRAINT && this.f58059a == 1 && c18037f.f58043l.size() > 0 && c18037f2.f58043l.size() > 0) {
                int iMin = Math.min((((C18037f) c18037f2.f58043l.get(0)).f58038g + c18037f2.f58037f) - (((C18037f) c18037f.f58043l.get(0)).f58038g + c18037f.f58037f), c18038g.f58044m);
                C10111e c10111e5 = this.f58060b;
                int i25 = c10111e5.f37035w;
                int iMax = Math.max(c10111e5.f37034v, iMin);
                if (i25 > 0) {
                    iMax = Math.min(i25, iMax);
                }
                c18038g.mo24039d(iMax);
            }
            if (c18038g.f58041j) {
                C18037f c18037f7 = (C18037f) c18037f.f58043l.get(0);
                C18037f c18037f8 = (C18037f) c18037f2.f58043l.get(0);
                int i26 = c18037f7.f58038g;
                int i27 = c18037f.f58037f + i26;
                int i28 = c18037f8.f58038g;
                int i29 = c18037f2.f58037f + i28;
                float f16 = this.f58060b.f37005g0;
                if (c18037f7 == c18037f8) {
                    f16 = 0.5f;
                } else {
                    i26 = i27;
                    i28 = i29;
                }
                c18037f.mo24039d((int) ((((i28 - i26) - c18038g.f58038g) * f16) + i26 + 0.5f));
                c18037f2.mo24039d(c18037f.f58038g + c18038g.f58038g);
            }
        }
    }

    @Override // p593d2.AbstractC18047p
    /* JADX INFO: renamed from: d */
    public final void mo24023d() {
        C10111e c10111e;
        C10111e c10111e2;
        C10111e.b bVar;
        C10111e c10111e3;
        C10111e c10111e4;
        C10111e.b bVar2;
        C10111e c10111e5 = this.f58060b;
        boolean z10 = c10111e5.f36992a;
        C18038g c18038g = this.f58063e;
        if (z10) {
            c18038g.mo24039d(c10111e5.m14551v());
        }
        boolean z11 = c18038g.f58041j;
        C18037f c18037f = this.f58067i;
        C18037f c18037f2 = this.f58066h;
        if (z11) {
            C10111e.b bVar3 = this.f58062d;
            C10111e.b bVar4 = C10111e.b.MATCH_PARENT;
            if (bVar3 == bVar4 && (c10111e2 = (c10111e = this.f58060b).f36988W) != null && ((bVar = c10111e2.f36987V[0]) == C10111e.b.FIXED || bVar == bVar4)) {
                AbstractC18047p.m24059b(c18037f2, c10111e2.f36998d.f58066h, c10111e.f36976K.m14505e());
                AbstractC18047p.m24059b(c18037f, c10111e2.f36998d.f58067i, -this.f58060b.f36978M.m14505e());
                return;
            }
        } else {
            C10111e c10111e6 = this.f58060b;
            C10111e.b bVar5 = c10111e6.f36987V[0];
            this.f58062d = bVar5;
            if (bVar5 != C10111e.b.MATCH_CONSTRAINT) {
                C10111e.b bVar6 = C10111e.b.MATCH_PARENT;
                if (bVar5 == bVar6 && (c10111e4 = c10111e6.f36988W) != null && ((bVar2 = c10111e4.f36987V[0]) == C10111e.b.FIXED || bVar2 == bVar6)) {
                    int iM14551v = (c10111e4.m14551v() - this.f58060b.f36976K.m14505e()) - this.f58060b.f36978M.m14505e();
                    AbstractC18047p.m24059b(c18037f2, c10111e4.f36998d.f58066h, this.f58060b.f36976K.m14505e());
                    AbstractC18047p.m24059b(c18037f, c10111e4.f36998d.f58067i, -this.f58060b.f36978M.m14505e());
                    c18038g.mo24039d(iM14551v);
                    return;
                }
                if (bVar5 == C10111e.b.FIXED) {
                    c18038g.mo24039d(c10111e6.m14551v());
                }
            }
        }
        if (c18038g.f58041j) {
            C10111e c10111e7 = this.f58060b;
            if (c10111e7.f36992a) {
                C10110d[] c10110dArr = c10111e7.f36984S;
                C10110d c10110d = c10110dArr[0];
                C10110d c10110d2 = c10110d.f36962f;
                if (c10110d2 != null && c10110dArr[1].f36962f != null) {
                    if (c10111e7.m14519C()) {
                        c18037f2.f58037f = this.f58060b.f36984S[0].m14505e();
                        c18037f.f58037f = -this.f58060b.f36984S[1].m14505e();
                        return;
                    }
                    C18037f c18037fM24060h = AbstractC18047p.m24060h(this.f58060b.f36984S[0]);
                    if (c18037fM24060h != null) {
                        AbstractC18047p.m24059b(c18037f2, c18037fM24060h, this.f58060b.f36984S[0].m14505e());
                    }
                    C18037f c18037fM24060h2 = AbstractC18047p.m24060h(this.f58060b.f36984S[1]);
                    if (c18037fM24060h2 != null) {
                        AbstractC18047p.m24059b(c18037f, c18037fM24060h2, -this.f58060b.f36984S[1].m14505e());
                    }
                    c18037f2.f58033b = true;
                    c18037f.f58033b = true;
                    return;
                }
                if (c10110d2 != null) {
                    C18037f c18037fM24060h3 = AbstractC18047p.m24060h(c10110d);
                    if (c18037fM24060h3 != null) {
                        AbstractC18047p.m24059b(c18037f2, c18037fM24060h3, this.f58060b.f36984S[0].m14505e());
                        AbstractC18047p.m24059b(c18037f, c18037f2, c18038g.f58038g);
                        return;
                    }
                    return;
                }
                C10110d c10110d3 = c10110dArr[1];
                if (c10110d3.f36962f != null) {
                    C18037f c18037fM24060h4 = AbstractC18047p.m24060h(c10110d3);
                    if (c18037fM24060h4 != null) {
                        AbstractC18047p.m24059b(c18037f, c18037fM24060h4, -this.f58060b.f36984S[1].m14505e());
                        AbstractC18047p.m24059b(c18037f2, c18037f, -c18038g.f58038g);
                        return;
                    }
                    return;
                }
                if ((c10111e7 instanceof InterfaceC10115i) || c10111e7.f36988W == null || c10111e7.mo14545n(C10110d.a.CENTER).f36962f != null) {
                    return;
                }
                C10111e c10111e8 = this.f58060b;
                AbstractC18047p.m24059b(c18037f2, c10111e8.f36988W.f36998d.f58066h, c10111e8.m14552w());
                AbstractC18047p.m24059b(c18037f, c18037f2, c18038g.f58038g);
                return;
            }
        }
        if (this.f58062d == C10111e.b.MATCH_CONSTRAINT) {
            C10111e c10111e9 = this.f58060b;
            int i10 = c10111e9.f37028s;
            if (i10 == 2) {
                C10111e c10111e10 = c10111e9.f36988W;
                if (c10111e10 != null) {
                    C18038g c18038g2 = c10111e10.f37000e.f58063e;
                    c18038g.f58043l.add(c18038g2);
                    c18038g2.f58042k.add(c18038g);
                    c18038g.f58033b = true;
                    c18038g.f58042k.add(c18037f2);
                    c18038g.f58042k.add(c18037f);
                }
            } else if (i10 == 3) {
                if (c10111e9.f37030t == 3) {
                    c18037f2.f58032a = this;
                    c18037f.f58032a = this;
                    C18045n c18045n = c10111e9.f37000e;
                    c18045n.f58066h.f58032a = this;
                    c18045n.f58067i.f58032a = this;
                    c18038g.f58032a = this;
                    if (c10111e9.m14520D()) {
                        c18038g.f58043l.add(this.f58060b.f37000e.f58063e);
                        this.f58060b.f37000e.f58063e.f58042k.add(c18038g);
                        C18045n c18045n2 = this.f58060b.f37000e;
                        c18045n2.f58063e.f58032a = this;
                        c18038g.f58043l.add(c18045n2.f58066h);
                        c18038g.f58043l.add(this.f58060b.f37000e.f58067i);
                        this.f58060b.f37000e.f58066h.f58042k.add(c18038g);
                        this.f58060b.f37000e.f58067i.f58042k.add(c18038g);
                    } else if (this.f58060b.m14519C()) {
                        this.f58060b.f37000e.f58063e.f58043l.add(c18038g);
                        c18038g.f58042k.add(this.f58060b.f37000e.f58063e);
                    } else {
                        this.f58060b.f37000e.f58063e.f58043l.add(c18038g);
                    }
                } else {
                    C18038g c18038g3 = c10111e9.f37000e.f58063e;
                    c18038g.f58043l.add(c18038g3);
                    c18038g3.f58042k.add(c18038g);
                    this.f58060b.f37000e.f58066h.f58042k.add(c18038g);
                    this.f58060b.f37000e.f58067i.f58042k.add(c18038g);
                    c18038g.f58033b = true;
                    c18038g.f58042k.add(c18037f2);
                    c18038g.f58042k.add(c18037f);
                    c18037f2.f58043l.add(c18038g);
                    c18037f.f58043l.add(c18038g);
                }
            }
        }
        C10111e c10111e11 = this.f58060b;
        C10110d[] c10110dArr2 = c10111e11.f36984S;
        C10110d c10110d4 = c10110dArr2[0];
        C10110d c10110d5 = c10110d4.f36962f;
        if (c10110d5 != null && c10110dArr2[1].f36962f != null) {
            if (c10111e11.m14519C()) {
                c18037f2.f58037f = this.f58060b.f36984S[0].m14505e();
                c18037f.f58037f = -this.f58060b.f36984S[1].m14505e();
                return;
            }
            C18037f c18037fM24060h5 = AbstractC18047p.m24060h(this.f58060b.f36984S[0]);
            C18037f c18037fM24060h6 = AbstractC18047p.m24060h(this.f58060b.f36984S[1]);
            if (c18037fM24060h5 != null) {
                c18037fM24060h5.m24037b(this);
            }
            if (c18037fM24060h6 != null) {
                c18037fM24060h6.m24037b(this);
            }
            this.f58068j = AbstractC18047p.b.CENTER;
            return;
        }
        if (c10110d5 != null) {
            C18037f c18037fM24060h7 = AbstractC18047p.m24060h(c10110d4);
            if (c18037fM24060h7 != null) {
                AbstractC18047p.m24059b(c18037f2, c18037fM24060h7, this.f58060b.f36984S[0].m14505e());
                m24062c(c18037f, c18037f2, 1, c18038g);
                return;
            }
            return;
        }
        C10110d c10110d6 = c10110dArr2[1];
        if (c10110d6.f36962f != null) {
            C18037f c18037fM24060h8 = AbstractC18047p.m24060h(c10110d6);
            if (c18037fM24060h8 != null) {
                AbstractC18047p.m24059b(c18037f, c18037fM24060h8, -this.f58060b.f36984S[1].m14505e());
                m24062c(c18037f2, c18037f, -1, c18038g);
                return;
            }
            return;
        }
        if ((c10111e11 instanceof InterfaceC10115i) || (c10111e3 = c10111e11.f36988W) == null) {
            return;
        }
        AbstractC18047p.m24059b(c18037f2, c10111e3.f36998d.f58066h, c10111e11.m14552w());
        m24062c(c18037f, c18037f2, 1, c18038g);
    }

    @Override // p593d2.AbstractC18047p
    /* JADX INFO: renamed from: e */
    public final void mo24024e() {
        C18037f c18037f = this.f58066h;
        if (c18037f.f58041j) {
            this.f58060b.f36995b0 = c18037f.f58038g;
        }
    }

    @Override // p593d2.AbstractC18047p
    /* JADX INFO: renamed from: f */
    public final void mo24025f() {
        this.f58061c = null;
        this.f58066h.m24038c();
        this.f58067i.m24038c();
        this.f58063e.m24038c();
        this.f58065g = false;
    }

    @Override // p593d2.AbstractC18047p
    /* JADX INFO: renamed from: k */
    public final boolean mo24027k() {
        return this.f58062d != C10111e.b.MATCH_CONSTRAINT || this.f58060b.f37028s == 0;
    }

    /* JADX INFO: renamed from: n */
    public final void m24052n() {
        this.f58065g = false;
        C18037f c18037f = this.f58066h;
        c18037f.m24038c();
        c18037f.f58041j = false;
        C18037f c18037f2 = this.f58067i;
        c18037f2.m24038c();
        c18037f2.f58041j = false;
        this.f58063e.f58041j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f58060b.f37015l0;
    }
}
