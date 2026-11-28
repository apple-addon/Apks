package p168Hi;

import com.apple.android.music.library3.C12941N0;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p085Dj.C0908e;
import p106Ei.AbstractC1160p;
import p106Ei.AbstractC1164r;
import p106Ei.C1162q;
import p106Ei.EnumC1106B;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1126W;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1154m;
import p106Ei.InterfaceC1157n0;
import p127Fi.InterfaceC1441g;
import p699ij.AbstractC19227g;
import p738kj.C19955d;
import p803oi.InterfaceC21222a;
import p804oj.C21246b;
import p804oj.C21247c;
import p804oj.InterfaceC21249e;
import p903uj.AbstractC23578g0;
import p903uj.AbstractC23607z;
import p903uj.C23586k0;
import p903uj.EnumC23596p0;
import tj.InterfaceC23367j;

/* JADX INFO: renamed from: Hi.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1995T extends AbstractC2015g0 implements InterfaceC1124U {

    /* JADX INFO: renamed from: H */
    public final boolean f6491H;

    /* JADX INFO: renamed from: L */
    public final boolean f6492L;

    /* JADX INFO: renamed from: M */
    public final boolean f6493M;

    /* JADX INFO: renamed from: Q */
    public final boolean f6494Q;

    /* JADX INFO: renamed from: T */
    public final boolean f6495T;

    /* JADX INFO: renamed from: U */
    public List<InterfaceC1127X> f6496U;

    /* JADX INFO: renamed from: V */
    public InterfaceC1127X f6497V;

    /* JADX INFO: renamed from: W */
    public C1998W f6498W;

    /* JADX INFO: renamed from: X */
    public ArrayList f6499X;

    /* JADX INFO: renamed from: Y */
    public C1996U f6500Y;

    /* JADX INFO: renamed from: Z */
    public C1997V f6501Z;

    /* JADX INFO: renamed from: a0 */
    public C1977A f6502a0;

    /* JADX INFO: renamed from: b0 */
    public C1977A f6503b0;

    /* JADX INFO: renamed from: j */
    public final EnumC1106B f6504j;

    /* JADX INFO: renamed from: k */
    public AbstractC1164r f6505k;

    /* JADX INFO: renamed from: l */
    public Collection<? extends InterfaceC1124U> f6506l;

    /* JADX INFO: renamed from: x */
    public final InterfaceC1124U f6507x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC1132b.a f6508y;

    /* JADX INFO: renamed from: Hi.T$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a */
        public InterfaceC1150k f6509a;

        /* JADX INFO: renamed from: b */
        public EnumC1106B f6510b;

        /* JADX INFO: renamed from: c */
        public AbstractC1164r f6511c;

        /* JADX INFO: renamed from: e */
        public InterfaceC1132b.a f6513e;

        /* JADX INFO: renamed from: h */
        public final InterfaceC1127X f6516h;

        /* JADX INFO: renamed from: i */
        public final C18167f f6517i;

        /* JADX INFO: renamed from: j */
        public final AbstractC23607z f6518j;

        /* JADX INFO: renamed from: d */
        public InterfaceC1124U f6512d = null;

        /* JADX INFO: renamed from: f */
        public AbstractC23578g0 f6514f = AbstractC23578g0.f78808a;

        /* JADX INFO: renamed from: g */
        public boolean f6515g = true;

        public a() {
            this.f6509a = C1995T.this.mo1223d();
            this.f6510b = C1995T.this.mo1231p();
            this.f6511c = C1995T.this.getVisibility();
            this.f6513e = C1995T.this.getKind();
            this.f6516h = C1995T.this.f6497V;
            this.f6517i = C1995T.this.getName();
            this.f6518j = C1995T.this.getType();
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m3303a(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 5 || i10 == 7 || i10 == 9 || i10 == 11 || i10 == 19 || i10 == 13 || i10 == 14 || i10 == 16 || i10 == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 5 || i10 == 7 || i10 == 9 || i10 == 11 || i10 == 19 || i10 == 13 || i10 == 14 || i10 == 16 || i10 == 17) ? 2 : 3];
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                    break;
                case 4:
                    objArr[0] = "type";
                    break;
                case 6:
                    objArr[0] = "modality";
                    break;
                case 8:
                    objArr[0] = "visibility";
                    break;
                case 10:
                    objArr[0] = "kind";
                    break;
                case 12:
                    objArr[0] = "typeParameters";
                    break;
                case 15:
                    objArr[0] = "substitution";
                    break;
                case 18:
                    objArr[0] = "name";
                    break;
                default:
                    objArr[0] = "owner";
                    break;
            }
            if (i10 == 1) {
                objArr[1] = "setOwner";
            } else if (i10 == 2) {
                objArr[1] = "setOriginal";
            } else if (i10 == 3) {
                objArr[1] = "setPreserveSourceElement";
            } else if (i10 == 5) {
                objArr[1] = "setReturnType";
            } else if (i10 == 7) {
                objArr[1] = "setModality";
            } else if (i10 == 9) {
                objArr[1] = "setVisibility";
            } else if (i10 == 11) {
                objArr[1] = "setKind";
            } else if (i10 == 19) {
                objArr[1] = "setName";
            } else if (i10 == 13) {
                objArr[1] = "setTypeParameters";
            } else if (i10 == 14) {
                objArr[1] = "setDispatchReceiverParameter";
            } else if (i10 == 16) {
                objArr[1] = "setSubstitution";
            } else if (i10 != 17) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
            } else {
                objArr[1] = "setCopyOverrides";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    break;
                case 4:
                    objArr[2] = "setReturnType";
                    break;
                case 6:
                    objArr[2] = "setModality";
                    break;
                case 8:
                    objArr[2] = "setVisibility";
                    break;
                case 10:
                    objArr[2] = "setKind";
                    break;
                case 12:
                    objArr[2] = "setTypeParameters";
                    break;
                case 15:
                    objArr[2] = "setSubstitution";
                    break;
                case 18:
                    objArr[2] = "setName";
                    break;
                default:
                    objArr[2] = "setOwner";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 5 && i10 != 7 && i10 != 9 && i10 != 11 && i10 != 19 && i10 != 13 && i10 != 14 && i10 != 16 && i10 != 17) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v4 */
        /* JADX WARN: Type inference failed for: r11v5, types: [Ei.v, Hi.S, Hi.V] */
        /* JADX WARN: Type inference failed for: r11v6 */
        /* JADX WARN: Type inference failed for: r16v0 */
        /* JADX WARN: Type inference failed for: r16v1, types: [Ei.V] */
        /* JADX WARN: Type inference failed for: r16v2 */
        /* JADX WARN: Type inference failed for: r16v3 */
        /* JADX WARN: Type inference failed for: r16v4, types: [Ei.W] */
        /* JADX WARN: Type inference failed for: r16v5 */
        /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v15, types: [Hi.S, Hi.U] */
        /* JADX WARN: Type inference failed for: r3v20 */
        /* JADX WARN: Type inference failed for: r4v21, types: [Hi.A] */
        /* JADX WARN: Type inference failed for: r4v22 */
        /* JADX WARN: Type inference failed for: r4v26 */
        /* JADX WARN: Type inference failed for: r4v27, types: [Ei.v] */
        /* JADX WARN: Type inference failed for: r4v28 */
        /* JADX WARN: Type inference failed for: r4v29, types: [uj.z] */
        /* JADX WARN: Type inference failed for: r4v36 */
        /* JADX WARN: Type inference failed for: r4v37 */
        /* JADX WARN: Type inference failed for: r4v38 */
        /* JADX WARN: Type inference failed for: r5v12 */
        /* JADX WARN: Type inference failed for: r5v13, types: [Ei.v] */
        /* JADX WARN: Type inference failed for: r5v25 */
        /* JADX WARN: Type inference failed for: r5v26 */
        /* JADX WARN: Type inference failed for: r5v8, types: [Hi.A] */
        /* JADX WARN: Type inference failed for: r5v9 */
        /* JADX WARN: Type inference failed for: r8v0, types: [Ei.U, Ei.a, Ei.k, Hi.T, Hi.g0] */
        /* JADX INFO: renamed from: b */
        public final C1995T m3304b() {
            AbstractC2012f abstractC2012f;
            C1998W c1998w;
            ?? c1996u;
            ?? c1997v;
            C23586k0 c23586k0;
            InterfaceC21222a<InterfaceC23367j<AbstractC19227g<?>>> interfaceC21222a;
            C1998W c1998w2;
            C1998W c1998w3;
            C1995T c1995t = C1995T.this;
            c1995t.getClass();
            InterfaceC1150k interfaceC1150k = this.f6509a;
            EnumC1106B enumC1106B = this.f6510b;
            AbstractC1164r abstractC1164r = this.f6511c;
            InterfaceC1124U interfaceC1124U = this.f6512d;
            InterfaceC1132b.a aVar = this.f6513e;
            InterfaceC1133b0.a aVar2 = InterfaceC1133b0.f3439a;
            ?? Mo3299P0 = c1995t.mo3299P0(interfaceC1150k, enumC1106B, abstractC1164r, interfaceC1124U, aVar, this.f6517i);
            List<InterfaceC1143g0> typeParameters = c1995t.getTypeParameters();
            ArrayList arrayList = new ArrayList(((ArrayList) typeParameters).size());
            C23586k0 c23586k0M16661i = C12941N0.m16661i(typeParameters, this.f6514f, Mo3299P0, arrayList);
            EnumC23596p0 enumC23596p0 = EnumC23596p0.OUT_VARIANCE;
            AbstractC23607z abstractC23607z = this.f6518j;
            AbstractC23607z abstractC23607zM29941j = c23586k0M16661i.m29941j(abstractC23607z, enumC23596p0);
            C1998W c1998w4 = null;
            if (abstractC23607zM29941j != null) {
                EnumC23596p0 enumC23596p1 = EnumC23596p0.IN_VARIANCE;
                AbstractC23607z abstractC23607zM29941j2 = c23586k0M16661i.m29941j(abstractC23607z, enumC23596p1);
                if (abstractC23607zM29941j2 != null) {
                    Mo3299P0.mo3301R0(abstractC23607zM29941j2);
                }
                InterfaceC1127X interfaceC1127X = this.f6516h;
                if (interfaceC1127X != null) {
                    AbstractC2012f abstractC2012fMo1847b = interfaceC1127X.mo1847b(c23586k0M16661i);
                    abstractC2012f = abstractC2012fMo1847b != null ? abstractC2012fMo1847b : null;
                }
                C1998W c1998w5 = c1995t.f6498W;
                if (c1998w5 != null) {
                    AbstractC23607z abstractC23607zM29941j3 = c23586k0M16661i.m29941j(c1998w5.getType(), enumC23596p1);
                    c1998w = abstractC23607zM29941j3 == null ? null : new C1998W(Mo3299P0, new C21247c(Mo3299P0, abstractC23607zM29941j3, c1998w5.getValue()), c1998w5.getAnnotations());
                } else {
                    c1998w = null;
                }
                ArrayList arrayList2 = new ArrayList();
                for (InterfaceC1127X interfaceC1127X2 : c1995t.f6496U) {
                    AbstractC23607z abstractC23607zM29941j4 = c23586k0M16661i.m29941j(interfaceC1127X2.getType(), EnumC23596p0.IN_VARIANCE);
                    if (abstractC23607zM29941j4 == null) {
                        c1998w2 = c1998w4;
                        c1998w3 = c1998w2;
                    } else {
                        c1998w3 = c1998w4;
                        c1998w2 = new C1998W(Mo3299P0, new C21246b(Mo3299P0, abstractC23607zM29941j4, ((InterfaceC21249e) interfaceC1127X2.getValue()).mo28022a(), interfaceC1127X2.getValue()), interfaceC1127X2.getAnnotations());
                    }
                    if (c1998w2 != null) {
                        arrayList2.add(c1998w2);
                    }
                    c1998w4 = c1998w3;
                }
                ?? r18 = c1998w4;
                Mo3299P0.m3302S0(abstractC23607zM29941j, arrayList, abstractC2012f, c1998w, arrayList2);
                C1996U c1996u2 = c1995t.f6500Y;
                if (c1996u2 == null) {
                    c1996u = r18;
                } else {
                    InterfaceC1441g annotations = c1996u2.getAnnotations();
                    EnumC1106B enumC1106B2 = this.f6510b;
                    AbstractC1164r visibility = c1995t.f6500Y.getVisibility();
                    if (this.f6513e == InterfaceC1132b.a.FAKE_OVERRIDE && C1162q.m1920e(visibility.mo1914d())) {
                        visibility = C1162q.f3467h;
                    }
                    AbstractC1164r abstractC1164r2 = visibility;
                    C1996U c1996u3 = c1995t.f6500Y;
                    boolean z10 = c1996u3.f6483e;
                    InterfaceC1132b.a aVar3 = this.f6513e;
                    InterfaceC1124U interfaceC1124U2 = this.f6512d;
                    c1996u = new C1996U(Mo3299P0, annotations, enumC1106B2, abstractC1164r2, z10, c1996u3.f6484f, c1996u3.f6487j, aVar3, interfaceC1124U2 == null ? r18 : interfaceC1124U2.getGetter(), aVar2);
                }
                if (c1996u != 0) {
                    C1996U c1996u4 = c1995t.f6500Y;
                    AbstractC23607z abstractC23607z2 = c1996u4.f6521y;
                    c1996u.f6490x = c1996u4.mo1970q0() != null ? c1996u4.mo1970q0().mo1847b(c23586k0M16661i) : r18;
                    c1996u.m3307P0(abstractC23607z2 != null ? c23586k0M16661i.m29941j(abstractC23607z2, EnumC23596p0.OUT_VARIANCE) : r18);
                }
                C1997V c1997v2 = c1995t.f6501Z;
                if (c1997v2 == null) {
                    c1997v = r18;
                } else {
                    InterfaceC1441g annotations2 = c1997v2.getAnnotations();
                    EnumC1106B enumC1106B3 = this.f6510b;
                    AbstractC1164r visibility2 = c1995t.f6501Z.getVisibility();
                    if (this.f6513e == InterfaceC1132b.a.FAKE_OVERRIDE && C1162q.m1920e(visibility2.mo1914d())) {
                        visibility2 = C1162q.f3467h;
                    }
                    AbstractC1164r abstractC1164r3 = visibility2;
                    C1997V c1997v3 = c1995t.f6501Z;
                    boolean z11 = c1997v3.f6483e;
                    boolean z12 = c1997v3.f6484f;
                    boolean z13 = c1997v3.f6487j;
                    InterfaceC1132b.a aVar4 = this.f6513e;
                    InterfaceC1124U interfaceC1124U3 = this.f6512d;
                    c1997v = new C1997V(Mo3299P0, annotations2, enumC1106B3, abstractC1164r3, z11, z12, z13, aVar4, interfaceC1124U3 == null ? r18 : interfaceC1124U3.mo1848e(), aVar2);
                }
                if (c1997v != 0) {
                    c23586k0 = c23586k0M16661i;
                    List listM3275P0 = AbstractC1980D.m3275P0(c1997v, c1995t.f6501Z.mo1855g(), c23586k0, false, false, null);
                    if (listM3275P0 == null) {
                        listM3275P0 = Collections.singletonList(C1997V.m3309O0(c1997v, C19955d.m26451e(this.f6509a).m783o(), c1995t.f6501Z.mo1855g().get(0).getAnnotations()));
                    }
                    if (listM3275P0.size() != 1) {
                        throw new IllegalStateException();
                    }
                    C1997V c1997v4 = c1995t.f6501Z;
                    if (c1997v4 == null) {
                        C1995T.m3296I0(31);
                        throw r18;
                    }
                    c1997v.f6490x = c1997v4.mo1970q0() != null ? c1997v4.mo1970q0().mo1847b(c23586k0) : r18;
                    InterfaceC1157n0 interfaceC1157n0 = (InterfaceC1157n0) listM3275P0.get(0);
                    if (interfaceC1157n0 == null) {
                        C1997V.m3308I0(6);
                        throw r18;
                    }
                    c1997v.f6523y = interfaceC1157n0;
                } else {
                    c23586k0 = c23586k0M16661i;
                }
                C1977A c1977a = c1995t.f6502a0;
                ?? c1977a2 = c1977a == null ? r18 : new C1977A(c1977a.getAnnotations(), Mo3299P0);
                C1977A c1977a3 = c1995t.f6503b0;
                Mo3299P0.m3300Q0(c1996u, c1997v, c1977a2, c1977a3 == null ? r18 : new C1977A(c1977a3.getAnnotations(), Mo3299P0));
                if (this.f6515g) {
                    C0908e c0908e = new C0908e();
                    Iterator<? extends InterfaceC1124U> it = c1995t.mo1857k().iterator();
                    while (it.hasNext()) {
                        c0908e.add(it.next().mo1847b(c23586k0));
                    }
                    Mo3299P0.f6506l = c0908e;
                }
                if (c1995t.isConst() && (interfaceC21222a = c1995t.f6563h) != null) {
                    Mo3299P0.m3336M0(c1995t.f6562g, interfaceC21222a);
                }
                return Mo3299P0;
            }
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1995T(InterfaceC1150k interfaceC1150k, InterfaceC1124U interfaceC1124U, InterfaceC1441g interfaceC1441g, EnumC1106B enumC1106B, AbstractC1164r abstractC1164r, boolean z10, C18167f c18167f, InterfaceC1132b.a aVar, InterfaceC1133b0 interfaceC1133b0, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        super(interfaceC1150k, interfaceC1441g, c18167f, z10, interfaceC1133b0);
        if (interfaceC1150k == null) {
            m3296I0(0);
            throw null;
        }
        if (interfaceC1441g == null) {
            m3296I0(1);
            throw null;
        }
        if (enumC1106B == null) {
            m3296I0(2);
            throw null;
        }
        if (abstractC1164r == null) {
            m3296I0(3);
            throw null;
        }
        if (c18167f == null) {
            m3296I0(4);
            throw null;
        }
        if (aVar == null) {
            m3296I0(5);
            throw null;
        }
        if (interfaceC1133b0 == null) {
            m3296I0(6);
            throw null;
        }
        this.f6506l = null;
        this.f6496U = Collections.EMPTY_LIST;
        this.f6504j = enumC1106B;
        this.f6505k = abstractC1164r;
        this.f6507x = interfaceC1124U == null ? this : interfaceC1124U;
        this.f6508y = aVar;
        this.f6491H = z11;
        this.f6492L = z12;
        this.f6493M = z13;
        this.f6494Q = z14;
        this.f6495T = z15;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX INFO: renamed from: I0 */
    public static /* synthetic */ void m3296I0(int i10) {
        String str;
        int i11;
        if (i10 != 28 && i10 != 38 && i10 != 39 && i10 != 41 && i10 != 42) {
            switch (i10) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 28 && i10 != 38 && i10 != 39 && i10 != 41 && i10 != 42) {
            switch (i10) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
            case 20:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 35:
                objArr[0] = "kind";
                break;
            case 6:
            case 13:
            case 37:
                objArr[0] = "source";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 14:
                objArr[0] = "inType";
                break;
            case 15:
            case 17:
                objArr[0] = "outType";
                break;
            case 16:
            case 18:
                objArr[0] = "typeParameters";
                break;
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                break;
            case 27:
                objArr[0] = "originalSubstitutor";
                break;
            case 29:
                objArr[0] = "copyConfiguration";
                break;
            case 30:
                objArr[0] = "substitutor";
                break;
            case 31:
                objArr[0] = "accessorDescriptor";
                break;
            case 32:
                objArr[0] = "newOwner";
                break;
            case 33:
                objArr[0] = "newModality";
                break;
            case 34:
                objArr[0] = "newVisibility";
                break;
            case 36:
                objArr[0] = "newName";
                break;
            case 40:
                objArr[0] = "overriddenDescriptors";
                break;
        }
        if (i10 == 28) {
            objArr[1] = "getSourceToUseForCopy";
        } else if (i10 == 38) {
            objArr[1] = "getOriginal";
        } else if (i10 == 39) {
            objArr[1] = "getKind";
        } else if (i10 == 41) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 != 42) {
            switch (i10) {
                case 21:
                    objArr[1] = "getTypeParameters";
                    break;
                case 22:
                    objArr[1] = "getContextReceiverParameters";
                    break;
                case 23:
                    objArr[1] = "getReturnType";
                    break;
                case 24:
                    objArr[1] = "getModality";
                    break;
                case 25:
                    objArr[1] = "getVisibility";
                    break;
                case 26:
                    objArr[1] = "getAccessors";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[2] = "create";
                break;
            case 14:
                objArr[2] = "setInType";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "setType";
                break;
            case 20:
                objArr[2] = "setVisibility";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                break;
            case 27:
                objArr[2] = "substitute";
                break;
            case 29:
                objArr[2] = "doSubstitute";
                break;
            case 30:
            case 31:
                objArr[2] = "getSubstitutedInitialSignatureDescriptor";
                break;
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 40:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 28 && i10 != 38 && i10 != 39 && i10 != 41 && i10 != 42) {
            switch (i10) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: O0 */
    public static C1995T m3297O0(InterfaceC1138e interfaceC1138e, EnumC1106B enumC1106B, C1162q.h hVar, boolean z10, C18167f c18167f, InterfaceC1132b.a aVar, InterfaceC1133b0 interfaceC1133b0) {
        InterfaceC1441g.a.C25963a c25963a = InterfaceC1441g.a.f4468a;
        if (interfaceC1138e == null) {
            m3296I0(7);
            throw null;
        }
        if (enumC1106B == null) {
            m3296I0(9);
            throw null;
        }
        if (hVar == null) {
            m3296I0(10);
            throw null;
        }
        if (c18167f == null) {
            m3296I0(11);
            throw null;
        }
        if (aVar == null) {
            m3296I0(12);
            throw null;
        }
        if (interfaceC1133b0 != null) {
            return new C1995T(interfaceC1138e, null, c25963a, enumC1106B, hVar, z10, c18167f, aVar, interfaceC1133b0, false, false, false, false, false);
        }
        m3296I0(13);
        throw null;
    }

    @Override // p106Ei.InterfaceC1124U
    /* JADX INFO: renamed from: C */
    public final boolean mo1844C() {
        return this.f6495T;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p106Ei.InterfaceC1132b
    /* JADX INFO: renamed from: C0 */
    public final void mo1859C0(Collection<? extends InterfaceC1132b> collection) {
        if (collection != 0) {
            this.f6506l = collection;
        } else {
            m3296I0(40);
            throw null;
        }
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: D0 */
    public final <R, D> R mo1862D0(InterfaceC1154m<R, D> interfaceC1154m, D d10) {
        return (R) interfaceC1154m.mo1897i(this, d10);
    }

    @Override // p168Hi.AbstractC2013f0, p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: L */
    public final InterfaceC1127X mo1852L() {
        return this.f6497V;
    }

    @Override // p106Ei.InterfaceC1132b
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public final C1995T mo1860E(InterfaceC1138e interfaceC1138e, EnumC1106B enumC1106B, AbstractC1160p abstractC1160p, InterfaceC1132b.a aVar) {
        a aVar2 = new a();
        if (interfaceC1138e == null) {
            a.m3303a(0);
            throw null;
        }
        aVar2.f6509a = interfaceC1138e;
        aVar2.f6512d = null;
        aVar2.f6510b = enumC1106B;
        if (abstractC1160p == null) {
            a.m3303a(8);
            throw null;
        }
        aVar2.f6511c = abstractC1160p;
        if (aVar == null) {
            a.m3303a(10);
            throw null;
        }
        aVar2.f6513e = aVar;
        aVar2.f6515g = false;
        C1995T c1995tM3304b = aVar2.m3304b();
        if (c1995tM3304b != null) {
            return c1995tM3304b;
        }
        m3296I0(42);
        throw null;
    }

    @Override // p168Hi.AbstractC2013f0, p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: O */
    public final InterfaceC1127X mo1853O() {
        return this.f6498W;
    }

    @Override // p106Ei.InterfaceC1124U
    /* JADX INFO: renamed from: P */
    public final C1977A mo1845P() {
        return this.f6503b0;
    }

    /* JADX INFO: renamed from: P0 */
    public C1995T mo3299P0(InterfaceC1150k interfaceC1150k, EnumC1106B enumC1106B, AbstractC1164r abstractC1164r, InterfaceC1124U interfaceC1124U, InterfaceC1132b.a aVar, C18167f c18167f) {
        InterfaceC1133b0.a aVar2 = InterfaceC1133b0.f3439a;
        if (interfaceC1150k == null) {
            m3296I0(32);
            throw null;
        }
        if (enumC1106B == null) {
            m3296I0(33);
            throw null;
        }
        if (abstractC1164r == null) {
            m3296I0(34);
            throw null;
        }
        if (aVar == null) {
            m3296I0(35);
            throw null;
        }
        if (c18167f == null) {
            m3296I0(36);
            throw null;
        }
        InterfaceC1441g annotations = getAnnotations();
        boolean zIsConst = isConst();
        boolean zIsExternal = isExternal();
        return new C1995T(interfaceC1150k, interfaceC1124U, annotations, enumC1106B, abstractC1164r, this.f6561f, c18167f, aVar, aVar2, this.f6491H, zIsConst, this.f6493M, zIsExternal, this.f6495T);
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m3300Q0(C1996U c1996u, C1997V c1997v, C1977A c1977a, C1977A c1977a2) {
        this.f6500Y = c1996u;
        this.f6501Z = c1997v;
        this.f6502a0 = c1977a;
        this.f6503b0 = c1977a2;
    }

    /* JADX INFO: renamed from: S0 */
    public final void m3302S0(AbstractC23607z abstractC23607z, List list, InterfaceC1127X interfaceC1127X, C1998W c1998w, List list2) {
        if (abstractC23607z == null) {
            m3296I0(17);
            throw null;
        }
        if (list == null) {
            m3296I0(18);
            throw null;
        }
        if (list2 == null) {
            m3296I0(19);
            throw null;
        }
        this.f6558e = abstractC23607z;
        this.f6499X = new ArrayList(list);
        this.f6498W = c1998w;
        this.f6497V = interfaceC1127X;
        this.f6496U = list2;
    }

    @Override // p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: X */
    public final boolean mo1220X() {
        return false;
    }

    @Override // p106Ei.InterfaceC1124U
    /* JADX INFO: renamed from: e */
    public final InterfaceC1126W mo1848e() {
        return this.f6501Z;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: g0 */
    public <V> V mo1856g0(InterfaceC1130a.a<V> aVar) {
        return null;
    }

    @Override // p106Ei.InterfaceC1124U
    public final C1996U getGetter() {
        return this.f6500Y;
    }

    @Override // p106Ei.InterfaceC1132b
    public final InterfaceC1132b.a getKind() {
        InterfaceC1132b.a aVar = this.f6508y;
        if (aVar != null) {
            return aVar;
        }
        m3296I0(39);
        throw null;
    }

    @Override // p168Hi.AbstractC2013f0, p106Ei.InterfaceC1130a
    public final AbstractC23607z getReturnType() {
        AbstractC23607z type = getType();
        if (type != null) {
            return type;
        }
        m3296I0(23);
        throw null;
    }

    @Override // p168Hi.AbstractC2013f0, p106Ei.InterfaceC1130a
    public final List<InterfaceC1143g0> getTypeParameters() {
        ArrayList arrayList = this.f6499X;
        if (arrayList != null) {
            return arrayList;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // p106Ei.InterfaceC1158o
    public final AbstractC1164r getVisibility() {
        AbstractC1164r abstractC1164r = this.f6505k;
        if (abstractC1164r != null) {
            return abstractC1164r;
        }
        m3296I0(25);
        throw null;
    }

    @Override // p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: h0 */
    public final boolean mo1226h0() {
        return this.f6493M;
    }

    @Override // p106Ei.InterfaceC1159o0
    public boolean isConst() {
        return this.f6492L;
    }

    @Override // p106Ei.InterfaceC1105A
    public boolean isExternal() {
        return this.f6494Q;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: k */
    public final Collection<? extends InterfaceC1124U> mo1857k() {
        Collection<? extends InterfaceC1124U> collection = this.f6506l;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection != null) {
            return collection;
        }
        m3296I0(41);
        throw null;
    }

    @Override // p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: p */
    public final EnumC1106B mo1231p() {
        EnumC1106B enumC1106B = this.f6504j;
        if (enumC1106B != null) {
            return enumC1106B;
        }
        m3296I0(24);
        throw null;
    }

    @Override // p106Ei.InterfaceC1124U
    /* JADX INFO: renamed from: v */
    public final ArrayList mo1849v() {
        ArrayList arrayList = new ArrayList(2);
        C1996U c1996u = this.f6500Y;
        if (c1996u != null) {
            arrayList.add(c1996u);
        }
        C1997V c1997v = this.f6501Z;
        if (c1997v != null) {
            arrayList.add(c1997v);
        }
        return arrayList;
    }

    @Override // p106Ei.InterfaceC1124U
    /* JADX INFO: renamed from: v0 */
    public final C1977A mo1850v0() {
        return this.f6502a0;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: w0 */
    public final List<InterfaceC1127X> mo1858w0() {
        List<InterfaceC1127X> list = this.f6496U;
        if (list != null) {
            return list;
        }
        m3296I0(22);
        throw null;
    }

    @Override // p106Ei.InterfaceC1159o0
    /* JADX INFO: renamed from: x0 */
    public final boolean mo1911x0() {
        return this.f6491H;
    }

    @Override // p106Ei.InterfaceC1137d0
    /* JADX INFO: renamed from: b */
    public final InterfaceC1124U mo1847b(C23586k0 c23586k0) {
        if (c23586k0 == null) {
            m3296I0(27);
            throw null;
        }
        if (c23586k0.f78818a.mo25163e()) {
            return this;
        }
        a aVar = new a();
        AbstractC23578g0 abstractC23578g0M29939g = c23586k0.m29939g();
        if (abstractC23578g0M29939g == null) {
            a.m3303a(15);
            throw null;
        }
        aVar.f6514f = abstractC23578g0M29939g;
        aVar.f6512d = mo1846a();
        return aVar.m3304b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [Ei.U] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // p168Hi.AbstractC2028t, p168Hi.AbstractC2027s, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: a */
    public final InterfaceC1124U mo1846a() {
        InterfaceC1124U interfaceC1124U = this.f6507x;
        ?? Mo1846a = this;
        if (interfaceC1124U != this) {
            Mo1846a = interfaceC1124U.mo1846a();
        }
        if (Mo1846a != 0) {
            return Mo1846a;
        }
        m3296I0(38);
        throw null;
    }

    /* JADX INFO: renamed from: R0 */
    public void mo3301R0(AbstractC23607z abstractC23607z) {
    }
}
