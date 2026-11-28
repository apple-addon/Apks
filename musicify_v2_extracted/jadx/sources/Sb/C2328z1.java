package Sb;

import S.C2076l;
import com.apple.android.music.playback.BR;
import com.apple.android.music.ui.modal.C4116p;
import java.io.Serializable;
import java.util.List;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Sb.z1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2328z1 {

    /* JADX INFO: renamed from: Sb.z1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f20595a;

        public a(String str) {
            this.f20595a = str;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p446w0.S5.b(this.f20595a, null, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35623J, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35710n.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131066);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: Sb.z1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List<Sa.Q> f20596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Integer> f20597b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f20598c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<Integer, Unit> f20599d;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<Sa.Q> list, InterfaceC7000t0<Integer> interfaceC7000t0, int i10, p308oi.l<? super Integer, Unit> lVar) {
            this.f20596a = list;
            this.f20597b = interfaceC7000t0;
            this.f20598c = i10;
            this.f20599d = lVar;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i iVarC = K.i1.c(O0.i.a.f14365a, K.i1.b(interfaceC6988n2), true, true);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                p506z0.J0 j0Q = interfaceC6988n2.q();
                O0.i iVarC2 = O0.h.c(iVarC, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                o1.E.a aVar = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    Nj.K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar);
                } else {
                    interfaceC6988n2.r();
                }
                p506z0.H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                p506z0.H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                p506z0.H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                p506z0.H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                p506z0.H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                final InterfaceC7000t0<Integer> interfaceC7000t0 = this.f20597b;
                Integer numValueOf = Integer.valueOf(interfaceC7000t0.getValue().intValue());
                interfaceC6988n2.P(355490792);
                boolean zO = interfaceC6988n2.O(interfaceC7000t0);
                final int i10 = this.f20598c;
                boolean zE = zO | interfaceC6988n2.e(i10);
                final p308oi.l<Integer, Unit> lVar = this.f20599d;
                boolean zO2 = zE | interfaceC6988n2.O(lVar);
                Object objA = interfaceC6988n2.A();
                if (zO2 || objA == InterfaceC6988n.a.f86081a) {
                    objA = new p308oi.l() { // from class: Sb.A1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            Serializable it = (Serializable) obj;
                            kotlin.jvm.internal.l.g(it, "it");
                            Integer num2 = it instanceof Integer ? (Integer) it : null;
                            Integer numValueOf2 = Integer.valueOf(num2 != null ? num2.intValue() : i10);
                            InterfaceC7000t0 interfaceC7000t1 = interfaceC7000t0;
                            interfaceC7000t1.setValue(numValueOf2);
                            lVar.invoke(Integer.valueOf(((Number) interfaceC7000t1.getValue()).intValue()));
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                C2315x2.a(this.f20596a, numValueOf, (p308oi.l) objA, interfaceC6988n2, 0);
                interfaceC6988n2.u();
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0080  */
    /* JADX WARN: Code duplicated, block: B:42:0x0088  */
    /* JADX WARN: Code duplicated, block: B:43:0x008b  */
    /* JADX WARN: Code duplicated, block: B:45:0x008f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0096  */
    /* JADX WARN: Code duplicated, block: B:50:0x009c  */
    /* JADX WARN: Code duplicated, block: B:51:0x009f  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00eb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:81:0x0103  */
    /* JADX WARN: Code duplicated, block: B:84:0x0117  */
    /* JADX WARN: Code duplicated, block: B:87:0x0165  */
    /* JADX WARN: Code duplicated, block: B:89:0x0171  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(O0.i iVar, final int i10, String str, String str2, final boolean z10, List<Sa.Q> entries, final p308oi.l<? super Integer, Unit> onValueChange, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        O0.i iVar2;
        int i13;
        String str3;
        String str4;
        boolean z11;
        Object objA;
        InterfaceC6988n.a.C0912a c0912a;
        InterfaceC7000t0 interfaceC7000t0;
        Object objD;
        InterfaceC7000t0 interfaceC7000t1;
        Object objD2;
        C6994q c6994q;
        final String str5;
        List<Sa.Q> list;
        Object objA2;
        p506z0.S0 s0A0;
        int i14;
        int i15;
        int i16;
        final String title = str;
        kotlin.jvm.internal.l.g(title, "title");
        kotlin.jvm.internal.l.g(entries, "entries");
        kotlin.jvm.internal.l.g(onValueChange, "onValueChange");
        C6994q c6994qI = interfaceC6988n.i(681011267);
        int i17 = i12 & 1;
        if (i17 != 0) {
            i13 = i11 | 6;
            iVar2 = iVar;
        } else if ((i11 & 6) == 0) {
            iVar2 = iVar;
            i13 = (c6994qI.O(iVar2) ? 4 : 2) | i11;
        } else {
            iVar2 = iVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c6994qI.e(i10) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i13 |= c6994qI.O(title) ? 256 : 128;
        }
        int i18 = i12 & 8;
        if (i18 == 0) {
            if ((i11 & 3072) == 0) {
                str3 = str2;
                i13 |= c6994qI.O(str3) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            if ((i11 & 24576) != 0) {
                if (c6994qI.c(z10)) {
                    i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                }
                i13 |= i16;
            }
            if ((196608 & i11) == 0) {
                if (c6994qI.C(entries)) {
                    i15 = 131072;
                } else {
                    i15 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i13 |= i15;
            }
            if ((1572864 & i11) == 0) {
                if (c6994qI.C(onValueChange)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i13 |= i14;
            }
            if ((599187 & i13) == 599186 || !c6994qI.j()) {
                if (i17 != 0) {
                    iVar2 = O0.i.a.f14365a;
                }
                if (i18 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                c6994qI.P(466824649);
                if ((i13 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objA = c6994qI.A();
                c0912a = InterfaceC6988n.a.f86081a;
                if (z11 || objA == c0912a) {
                    objA = C4.f.h(Integer.valueOf(i10));
                    c6994qI.t(objA);
                }
                interfaceC7000t0 = (InterfaceC7000t0) objA;
                objD = J3.C.d(466826786, c6994qI, false);
                if (objD == c0912a) {
                    objD = C4.f.h(Boolean.FALSE);
                    c6994qI.t(objD);
                }
                interfaceC7000t1 = (InterfaceC7000t0) objD;
                objD2 = J3.C.d(466832802, c6994qI, false);
                if (objD2 == c0912a) {
                    objD2 = new C2307w1(interfaceC7000t1, 0);
                    c6994qI.t(objD2);
                }
                c6994qI.Y(false);
                int i19 = (i13 & 14) | 12582912;
                int i20 = i13 >> 3;
                int i21 = (i20 & 896) | i19 | (i20 & 112);
                c6994q = c6994qI;
                O0.i iVar3 = iVar2;
                S4.a(iVar3, title, str4, z10, false, false, false, (p308oi.a) objD2, null, null, c6994q, (i20 & 7168) | i21, 880);
                title = title;
                str5 = str4;
                if (((Boolean) interfaceC7000t1.getValue()).booleanValue()) {
                    c6994q.P(466836802);
                    objA2 = c6994q.A();
                    if (objA2 == c0912a) {
                        objA2 = new C2314x1(interfaceC7000t1, 0);
                        c6994q.t(objA2);
                    }
                    c6994q.Y(false);
                    list = entries;
                    C4116p.a((p308oi.a) objA2, C2195g0.f20167a, null, null, H0.i.c(1646679609, true, new a(title), c6994q), H0.i.c(1238655994, true, new b(list, interfaceC7000t0, i10, onValueChange), c6994q), c6994q, 221238, 12);
                    c6994q = c6994q;
                } else {
                    list = entries;
                }
                iVar2 = iVar3;
            } else {
                c6994qI.I();
                list = entries;
                str5 = str3;
                c6994q = c6994qI;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                final O0.i iVar4 = iVar2;
                final List<Sa.Q> list2 = list;
                s0A0.f85921d = new p308oi.p() { // from class: Sb.y1
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                        p308oi.l lVar = onValueChange;
                        C2328z1.a(iVar4, i10, title, str5, z10, list2, lVar, (InterfaceC6988n) obj, iM, i12);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i13 |= 3072;
        str3 = str2;
        if ((i11 & 24576) != 0) {
            if (c6994qI.c(z10)) {
                i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            }
            i13 |= i16;
        }
        if ((196608 & i11) == 0) {
            if (c6994qI.C(entries)) {
                i15 = 131072;
            } else {
                i15 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i13 |= i15;
        }
        if ((1572864 & i11) == 0) {
            if (c6994qI.C(onValueChange)) {
                i14 = 1048576;
            } else {
                i14 = 524288;
            }
            i13 |= i14;
        }
        if ((599187 & i13) == 599186) {
            if (i17 != 0) {
                iVar2 = O0.i.a.f14365a;
            }
            if (i18 != 0) {
                str4 = null;
            } else {
                str4 = str3;
            }
            c6994qI.P(466824649);
            if ((i13 & 112) == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (z11) {
                objA = C4.f.h(Integer.valueOf(i10));
                c6994qI.t(objA);
            } else {
                objA = C4.f.h(Integer.valueOf(i10));
                c6994qI.t(objA);
            }
            interfaceC7000t0 = (InterfaceC7000t0) objA;
            objD = J3.C.d(466826786, c6994qI, false);
            if (objD == c0912a) {
                objD = C4.f.h(Boolean.FALSE);
                c6994qI.t(objD);
            }
            interfaceC7000t1 = (InterfaceC7000t0) objD;
            objD2 = J3.C.d(466832802, c6994qI, false);
            if (objD2 == c0912a) {
                objD2 = new C2307w1(interfaceC7000t1, 0);
                c6994qI.t(objD2);
            }
            c6994qI.Y(false);
            int i110 = (i13 & 14) | 12582912;
            int i22 = i13 >> 3;
            int i23 = (i22 & 896) | i110 | (i22 & 112);
            c6994q = c6994qI;
            O0.i iVar5 = iVar2;
            S4.a(iVar5, title, str4, z10, false, false, false, (p308oi.a) objD2, null, null, c6994q, (i22 & 7168) | i23, 880);
            title = title;
            str5 = str4;
            if (((Boolean) interfaceC7000t1.getValue()).booleanValue()) {
                c6994q.P(466836802);
                objA2 = c6994q.A();
                if (objA2 == c0912a) {
                    objA2 = new C2314x1(interfaceC7000t1, 0);
                    c6994q.t(objA2);
                }
                c6994q.Y(false);
                list = entries;
                C4116p.a((p308oi.a) objA2, C2195g0.f20167a, null, null, H0.i.c(1646679609, true, new a(title), c6994q), H0.i.c(1238655994, true, new b(list, interfaceC7000t0, i10, onValueChange), c6994q), c6994q, 221238, 12);
                c6994q = c6994q;
            } else {
                list = entries;
            }
            iVar2 = iVar5;
        } else {
            if (i17 != 0) {
                iVar2 = O0.i.a.f14365a;
            }
            if (i18 != 0) {
                str4 = null;
            } else {
                str4 = str3;
            }
            c6994qI.P(466824649);
            if ((i13 & 112) == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (z11) {
                objA = C4.f.h(Integer.valueOf(i10));
                c6994qI.t(objA);
            } else {
                objA = C4.f.h(Integer.valueOf(i10));
                c6994qI.t(objA);
            }
            interfaceC7000t0 = (InterfaceC7000t0) objA;
            objD = J3.C.d(466826786, c6994qI, false);
            if (objD == c0912a) {
                objD = C4.f.h(Boolean.FALSE);
                c6994qI.t(objD);
            }
            interfaceC7000t1 = (InterfaceC7000t0) objD;
            objD2 = J3.C.d(466832802, c6994qI, false);
            if (objD2 == c0912a) {
                objD2 = new C2307w1(interfaceC7000t1, 0);
                c6994qI.t(objD2);
            }
            c6994qI.Y(false);
            int i111 = (i13 & 14) | 12582912;
            int i24 = i13 >> 3;
            int i25 = (i24 & 896) | i111 | (i24 & 112);
            c6994q = c6994qI;
            O0.i iVar6 = iVar2;
            S4.a(iVar6, title, str4, z10, false, false, false, (p308oi.a) objD2, null, null, c6994q, (i24 & 7168) | i25, 880);
            title = title;
            str5 = str4;
            if (((Boolean) interfaceC7000t1.getValue()).booleanValue()) {
                c6994q.P(466836802);
                objA2 = c6994q.A();
                if (objA2 == c0912a) {
                    objA2 = new C2314x1(interfaceC7000t1, 0);
                    c6994q.t(objA2);
                }
                c6994q.Y(false);
                list = entries;
                C4116p.a((p308oi.a) objA2, C2195g0.f20167a, null, null, H0.i.c(1646679609, true, new a(title), c6994q), H0.i.c(1238655994, true, new b(list, interfaceC7000t0, i10, onValueChange), c6994q), c6994q, 221238, 12);
                c6994q = c6994q;
            } else {
                list = entries;
            }
            iVar2 = iVar6;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            final O0.i iVar7 = iVar2;
            final List list3 = list;
            s0A0.f85921d = new p308oi.p() { // from class: Sb.y1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    p308oi.l lVar = onValueChange;
                    C2328z1.a(iVar7, i10, title, str5, z10, list3, lVar, (InterfaceC6988n) obj, iM, i12);
                    return Unit.f62964a;
                }
            };
        }
    }
}
