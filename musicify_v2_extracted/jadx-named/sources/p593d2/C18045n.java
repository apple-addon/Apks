package p593d2;

import p573c2.C10110d;
import p573c2.C10111e;
import p573c2.InterfaceC10115i;

/* JADX INFO: renamed from: d2.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18045n extends AbstractC18047p {

    /* JADX INFO: renamed from: k */
    public C18037f f58050k;

    /* JADX INFO: renamed from: l */
    public C18032a f58051l;

    /* JADX INFO: renamed from: d2.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f58052a;

        static {
            int[] iArr = new int[AbstractC18047p.b.values().length];
            f58052a = iArr;
            try {
                iArr[AbstractC18047p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f58052a[AbstractC18047p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f58052a[AbstractC18047p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // p593d2.AbstractC18047p, p593d2.InterfaceC18035d
    /* JADX INFO: renamed from: a */
    public final void mo24022a(InterfaceC18035d interfaceC18035d) {
        float f10;
        float f11;
        float f12;
        int i10;
        if (a.f58052a[this.f58068j.ordinal()] == 3) {
            C10111e c10111e = this.f58060b;
            m24064l(c10111e.f36977L, c10111e.f36979N, 1);
            return;
        }
        C18038g c18038g = this.f58063e;
        if (c18038g.f58034c && !c18038g.f58041j && this.f58062d == C10111e.b.MATCH_CONSTRAINT) {
            C10111e c10111e2 = this.f58060b;
            int i11 = c10111e2.f37030t;
            if (i11 == 2) {
                C10111e c10111e3 = c10111e2.f36988W;
                if (c10111e3 != null) {
                    C18038g c18038g2 = c10111e3.f37000e.f58063e;
                    if (c18038g2.f58041j) {
                        c18038g.mo24039d((int) ((c18038g2.f58038g * c10111e2.f36966A) + 0.5f));
                    }
                }
            } else if (i11 == 3) {
                C18038g c18038g3 = c10111e2.f36998d.f58063e;
                if (c18038g3.f58041j) {
                    int i12 = c10111e2.f36993a0;
                    if (i12 != -1) {
                        if (i12 == 0) {
                            f12 = c18038g3.f58038g * c10111e2.f36991Z;
                            i10 = (int) (f12 + 0.5f);
                        } else if (i12 != 1) {
                            i10 = 0;
                        } else {
                            f10 = c18038g3.f58038g;
                            f11 = c10111e2.f36991Z;
                        }
                        c18038g.mo24039d(i10);
                    } else {
                        f10 = c18038g3.f58038g;
                        f11 = c10111e2.f36991Z;
                    }
                    f12 = f10 / f11;
                    i10 = (int) (f12 + 0.5f);
                    c18038g.mo24039d(i10);
                }
            }
        }
        C18037f c18037f = this.f58066h;
        if (c18037f.f58034c) {
            C18037f c18037f2 = this.f58067i;
            if (c18037f2.f58034c) {
                if (c18037f.f58041j && c18037f2.f58041j && c18038g.f58041j) {
                    return;
                }
                if (!c18038g.f58041j && this.f58062d == C10111e.b.MATCH_CONSTRAINT) {
                    C10111e c10111e4 = this.f58060b;
                    if (c10111e4.f37028s == 0 && !c10111e4.m14520D()) {
                        C18037f c18037f3 = (C18037f) c18037f.f58043l.get(0);
                        C18037f c18037f4 = (C18037f) c18037f2.f58043l.get(0);
                        int i13 = c18037f3.f58038g + c18037f.f58037f;
                        int i14 = c18037f4.f58038g + c18037f2.f58037f;
                        c18037f.mo24039d(i13);
                        c18037f2.mo24039d(i14);
                        c18038g.mo24039d(i14 - i13);
                        return;
                    }
                }
                if (!c18038g.f58041j && this.f58062d == C10111e.b.MATCH_CONSTRAINT && this.f58059a == 1 && c18037f.f58043l.size() > 0 && c18037f2.f58043l.size() > 0) {
                    C18037f c18037f5 = (C18037f) c18037f.f58043l.get(0);
                    int i15 = (((C18037f) c18037f2.f58043l.get(0)).f58038g + c18037f2.f58037f) - (c18037f5.f58038g + c18037f.f58037f);
                    int i16 = c18038g.f58044m;
                    if (i15 < i16) {
                        c18038g.mo24039d(i15);
                    } else {
                        c18038g.mo24039d(i16);
                    }
                }
                if (c18038g.f58041j && c18037f.f58043l.size() > 0 && c18037f2.f58043l.size() > 0) {
                    C18037f c18037f6 = (C18037f) c18037f.f58043l.get(0);
                    C18037f c18037f7 = (C18037f) c18037f2.f58043l.get(0);
                    int i17 = c18037f6.f58038g;
                    int i18 = c18037f.f58037f + i17;
                    int i19 = c18037f7.f58038g;
                    int i20 = c18037f2.f58037f + i19;
                    float f13 = this.f58060b.f37007h0;
                    if (c18037f6 == c18037f7) {
                        f13 = 0.5f;
                    } else {
                        i17 = i18;
                        i19 = i20;
                    }
                    c18037f.mo24039d((int) ((((i19 - i17) - c18038g.f58038g) * f13) + i17 + 0.5f));
                    c18037f2.mo24039d(c18037f.f58038g + c18038g.f58038g);
                }
            }
        }
    }

    @Override // p593d2.AbstractC18047p
    /* JADX INFO: renamed from: d */
    public final void mo24023d() {
        C10111e c10111e;
        C10111e c10111e2;
        C10111e c10111e3;
        C10111e c10111e4;
        C10111e c10111e5 = this.f58060b;
        boolean z10 = c10111e5.f36992a;
        C18038g c18038g = this.f58063e;
        if (z10) {
            c18038g.mo24039d(c10111e5.m14547p());
        }
        boolean z11 = c18038g.f58041j;
        C18037f c18037f = this.f58067i;
        C18037f c18037f2 = this.f58066h;
        if (!z11) {
            C10111e c10111e6 = this.f58060b;
            this.f58062d = c10111e6.f36987V[1];
            if (c10111e6.f36971F) {
                this.f58051l = new C18032a(this);
            }
            C10111e.b bVar = this.f58062d;
            if (bVar != C10111e.b.MATCH_CONSTRAINT) {
                if (bVar == C10111e.b.MATCH_PARENT && (c10111e4 = this.f58060b.f36988W) != null && c10111e4.f36987V[1] == C10111e.b.FIXED) {
                    int iM14547p = (c10111e4.m14547p() - this.f58060b.f36977L.m14505e()) - this.f58060b.f36979N.m14505e();
                    AbstractC18047p.m24059b(c18037f2, c10111e4.f37000e.f58066h, this.f58060b.f36977L.m14505e());
                    AbstractC18047p.m24059b(c18037f, c10111e4.f37000e.f58067i, -this.f58060b.f36979N.m14505e());
                    c18038g.mo24039d(iM14547p);
                    return;
                }
                if (bVar == C10111e.b.FIXED) {
                    c18038g.mo24039d(this.f58060b.m14547p());
                }
            }
        } else if (this.f58062d == C10111e.b.MATCH_PARENT && (c10111e2 = (c10111e = this.f58060b).f36988W) != null && c10111e2.f36987V[1] == C10111e.b.FIXED) {
            AbstractC18047p.m24059b(c18037f2, c10111e2.f37000e.f58066h, c10111e.f36977L.m14505e());
            AbstractC18047p.m24059b(c18037f, c10111e2.f37000e.f58067i, -this.f58060b.f36979N.m14505e());
            return;
        }
        boolean z12 = c18038g.f58041j;
        C18037f c18037f3 = this.f58050k;
        if (z12) {
            C10111e c10111e7 = this.f58060b;
            if (c10111e7.f36992a) {
                C10110d[] c10110dArr = c10111e7.f36984S;
                C10110d c10110d = c10110dArr[2];
                C10110d c10110d2 = c10110d.f36962f;
                if (c10110d2 != null && c10110dArr[3].f36962f != null) {
                    if (c10111e7.m14520D()) {
                        c18037f2.f58037f = this.f58060b.f36984S[2].m14505e();
                        c18037f.f58037f = -this.f58060b.f36984S[3].m14505e();
                    } else {
                        C18037f c18037fM24060h = AbstractC18047p.m24060h(this.f58060b.f36984S[2]);
                        if (c18037fM24060h != null) {
                            AbstractC18047p.m24059b(c18037f2, c18037fM24060h, this.f58060b.f36984S[2].m14505e());
                        }
                        C18037f c18037fM24060h2 = AbstractC18047p.m24060h(this.f58060b.f36984S[3]);
                        if (c18037fM24060h2 != null) {
                            AbstractC18047p.m24059b(c18037f, c18037fM24060h2, -this.f58060b.f36984S[3].m14505e());
                        }
                        c18037f2.f58033b = true;
                        c18037f.f58033b = true;
                    }
                    C10111e c10111e8 = this.f58060b;
                    if (c10111e8.f36971F) {
                        AbstractC18047p.m24059b(c18037f3, c18037f2, c10111e8.f36999d0);
                        return;
                    }
                    return;
                }
                if (c10110d2 != null) {
                    C18037f c18037fM24060h3 = AbstractC18047p.m24060h(c10110d);
                    if (c18037fM24060h3 != null) {
                        AbstractC18047p.m24059b(c18037f2, c18037fM24060h3, this.f58060b.f36984S[2].m14505e());
                        AbstractC18047p.m24059b(c18037f, c18037f2, c18038g.f58038g);
                        C10111e c10111e9 = this.f58060b;
                        if (c10111e9.f36971F) {
                            AbstractC18047p.m24059b(c18037f3, c18037f2, c10111e9.f36999d0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                C10110d c10110d3 = c10110dArr[3];
                if (c10110d3.f36962f != null) {
                    C18037f c18037fM24060h4 = AbstractC18047p.m24060h(c10110d3);
                    if (c18037fM24060h4 != null) {
                        AbstractC18047p.m24059b(c18037f, c18037fM24060h4, -this.f58060b.f36984S[3].m14505e());
                        AbstractC18047p.m24059b(c18037f2, c18037f, -c18038g.f58038g);
                    }
                    C10111e c10111e10 = this.f58060b;
                    if (c10111e10.f36971F) {
                        AbstractC18047p.m24059b(c18037f3, c18037f2, c10111e10.f36999d0);
                        return;
                    }
                    return;
                }
                C10110d c10110d4 = c10110dArr[4];
                if (c10110d4.f36962f != null) {
                    C18037f c18037fM24060h5 = AbstractC18047p.m24060h(c10110d4);
                    if (c18037fM24060h5 != null) {
                        AbstractC18047p.m24059b(c18037f3, c18037fM24060h5, 0);
                        AbstractC18047p.m24059b(c18037f2, c18037f3, -this.f58060b.f36999d0);
                        AbstractC18047p.m24059b(c18037f, c18037f2, c18038g.f58038g);
                        return;
                    }
                    return;
                }
                if ((c10111e7 instanceof InterfaceC10115i) || c10111e7.f36988W == null || c10111e7.mo14545n(C10110d.a.CENTER).f36962f != null) {
                    return;
                }
                C10111e c10111e11 = this.f58060b;
                AbstractC18047p.m24059b(c18037f2, c10111e11.f36988W.f37000e.f58066h, c10111e11.m14553x());
                AbstractC18047p.m24059b(c18037f, c18037f2, c18038g.f58038g);
                C10111e c10111e12 = this.f58060b;
                if (c10111e12.f36971F) {
                    AbstractC18047p.m24059b(c18037f3, c18037f2, c10111e12.f36999d0);
                    return;
                }
                return;
            }
        }
        if (z12 || this.f58062d != C10111e.b.MATCH_CONSTRAINT) {
            c18038g.m24037b(this);
        } else {
            C10111e c10111e13 = this.f58060b;
            int i10 = c10111e13.f37030t;
            if (i10 == 2) {
                C10111e c10111e14 = c10111e13.f36988W;
                if (c10111e14 != null) {
                    C18038g c18038g2 = c10111e14.f37000e.f58063e;
                    c18038g.f58043l.add(c18038g2);
                    c18038g2.f58042k.add(c18038g);
                    c18038g.f58033b = true;
                    c18038g.f58042k.add(c18037f2);
                    c18038g.f58042k.add(c18037f);
                }
            } else if (i10 == 3 && !c10111e13.m14520D()) {
                C10111e c10111e15 = this.f58060b;
                if (c10111e15.f37028s != 3) {
                    C18038g c18038g3 = c10111e15.f36998d.f58063e;
                    c18038g.f58043l.add(c18038g3);
                    c18038g3.f58042k.add(c18038g);
                    c18038g.f58033b = true;
                    c18038g.f58042k.add(c18037f2);
                    c18038g.f58042k.add(c18037f);
                }
            }
        }
        C10111e c10111e16 = this.f58060b;
        C10110d[] c10110dArr2 = c10111e16.f36984S;
        C10110d c10110d5 = c10110dArr2[2];
        C10110d c10110d6 = c10110d5.f36962f;
        if (c10110d6 != null && c10110dArr2[3].f36962f != null) {
            if (c10111e16.m14520D()) {
                c18037f2.f58037f = this.f58060b.f36984S[2].m14505e();
                c18037f.f58037f = -this.f58060b.f36984S[3].m14505e();
            } else {
                C18037f c18037fM24060h6 = AbstractC18047p.m24060h(this.f58060b.f36984S[2]);
                C18037f c18037fM24060h7 = AbstractC18047p.m24060h(this.f58060b.f36984S[3]);
                if (c18037fM24060h6 != null) {
                    c18037fM24060h6.m24037b(this);
                }
                if (c18037fM24060h7 != null) {
                    c18037fM24060h7.m24037b(this);
                }
                this.f58068j = AbstractC18047p.b.CENTER;
            }
            if (this.f58060b.f36971F) {
                m24062c(c18037f3, c18037f2, 1, this.f58051l);
            }
        } else if (c10110d6 != null) {
            C18037f c18037fM24060h8 = AbstractC18047p.m24060h(c10110d5);
            if (c18037fM24060h8 != null) {
                AbstractC18047p.m24059b(c18037f2, c18037fM24060h8, this.f58060b.f36984S[2].m14505e());
                m24062c(c18037f, c18037f2, 1, c18038g);
                if (this.f58060b.f36971F) {
                    m24062c(c18037f3, c18037f2, 1, this.f58051l);
                }
                C10111e.b bVar2 = this.f58062d;
                C10111e.b bVar3 = C10111e.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3) {
                    C10111e c10111e17 = this.f58060b;
                    if (c10111e17.f36991Z > 0.0f) {
                        C18043l c18043l = c10111e17.f36998d;
                        if (c18043l.f58062d == bVar3) {
                            c18043l.f58063e.f58042k.add(c18038g);
                            c18038g.f58043l.add(this.f58060b.f36998d.f58063e);
                            c18038g.f58032a = this;
                        }
                    }
                }
            }
        } else {
            C10110d c10110d7 = c10110dArr2[3];
            if (c10110d7.f36962f != null) {
                C18037f c18037fM24060h9 = AbstractC18047p.m24060h(c10110d7);
                if (c18037fM24060h9 != null) {
                    AbstractC18047p.m24059b(c18037f, c18037fM24060h9, -this.f58060b.f36984S[3].m14505e());
                    m24062c(c18037f2, c18037f, -1, c18038g);
                    if (this.f58060b.f36971F) {
                        m24062c(c18037f3, c18037f2, 1, this.f58051l);
                    }
                }
            } else {
                C10110d c10110d8 = c10110dArr2[4];
                if (c10110d8.f36962f != null) {
                    C18037f c18037fM24060h10 = AbstractC18047p.m24060h(c10110d8);
                    if (c18037fM24060h10 != null) {
                        AbstractC18047p.m24059b(c18037f3, c18037fM24060h10, 0);
                        m24062c(c18037f2, c18037f3, -1, this.f58051l);
                        m24062c(c18037f, c18037f2, 1, c18038g);
                    }
                } else if (!(c10111e16 instanceof InterfaceC10115i) && (c10111e3 = c10111e16.f36988W) != null) {
                    AbstractC18047p.m24059b(c18037f2, c10111e3.f37000e.f58066h, c10111e16.m14553x());
                    m24062c(c18037f, c18037f2, 1, c18038g);
                    if (this.f58060b.f36971F) {
                        m24062c(c18037f3, c18037f2, 1, this.f58051l);
                    }
                    C10111e.b bVar4 = this.f58062d;
                    C10111e.b bVar5 = C10111e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5) {
                        C10111e c10111e18 = this.f58060b;
                        if (c10111e18.f36991Z > 0.0f) {
                            C18043l c18043l2 = c10111e18.f36998d;
                            if (c18043l2.f58062d == bVar5) {
                                c18043l2.f58063e.f58042k.add(c18038g);
                                c18038g.f58043l.add(this.f58060b.f36998d.f58063e);
                                c18038g.f58032a = this;
                            }
                        }
                    }
                }
            }
        }
        if (c18038g.f58043l.size() == 0) {
            c18038g.f58034c = true;
        }
    }

    @Override // p593d2.AbstractC18047p
    /* JADX INFO: renamed from: e */
    public final void mo24024e() {
        C18037f c18037f = this.f58066h;
        if (c18037f.f58041j) {
            this.f58060b.f36997c0 = c18037f.f58038g;
        }
    }

    @Override // p593d2.AbstractC18047p
    /* JADX INFO: renamed from: f */
    public final void mo24025f() {
        this.f58061c = null;
        this.f58066h.m24038c();
        this.f58067i.m24038c();
        this.f58050k.m24038c();
        this.f58063e.m24038c();
        this.f58065g = false;
    }

    @Override // p593d2.AbstractC18047p
    /* JADX INFO: renamed from: k */
    public final boolean mo24027k() {
        return this.f58062d != C10111e.b.MATCH_CONSTRAINT || this.f58060b.f37030t == 0;
    }

    /* JADX INFO: renamed from: m */
    public final void m24055m() {
        this.f58065g = false;
        C18037f c18037f = this.f58066h;
        c18037f.m24038c();
        c18037f.f58041j = false;
        C18037f c18037f2 = this.f58067i;
        c18037f2.m24038c();
        c18037f2.f58041j = false;
        C18037f c18037f3 = this.f58050k;
        c18037f3.m24038c();
        c18037f3.f58041j = false;
        this.f58063e.f58041j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f58060b.f37015l0;
    }
}
