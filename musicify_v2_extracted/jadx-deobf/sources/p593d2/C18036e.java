package p593d2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p177I6.C2282P;
import p573c2.C10110d;
import p573c2.C10111e;
import p573c2.C10112f;
import p573c2.C10114h;
import p573c2.C10116j;

/* JADX INFO: renamed from: d2.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18036e {

    /* JADX INFO: renamed from: a */
    public final C10112f f58024a;

    /* JADX INFO: renamed from: d */
    public final C10112f f58027d;

    /* JADX INFO: renamed from: f */
    public C18033b.b f58029f;

    /* JADX INFO: renamed from: g */
    public final C18033b.a f58030g;

    /* JADX INFO: renamed from: h */
    public final ArrayList<C18044m> f58031h;

    /* JADX INFO: renamed from: b */
    public boolean f58025b = true;

    /* JADX INFO: renamed from: c */
    public boolean f58026c = true;

    /* JADX INFO: renamed from: e */
    public final ArrayList<AbstractC18047p> f58028e = new ArrayList<>();

    public C18036e(C10112f c10112f) {
        new ArrayList();
        this.f58029f = null;
        this.f58030g = new C18033b.a();
        this.f58031h = new ArrayList<>();
        this.f58024a = c10112f;
        this.f58027d = c10112f;
    }

    /* JADX INFO: renamed from: a */
    public final void m24030a(C18037f c18037f, int i10, ArrayList arrayList, C18044m c18044m) {
        AbstractC18047p abstractC18047p = c18037f.f58035d;
        if (abstractC18047p.f58061c == null) {
            C10112f c10112f = this.f58024a;
            if (abstractC18047p == c10112f.f36998d || abstractC18047p == c10112f.f37000e) {
                return;
            }
            if (c18044m == null) {
                c18044m = new C18044m();
                c18044m.f58048a = null;
                c18044m.f58049b = new ArrayList<>();
                c18044m.f58048a = abstractC18047p;
                arrayList.add(c18044m);
            }
            abstractC18047p.f58061c = c18044m;
            c18044m.f58049b.add(abstractC18047p);
            C18037f c18037f2 = abstractC18047p.f58066h;
            for (InterfaceC18035d interfaceC18035d : c18037f2.f58042k) {
                if (interfaceC18035d instanceof C18037f) {
                    m24030a((C18037f) interfaceC18035d, i10, arrayList, c18044m);
                }
            }
            C18037f c18037f3 = abstractC18047p.f58067i;
            for (InterfaceC18035d interfaceC18035d2 : c18037f3.f58042k) {
                if (interfaceC18035d2 instanceof C18037f) {
                    m24030a((C18037f) interfaceC18035d2, i10, arrayList, c18044m);
                }
            }
            if (i10 == 1 && (abstractC18047p instanceof C18045n)) {
                for (InterfaceC18035d interfaceC18035d3 : ((C18045n) abstractC18047p).f58050k.f58042k) {
                    if (interfaceC18035d3 instanceof C18037f) {
                        m24030a((C18037f) interfaceC18035d3, i10, arrayList, c18044m);
                    }
                }
            }
            Iterator it = c18037f2.f58043l.iterator();
            while (it.hasNext()) {
                m24030a((C18037f) it.next(), i10, arrayList, c18044m);
            }
            Iterator it2 = c18037f3.f58043l.iterator();
            while (it2.hasNext()) {
                m24030a((C18037f) it2.next(), i10, arrayList, c18044m);
            }
            if (i10 == 1 && (abstractC18047p instanceof C18045n)) {
                Iterator it3 = ((C18045n) abstractC18047p).f58050k.f58043l.iterator();
                while (it3.hasNext()) {
                    m24030a((C18037f) it3.next(), i10, arrayList, c18044m);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:165:0x01ac A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x027d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x01a2  */
    /* JADX INFO: renamed from: b */
    public final void m24031b(C10112f c10112f) {
        int iM14551v;
        C10111e.b bVar;
        float f10;
        C10111e.b bVar2;
        C10111e.b bVar3;
        C10111e.b bVar4;
        C10111e.b bVar5;
        for (C10111e c10111e : c10112f.f37125v0) {
            C10111e.b[] bVarArr = c10111e.f36987V;
            C10111e.b bVar6 = bVarArr[0];
            C10111e.b bVar7 = bVarArr[1];
            if (c10111e.f37011j0 == 8) {
                c10111e.f36992a = true;
            } else {
                float f11 = c10111e.f37036x;
                if (f11 < 1.0f && bVar6 == C10111e.b.MATCH_CONSTRAINT) {
                    c10111e.f37028s = 2;
                }
                float f12 = c10111e.f36966A;
                if (f12 < 1.0f && bVar7 == C10111e.b.MATCH_CONSTRAINT) {
                    c10111e.f37030t = 2;
                }
                if (c10111e.f36991Z > 0.0f) {
                    C10111e.b bVar8 = C10111e.b.MATCH_CONSTRAINT;
                    if (bVar6 == bVar8 && (bVar7 == C10111e.b.WRAP_CONTENT || bVar7 == C10111e.b.FIXED)) {
                        c10111e.f37028s = 3;
                    } else if (bVar7 == bVar8 && (bVar6 == C10111e.b.WRAP_CONTENT || bVar6 == C10111e.b.FIXED)) {
                        c10111e.f37030t = 3;
                    } else if (bVar6 == bVar8 && bVar7 == bVar8) {
                        if (c10111e.f37028s == 0) {
                            c10111e.f37028s = 3;
                        }
                        if (c10111e.f37030t == 0) {
                            c10111e.f37030t = 3;
                        }
                    }
                }
                C10111e.b bVar9 = C10111e.b.MATCH_CONSTRAINT;
                C10110d c10110d = c10111e.f36978M;
                C10110d c10110d2 = c10111e.f36976K;
                if (bVar6 == bVar9 && c10111e.f37028s == 1 && (c10110d2.f36962f == null || c10110d.f36962f == null)) {
                    bVar6 = C10111e.b.WRAP_CONTENT;
                }
                C10110d c10110d3 = c10111e.f36979N;
                C10110d c10110d4 = c10111e.f36977L;
                if (bVar7 == bVar9 && c10111e.f37030t == 1 && (c10110d4.f36962f == null || c10110d3.f36962f == null)) {
                    bVar7 = C10111e.b.WRAP_CONTENT;
                }
                C18043l c18043l = c10111e.f36998d;
                c18043l.f58062d = bVar6;
                int i10 = c10111e.f37028s;
                c18043l.f58059a = i10;
                C18045n c18045n = c10111e.f37000e;
                c18045n.f58062d = bVar7;
                int i11 = c10111e.f37030t;
                c18045n.f58059a = i11;
                C10111e.b bVar10 = C10111e.b.MATCH_PARENT;
                if ((bVar6 == bVar10 || bVar6 == C10111e.b.FIXED || bVar6 == C10111e.b.WRAP_CONTENT) && (bVar7 == bVar10 || bVar7 == C10111e.b.FIXED || bVar7 == C10111e.b.WRAP_CONTENT)) {
                    C10111e.b bVar11 = bVar6;
                    int iM14551v2 = c10111e.m14551v();
                    if (bVar11 == bVar10) {
                        iM14551v = (c10112f.m14551v() - c10110d2.f36963g) - c10110d.f36963g;
                        bVar = C10111e.b.FIXED;
                    } else {
                        iM14551v = iM14551v2;
                        bVar = bVar11;
                    }
                    int iM14547p = c10111e.m14547p();
                    if (bVar7 == bVar10) {
                        iM14547p = (c10112f.m14547p() - c10110d4.f36963g) - c10110d3.f36963g;
                        bVar7 = C10111e.b.FIXED;
                    }
                    m24035f(c10111e, bVar, iM14551v, bVar7, iM14547p);
                    c10111e.f36998d.f58063e.mo24039d(c10111e.m14551v());
                    c10111e.f37000e.f58063e.mo24039d(c10111e.m14547p());
                    c10111e.f36992a = true;
                } else {
                    C10110d[] c10110dArr = c10111e.f36984S;
                    C10111e.b bVar12 = bVar6;
                    if (bVar6 != bVar9 || (bVar7 != (bVar5 = C10111e.b.WRAP_CONTENT) && bVar7 != C10111e.b.FIXED)) {
                        f10 = f12;
                        bVar2 = bVar7;
                        if (bVar2 == bVar9 || !(bVar12 == (bVar4 = C10111e.b.WRAP_CONTENT) || bVar12 == C10111e.b.FIXED)) {
                            bVar3 = bVar2;
                            if (bVar12 != bVar9 && bVar3 == bVar9) {
                                if (i10 == 1 || i11 == 1) {
                                    C10111e.b bVar13 = C10111e.b.WRAP_CONTENT;
                                    m24035f(c10111e, bVar13, 0, bVar13, 0);
                                    c10111e.f36998d.f58063e.f58044m = c10111e.m14551v();
                                    c10111e.f37000e.f58063e.f58044m = c10111e.m14547p();
                                } else if (i11 == 2 && i10 == 2) {
                                    C10111e.b[] bVarArr2 = c10112f.f36987V;
                                    C10111e.b bVar14 = bVarArr2[0];
                                    C10111e.b bVar15 = C10111e.b.FIXED;
                                    if (bVar14 == bVar15 && bVarArr2[1] == bVar15) {
                                        m24035f(c10111e, bVar15, (int) ((f11 * c10112f.m14551v()) + 0.5f), bVar15, (int) ((f10 * c10112f.m14547p()) + 0.5f));
                                        c10111e.f36998d.f58063e.mo24039d(c10111e.m14551v());
                                        c10111e.f37000e.f58063e.mo24039d(c10111e.m14547p());
                                        c10111e.f36992a = true;
                                    }
                                }
                            }
                        } else if (i11 == 3) {
                            if (bVar12 == bVar4) {
                                m24035f(c10111e, bVar4, 0, bVar4, 0);
                            }
                            int iM14551v3 = c10111e.m14551v();
                            float f13 = c10111e.f36991Z;
                            if (c10111e.f36993a0 == -1) {
                                f13 = 1.0f / f13;
                            }
                            C10111e.b bVar16 = C10111e.b.FIXED;
                            m24035f(c10111e, bVar16, iM14551v3, bVar16, (int) ((iM14551v3 * f13) + 0.5f));
                            c10111e.f36998d.f58063e.mo24039d(c10111e.m14551v());
                            c10111e.f37000e.f58063e.mo24039d(c10111e.m14547p());
                            c10111e.f36992a = true;
                        } else {
                            bVar3 = bVar2;
                            if (i11 == 1) {
                                m24035f(c10111e, bVar12, 0, bVar4, 0);
                                c10111e.f37000e.f58063e.f58044m = c10111e.m14547p();
                            } else if (i11 == 2) {
                                C10111e.b bVar17 = c10112f.f36987V[1];
                                C10111e.b bVar18 = C10111e.b.FIXED;
                                if (bVar17 == bVar18 || bVar17 == bVar10) {
                                    m24035f(c10111e, bVar12, c10111e.m14551v(), bVar18, (int) ((c10112f.m14547p() * f10) + 0.5f));
                                    c10111e.f36998d.f58063e.mo24039d(c10111e.m14551v());
                                    c10111e.f37000e.f58063e.mo24039d(c10111e.m14547p());
                                    c10111e.f36992a = true;
                                } else if (bVar12 != bVar9) {
                                }
                            } else if (c10110dArr[2].f36962f == null || c10110dArr[3].f36962f == null) {
                                m24035f(c10111e, bVar4, 0, bVar3, 0);
                                c10111e.f36998d.f58063e.mo24039d(c10111e.m14551v());
                                c10111e.f37000e.f58063e.mo24039d(c10111e.m14547p());
                                c10111e.f36992a = true;
                            } else if (bVar12 != bVar9) {
                            }
                        }
                    } else if (i10 == 3) {
                        if (bVar7 == bVar5) {
                            m24035f(c10111e, bVar5, 0, bVar5, 0);
                        }
                        int iM14547p2 = c10111e.m14547p();
                        int i12 = (int) ((iM14547p2 * c10111e.f36991Z) + 0.5f);
                        C10111e.b bVar19 = C10111e.b.FIXED;
                        m24035f(c10111e, bVar19, i12, bVar19, iM14547p2);
                        c10111e.f36998d.f58063e.mo24039d(c10111e.m14551v());
                        c10111e.f37000e.f58063e.mo24039d(c10111e.m14547p());
                        c10111e.f36992a = true;
                    } else if (i10 == 1) {
                        m24035f(c10111e, bVar5, 0, bVar7, 0);
                        c10111e.f36998d.f58063e.f58044m = c10111e.m14551v();
                    } else {
                        bVar2 = bVar7;
                        if (i10 == 2) {
                            C10111e.b bVar20 = c10112f.f36987V[0];
                            f10 = f12;
                            C10111e.b bVar21 = C10111e.b.FIXED;
                            if (bVar20 == bVar21 || bVar20 == bVar10) {
                                m24035f(c10111e, bVar21, (int) ((f11 * c10112f.m14551v()) + 0.5f), bVar2, c10111e.m14547p());
                                c10111e.f36998d.f58063e.mo24039d(c10111e.m14551v());
                                c10111e.f37000e.f58063e.mo24039d(c10111e.m14547p());
                                c10111e.f36992a = true;
                            } else {
                                if (bVar2 == bVar9) {
                                }
                                bVar3 = bVar2;
                                if (bVar12 != bVar9) {
                                }
                            }
                        } else {
                            f10 = f12;
                            if (c10110dArr[0].f36962f == null || c10110dArr[1].f36962f == null) {
                                m24035f(c10111e, bVar5, 0, bVar2, 0);
                                c10111e.f36998d.f58063e.mo24039d(c10111e.m14551v());
                                c10111e.f37000e.f58063e.mo24039d(c10111e.m14547p());
                                c10111e.f36992a = true;
                            } else {
                                if (bVar2 == bVar9) {
                                }
                                bVar3 = bVar2;
                                if (bVar12 != bVar9) {
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m24032c() {
        ArrayList<AbstractC18047p> arrayList = this.f58028e;
        arrayList.clear();
        C10112f c10112f = this.f58027d;
        c10112f.f36998d.mo24025f();
        c10112f.f37000e.mo24025f();
        arrayList.add(c10112f.f36998d);
        arrayList.add(c10112f.f37000e);
        HashSet hashSet = null;
        for (C10111e c10111e : c10112f.f37125v0) {
            if (c10111e instanceof C10114h) {
                C18041j c18041j = new C18041j(c10111e);
                c10111e.f36998d.mo24025f();
                c10111e.f37000e.mo24025f();
                c18041j.f58064f = ((C10114h) c10111e).f37109z0;
                arrayList.add(c18041j);
            } else {
                if (c10111e.m14519C()) {
                    if (c10111e.f36994b == null) {
                        c10111e.f36994b = new C18034c(c10111e, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c10111e.f36994b);
                } else {
                    arrayList.add(c10111e.f36998d);
                }
                if (c10111e.m14520D()) {
                    if (c10111e.f36996c == null) {
                        c10111e.f36996c = new C18034c(c10111e, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c10111e.f36996c);
                } else {
                    arrayList.add(c10111e.f37000e);
                }
                if (c10111e instanceof C10116j) {
                    arrayList.add(new C18042k(c10111e));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<AbstractC18047p> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().mo24025f();
        }
        for (AbstractC18047p abstractC18047p : arrayList) {
            if (abstractC18047p.f58060b != c10112f) {
                abstractC18047p.mo24023d();
            }
        }
        ArrayList<C18044m> arrayList2 = this.f58031h;
        arrayList2.clear();
        C10112f c10112f2 = this.f58024a;
        m24034e(c10112f2.f36998d, 0, arrayList2);
        m24034e(c10112f2.f37000e, 1, arrayList2);
        this.f58025b = false;
    }

    /* JADX INFO: renamed from: d */
    public final int m24033d(C10112f c10112f, int i10) {
        ArrayList<C18044m> arrayList;
        int i11;
        long jMo24026j;
        float f10;
        long j10;
        ArrayList<C18044m> arrayList2 = this.f58031h;
        int size = arrayList2.size();
        long j11 = 0;
        int i12 = 0;
        long jMax = 0;
        while (i12 < size) {
            AbstractC18047p abstractC18047p = arrayList2.get(i12).f58048a;
            if (!(abstractC18047p instanceof C18034c) ? !(i10 != 0 ? (abstractC18047p instanceof C18045n) : (abstractC18047p instanceof C18043l)) : ((C18034c) abstractC18047p).f58064f != i10) {
                C18037f c18037f = (i10 == 0 ? c10112f.f36998d : c10112f.f37000e).f58066h;
                C18037f c18037f2 = (i10 == 0 ? c10112f.f36998d : c10112f.f37000e).f58067i;
                boolean zContains = abstractC18047p.f58066h.f58043l.contains(c18037f);
                C18037f c18037f3 = abstractC18047p.f58067i;
                boolean zContains2 = c18037f3.f58043l.contains(c18037f2);
                long jMo24026j2 = abstractC18047p.mo24026j();
                C18037f c18037f4 = abstractC18047p.f58066h;
                if (zContains && zContains2) {
                    long jM24054b = C18044m.m24054b(c18037f4, j11);
                    arrayList = arrayList2;
                    long jM24053a = C18044m.m24053a(c18037f3, j11);
                    long j12 = jM24054b - jMo24026j2;
                    int i13 = c18037f3.f58037f;
                    i11 = i12;
                    if (j12 >= (-i13)) {
                        j12 += (long) i13;
                    }
                    long j13 = c18037f4.f58037f;
                    long j14 = ((-jM24053a) - jMo24026j2) - j13;
                    if (j14 >= j13) {
                        j14 -= j13;
                    }
                    C10111e c10111e = abstractC18047p.f58060b;
                    if (i10 == 0) {
                        f10 = c10111e.f37005g0;
                    } else if (i10 == 1) {
                        f10 = c10111e.f37007h0;
                    } else {
                        c10111e.getClass();
                        f10 = -1.0f;
                    }
                    if (f10 > 0.0f) {
                        j10 = (long) ((j12 / (1.0f - f10)) + (j14 / f10));
                    } else {
                        j10 = 0;
                    }
                    float f11 = j10;
                    jMo24026j = (((long) c18037f4.f58037f) + ((((long) ((f11 * f10) + 0.5f)) + jMo24026j2) + ((long) C2282P.m3637a(1.0f, f10, f11, 0.5f)))) - ((long) c18037f3.f58037f);
                } else {
                    arrayList = arrayList2;
                    i11 = i12;
                    if (zContains) {
                        jMo24026j = Math.max(C18044m.m24054b(c18037f4, c18037f4.f58037f), ((long) c18037f4.f58037f) + jMo24026j2);
                    } else if (zContains2) {
                        jMo24026j = Math.max(-C18044m.m24053a(c18037f3, c18037f3.f58037f), ((long) (-c18037f3.f58037f)) + jMo24026j2);
                    } else {
                        jMo24026j = (abstractC18047p.mo24026j() + ((long) c18037f4.f58037f)) - ((long) c18037f3.f58037f);
                    }
                }
            } else {
                arrayList = arrayList2;
                jMo24026j = j11;
                i11 = i12;
            }
            jMax = Math.max(jMax, jMo24026j);
            i12 = i11 + 1;
            arrayList2 = arrayList;
            j11 = 0;
        }
        return (int) jMax;
    }

    /* JADX INFO: renamed from: e */
    public final void m24034e(AbstractC18047p abstractC18047p, int i10, ArrayList<C18044m> arrayList) {
        C18037f c18037f;
        Iterator it = abstractC18047p.f58066h.f58042k.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            c18037f = abstractC18047p.f58067i;
            if (!zHasNext) {
                break;
            }
            InterfaceC18035d interfaceC18035d = (InterfaceC18035d) it.next();
            if (interfaceC18035d instanceof C18037f) {
                m24030a((C18037f) interfaceC18035d, i10, arrayList, null);
            } else if (interfaceC18035d instanceof AbstractC18047p) {
                m24030a(((AbstractC18047p) interfaceC18035d).f58066h, i10, arrayList, null);
            }
        }
        for (InterfaceC18035d interfaceC18035d2 : c18037f.f58042k) {
            if (interfaceC18035d2 instanceof C18037f) {
                m24030a((C18037f) interfaceC18035d2, i10, arrayList, null);
            } else if (interfaceC18035d2 instanceof AbstractC18047p) {
                m24030a(((AbstractC18047p) interfaceC18035d2).f58067i, i10, arrayList, null);
            }
        }
        if (i10 == 1) {
            for (InterfaceC18035d interfaceC18035d3 : ((C18045n) abstractC18047p).f58050k.f58042k) {
                if (interfaceC18035d3 instanceof C18037f) {
                    m24030a((C18037f) interfaceC18035d3, i10, arrayList, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m24035f(C10111e c10111e, C10111e.b bVar, int i10, C10111e.b bVar2, int i11) {
        C18033b.a aVar = this.f58030g;
        aVar.f58012a = bVar;
        aVar.f58013b = bVar2;
        aVar.f58014c = i10;
        aVar.f58015d = i11;
        this.f58029f.mo8843b(c10111e, aVar);
        c10111e.m14535W(aVar.f58016e);
        c10111e.m14530R(aVar.f58017f);
        c10111e.f36971F = aVar.f58019h;
        c10111e.m14526N(aVar.f58018g);
    }

    /* JADX INFO: renamed from: g */
    public final void m24036g() {
        C18036e c18036e;
        C18032a c18032a;
        for (C10111e c10111e : this.f58024a.f37125v0) {
            if (!c10111e.f36992a) {
                C10111e.b[] bVarArr = c10111e.f36987V;
                boolean z10 = false;
                C10111e.b bVar = bVarArr[0];
                C10111e.b bVar2 = bVarArr[1];
                int i10 = c10111e.f37028s;
                int i11 = c10111e.f37030t;
                C10111e.b bVar3 = C10111e.b.WRAP_CONTENT;
                boolean z11 = bVar == bVar3 || (bVar == C10111e.b.MATCH_CONSTRAINT && i10 == 1);
                if (bVar2 == bVar3 || (bVar2 == C10111e.b.MATCH_CONSTRAINT && i11 == 1)) {
                    z10 = true;
                }
                C18038g c18038g = c10111e.f36998d.f58063e;
                boolean z12 = c18038g.f58041j;
                C18038g c18038g2 = c10111e.f37000e.f58063e;
                boolean z13 = c18038g2.f58041j;
                if (z12 && z13) {
                    C10111e.b bVar4 = C10111e.b.FIXED;
                    c18036e = this;
                    c18036e.m24035f(c10111e, bVar4, c18038g.f58038g, bVar4, c18038g2.f58038g);
                    c10111e.f36992a = true;
                } else if (z12 && z10) {
                    c18036e = this;
                    c18036e.m24035f(c10111e, C10111e.b.FIXED, c18038g.f58038g, bVar3, c18038g2.f58038g);
                    if (bVar2 == C10111e.b.MATCH_CONSTRAINT) {
                        c10111e.f37000e.f58063e.f58044m = c10111e.m14547p();
                    } else {
                        c10111e.f37000e.f58063e.mo24039d(c10111e.m14547p());
                        c10111e.f36992a = true;
                    }
                } else {
                    c18036e = this;
                    if (z13 && z11) {
                        c18036e.m24035f(c10111e, bVar3, c18038g.f58038g, C10111e.b.FIXED, c18038g2.f58038g);
                        if (bVar == C10111e.b.MATCH_CONSTRAINT) {
                            c10111e.f36998d.f58063e.f58044m = c10111e.m14551v();
                        } else {
                            c10111e.f36998d.f58063e.mo24039d(c10111e.m14551v());
                            c10111e.f36992a = true;
                        }
                    }
                }
                if (c10111e.f36992a && (c18032a = c10111e.f37000e.f58051l) != null) {
                    c18032a.mo24039d(c10111e.f36999d0);
                }
                this = c18036e;
            }
        }
    }
}
