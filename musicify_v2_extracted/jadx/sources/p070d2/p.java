package p070d2;

import p048c2.d;
import p048c2.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class p implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f56560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f56561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e.b f56562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f56563e = new g(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f56564f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f56565g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f56566h = new f(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f f56567i = new f(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f56568j = b.NONE;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56569a;

        static {
            int[] iArr = new int[d.a.values().length];
            f56569a = iArr;
            try {
                iArr[d.a.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56569a[d.a.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f56569a[d.a.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f56569a[d.a.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f56569a[d.a.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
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

    public p(e eVar) {
        this.f56560b = eVar;
    }

    public static void b(f fVar, f fVar2, int i10) {
        fVar.l.add(fVar2);
        fVar.f56539f = i10;
        fVar2.f56544k.add(fVar);
    }

    public static f h(d dVar) {
        d dVar2 = dVar.f36397f;
        if (dVar2 == null) {
            return null;
        }
        e eVar = dVar2.f36395d;
        int i10 = a.f56569a[dVar2.f36396e.ordinal()];
        if (i10 == 1) {
            return eVar.f36433d.f56566h;
        }
        if (i10 == 2) {
            return eVar.f36433d.f56567i;
        }
        if (i10 == 3) {
            return eVar.f36435e.f56566h;
        }
        if (i10 == 4) {
            return eVar.f36435e.f56551k;
        }
        if (i10 != 5) {
            return null;
        }
        return eVar.f36435e.f56567i;
    }

    public static f i(d dVar, int i10) {
        d dVar2 = dVar.f36397f;
        if (dVar2 == null) {
            return null;
        }
        e eVar = dVar2.f36395d;
        p pVar = i10 == 0 ? eVar.f36433d : eVar.f36435e;
        int i11 = a.f56569a[dVar2.f36396e.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return pVar.f56567i;
        }
        return pVar.f56566h;
    }

    public final void c(f fVar, f fVar2, int i10, g gVar) {
        fVar.l.add(fVar2);
        fVar.l.add(this.f56563e);
        fVar.f56541h = i10;
        fVar.f56542i = gVar;
        fVar2.f56544k.add(fVar);
        gVar.f56544k.add(fVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i10, int i11) {
        if (i11 == 0) {
            e eVar = this.f56560b;
            int i12 = eVar.w;
            int iMax = Math.max(eVar.f36468v, i10);
            if (i12 > 0) {
                iMax = Math.min(i12, i10);
            }
            if (iMax != i10) {
                return iMax;
            }
        } else {
            e eVar2 = this.f56560b;
            int i13 = eVar2.f36471z;
            int iMax2 = Math.max(eVar2.f36470y, i10);
            if (i13 > 0) {
                iMax2 = Math.min(i13, i10);
            }
            if (iMax2 != i10) {
                return iMax2;
            }
        }
        return i10;
    }

    public long j() {
        g gVar = this.f56563e;
        if (gVar.f56543j) {
            return gVar.f56540g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Code duplicated, block: B:29:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    public final void l(d dVar, d dVar2, int i10) {
        g gVar;
        float f10;
        int i11;
        f fVarH = h(dVar);
        f fVarH2 = h(dVar2);
        if (fVarH.f56543j && fVarH2.f56543j) {
            int iE = dVar.e() + fVarH.f56540g;
            int iE2 = fVarH2.f56540g - dVar2.e();
            int i12 = iE2 - iE;
            g gVar2 = this.f56563e;
            if (!gVar2.f56543j) {
                e.b bVar = this.f56562d;
                e.b bVar2 = e.b.MATCH_CONSTRAINT;
                if (bVar == bVar2) {
                    int i13 = this.f56559a;
                    if (i13 == 0) {
                        gVar2.d(g(i12, i10));
                    } else if (i13 == 1) {
                        gVar2.d(Math.min(g(gVar2.f56545m, i10), i12));
                    } else if (i13 == 2) {
                        e eVar = this.f56560b;
                        e eVar2 = eVar.f36423W;
                        if (eVar2 != null) {
                            g gVar3 = (i10 == 0 ? eVar2.f36433d : eVar2.f36435e).f56563e;
                            if (gVar3.f56543j) {
                                gVar2.d(g((int) ((gVar3.f56540g * (i10 == 0 ? eVar.f36469x : eVar.f36401A)) + 0.5f), i10));
                            }
                        }
                    } else if (i13 == 3) {
                        e eVar3 = this.f56560b;
                        p pVar = eVar3.f36433d;
                        if (pVar.f56562d == bVar2 && pVar.f56559a == 3) {
                            n nVar = eVar3.f36435e;
                            if (nVar.f56562d != bVar2 || nVar.f56559a != 3) {
                                if (i10 == 0) {
                                    pVar = eVar3.f36435e;
                                }
                                gVar = pVar.f56563e;
                                if (gVar.f56543j) {
                                    f10 = eVar3.f36426Z;
                                    if (i10 == 1) {
                                        i11 = (int) ((gVar.f56540g / f10) + 0.5f);
                                    } else {
                                        i11 = (int) ((f10 * gVar.f56540g) + 0.5f);
                                    }
                                    gVar2.d(i11);
                                }
                            }
                        } else {
                            if (i10 == 0) {
                                pVar = eVar3.f36435e;
                            }
                            gVar = pVar.f56563e;
                            if (gVar.f56543j) {
                                f10 = eVar3.f36426Z;
                                if (i10 == 1) {
                                    i11 = (int) ((gVar.f56540g / f10) + 0.5f);
                                } else {
                                    i11 = (int) ((f10 * gVar.f56540g) + 0.5f);
                                }
                                gVar2.d(i11);
                            }
                        }
                    }
                }
            }
            if (gVar2.f56543j) {
                int i14 = gVar2.f56540g;
                f fVar = this.f56567i;
                f fVar2 = this.f56566h;
                if (i14 == i12) {
                    fVar2.d(iE);
                    fVar.d(iE2);
                    return;
                }
                float f11 = i10 == 0 ? this.f56560b.f36440g0 : this.f56560b.f36442h0;
                if (fVarH == fVarH2) {
                    iE = fVarH.f56540g;
                    iE2 = fVarH2.f56540g;
                    f11 = 0.5f;
                }
                fVar2.d((int) ((((iE2 - iE) - i14) * f11) + iE + 0.5f));
                fVar.d(fVar2.f56540g + gVar2.f56540g);
            }
        }
    }

    @Override // p070d2.d
    public void a(d dVar) {
    }
}
