package p398T0;

import ai.C8537n;
import android.os.Trace;
import com.google.android.exoplayer2.C16311C;
import de.AbstractC18125f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p234L0.C3408a;
import p294O0.InterfaceC4280i;
import p295O1.C4299m;
import p419U0.C6544d;
import p611e1.InterfaceC18225b;
import p741l1.C20115a;
import p757m1.C20521h;
import p757m1.InterfaceC20458A;
import p757m1.InterfaceC20519g;
import p757m1.InterfaceC20523i;
import p770n1.C20726h;
import p770n1.InterfaceC20724f;
import p786o1.AbstractC20986Y;
import p786o1.AbstractC21012m;
import p786o1.C20956E;
import p786o1.C20991b0;
import p786o1.C21004i;
import p786o1.C21008k;
import p786o1.C21011l0;
import p786o1.InterfaceC20948A;
import p786o1.InterfaceC21002h;
import p786o1.InterfaceC21009k0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;

/* JADX INFO: renamed from: T0.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6228J extends InterfaceC4280i.c implements InterfaceC21002h, InterfaceC20948A, InterfaceC6227I, InterfaceC21009k0, InterfaceC20724f {

    /* JADX INFO: renamed from: L */
    public final boolean f20947L;

    /* JADX INFO: renamed from: M */
    public final InterfaceC21237p<InterfaceC6225G, InterfaceC6225G, Unit> f20948M;

    /* JADX INFO: renamed from: Q */
    public boolean f20949Q;

    /* JADX INFO: renamed from: T */
    public boolean f20950T;

    /* JADX INFO: renamed from: U */
    public final int f20951U;

    /* JADX INFO: renamed from: T0.J$a */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m26487d2 = {"LT0/J$a;", "Lo1/Y;", "LT0/J;", "<init>", "()V", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
    public static final class a extends AbstractC20986Y<C6228J> {

        /* JADX INFO: renamed from: a */
        public static final a f20952a = new a();

        private a() {
        }

        @Override // p786o1.AbstractC20986Y
        /* JADX INFO: renamed from: a */
        public final InterfaceC4280i.c mo3013a() {
            return new C6228J(0, null, 15);
        }

        @Override // p786o1.AbstractC20986Y
        /* JADX INFO: renamed from: c */
        public final /* bridge */ /* synthetic */ void mo3014c(InterfaceC4280i.c cVar) {
        }

        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return 1739042953;
        }
    }

    /* JADX INFO: renamed from: T0.J$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20953a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f20954b;

        static {
            int[] iArr = new int[EnumC6239c.values().length];
            try {
                iArr[EnumC6239c.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6239c.Redirected.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6239c.Cancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6239c.RedirectCancelled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f20953a = iArr;
            int[] iArr2 = new int[EnumC6226H.values().length];
            try {
                iArr2[EnumC6226H.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC6226H.Captured.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC6226H.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC6226H.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f20954b = iArr2;
        }
    }

    /* JADX INFO: renamed from: T0.J$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19964F<InterfaceC6258v> f20955a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6228J f20956b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C19964F<InterfaceC6258v> c19964f, C6228J c6228j) {
            super(0);
            this.f20955a = c19964f;
            this.f20956b = c6228j;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, T0.y] */
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            this.f20955a.f64587a = this.f20956b.m8512t2();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: T0.J$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21233l<C6228J, Boolean> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f20957a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i10) {
            super(1);
            this.f20957a = i10;
        }

        @Override // p803oi.InterfaceC21233l
        public final Boolean invoke(C6228J c6228j) {
            return Boolean.valueOf(c6228j.m8510r2(this.f20957a));
        }
    }

    public C6228J() {
        throw null;
    }

    public C6228J(int i10, InterfaceC21237p interfaceC21237p, int i11) {
        i10 = (i11 & 1) != 0 ? 1 : i10;
        boolean z10 = (i11 & 2) == 0;
        interfaceC21237p = (i11 & 4) != 0 ? null : interfaceC21237p;
        this.f20947L = z10;
        this.f20948M = interfaceC21237p;
        this.f20951U = i10;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: g2 */
    public final boolean mo4788g2() {
        return false;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: k2 */
    public final void mo4791k2() {
        int i10 = b.f20954b[mo8507H().ordinal()];
        if (i10 == 1 || i10 == 2) {
            InterfaceC6254r focusOwner = C21008k.m27771h(this).getFocusOwner();
            focusOwner.mo8574r(8, true, false);
            if (this.f20947L) {
                focusOwner.mo8570n();
            }
            focusOwner.mo8565i();
            return;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                throw new C8537n();
            }
            return;
        }
        InterfaceC6254r focusOwner2 = C21008k.m27771h(this).getFocusOwner();
        C6228J c6228jM8522a = C6230L.m8522a(this);
        if (c6228jM8522a == null || !c6228jM8522a.f20947L) {
            return;
        }
        focusOwner2.mo8570n();
        focusOwner2.mo8565i();
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: l2 */
    public final void mo3015l2() {
        if (mo8507H().mo8505a()) {
            C21008k.m27771h(this).getFocusOwner().mo8574r(8, true, true);
        }
    }

    /* JADX INFO: renamed from: r2 */
    public final boolean m8510r2(int i10) {
        int i11 = b.f20953a[C6229K.m8520d(this, i10).ordinal()];
        if (i11 == 1) {
            return C6229K.m8521e(this);
        }
        if (i11 == 2) {
            return true;
        }
        if (i11 == 3 || i11 == 4) {
            return false;
        }
        throw new C8537n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX INFO: renamed from: s2 */
    public final void m8511s2(EnumC6226H enumC6226H, EnumC6226H enumC6226H2) {
        C20991b0 c20991b0;
        InterfaceC21237p<InterfaceC6225G, InterfaceC6225G, Unit> interfaceC21237p;
        InterfaceC6254r focusOwner = C21008k.m27771h(this).getFocusOwner();
        C6228J c6228jMo8562f = focusOwner.mo8562f();
        if (!C19981l.m26521c(enumC6226H, enumC6226H2) && (interfaceC21237p = this.f20948M) != null) {
            interfaceC21237p.invoke(enumC6226H, enumC6226H2);
        }
        InterfaceC4280i.c cVar = this.f14549a;
        if (!cVar.f14548H) {
            C20115a.m26657b("visitAncestors called on an unattached node");
        }
        InterfaceC4280i.c cVar2 = this.f14549a;
        C20956E c20956eM27770g = C21008k.m27770g(this);
        while (c20956eM27770g != null) {
            if ((c20956eM27770g.f68163i0.f68354f.f14552d & 5120) != 0) {
                while (cVar2 != null) {
                    int i10 = cVar2.f14551c;
                    if ((i10 & 5120) != 0) {
                        if (cVar2 != cVar && (i10 & 1024) != 0) {
                            return;
                        }
                        if ((i10 & 4096) != 0) {
                            ?? M27765b = cVar2;
                            ?? c0212c = 0;
                            while (M27765b != 0) {
                                if (M27765b instanceof InterfaceC6246j) {
                                    InterfaceC6246j interfaceC6246j = (InterfaceC6246j) M27765b;
                                    if (c6228jMo8562f == focusOwner.mo8562f()) {
                                        interfaceC6246j.mo8547d(enumC6226H2);
                                    }
                                } else if ((M27765b.f14551c & 4096) != 0 && (M27765b instanceof AbstractC21012m)) {
                                    InterfaceC4280i.c cVar3 = ((AbstractC21012m) M27765b).f68456M;
                                    int i11 = 0;
                                    M27765b = M27765b;
                                    c0212c = c0212c;
                                    while (cVar3 != null) {
                                        if ((cVar3.f14551c & 4096) != 0) {
                                            i11++;
                                            c0212c = c0212c;
                                            if (i11 == 1) {
                                                M27765b = cVar3;
                                            } else {
                                                if (c0212c == 0) {
                                                    c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (M27765b != 0) {
                                                    c0212c.m403e(M27765b);
                                                    M27765b = 0;
                                                }
                                                c0212c.m403e(cVar3);
                                            }
                                        }
                                        cVar3 = cVar3.f14554f;
                                        M27765b = M27765b;
                                        c0212c = c0212c;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                M27765b = C21008k.m27765b(c0212c);
                            }
                        }
                    }
                    cVar2 = cVar2.f14553e;
                }
            }
            c20956eM27770g = c20956eM27770g.m27563H();
            cVar2 = (c20956eM27770g == null || (c20991b0 = c20956eM27770g.f68163i0) == null) ? null : c20991b0.f68353e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX INFO: renamed from: t2 */
    public final C6261y m8512t2() {
        boolean z10;
        C20991b0 c20991b0;
        C6261y c6261y = new C6261y();
        c6261y.f21008a = true;
        C6219A c6219a = C6219A.f20940b;
        c6261y.f21009b = c6219a;
        c6261y.f21010c = c6219a;
        c6261y.f21011d = c6219a;
        c6261y.f21012e = c6219a;
        c6261y.f21013f = c6219a;
        c6261y.f21014g = c6219a;
        c6261y.f21015h = c6219a;
        c6261y.f21016i = c6219a;
        c6261y.f21017j = C6259w.f21006a;
        c6261y.f21018k = C6260x.f21007a;
        c6261y.f21019l = InterfaceC6258v.a.f21005a;
        int i10 = this.f20951U;
        if (i10 == 1) {
            z10 = true;
        } else if (i10 == 0) {
            z10 = !(((InterfaceC18225b) C21004i.m27763a(this, C21471o0.f69656m)).mo24239a() == 1);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("Unknown Focusability");
            }
            z10 = false;
        }
        c6261y.f21008a = z10;
        InterfaceC4280i.c cVar = this.f14549a;
        if (!cVar.f14548H) {
            C20115a.m26657b("visitAncestors called on an unattached node");
        }
        InterfaceC4280i.c cVar2 = this.f14549a;
        C20956E c20956eM27770g = C21008k.m27770g(this);
        loop0: while (c20956eM27770g != null) {
            if ((c20956eM27770g.f68163i0.f68354f.f14552d & 3072) != 0) {
                while (cVar2 != null) {
                    int i11 = cVar2.f14551c;
                    if ((i11 & 3072) != 0) {
                        if (cVar2 != cVar && (i11 & 1024) != 0) {
                            break loop0;
                        }
                        if ((i11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                            ?? M27765b = cVar2;
                            ?? c0212c = 0;
                            while (M27765b != 0) {
                                if (M27765b instanceof InterfaceC6262z) {
                                    ((InterfaceC6262z) M27765b).mo7177x1(c6261y);
                                } else if ((M27765b.f14551c & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 && (M27765b instanceof AbstractC21012m)) {
                                    InterfaceC4280i.c cVar3 = ((AbstractC21012m) M27765b).f68456M;
                                    int i12 = 0;
                                    M27765b = M27765b;
                                    c0212c = c0212c;
                                    while (cVar3 != null) {
                                        if ((cVar3.f14551c & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                                            i12++;
                                            c0212c = c0212c;
                                            if (i12 == 1) {
                                                M27765b = cVar3;
                                            } else {
                                                if (c0212c == 0) {
                                                    c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (M27765b != 0) {
                                                    c0212c.m403e(M27765b);
                                                    M27765b = 0;
                                                }
                                                c0212c.m403e(cVar3);
                                            }
                                        }
                                        cVar3 = cVar3.f14554f;
                                        M27765b = M27765b;
                                        c0212c = c0212c;
                                    }
                                    if (i12 == 1) {
                                    }
                                }
                                M27765b = C21008k.m27765b(c0212c);
                            }
                        }
                    }
                    cVar2 = cVar2.f14553e;
                }
            }
            c20956eM27770g = c20956eM27770g.m27563H();
            cVar2 = (c20956eM27770g == null || (c20991b0 = c20956eM27770g.f68163i0) == null) ? null : c20991b0.f68353e;
        }
        return c6261y;
    }

    @Override // p786o1.InterfaceC21009k0
    /* JADX INFO: renamed from: u0 */
    public final void mo4796u0() {
        m8516x2();
    }

    /* JADX INFO: renamed from: u2 */
    public final C6544d m8513u2(InterfaceC20458A interfaceC20458A) {
        C6544d c6544d = m8512t2().f21019l;
        if (c6544d != InterfaceC6258v.a.f21005a) {
            return interfaceC20458A == null ? c6544d : c6544d.m8829k(interfaceC20458A.mo26994H(C21008k.m27769f(this), 0L));
        }
        return interfaceC20458A != null ? interfaceC20458A.mo26996N(C21008k.m27769f(this), false) : C3408a.m5300e(0L, C4299m.m6495c(C21008k.m27769f(this).f66672c));
    }

    @Override // p398T0.InterfaceC6227I
    /* JADX INFO: renamed from: v */
    public final boolean mo8508v(int i10) {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            return m8512t2().f21008a ? m8510r2(i10) : C6235Q.m8536e(this, i10, new d(i10));
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v9, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX INFO: renamed from: v2 */
    public final InterfaceC20519g m8514v2() {
        C20991b0 c20991b0;
        ?? r10;
        if (!this.f14549a.f14548H) {
            C20115a.m26657b("visitAncestors called on an unattached node");
        }
        InterfaceC4280i.c cVar = this.f14549a.f14553e;
        C20956E c20956eM27770g = C21008k.m27770g(this);
        loop0: while (c20956eM27770g != null) {
            ?? r11 = cVar;
            if ((c20956eM27770g.f68163i0.f68354f.f14552d & 8388640) != 0) {
                while (r11 != 0) {
                    int i10 = r11.f14551c;
                    if ((i10 & 8388640) != 0) {
                        if ((8388608 & i10) != 0) {
                            if (!(r11 instanceof InterfaceC20523i)) {
                                if (r11 instanceof AbstractC21012m) {
                                    InterfaceC4280i.c cVar2 = ((AbstractC21012m) r11).f68456M;
                                    r11 = 0;
                                    while (cVar2 != null) {
                                        if (cVar2 instanceof InterfaceC20523i) {
                                            r11 = cVar2;
                                        }
                                        cVar2 = cVar2.f14554f;
                                        r11 = r11;
                                    }
                                } else {
                                    r11 = 0;
                                }
                            }
                            InterfaceC20523i interfaceC20523i = (InterfaceC20523i) r11;
                            if (interfaceC20523i == null) {
                                break loop0;
                            }
                            return interfaceC20523i.mo9789I1();
                        }
                        if ((i10 & 32) == 0) {
                            continue;
                        } else {
                            if (r11 instanceof InterfaceC20724f) {
                                r10 = r11;
                            } else if (r11 instanceof AbstractC21012m) {
                                InterfaceC4280i.c cVar3 = ((AbstractC21012m) r11).f68456M;
                                r10 = 0;
                                while (cVar3 != null) {
                                    if (cVar3 instanceof InterfaceC20724f) {
                                        r10 = cVar3;
                                    }
                                    cVar3 = cVar3.f14554f;
                                    r10 = r10;
                                }
                            } else {
                                r10 = 0;
                            }
                            InterfaceC20724f interfaceC20724f = (InterfaceC20724f) r10;
                            if (interfaceC20724f != null) {
                                AbstractC18125f abstractC18125fMo27284e0 = interfaceC20724f.mo27284e0();
                                C20726h<InterfaceC20519g> c20726h = C20521h.f66625a;
                                if (abstractC18125fMo27284e0.mo24103H0(c20726h)) {
                                    return (InterfaceC20519g) interfaceC20724f.mo27284e0().mo24109O0(c20726h);
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    r11 = r11.f14553e;
                }
            }
            c20956eM27770g = c20956eM27770g.m27563H();
            cVar = (c20956eM27770g == null || (c20991b0 = c20956eM27770g.f68163i0) == null) ? null : c20991b0.f68353e;
        }
        return null;
    }

    @Override // p398T0.InterfaceC6227I
    /* JADX INFO: renamed from: w2, reason: merged with bridge method [inline-methods] */
    public final EnumC6226H mo8507H() {
        C20991b0 c20991b0;
        if (!this.f14548H) {
            return EnumC6226H.Inactive;
        }
        InterfaceC6254r focusOwner = C21008k.m27771h(this).getFocusOwner();
        C6228J c6228jMo8562f = focusOwner.mo8562f();
        if (c6228jMo8562f == null) {
            return EnumC6226H.Inactive;
        }
        if (this == c6228jMo8562f) {
            return focusOwner.mo8567k() ? EnumC6226H.Captured : EnumC6226H.Active;
        }
        if (c6228jMo8562f.f14548H) {
            if (!c6228jMo8562f.f14549a.f14548H) {
                C20115a.m26657b("visitAncestors called on an unattached node");
            }
            InterfaceC4280i.c cVar = c6228jMo8562f.f14549a.f14553e;
            C20956E c20956eM27770g = C21008k.m27770g(c6228jMo8562f);
            while (c20956eM27770g != null) {
                if ((c20956eM27770g.f68163i0.f68354f.f14552d & 1024) != 0) {
                    while (cVar != null) {
                        if ((cVar.f14551c & 1024) != 0) {
                            InterfaceC4280i.c cVarM27765b = cVar;
                            C0212c c0212c = null;
                            while (cVarM27765b != null) {
                                if (cVarM27765b instanceof C6228J) {
                                    if (this == ((C6228J) cVarM27765b)) {
                                        return EnumC6226H.ActiveParent;
                                    }
                                } else if ((cVarM27765b.f14551c & 1024) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                                    int i10 = 0;
                                    for (InterfaceC4280i.c cVar2 = ((AbstractC21012m) cVarM27765b).f68456M; cVar2 != null; cVar2 = cVar2.f14554f) {
                                        if ((cVar2.f14551c & 1024) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                cVarM27765b = cVar2;
                                            } else {
                                                if (c0212c == null) {
                                                    c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (cVarM27765b != null) {
                                                    c0212c.m403e(cVarM27765b);
                                                    cVarM27765b = null;
                                                }
                                                c0212c.m403e(cVar2);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                cVarM27765b = C21008k.m27765b(c0212c);
                            }
                        }
                        cVar = cVar.f14553e;
                    }
                }
                c20956eM27770g = c20956eM27770g.m27563H();
                cVar = (c20956eM27770g == null || (c20991b0 = c20956eM27770g.f68163i0) == null) ? null : c20991b0.f68353e;
            }
        }
        return EnumC6226H.Inactive;
    }

    /* JADX INFO: renamed from: x2 */
    public final void m8516x2() {
        int i10 = b.f20954b[mo8507H().ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3 && i10 != 4) {
                throw new C8537n();
            }
            return;
        }
        C19964F c19964f = new C19964F();
        C21011l0.m27773a(this, new c(c19964f, this));
        T t9 = c19964f.f64587a;
        if (t9 == 0) {
            C19981l.m26531m("focusProperties");
            throw null;
        }
        if (((InterfaceC6258v) t9).mo8585d()) {
            return;
        }
        C21008k.m27771h(this).getFocusOwner().mo8556x(true);
    }

    @Override // p786o1.InterfaceC20948A
    /* JADX INFO: renamed from: j */
    public final void mo8509j(InterfaceC20458A interfaceC20458A) {
    }
}
