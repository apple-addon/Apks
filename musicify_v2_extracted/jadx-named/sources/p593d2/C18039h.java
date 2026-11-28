package p593d2;

import java.util.HashSet;
import java.util.Iterator;
import p573c2.C10110d;
import p573c2.C10111e;
import p573c2.C10112f;
import p573c2.C10114h;

/* JADX INFO: renamed from: d2.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18039h {

    /* JADX INFO: renamed from: a */
    public static final C18033b.a f58045a = new C18033b.a();

    /* JADX INFO: renamed from: a */
    public static boolean m24040a(C10111e c10111e) {
        C10111e.b bVar;
        C10111e.b bVar2;
        C10111e.b[] bVarArr = c10111e.f36987V;
        C10111e.b bVar3 = bVarArr[0];
        C10111e.b bVar4 = bVarArr[1];
        C10111e c10111e2 = c10111e.f36988W;
        C10112f c10112f = c10111e2 != null ? (C10112f) c10111e2 : null;
        if (c10112f != null) {
            C10111e.b bVar5 = c10112f.f36987V[0];
            C10111e.b bVar6 = C10111e.b.FIXED;
        }
        if (c10112f != null) {
            C10111e.b bVar7 = c10112f.f36987V[1];
            C10111e.b bVar8 = C10111e.b.FIXED;
        }
        C10111e.b bVar9 = C10111e.b.FIXED;
        boolean z10 = bVar3 == bVar9 || c10111e.mo14494F() || bVar3 == C10111e.b.WRAP_CONTENT || (bVar3 == (bVar2 = C10111e.b.MATCH_CONSTRAINT) && c10111e.f37028s == 0 && c10111e.f36991Z == 0.0f && c10111e.m14554y(0)) || (bVar3 == bVar2 && c10111e.f37028s == 1 && c10111e.m14555z(0, c10111e.m14551v()));
        boolean z11 = bVar4 == bVar9 || c10111e.mo14495G() || bVar4 == C10111e.b.WRAP_CONTENT || (bVar4 == (bVar = C10111e.b.MATCH_CONSTRAINT) && c10111e.f37030t == 0 && c10111e.f36991Z == 0.0f && c10111e.m14554y(1)) || (bVar4 == bVar && c10111e.f37030t == 1 && c10111e.m14555z(1, c10111e.m14547p()));
        return (c10111e.f36991Z > 0.0f && (z10 || z11)) || (z10 && z11);
    }

    /* JADX INFO: renamed from: b */
    public static void m24041b(int i10, C10111e c10111e, C18033b.b bVar, boolean z10) {
        C10110d c10110d;
        C10110d c10110d2;
        C10110d c10110d3;
        C10110d c10110d4;
        if (c10111e.f37018n) {
            return;
        }
        if (!(c10111e instanceof C10112f) && c10111e.m14521E() && m24040a(c10111e)) {
            C10112f.m14556e0(c10111e, bVar, new C18033b.a());
        }
        C10110d c10110dMo14545n = c10111e.mo14545n(C10110d.a.LEFT);
        C10110d c10110dMo14545n2 = c10111e.mo14545n(C10110d.a.RIGHT);
        int iM14504d = c10110dMo14545n.m14504d();
        int iM14504d2 = c10110dMo14545n2.m14504d();
        HashSet<C10110d> hashSet = c10110dMo14545n.f36957a;
        if (hashSet != null && c10110dMo14545n.f36959c) {
            Iterator<C10110d> it = hashSet.iterator();
            while (it.hasNext()) {
                C10110d next = it.next();
                C10111e c10111e2 = next.f36960d;
                int i11 = i10 + 1;
                boolean zM24040a = m24040a(c10111e2);
                if (c10111e2.m14521E() && zM24040a) {
                    C10112f.m14556e0(c10111e2, bVar, new C18033b.a());
                }
                C10110d c10110d5 = c10111e2.f36976K;
                C10110d c10110d6 = c10111e2.f36978M;
                boolean z11 = (next == c10110d5 && (c10110d4 = c10110d6.f36962f) != null && c10110d4.f36959c) || (next == c10110d6 && (c10110d3 = c10110d5.f36962f) != null && c10110d3.f36959c);
                C10111e.b bVar2 = c10111e2.f36987V[0];
                C10111e.b bVar3 = C10111e.b.MATCH_CONSTRAINT;
                if (bVar2 != bVar3 || zM24040a) {
                    if (!c10111e2.m14521E()) {
                        if (next == c10110d5 && c10110d6.f36962f == null) {
                            int iM14505e = c10110d5.m14505e() + iM14504d;
                            c10111e2.m14528P(iM14505e, c10111e2.m14551v() + iM14505e);
                            m24041b(i11, c10111e2, bVar, z10);
                        } else if (next == c10110d6 && c10110d5.f36962f == null) {
                            int iM14505e2 = iM14504d - c10110d6.m14505e();
                            c10111e2.m14528P(iM14505e2 - c10111e2.m14551v(), iM14505e2);
                            m24041b(i11, c10111e2, bVar, z10);
                        } else if (z11 && !c10111e2.m14519C()) {
                            m24042c(i11, c10111e2, bVar, z10);
                        }
                    }
                } else if (bVar2 == bVar3 && c10111e2.f37035w >= 0 && c10111e2.f37034v >= 0 && (c10111e2.f37011j0 == 8 || (c10111e2.f37028s == 0 && c10111e2.f36991Z == 0.0f))) {
                    if (!c10111e2.m14519C() && !c10111e2.f36973H && z11 && !c10111e2.m14519C()) {
                        m24043d(i11, c10111e, bVar, c10111e2, z10);
                    }
                }
            }
        }
        if (c10111e instanceof C10114h) {
            return;
        }
        HashSet<C10110d> hashSet2 = c10110dMo14545n2.f36957a;
        if (hashSet2 != null && c10110dMo14545n2.f36959c) {
            Iterator<C10110d> it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                C10110d next2 = it2.next();
                C10111e c10111e3 = next2.f36960d;
                int i12 = i10 + 1;
                boolean zM24040a2 = m24040a(c10111e3);
                if (c10111e3.m14521E() && zM24040a2) {
                    C10112f.m14556e0(c10111e3, bVar, new C18033b.a());
                }
                C10110d c10110d7 = c10111e3.f36976K;
                C10110d c10110d8 = c10111e3.f36978M;
                boolean z12 = (next2 == c10110d7 && (c10110d2 = c10110d8.f36962f) != null && c10110d2.f36959c) || (next2 == c10110d8 && (c10110d = c10110d7.f36962f) != null && c10110d.f36959c);
                C10111e.b bVar4 = c10111e3.f36987V[0];
                C10111e.b bVar5 = C10111e.b.MATCH_CONSTRAINT;
                if (bVar4 != bVar5 || zM24040a2) {
                    if (!c10111e3.m14521E()) {
                        if (next2 == c10110d7 && c10110d8.f36962f == null) {
                            int iM14505e3 = c10110d7.m14505e() + iM14504d2;
                            c10111e3.m14528P(iM14505e3, c10111e3.m14551v() + iM14505e3);
                            m24041b(i12, c10111e3, bVar, z10);
                        } else if (next2 == c10110d8 && c10110d7.f36962f == null) {
                            int iM14505e4 = iM14504d2 - c10110d8.m14505e();
                            c10111e3.m14528P(iM14505e4 - c10111e3.m14551v(), iM14505e4);
                            m24041b(i12, c10111e3, bVar, z10);
                        } else if (z12 && !c10111e3.m14519C()) {
                            m24042c(i12, c10111e3, bVar, z10);
                        }
                    }
                } else if (bVar4 == bVar5 && c10111e3.f37035w >= 0 && c10111e3.f37034v >= 0) {
                    if (c10111e3.f37011j0 == 8 || (c10111e3.f37028s == 0 && c10111e3.f36991Z == 0.0f)) {
                        if (!c10111e3.m14519C() && !c10111e3.f36973H && z12 && !c10111e3.m14519C()) {
                            m24043d(i12, c10111e, bVar, c10111e3, z10);
                        }
                    }
                }
            }
        }
        c10111e.f37018n = true;
    }

    /* JADX INFO: renamed from: c */
    public static void m24042c(int i10, C10111e c10111e, C18033b.b bVar, boolean z10) {
        float f10 = c10111e.f37005g0;
        C10110d c10110d = c10111e.f36976K;
        int iM14504d = c10110d.f36962f.m14504d();
        C10110d c10110d2 = c10111e.f36978M;
        int iM14504d2 = c10110d2.f36962f.m14504d();
        int iM14505e = c10110d.m14505e() + iM14504d;
        int iM14505e2 = iM14504d2 - c10110d2.m14505e();
        if (iM14504d == iM14504d2) {
            f10 = 0.5f;
        } else {
            iM14504d = iM14505e;
            iM14504d2 = iM14505e2;
        }
        int iM14551v = c10111e.m14551v();
        int i11 = (iM14504d2 - iM14504d) - iM14551v;
        if (iM14504d > iM14504d2) {
            i11 = (iM14504d - iM14504d2) - iM14551v;
        }
        int i12 = ((int) (i11 > 0 ? (f10 * i11) + 0.5f : f10 * i11)) + iM14504d;
        int i13 = i12 + iM14551v;
        if (iM14504d > iM14504d2) {
            i13 = i12 - iM14551v;
        }
        c10111e.m14528P(i12, i13);
        m24041b(i10 + 1, c10111e, bVar, z10);
    }

    /* JADX INFO: renamed from: d */
    public static void m24043d(int i10, C10111e c10111e, C18033b.b bVar, C10111e c10111e2, boolean z10) {
        float f10 = c10111e2.f37005g0;
        C10110d c10110d = c10111e2.f36976K;
        int iM14505e = c10110d.m14505e() + c10110d.f36962f.m14504d();
        C10110d c10110d2 = c10111e2.f36978M;
        int iM14504d = c10110d2.f36962f.m14504d() - c10110d2.m14505e();
        if (iM14504d >= iM14505e) {
            int iM14551v = c10111e2.m14551v();
            if (c10111e2.f37011j0 != 8) {
                int i11 = c10111e2.f37028s;
                if (i11 == 2) {
                    iM14551v = (int) (c10111e2.f37005g0 * 0.5f * (c10111e instanceof C10112f ? c10111e.m14551v() : c10111e.f36988W.m14551v()));
                } else if (i11 == 0) {
                    iM14551v = iM14504d - iM14505e;
                }
                iM14551v = Math.max(c10111e2.f37034v, iM14551v);
                int i12 = c10111e2.f37035w;
                if (i12 > 0) {
                    iM14551v = Math.min(i12, iM14551v);
                }
            }
            int i13 = iM14505e + ((int) ((f10 * ((iM14504d - iM14505e) - iM14551v)) + 0.5f));
            c10111e2.m14528P(i13, iM14551v + i13);
            m24041b(i10 + 1, c10111e2, bVar, z10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m24044e(int i10, C10111e c10111e, C18033b.b bVar) {
        float f10 = c10111e.f37007h0;
        C10110d c10110d = c10111e.f36977L;
        int iM14504d = c10110d.f36962f.m14504d();
        C10110d c10110d2 = c10111e.f36979N;
        int iM14504d2 = c10110d2.f36962f.m14504d();
        int iM14505e = c10110d.m14505e() + iM14504d;
        int iM14505e2 = iM14504d2 - c10110d2.m14505e();
        if (iM14504d == iM14504d2) {
            f10 = 0.5f;
        } else {
            iM14504d = iM14505e;
            iM14504d2 = iM14505e2;
        }
        int iM14547p = c10111e.m14547p();
        int i11 = (iM14504d2 - iM14504d) - iM14547p;
        if (iM14504d > iM14504d2) {
            i11 = (iM14504d - iM14504d2) - iM14547p;
        }
        int i12 = (int) (i11 > 0 ? (f10 * i11) + 0.5f : f10 * i11);
        int i13 = iM14504d + i12;
        int i14 = i13 + iM14547p;
        if (iM14504d > iM14504d2) {
            i13 = iM14504d - i12;
            i14 = i13 - iM14547p;
        }
        c10111e.m14529Q(i13, i14);
        m24046g(i10 + 1, c10111e, bVar);
    }

    /* JADX INFO: renamed from: f */
    public static void m24045f(int i10, C10111e c10111e, C18033b.b bVar, C10111e c10111e2) {
        float f10 = c10111e2.f37007h0;
        C10110d c10110d = c10111e2.f36977L;
        int iM14505e = c10110d.m14505e() + c10110d.f36962f.m14504d();
        C10110d c10110d2 = c10111e2.f36979N;
        int iM14504d = c10110d2.f36962f.m14504d() - c10110d2.m14505e();
        if (iM14504d >= iM14505e) {
            int iM14547p = c10111e2.m14547p();
            if (c10111e2.f37011j0 != 8) {
                int i11 = c10111e2.f37030t;
                if (i11 == 2) {
                    iM14547p = (int) (f10 * 0.5f * (c10111e instanceof C10112f ? c10111e.m14547p() : c10111e.f36988W.m14547p()));
                } else if (i11 == 0) {
                    iM14547p = iM14504d - iM14505e;
                }
                iM14547p = Math.max(c10111e2.f37037y, iM14547p);
                int i12 = c10111e2.f37038z;
                if (i12 > 0) {
                    iM14547p = Math.min(i12, iM14547p);
                }
            }
            int i13 = iM14505e + ((int) ((f10 * ((iM14504d - iM14505e) - iM14547p)) + 0.5f));
            c10111e2.m14529Q(i13, iM14547p + i13);
            m24046g(i10 + 1, c10111e2, bVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    /* JADX INFO: renamed from: g */
    public static void m24046g(int i10, C10111e c10111e, C18033b.b bVar) {
        boolean z10;
        C10110d c10110d;
        C10110d c10110d2;
        C10110d c10110d3;
        C10110d c10110d4;
        if (c10111e.f37020o) {
            return;
        }
        if (!(c10111e instanceof C10112f) && c10111e.m14521E() && m24040a(c10111e)) {
            C10112f.m14556e0(c10111e, bVar, new C18033b.a());
        }
        C10110d c10110dMo14545n = c10111e.mo14545n(C10110d.a.TOP);
        C10110d c10110dMo14545n2 = c10111e.mo14545n(C10110d.a.BOTTOM);
        int iM14504d = c10110dMo14545n.m14504d();
        int iM14504d2 = c10110dMo14545n2.m14504d();
        HashSet<C10110d> hashSet = c10110dMo14545n.f36957a;
        char c10 = 1;
        if (hashSet != null && c10110dMo14545n.f36959c) {
            Iterator<C10110d> it = hashSet.iterator();
            while (it.hasNext()) {
                C10110d next = it.next();
                C10111e c10111e2 = next.f36960d;
                int i11 = i10 + 1;
                boolean zM24040a = m24040a(c10111e2);
                if (c10111e2.m14521E() && zM24040a) {
                    C10112f.m14556e0(c10111e2, bVar, new C18033b.a());
                }
                C10110d c10110d5 = c10111e2.f36977L;
                C10110d c10110d6 = c10111e2.f36979N;
                char c11 = ((next == c10110d5 && (c10110d4 = c10110d6.f36962f) != null && c10110d4.f36959c) || (next == c10110d6 && (c10110d3 = c10110d5.f36962f) != null && c10110d3.f36959c)) ? c10 : (char) 0;
                C10111e.b bVar2 = c10111e2.f36987V[c10];
                char c12 = c10;
                C10111e.b bVar3 = C10111e.b.MATCH_CONSTRAINT;
                if (bVar2 != bVar3 || zM24040a) {
                    if (!c10111e2.m14521E()) {
                        if (next == c10110d5 && c10110d6.f36962f == null) {
                            int iM14505e = c10110d5.m14505e() + iM14504d;
                            c10111e2.m14529Q(iM14505e, c10111e2.m14547p() + iM14505e);
                            m24046g(i11, c10111e2, bVar);
                        } else if (next == c10110d6 && c10110d5.f36962f == null) {
                            int iM14505e2 = iM14504d - c10110d6.m14505e();
                            c10111e2.m14529Q(iM14505e2 - c10111e2.m14547p(), iM14505e2);
                            m24046g(i11, c10111e2, bVar);
                        } else if (c11 != 0 && !c10111e2.m14520D()) {
                            m24044e(i11, c10111e2, bVar);
                        }
                    }
                } else if (bVar2 == bVar3 && c10111e2.f37038z >= 0 && c10111e2.f37037y >= 0 && ((c10111e2.f37011j0 == 8 || (c10111e2.f37030t == 0 && c10111e2.f36991Z == 0.0f)) && !c10111e2.m14520D() && !c10111e2.f36973H && c11 != 0 && !c10111e2.m14520D())) {
                    m24045f(i11, c10111e, bVar, c10111e2);
                }
                c10 = c12;
            }
        }
        ?? r17 = c10;
        if (c10111e instanceof C10114h) {
            return;
        }
        HashSet<C10110d> hashSet2 = c10110dMo14545n2.f36957a;
        if (hashSet2 != null && c10110dMo14545n2.f36959c) {
            Iterator<C10110d> it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                C10110d next2 = it2.next();
                C10111e c10111e3 = next2.f36960d;
                int i12 = i10 + 1;
                boolean zM24040a2 = m24040a(c10111e3);
                if (c10111e3.m14521E() && zM24040a2) {
                    C10112f.m14556e0(c10111e3, bVar, new C18033b.a());
                }
                C10110d c10110d7 = c10111e3.f36977L;
                C10110d c10110d8 = c10111e3.f36979N;
                ?? r11 = ((next2 == c10110d7 && (c10110d2 = c10110d8.f36962f) != null && c10110d2.f36959c) || (next2 == c10110d8 && (c10110d = c10110d7.f36962f) != null && c10110d.f36959c)) ? r17 == true ? 1 : 0 : 0;
                C10111e.b bVar4 = c10111e3.f36987V[r17 == true ? 1 : 0];
                C10111e.b bVar5 = C10111e.b.MATCH_CONSTRAINT;
                if (bVar4 != bVar5 || zM24040a2) {
                    if (!c10111e3.m14521E()) {
                        if (next2 == c10110d7 && c10110d8.f36962f == null) {
                            int iM14505e3 = c10110d7.m14505e() + iM14504d2;
                            c10111e3.m14529Q(iM14505e3, c10111e3.m14547p() + iM14505e3);
                            m24046g(i12, c10111e3, bVar);
                        } else if (next2 == c10110d8 && c10110d7.f36962f == null) {
                            int iM14505e4 = iM14504d2 - c10110d8.m14505e();
                            c10111e3.m14529Q(iM14505e4 - c10111e3.m14547p(), iM14505e4);
                            m24046g(i12, c10111e3, bVar);
                        } else if (r11 != 0 && !c10111e3.m14520D()) {
                            m24044e(i12, c10111e3, bVar);
                        }
                    }
                } else if (bVar4 == bVar5 && c10111e3.f37038z >= 0 && c10111e3.f37037y >= 0 && (c10111e3.f37011j0 == 8 || (c10111e3.f37030t == 0 && c10111e3.f36991Z == 0.0f))) {
                    if (!c10111e3.m14520D() && !c10111e3.f36973H && r11 != 0 && !c10111e3.m14520D()) {
                        m24045f(i12, c10111e, bVar, c10111e3);
                    }
                }
            }
        }
        C10110d c10110dMo14545n3 = c10111e.mo14545n(C10110d.a.BASELINE);
        if (c10110dMo14545n3.f36957a != null && c10110dMo14545n3.f36959c) {
            int iM14504d3 = c10110dMo14545n3.m14504d();
            for (C10110d c10110d9 : c10110dMo14545n3.f36957a) {
                C10111e c10111e4 = c10110d9.f36960d;
                int i13 = i10 + 1;
                boolean zM24040a3 = m24040a(c10111e4);
                if (c10111e4.m14521E() && zM24040a3) {
                    C10112f.m14556e0(c10111e4, bVar, new C18033b.a());
                }
                if (c10111e4.f36987V[r17 == true ? 1 : 0] != C10111e.b.MATCH_CONSTRAINT || zM24040a3) {
                    if (!c10111e4.m14521E()) {
                        C10110d c10110d10 = c10111e4.f36980O;
                        if (c10110d9 == c10110d10) {
                            int iM14505e5 = c10110d9.m14505e() + iM14504d3;
                            if (c10111e4.f36971F) {
                                int i14 = iM14505e5 - c10111e4.f36999d0;
                                int i15 = c10111e4.f36990Y + i14;
                                c10111e4.f36997c0 = i14;
                                c10111e4.f36977L.m14512l(i14);
                                c10111e4.f36979N.m14512l(i15);
                                c10110d10.m14512l(iM14505e5);
                                z10 = r17 == true ? 1 : 0;
                                c10111e4.f37016m = z10;
                            } else {
                                z10 = r17 == true ? 1 : 0;
                            }
                            m24046g(i13, c10111e4, bVar);
                        }
                        r17 = z10;
                    }
                }
                z10 = r17 == true ? 1 : 0;
                r17 = z10;
            }
        }
        c10111e.f37020o = r17;
    }
}
