package p593d2;

import p573c2.C10110d;
import p573c2.C10111e;

/* JADX INFO: renamed from: d2.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC18047p implements InterfaceC18035d {

    /* JADX INFO: renamed from: a */
    public int f58059a;

    /* JADX INFO: renamed from: b */
    public C10111e f58060b;

    /* JADX INFO: renamed from: c */
    public C18044m f58061c;

    /* JADX INFO: renamed from: d */
    public C10111e.b f58062d;

    /* JADX INFO: renamed from: e */
    public final C18038g f58063e = new C18038g(this);

    /* JADX INFO: renamed from: f */
    public int f58064f = 0;

    /* JADX INFO: renamed from: g */
    public boolean f58065g = false;

    /* JADX INFO: renamed from: h */
    public final C18037f f58066h = new C18037f(this);

    /* JADX INFO: renamed from: i */
    public final C18037f f58067i = new C18037f(this);

    /* JADX INFO: renamed from: j */
    public b f58068j = b.NONE;

    /* JADX INFO: renamed from: d2.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f58069a;

        static {
            int[] iArr = new int[C10110d.a.values().length];
            f58069a = iArr;
            try {
                iArr[C10110d.a.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f58069a[C10110d.a.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f58069a[C10110d.a.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f58069a[C10110d.a.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f58069a[C10110d.a.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: d2.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ b[] $VALUES;
        public static final b CENTER;
        public static final b END;
        public static final b NONE;
        public static final b START;

        static {
            b bVar = new b("NONE", 0);
            NONE = bVar;
            b bVar2 = new b("START", 1);
            START = bVar2;
            b bVar3 = new b("END", 2);
            END = bVar3;
            b bVar4 = new b("CENTER", 3);
            CENTER = bVar4;
            $VALUES = new b[]{bVar, bVar2, bVar3, bVar4};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    public AbstractC18047p(C10111e c10111e) {
        this.f58060b = c10111e;
    }

    /* JADX INFO: renamed from: b */
    public static void m24059b(C18037f c18037f, C18037f c18037f2, int i10) {
        c18037f.f58043l.add(c18037f2);
        c18037f.f58037f = i10;
        c18037f2.f58042k.add(c18037f);
    }

    /* JADX INFO: renamed from: h */
    public static C18037f m24060h(C10110d c10110d) {
        C10110d c10110d2 = c10110d.f36962f;
        if (c10110d2 == null) {
            return null;
        }
        C10111e c10111e = c10110d2.f36960d;
        int i10 = a.f58069a[c10110d2.f36961e.ordinal()];
        if (i10 == 1) {
            return c10111e.f36998d.f58066h;
        }
        if (i10 == 2) {
            return c10111e.f36998d.f58067i;
        }
        if (i10 == 3) {
            return c10111e.f37000e.f58066h;
        }
        if (i10 == 4) {
            return c10111e.f37000e.f58050k;
        }
        if (i10 != 5) {
            return null;
        }
        return c10111e.f37000e.f58067i;
    }

    /* JADX INFO: renamed from: i */
    public static C18037f m24061i(C10110d c10110d, int i10) {
        C10110d c10110d2 = c10110d.f36962f;
        if (c10110d2 == null) {
            return null;
        }
        C10111e c10111e = c10110d2.f36960d;
        AbstractC18047p abstractC18047p = i10 == 0 ? c10111e.f36998d : c10111e.f37000e;
        int i11 = a.f58069a[c10110d2.f36961e.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return abstractC18047p.f58067i;
        }
        return abstractC18047p.f58066h;
    }

    /* JADX INFO: renamed from: c */
    public final void m24062c(C18037f c18037f, C18037f c18037f2, int i10, C18038g c18038g) {
        c18037f.f58043l.add(c18037f2);
        c18037f.f58043l.add(this.f58063e);
        c18037f.f58039h = i10;
        c18037f.f58040i = c18038g;
        c18037f2.f58042k.add(c18037f);
        c18038g.f58042k.add(c18037f);
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo24023d();

    /* JADX INFO: renamed from: e */
    public abstract void mo24024e();

    /* JADX INFO: renamed from: f */
    public abstract void mo24025f();

    /* JADX INFO: renamed from: g */
    public final int m24063g(int i10, int i11) {
        if (i11 == 0) {
            C10111e c10111e = this.f58060b;
            int i12 = c10111e.f37035w;
            int iMax = Math.max(c10111e.f37034v, i10);
            if (i12 > 0) {
                iMax = Math.min(i12, i10);
            }
            if (iMax != i10) {
                return iMax;
            }
        } else {
            C10111e c10111e2 = this.f58060b;
            int i13 = c10111e2.f37038z;
            int iMax2 = Math.max(c10111e2.f37037y, i10);
            if (i13 > 0) {
                iMax2 = Math.min(i13, i10);
            }
            if (iMax2 != i10) {
                return iMax2;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: j */
    public long mo24026j() {
        C18038g c18038g = this.f58063e;
        if (c18038g.f58041j) {
            return c18038g.f58038g;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: k */
    public abstract boolean mo24027k();

    /* JADX WARN: Code duplicated, block: B:29:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX INFO: renamed from: l */
    public final void m24064l(C10110d c10110d, C10110d c10110d2, int i10) {
        C18038g c18038g;
        float f10;
        int i11;
        C18037f c18037fM24060h = m24060h(c10110d);
        C18037f c18037fM24060h2 = m24060h(c10110d2);
        if (c18037fM24060h.f58041j && c18037fM24060h2.f58041j) {
            int iM14505e = c10110d.m14505e() + c18037fM24060h.f58038g;
            int iM14505e2 = c18037fM24060h2.f58038g - c10110d2.m14505e();
            int i12 = iM14505e2 - iM14505e;
            C18038g c18038g2 = this.f58063e;
            if (!c18038g2.f58041j) {
                C10111e.b bVar = this.f58062d;
                C10111e.b bVar2 = C10111e.b.MATCH_CONSTRAINT;
                if (bVar == bVar2) {
                    int i13 = this.f58059a;
                    if (i13 == 0) {
                        c18038g2.mo24039d(m24063g(i12, i10));
                    } else if (i13 == 1) {
                        c18038g2.mo24039d(Math.min(m24063g(c18038g2.f58044m, i10), i12));
                    } else if (i13 == 2) {
                        C10111e c10111e = this.f58060b;
                        C10111e c10111e2 = c10111e.f36988W;
                        if (c10111e2 != null) {
                            C18038g c18038g3 = (i10 == 0 ? c10111e2.f36998d : c10111e2.f37000e).f58063e;
                            if (c18038g3.f58041j) {
                                c18038g2.mo24039d(m24063g((int) ((c18038g3.f58038g * (i10 == 0 ? c10111e.f37036x : c10111e.f36966A)) + 0.5f), i10));
                            }
                        }
                    } else if (i13 == 3) {
                        C10111e c10111e3 = this.f58060b;
                        AbstractC18047p abstractC18047p = c10111e3.f36998d;
                        if (abstractC18047p.f58062d == bVar2 && abstractC18047p.f58059a == 3) {
                            C18045n c18045n = c10111e3.f37000e;
                            if (c18045n.f58062d != bVar2 || c18045n.f58059a != 3) {
                                if (i10 == 0) {
                                    abstractC18047p = c10111e3.f37000e;
                                }
                                c18038g = abstractC18047p.f58063e;
                                if (c18038g.f58041j) {
                                    f10 = c10111e3.f36991Z;
                                    if (i10 == 1) {
                                        i11 = (int) ((c18038g.f58038g / f10) + 0.5f);
                                    } else {
                                        i11 = (int) ((f10 * c18038g.f58038g) + 0.5f);
                                    }
                                    c18038g2.mo24039d(i11);
                                }
                            }
                        } else {
                            if (i10 == 0) {
                                abstractC18047p = c10111e3.f37000e;
                            }
                            c18038g = abstractC18047p.f58063e;
                            if (c18038g.f58041j) {
                                f10 = c10111e3.f36991Z;
                                if (i10 == 1) {
                                    i11 = (int) ((c18038g.f58038g / f10) + 0.5f);
                                } else {
                                    i11 = (int) ((f10 * c18038g.f58038g) + 0.5f);
                                }
                                c18038g2.mo24039d(i11);
                            }
                        }
                    }
                }
            }
            if (c18038g2.f58041j) {
                int i14 = c18038g2.f58038g;
                C18037f c18037f = this.f58067i;
                C18037f c18037f2 = this.f58066h;
                if (i14 == i12) {
                    c18037f2.mo24039d(iM14505e);
                    c18037f.mo24039d(iM14505e2);
                    return;
                }
                float f11 = i10 == 0 ? this.f58060b.f37005g0 : this.f58060b.f37007h0;
                if (c18037fM24060h == c18037fM24060h2) {
                    iM14505e = c18037fM24060h.f58038g;
                    iM14505e2 = c18037fM24060h2.f58038g;
                    f11 = 0.5f;
                }
                c18037f2.mo24039d((int) ((((iM14505e2 - iM14505e) - i14) * f11) + iM14505e + 0.5f));
                c18037f.mo24039d(c18037f2.f58038g + c18038g2.f58038g);
            }
        }
    }

    @Override // p593d2.InterfaceC18035d
    /* JADX INFO: renamed from: a */
    public void mo24022a(InterfaceC18035d interfaceC18035d) {
    }
}
