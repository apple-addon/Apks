package p593d2;

import java.util.ArrayList;
import java.util.Iterator;
import p195J3.C2491c;
import p573c2.C10110d;
import p573c2.C10111e;
import p573c2.C10112f;

/* JADX INFO: renamed from: d2.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18034c extends AbstractC18047p {

    /* JADX INFO: renamed from: k */
    public final ArrayList<AbstractC18047p> f58022k;

    /* JADX INFO: renamed from: l */
    public int f58023l;

    public C18034c(C10111e c10111e, int i10) {
        C10111e c10111e2;
        super(c10111e);
        this.f58022k = new ArrayList<>();
        this.f58064f = i10;
        C10111e c10111e3 = this.f58060b;
        C10111e c10111eM14549r = c10111e3.m14549r(i10);
        while (true) {
            C10111e c10111e4 = c10111eM14549r;
            c10111e2 = c10111e3;
            c10111e3 = c10111e4;
            if (c10111e3 == null) {
                break;
            } else {
                c10111eM14549r = c10111e3.m14549r(this.f58064f);
            }
        }
        this.f58060b = c10111e2;
        int i11 = this.f58064f;
        AbstractC18047p abstractC18047p = i11 == 0 ? c10111e2.f36998d : i11 == 1 ? c10111e2.f37000e : null;
        ArrayList<AbstractC18047p> arrayList = this.f58022k;
        arrayList.add(abstractC18047p);
        C10111e c10111eM14548q = c10111e2.m14548q(this.f58064f);
        while (c10111eM14548q != null) {
            int i12 = this.f58064f;
            arrayList.add(i12 == 0 ? c10111eM14548q.f36998d : i12 == 1 ? c10111eM14548q.f37000e : null);
            c10111eM14548q = c10111eM14548q.m14548q(this.f58064f);
        }
        for (AbstractC18047p abstractC18047p2 : arrayList) {
            int i13 = this.f58064f;
            if (i13 == 0) {
                abstractC18047p2.f58060b.f36994b = this;
            } else if (i13 == 1) {
                abstractC18047p2.f58060b.f36996c = this;
            }
        }
        if (this.f58064f == 0 && ((C10112f) this.f58060b.f36988W).f37040A0 && arrayList.size() > 1) {
            this.f58060b = ((AbstractC18047p) C2491c.m3973b(1, arrayList)).f58060b;
        }
        this.f58023l = this.f58064f == 0 ? this.f58060b.f37017m0 : this.f58060b.f37019n0;
    }

    /* JADX WARN: Code duplicated, block: B:294:0x00ea A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00de  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x0153  */
    @Override // p593d2.AbstractC18047p, p593d2.InterfaceC18035d
    /* JADX INFO: renamed from: a */
    public final void mo24022a(InterfaceC18035d interfaceC18035d) {
        int i10;
        int i11;
        boolean z10;
        float f10;
        float f11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f12;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        float f13;
        C18037f c18037f = this.f58066h;
        if (c18037f.f58041j) {
            C18037f c18037f2 = this.f58067i;
            if (c18037f2.f58041j) {
                C10111e c10111e = this.f58060b.f36988W;
                boolean z11 = c10111e instanceof C10112f ? ((C10112f) c10111e).f37040A0 : false;
                int i21 = c18037f2.f58038g - c18037f.f58038g;
                ArrayList<AbstractC18047p> arrayList = this.f58022k;
                int size = arrayList.size();
                int i22 = 0;
                while (true) {
                    i10 = -1;
                    i11 = 8;
                    if (i22 >= size) {
                        i22 = -1;
                        break;
                    } else if (arrayList.get(i22).f58060b.f37011j0 != 8) {
                        break;
                    } else {
                        i22++;
                    }
                }
                int i23 = size - 1;
                for (int i24 = i23; i24 >= 0; i24--) {
                    if (arrayList.get(i24).f58060b.f37011j0 != 8) {
                        i10 = i24;
                        break;
                    }
                }
                int i25 = 0;
                while (true) {
                    if (i25 >= 2) {
                        z10 = z11;
                        f10 = 0.0f;
                        f11 = 0.0f;
                        i12 = 0;
                        i13 = 0;
                        i14 = 0;
                        break;
                    }
                    f10 = 0.0f;
                    i13 = 0;
                    int i26 = 0;
                    int i27 = 0;
                    int i28 = 0;
                    f11 = 0.0f;
                    while (i26 < size) {
                        AbstractC18047p abstractC18047p = arrayList.get(i26);
                        C10111e c10111e2 = abstractC18047p.f58060b;
                        boolean z12 = z11;
                        if (c10111e2.f37011j0 != i11) {
                            i28++;
                            if (i26 > 0 && i26 >= i22) {
                                i13 += abstractC18047p.f58066h.f58037f;
                            }
                            C18038g c18038g = abstractC18047p.f58063e;
                            int i29 = c18038g.f58038g;
                            int i30 = i13;
                            boolean z13 = abstractC18047p.f58062d != C10111e.b.MATCH_CONSTRAINT;
                            if (z13) {
                                int i31 = this.f58064f;
                                if (i31 == 0 && !c10111e2.f36998d.f58063e.f58041j) {
                                    return;
                                }
                                if (i31 == 1 && !c10111e2.f37000e.f58063e.f58041j) {
                                    return;
                                }
                            } else {
                                if (abstractC18047p.f58059a == 1 && i25 == 0) {
                                    i20 = c18038g.f58044m;
                                    i27++;
                                } else {
                                    if (c18038g.f58041j) {
                                        i20 = i29;
                                    }
                                    if (z13) {
                                        i13 = i30 + i20;
                                    } else {
                                        i27++;
                                        f13 = c10111e2.f37021o0[this.f58064f];
                                        if (f13 >= 0.0f) {
                                            f11 += f13;
                                        }
                                        i13 = i30;
                                    }
                                    if (i26 >= i23 && i26 < i10) {
                                        i13 += -abstractC18047p.f58067i.f58037f;
                                    }
                                }
                                z13 = true;
                                if (z13) {
                                    i27++;
                                    f13 = c10111e2.f37021o0[this.f58064f];
                                    if (f13 >= 0.0f) {
                                        f11 += f13;
                                    }
                                    i13 = i30;
                                } else {
                                    i13 = i30 + i20;
                                }
                                if (i26 >= i23) {
                                }
                            }
                            i20 = i29;
                            if (z13) {
                                i27++;
                                f13 = c10111e2.f37021o0[this.f58064f];
                                if (f13 >= 0.0f) {
                                    f11 += f13;
                                }
                                i13 = i30;
                            } else {
                                i13 = i30 + i20;
                            }
                            if (i26 >= i23) {
                            }
                        }
                        i26++;
                        z11 = z12;
                        i11 = 8;
                    }
                    z10 = z11;
                    if (i13 < i21 || i27 == 0) {
                        i12 = i27;
                        i14 = i28;
                        break;
                    } else {
                        i25++;
                        z11 = z10;
                        i11 = 8;
                    }
                }
                int i32 = c18037f.f58038g;
                if (z10) {
                    i32 = c18037f2.f58038g;
                }
                float f14 = 0.5f;
                if (i13 > i21) {
                    i32 = z10 ? i32 + ((int) (((i13 - i21) / 2.0f) + 0.5f)) : i32 - ((int) (((i13 - i21) / 2.0f) + 0.5f));
                }
                if (i12 > 0) {
                    float f15 = i21 - i13;
                    int i33 = (int) ((f15 / i12) + 0.5f);
                    int i34 = 0;
                    int i35 = 0;
                    while (i34 < size) {
                        float f16 = f14;
                        AbstractC18047p abstractC18047p2 = arrayList.get(i34);
                        int i36 = i32;
                        C10111e c10111e3 = abstractC18047p2.f58060b;
                        int i37 = i12;
                        int i38 = i13;
                        if (c10111e3.f37011j0 != 8 && abstractC18047p2.f58062d == C10111e.b.MATCH_CONSTRAINT) {
                            C18038g c18038g2 = abstractC18047p2.f58063e;
                            if (!c18038g2.f58041j) {
                                int i39 = f11 > f10 ? (int) (((c10111e3.f37021o0[this.f58064f] * f15) / f11) + f16) : i33;
                                if (this.f58064f == 0) {
                                    i18 = c10111e3.f37035w;
                                    i19 = c10111e3.f37034v;
                                } else {
                                    i18 = c10111e3.f37038z;
                                    i19 = c10111e3.f37037y;
                                }
                                int iMax = Math.max(i19, abstractC18047p2.f58059a == 1 ? Math.min(i39, c18038g2.f58044m) : i39);
                                if (i18 > 0) {
                                    iMax = Math.min(i18, iMax);
                                }
                                if (iMax != i39) {
                                    i35++;
                                    i39 = iMax;
                                }
                                c18038g2.mo24039d(i39);
                            }
                        }
                        i34++;
                        i32 = i36;
                        f14 = f16;
                        i12 = i37;
                        i13 = i38;
                        f15 = f15;
                        i33 = i33;
                    }
                    i15 = i32;
                    f12 = f14;
                    int i40 = i12;
                    int i41 = i13;
                    if (i35 > 0) {
                        i12 = i40 - i35;
                        i13 = 0;
                        for (int i42 = 0; i42 < size; i42++) {
                            AbstractC18047p abstractC18047p3 = arrayList.get(i42);
                            if (abstractC18047p3.f58060b.f37011j0 != 8) {
                                if (i42 > 0 && i42 >= i22) {
                                    i13 += abstractC18047p3.f58066h.f58037f;
                                }
                                i13 += abstractC18047p3.f58063e.f58038g;
                                if (i42 < i23 && i42 < i10) {
                                    i13 += -abstractC18047p3.f58067i.f58037f;
                                }
                            }
                        }
                    } else {
                        i12 = i40;
                        i13 = i41;
                    }
                    i17 = 2;
                    if (this.f58023l == 2 && i35 == 0) {
                        i16 = 0;
                        this.f58023l = 0;
                    } else {
                        i16 = 0;
                    }
                } else {
                    i15 = i32;
                    f12 = 0.5f;
                    i16 = 0;
                    i17 = 2;
                }
                if (i13 > i21) {
                    this.f58023l = i17;
                }
                if (i14 > 0 && i12 == 0 && i22 == i10) {
                    this.f58023l = i17;
                }
                int i43 = this.f58023l;
                if (i43 == 1) {
                    int i44 = i14 > 1 ? (i21 - i13) / (i14 - 1) : i14 == 1 ? (i21 - i13) / 2 : i16;
                    if (i12 > 0) {
                        i44 = i16;
                    }
                    int i45 = i15;
                    for (int i46 = i16; i46 < size; i46++) {
                        AbstractC18047p abstractC18047p4 = arrayList.get(z10 ? size - (i46 + 1) : i46);
                        int i47 = abstractC18047p4.f58060b.f37011j0;
                        C18037f c18037f3 = abstractC18047p4.f58067i;
                        C18037f c18037f4 = abstractC18047p4.f58066h;
                        if (i47 == 8) {
                            c18037f4.mo24039d(i45);
                            c18037f3.mo24039d(i45);
                        } else {
                            if (i46 > 0) {
                                i45 = z10 ? i45 - i44 : i45 + i44;
                            }
                            if (i46 > 0 && i46 >= i22) {
                                i45 = z10 ? i45 - c18037f4.f58037f : i45 + c18037f4.f58037f;
                            }
                            if (z10) {
                                c18037f3.mo24039d(i45);
                            } else {
                                c18037f4.mo24039d(i45);
                            }
                            C18038g c18038g3 = abstractC18047p4.f58063e;
                            int i48 = c18038g3.f58038g;
                            if (abstractC18047p4.f58062d == C10111e.b.MATCH_CONSTRAINT && abstractC18047p4.f58059a == 1) {
                                i48 = c18038g3.f58044m;
                            }
                            i45 = z10 ? i45 - i48 : i45 + i48;
                            if (z10) {
                                c18037f4.mo24039d(i45);
                            } else {
                                c18037f3.mo24039d(i45);
                            }
                            abstractC18047p4.f58065g = true;
                            if (i46 < i23 && i46 < i10) {
                                i45 = z10 ? i45 - (-c18037f3.f58037f) : i45 + (-c18037f3.f58037f);
                            }
                        }
                    }
                    return;
                }
                if (i43 == 0) {
                    int i49 = (i21 - i13) / (i14 + 1);
                    if (i12 > 0) {
                        i49 = i16;
                    }
                    int i50 = i15;
                    for (int i51 = i16; i51 < size; i51++) {
                        AbstractC18047p abstractC18047p5 = arrayList.get(z10 ? size - (i51 + 1) : i51);
                        int i52 = abstractC18047p5.f58060b.f37011j0;
                        C18037f c18037f5 = abstractC18047p5.f58067i;
                        C18037f c18037f6 = abstractC18047p5.f58066h;
                        if (i52 == 8) {
                            c18037f6.mo24039d(i50);
                            c18037f5.mo24039d(i50);
                        } else {
                            int i53 = z10 ? i50 - i49 : i50 + i49;
                            if (i51 > 0 && i51 >= i22) {
                                i53 = z10 ? i53 - c18037f6.f58037f : i53 + c18037f6.f58037f;
                            }
                            if (z10) {
                                c18037f5.mo24039d(i53);
                            } else {
                                c18037f6.mo24039d(i53);
                            }
                            C18038g c18038g4 = abstractC18047p5.f58063e;
                            int iMin = c18038g4.f58038g;
                            if (abstractC18047p5.f58062d == C10111e.b.MATCH_CONSTRAINT && abstractC18047p5.f58059a == 1) {
                                iMin = Math.min(iMin, c18038g4.f58044m);
                            }
                            i50 = z10 ? i53 - iMin : i53 + iMin;
                            if (z10) {
                                c18037f6.mo24039d(i50);
                            } else {
                                c18037f5.mo24039d(i50);
                            }
                            if (i51 < i23 && i51 < i10) {
                                i50 = z10 ? i50 - (-c18037f5.f58037f) : i50 + (-c18037f5.f58037f);
                            }
                        }
                    }
                    return;
                }
                if (i43 == 2) {
                    float f17 = this.f58064f == 0 ? this.f58060b.f37005g0 : this.f58060b.f37007h0;
                    if (z10) {
                        f17 = 1.0f - f17;
                    }
                    int i54 = (int) (((i21 - i13) * f17) + f12);
                    if (i54 < 0 || i12 > 0) {
                        i54 = i16;
                    }
                    int i55 = z10 ? i15 - i54 : i15 + i54;
                    for (int i56 = i16; i56 < size; i56++) {
                        AbstractC18047p abstractC18047p6 = arrayList.get(z10 ? size - (i56 + 1) : i56);
                        int i57 = abstractC18047p6.f58060b.f37011j0;
                        C18037f c18037f7 = abstractC18047p6.f58067i;
                        C18037f c18037f8 = abstractC18047p6.f58066h;
                        if (i57 == 8) {
                            c18037f8.mo24039d(i55);
                            c18037f7.mo24039d(i55);
                        } else {
                            if (i56 > 0 && i56 >= i22) {
                                i55 = z10 ? i55 - c18037f8.f58037f : i55 + c18037f8.f58037f;
                            }
                            if (z10) {
                                c18037f7.mo24039d(i55);
                            } else {
                                c18037f8.mo24039d(i55);
                            }
                            C18038g c18038g5 = abstractC18047p6.f58063e;
                            int i58 = c18038g5.f58038g;
                            if (abstractC18047p6.f58062d == C10111e.b.MATCH_CONSTRAINT && abstractC18047p6.f58059a == 1) {
                                i58 = c18038g5.f58044m;
                            }
                            i55 = z10 ? i55 - i58 : i55 + i58;
                            if (z10) {
                                c18037f8.mo24039d(i55);
                            } else {
                                c18037f7.mo24039d(i55);
                            }
                            if (i56 < i23 && i56 < i10) {
                                i55 = z10 ? i55 - (-c18037f7.f58037f) : i55 + (-c18037f7.f58037f);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // p593d2.AbstractC18047p
    /* JADX INFO: renamed from: d */
    public final void mo24023d() {
        ArrayList<AbstractC18047p> arrayList = this.f58022k;
        Iterator<AbstractC18047p> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().mo24023d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        C10111e c10111e = arrayList.get(0).f58060b;
        C10111e c10111e2 = arrayList.get(size - 1).f58060b;
        int i10 = this.f58064f;
        C18037f c18037f = this.f58067i;
        C18037f c18037f2 = this.f58066h;
        if (i10 == 0) {
            C10110d c10110d = c10111e.f36976K;
            C10110d c10110d2 = c10111e2.f36978M;
            C18037f c18037fM24061i = AbstractC18047p.m24061i(c10110d, 0);
            int iM14505e = c10110d.m14505e();
            C10111e c10111eM24028m = m24028m();
            if (c10111eM24028m != null) {
                iM14505e = c10111eM24028m.f36976K.m14505e();
            }
            if (c18037fM24061i != null) {
                AbstractC18047p.m24059b(c18037f2, c18037fM24061i, iM14505e);
            }
            C18037f c18037fM24061i2 = AbstractC18047p.m24061i(c10110d2, 0);
            int iM14505e2 = c10110d2.m14505e();
            C10111e c10111eM24029n = m24029n();
            if (c10111eM24029n != null) {
                iM14505e2 = c10111eM24029n.f36978M.m14505e();
            }
            if (c18037fM24061i2 != null) {
                AbstractC18047p.m24059b(c18037f, c18037fM24061i2, -iM14505e2);
            }
        } else {
            C10110d c10110d3 = c10111e.f36977L;
            C10110d c10110d4 = c10111e2.f36979N;
            C18037f c18037fM24061i3 = AbstractC18047p.m24061i(c10110d3, 1);
            int iM14505e3 = c10110d3.m14505e();
            C10111e c10111eM24028m2 = m24028m();
            if (c10111eM24028m2 != null) {
                iM14505e3 = c10111eM24028m2.f36977L.m14505e();
            }
            if (c18037fM24061i3 != null) {
                AbstractC18047p.m24059b(c18037f2, c18037fM24061i3, iM14505e3);
            }
            C18037f c18037fM24061i4 = AbstractC18047p.m24061i(c10110d4, 1);
            int iM14505e4 = c10110d4.m14505e();
            C10111e c10111eM24029n2 = m24029n();
            if (c10111eM24029n2 != null) {
                iM14505e4 = c10111eM24029n2.f36979N.m14505e();
            }
            if (c18037fM24061i4 != null) {
                AbstractC18047p.m24059b(c18037f, c18037fM24061i4, -iM14505e4);
            }
        }
        c18037f2.f58032a = this;
        c18037f.f58032a = this;
    }

    @Override // p593d2.AbstractC18047p
    /* JADX INFO: renamed from: e */
    public final void mo24024e() {
        int i10 = 0;
        while (true) {
            ArrayList<AbstractC18047p> arrayList = this.f58022k;
            if (i10 >= arrayList.size()) {
                return;
            }
            arrayList.get(i10).mo24024e();
            i10++;
        }
    }

    @Override // p593d2.AbstractC18047p
    /* JADX INFO: renamed from: f */
    public final void mo24025f() {
        this.f58061c = null;
        Iterator<AbstractC18047p> it = this.f58022k.iterator();
        while (it.hasNext()) {
            it.next().mo24025f();
        }
    }

    @Override // p593d2.AbstractC18047p
    /* JADX INFO: renamed from: j */
    public final long mo24026j() {
        ArrayList<AbstractC18047p> arrayList = this.f58022k;
        int size = arrayList.size();
        long jMo24026j = 0;
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC18047p abstractC18047p = arrayList.get(i10);
            jMo24026j = ((long) abstractC18047p.f58067i.f58037f) + abstractC18047p.mo24026j() + jMo24026j + ((long) abstractC18047p.f58066h.f58037f);
        }
        return jMo24026j;
    }

    @Override // p593d2.AbstractC18047p
    /* JADX INFO: renamed from: k */
    public final boolean mo24027k() {
        ArrayList<AbstractC18047p> arrayList = this.f58022k;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!arrayList.get(i10).mo24027k()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public final C10111e m24028m() {
        int i10 = 0;
        while (true) {
            ArrayList<AbstractC18047p> arrayList = this.f58022k;
            if (i10 >= arrayList.size()) {
                return null;
            }
            C10111e c10111e = arrayList.get(i10).f58060b;
            if (c10111e.f37011j0 != 8) {
                return c10111e;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: n */
    public final C10111e m24029n() {
        ArrayList<AbstractC18047p> arrayList = this.f58022k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C10111e c10111e = arrayList.get(size).f58060b;
            if (c10111e.f37011j0 != 8) {
                return c10111e;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ChainRun ");
        sb2.append(this.f58064f == 0 ? "horizontal : " : "vertical : ");
        for (AbstractC18047p abstractC18047p : this.f58022k) {
            sb2.append("<");
            sb2.append(abstractC18047p);
            sb2.append("> ");
        }
        return sb2.toString();
    }
}
