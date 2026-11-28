package Hi;

import Ei.AbstractC1083p;
import Ei.C1084q;
import Ei.InterfaceC1068a;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1080m;
import Ei.n0;
import com.apple.android.music.library3.N0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p426uj.AbstractC6333z;
import p426uj.k0;
import p426uj.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class T extends g0 implements Ei.U {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final boolean f6431H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final boolean f6432L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final boolean f6433M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final boolean f6434Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final boolean f6435T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public List<Ei.X> f6436U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Ei.X f6437V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public W f6438W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public ArrayList f6439X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public U f6440Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public V f6441Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public A f6442a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public A f6443b0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Ei.B f6444j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Ei.r f6445k;
    public Collection<? extends Ei.U> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Ei.U f6446x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final InterfaceC1069b.a f6447y;

    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC1078k f6448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Ei.B f6449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Ei.r f6450c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public InterfaceC1069b.a f6452e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Ei.X f6455h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final p087dj.f f6456i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final AbstractC6333z f6457j;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Ei.U f6451d = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public p426uj.g0 f6453f = p426uj.g0.f77052a;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f6454g = true;

        public a() {
            this.f6448a = T.this.d();
            this.f6449b = T.this.p();
            this.f6450c = T.this.getVisibility();
            this.f6452e = T.this.getKind();
            this.f6455h = T.this.f6437V;
            this.f6456i = T.this.getName();
            this.f6457j = T.this.getType();
        }

        public static /* synthetic */ void a(int i10) {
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
        public final T b() {
            AbstractC1207f abstractC1207f;
            W w;
            ?? u9;
            ?? v9;
            k0 k0Var;
            p308oi.a<p408tj.j<p190ij.g<?>>> aVar;
            W w10;
            W w11;
            T t9 = T.this;
            t9.getClass();
            InterfaceC1078k interfaceC1078k = this.f6448a;
            Ei.B b10 = this.f6449b;
            Ei.r rVar = this.f6450c;
            Ei.U u10 = this.f6451d;
            InterfaceC1069b.a aVar2 = this.f6452e;
            Ei.b0.a aVar3 = Ei.b0.f3431a;
            ?? P10 = t9.P0(interfaceC1078k, b10, rVar, u10, aVar2, this.f6456i);
            List<Ei.g0> typeParameters = t9.getTypeParameters();
            ArrayList arrayList = new ArrayList(((ArrayList) typeParameters).size());
            k0 k0VarI = N0.i(typeParameters, this.f6453f, P10, arrayList);
            p0 p0Var = p0.OUT_VARIANCE;
            AbstractC6333z abstractC6333z = this.f6457j;
            AbstractC6333z abstractC6333zJ = k0VarI.j(abstractC6333z, p0Var);
            W w12 = null;
            if (abstractC6333zJ != null) {
                p0 p0Var2 = p0.IN_VARIANCE;
                AbstractC6333z abstractC6333zJ2 = k0VarI.j(abstractC6333z, p0Var2);
                if (abstractC6333zJ2 != null) {
                    P10.R0(abstractC6333zJ2);
                }
                Ei.X x10 = this.f6455h;
                if (x10 != null) {
                    AbstractC1207f abstractC1207fB = x10.b(k0VarI);
                    abstractC1207f = abstractC1207fB != null ? abstractC1207fB : null;
                }
                W w13 = t9.f6438W;
                if (w13 != null) {
                    AbstractC6333z abstractC6333zJ3 = k0VarI.j(w13.getType(), p0Var2);
                    w = abstractC6333zJ3 == null ? null : new W(P10, new p309oj.c(P10, abstractC6333zJ3, w13.getValue()), w13.getAnnotations());
                } else {
                    w = null;
                }
                ArrayList arrayList2 = new ArrayList();
                for (Ei.X x11 : t9.f6436U) {
                    AbstractC6333z abstractC6333zJ4 = k0VarI.j(x11.getType(), p0.IN_VARIANCE);
                    if (abstractC6333zJ4 == null) {
                        w10 = w12;
                        w11 = w10;
                    } else {
                        w11 = w12;
                        w10 = new W(P10, new p309oj.b(P10, abstractC6333zJ4, ((p309oj.e) x11.getValue()).a(), x11.getValue()), x11.getAnnotations());
                    }
                    if (w10 != null) {
                        arrayList2.add(w10);
                    }
                    w12 = w11;
                }
                ?? r18 = w12;
                P10.S0(abstractC6333zJ, arrayList, abstractC1207f, w, arrayList2);
                U u11 = t9.f6440Y;
                if (u11 == null) {
                    u9 = r18;
                } else {
                    Fi.g annotations = u11.getAnnotations();
                    Ei.B b11 = this.f6449b;
                    Ei.r visibility = t9.f6440Y.getVisibility();
                    if (this.f6452e == InterfaceC1069b.a.FAKE_OVERRIDE && C1084q.e(visibility.d())) {
                        visibility = C1084q.f3459h;
                    }
                    Ei.r rVar2 = visibility;
                    U u12 = t9.f6440Y;
                    boolean z10 = u12.f6424e;
                    InterfaceC1069b.a aVar4 = this.f6452e;
                    Ei.U u13 = this.f6451d;
                    u9 = new U(P10, annotations, b11, rVar2, z10, u12.f6425f, u12.f6428j, aVar4, u13 == null ? r18 : u13.getGetter(), aVar3);
                }
                if (u9 != 0) {
                    U u14 = t9.f6440Y;
                    AbstractC6333z abstractC6333z2 = u14.f6460y;
                    u9.f6430x = u14.q0() != null ? u14.q0().b(k0VarI) : r18;
                    u9.P0(abstractC6333z2 != null ? k0VarI.j(abstractC6333z2, p0.OUT_VARIANCE) : r18);
                }
                V v10 = t9.f6441Z;
                if (v10 == null) {
                    v9 = r18;
                } else {
                    Fi.g annotations2 = v10.getAnnotations();
                    Ei.B b12 = this.f6449b;
                    Ei.r visibility2 = t9.f6441Z.getVisibility();
                    if (this.f6452e == InterfaceC1069b.a.FAKE_OVERRIDE && C1084q.e(visibility2.d())) {
                        visibility2 = C1084q.f3459h;
                    }
                    Ei.r rVar3 = visibility2;
                    V v11 = t9.f6441Z;
                    boolean z11 = v11.f6424e;
                    boolean z12 = v11.f6425f;
                    boolean z13 = v11.f6428j;
                    InterfaceC1069b.a aVar5 = this.f6452e;
                    Ei.U u15 = this.f6451d;
                    v9 = new V(P10, annotations2, b12, rVar3, z11, z12, z13, aVar5, u15 == null ? r18 : u15.e(), aVar3);
                }
                if (v9 != 0) {
                    k0Var = k0VarI;
                    List listP0 = D.P0(v9, t9.f6441Z.g(), k0Var, false, false, null);
                    if (listP0 == null) {
                        listP0 = Collections.singletonList(V.O0(v9, p232kj.d.e(this.f6448a).o(), t9.f6441Z.g().get(0).getAnnotations()));
                    }
                    if (listP0.size() != 1) {
                        throw new IllegalStateException();
                    }
                    V v12 = t9.f6441Z;
                    if (v12 == null) {
                        T.I0(31);
                        throw r18;
                    }
                    v9.f6430x = v12.q0() != null ? v12.q0().b(k0Var) : r18;
                    n0 n0Var = (n0) listP0.get(0);
                    if (n0Var == null) {
                        V.I0(6);
                        throw r18;
                    }
                    v9.f6462y = n0Var;
                } else {
                    k0Var = k0VarI;
                }
                A a10 = t9.f6442a0;
                ?? a11 = a10 == null ? r18 : new A(a10.getAnnotations(), P10);
                A a12 = t9.f6443b0;
                P10.Q0(u9, v9, a11, a12 == null ? r18 : new A(a12.getAnnotations(), P10));
                if (this.f6454g) {
                    Dj.e eVar = new Dj.e();
                    Iterator<? extends Ei.U> it = t9.k().iterator();
                    while (it.hasNext()) {
                        eVar.add(it.next().b(k0Var));
                    }
                    P10.l = eVar;
                }
                if (t9.isConst() && (aVar = t9.f6500h) != null) {
                    P10.M0(t9.f6499g, aVar);
                }
                return P10;
            }
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(InterfaceC1078k interfaceC1078k, Ei.U u9, Fi.g gVar, Ei.B b10, Ei.r rVar, boolean z10, p087dj.f fVar, InterfaceC1069b.a aVar, Ei.b0 b0Var, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        super(interfaceC1078k, gVar, fVar, z10, b0Var);
        if (interfaceC1078k == null) {
            I0(0);
            throw null;
        }
        if (gVar == null) {
            I0(1);
            throw null;
        }
        if (b10 == null) {
            I0(2);
            throw null;
        }
        if (rVar == null) {
            I0(3);
            throw null;
        }
        if (fVar == null) {
            I0(4);
            throw null;
        }
        if (aVar == null) {
            I0(5);
            throw null;
        }
        if (b0Var == null) {
            I0(6);
            throw null;
        }
        this.l = null;
        this.f6436U = Collections.EMPTY_LIST;
        this.f6444j = b10;
        this.f6445k = rVar;
        this.f6446x = u9 == null ? this : u9;
        this.f6447y = aVar;
        this.f6431H = z11;
        this.f6432L = z12;
        this.f6433M = z13;
        this.f6434Q = z14;
        this.f6435T = z15;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    public static /* synthetic */ void I0(int i10) {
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

    public static T O0(InterfaceC1072e interfaceC1072e, Ei.B b10, C1084q.h hVar, boolean z10, p087dj.f fVar, InterfaceC1069b.a aVar, Ei.b0 b0Var) {
        Fi.g.a.C0051a c0051a = Fi.g.a.f4448a;
        if (interfaceC1072e == null) {
            I0(7);
            throw null;
        }
        if (b10 == null) {
            I0(9);
            throw null;
        }
        if (hVar == null) {
            I0(10);
            throw null;
        }
        if (fVar == null) {
            I0(11);
            throw null;
        }
        if (aVar == null) {
            I0(12);
            throw null;
        }
        if (b0Var != null) {
            return new T(interfaceC1072e, null, c0051a, b10, hVar, z10, fVar, aVar, b0Var, false, false, false, false, false);
        }
        I0(13);
        throw null;
    }

    @Override // Ei.U
    public final boolean C() {
        return this.f6435T;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Ei.InterfaceC1069b
    public final void C0(Collection<? extends InterfaceC1069b> collection) {
        if (collection != 0) {
            this.l = collection;
        } else {
            I0(40);
            throw null;
        }
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(InterfaceC1080m<R, D> interfaceC1080m, D d10) {
        return (R) interfaceC1080m.i(this, d10);
    }

    @Override // Hi.f0, Ei.InterfaceC1068a
    public final Ei.X L() {
        return this.f6437V;
    }

    @Override // Ei.InterfaceC1069b
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public final T E(InterfaceC1072e interfaceC1072e, Ei.B b10, AbstractC1083p abstractC1083p, InterfaceC1069b.a aVar) {
        a aVar2 = new a();
        if (interfaceC1072e == null) {
            a.a(0);
            throw null;
        }
        aVar2.f6448a = interfaceC1072e;
        aVar2.f6451d = null;
        aVar2.f6449b = b10;
        if (abstractC1083p == null) {
            a.a(8);
            throw null;
        }
        aVar2.f6450c = abstractC1083p;
        if (aVar == null) {
            a.a(10);
            throw null;
        }
        aVar2.f6452e = aVar;
        aVar2.f6454g = false;
        T tB = aVar2.b();
        if (tB != null) {
            return tB;
        }
        I0(42);
        throw null;
    }

    @Override // Hi.f0, Ei.InterfaceC1068a
    public final Ei.X O() {
        return this.f6438W;
    }

    @Override // Ei.U
    public final A P() {
        return this.f6443b0;
    }

    public T P0(InterfaceC1078k interfaceC1078k, Ei.B b10, Ei.r rVar, Ei.U u9, InterfaceC1069b.a aVar, p087dj.f fVar) {
        Ei.b0.a aVar2 = Ei.b0.f3431a;
        if (interfaceC1078k == null) {
            I0(32);
            throw null;
        }
        if (b10 == null) {
            I0(33);
            throw null;
        }
        if (rVar == null) {
            I0(34);
            throw null;
        }
        if (aVar == null) {
            I0(35);
            throw null;
        }
        if (fVar == null) {
            I0(36);
            throw null;
        }
        Fi.g annotations = getAnnotations();
        boolean zIsConst = isConst();
        boolean zIsExternal = isExternal();
        return new T(interfaceC1078k, u9, annotations, b10, rVar, this.f6498f, fVar, aVar, aVar2, this.f6431H, zIsConst, this.f6433M, zIsExternal, this.f6435T);
    }

    public final void Q0(U u9, V v9, A a10, A a11) {
        this.f6440Y = u9;
        this.f6441Z = v9;
        this.f6442a0 = a10;
        this.f6443b0 = a11;
    }

    public final void S0(AbstractC6333z abstractC6333z, List list, Ei.X x10, W w, List list2) {
        if (abstractC6333z == null) {
            I0(17);
            throw null;
        }
        if (list == null) {
            I0(18);
            throw null;
        }
        if (list2 == null) {
            I0(19);
            throw null;
        }
        this.f6495e = abstractC6333z;
        this.f6439X = new ArrayList(list);
        this.f6438W = w;
        this.f6437V = x10;
        this.f6436U = list2;
    }

    @Override // Ei.A
    public final boolean X() {
        return false;
    }

    @Override // Ei.U
    public final Ei.W e() {
        return this.f6441Z;
    }

    @Override // Ei.InterfaceC1068a
    public <V> V g0(InterfaceC1068a.InterfaceC0042a<V> interfaceC0042a) {
        return null;
    }

    @Override // Ei.U
    public final U getGetter() {
        return this.f6440Y;
    }

    @Override // Ei.InterfaceC1069b
    public final InterfaceC1069b.a getKind() {
        InterfaceC1069b.a aVar = this.f6447y;
        if (aVar != null) {
            return aVar;
        }
        I0(39);
        throw null;
    }

    @Override // Hi.f0, Ei.InterfaceC1068a
    public final AbstractC6333z getReturnType() {
        AbstractC6333z type = getType();
        if (type != null) {
            return type;
        }
        I0(23);
        throw null;
    }

    @Override // Hi.f0, Ei.InterfaceC1068a
    public final List<Ei.g0> getTypeParameters() {
        ArrayList arrayList = this.f6439X;
        if (arrayList != null) {
            return arrayList;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // Ei.InterfaceC1082o
    public final Ei.r getVisibility() {
        Ei.r rVar = this.f6445k;
        if (rVar != null) {
            return rVar;
        }
        I0(25);
        throw null;
    }

    @Override // Ei.A
    public final boolean h0() {
        return this.f6433M;
    }

    @Override // Ei.o0
    public boolean isConst() {
        return this.f6432L;
    }

    @Override // Ei.A
    public boolean isExternal() {
        return this.f6434Q;
    }

    @Override // Ei.InterfaceC1068a
    public final Collection<? extends Ei.U> k() {
        Collection<? extends Ei.U> collection = this.l;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection != null) {
            return collection;
        }
        I0(41);
        throw null;
    }

    @Override // Ei.A
    public final Ei.B p() {
        Ei.B b10 = this.f6444j;
        if (b10 != null) {
            return b10;
        }
        I0(24);
        throw null;
    }

    @Override // Ei.U
    public final ArrayList v() {
        ArrayList arrayList = new ArrayList(2);
        U u9 = this.f6440Y;
        if (u9 != null) {
            arrayList.add(u9);
        }
        V v9 = this.f6441Z;
        if (v9 != null) {
            arrayList.add(v9);
        }
        return arrayList;
    }

    @Override // Ei.U
    public final A v0() {
        return this.f6442a0;
    }

    @Override // Ei.InterfaceC1068a
    public final List<Ei.X> w0() {
        List<Ei.X> list = this.f6436U;
        if (list != null) {
            return list;
        }
        I0(22);
        throw null;
    }

    @Override // Ei.o0
    public final boolean x0() {
        return this.f6431H;
    }

    @Override // Ei.d0
    public final Ei.U b(k0 k0Var) {
        if (k0Var == null) {
            I0(27);
            throw null;
        }
        if (k0Var.f77062a.e()) {
            return this;
        }
        a aVar = new a();
        p426uj.g0 g0VarG = k0Var.g();
        if (g0VarG == null) {
            a.a(15);
            throw null;
        }
        aVar.f6453f = g0VarG;
        aVar.f6451d = a();
        return aVar.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [Ei.U] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final Ei.U a() {
        Ei.U u9 = this.f6446x;
        ?? A2 = this;
        if (u9 != this) {
            A2 = u9.a();
        }
        if (A2 != 0) {
            return A2;
        }
        I0(38);
        throw null;
    }

    public void R0(AbstractC6333z abstractC6333z) {
    }
}
