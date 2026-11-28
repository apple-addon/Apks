package T0;

import android.os.Trace;
import kotlin.Metadata;
import kotlin.Unit;
import p082de.AbstractC4927f;
import p252m1.C5447h;
import p252m1.InterfaceC5445g;
import p252m1.InterfaceC5449i;
import p291o1.AbstractC5575m;
import p291o1.C5554b0;
import p291o1.C5567i;
import p291o1.C5571k;
import p291o1.C5574l0;
import p291o1.InterfaceC5565h;
import p291o1.InterfaceC5572k0;
import p291o1.Y;
import p312p1.C5675o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J extends O0.i.c implements InterfaceC5565h, p291o1.A, I, InterfaceC5572k0, p271n1.f {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final boolean f20685L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final p308oi.p<G, G, Unit> f20686M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f20687Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f20688T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final int f20689U;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LT0/J$a;", "Lo1/Y;", "LT0/J;", "<init>", "()V", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends Y<J> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f20690a = new a();

        private a() {
        }

        @Override // p291o1.Y
        public final O0.i.c a() {
            return new J(0, null, 15);
        }

        @Override // p291o1.Y
        public final /* bridge */ /* synthetic */ void c(O0.i.c cVar) {
        }

        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return 1739042953;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20691a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f20692b;

        static {
            int[] iArr = new int[EnumC2335c.values().length];
            try {
                iArr[EnumC2335c.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2335c.Redirected.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2335c.Cancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC2335c.RedirectCancelled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f20691a = iArr;
            int[] iArr2 = new int[H.values().length];
            try {
                iArr2[H.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[H.Captured.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[H.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[H.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f20692b = iArr2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<v> f20693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ J f20694b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(kotlin.jvm.internal.F<v> f10, J j10) {
            super(0);
            this.f20693a = f10;
            this.f20694b = j10;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, T0.y] */
        @Override // p308oi.a
        public final Unit invoke() {
            this.f20693a.f62969a = this.f20694b.t2();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.l<J, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f20695a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i10) {
            super(1);
            this.f20695a = i10;
        }

        @Override // p308oi.l
        public final Boolean invoke(J j10) {
            return Boolean.valueOf(j10.r2(this.f20695a));
        }
    }

    public J() {
        throw null;
    }

    public J(int i10, p308oi.p pVar, int i11) {
        i10 = (i11 & 1) != 0 ? 1 : i10;
        boolean z10 = (i11 & 2) == 0;
        pVar = (i11 & 4) != 0 ? null : pVar;
        this.f20685L = z10;
        this.f20686M = pVar;
        this.f20689U = i10;
    }

    @Override // O0.i.c
    public final boolean g2() {
        return false;
    }

    @Override // O0.i.c
    public final void k2() {
        int i10 = b.f20692b[H().ordinal()];
        if (i10 == 1 || i10 == 2) {
            r focusOwner = C5571k.h(this).getFocusOwner();
            focusOwner.r(8, true, false);
            if (this.f20685L) {
                focusOwner.n();
            }
            focusOwner.i();
            return;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                throw new p020ai.n();
            }
            return;
        }
        r focusOwner2 = C5571k.h(this).getFocusOwner();
        J jA = L.a(this);
        if (jA == null || !jA.f20685L) {
            return;
        }
        focusOwner2.n();
        focusOwner2.i();
    }

    @Override // O0.i.c
    public final void l2() {
        if (H().a()) {
            C5571k.h(this).getFocusOwner().r(8, true, true);
        }
    }

    public final boolean r2(int i10) {
        int i11 = b.f20691a[K.d(this, i10).ordinal()];
        if (i11 == 1) {
            return K.e(this);
        }
        if (i11 == 2) {
            return true;
        }
        if (i11 == 3 || i11 == 4) {
            return false;
        }
        throw new p020ai.n();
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
    public final void s2(H h3, H h10) {
        C5554b0 c5554b0;
        p308oi.p<G, G, Unit> pVar;
        r focusOwner = C5571k.h(this).getFocusOwner();
        J jF = focusOwner.f();
        if (!kotlin.jvm.internal.l.c(h3, h10) && (pVar = this.f20686M) != null) {
            pVar.invoke(h3, h10);
        }
        O0.i.c cVar = this.f14367a;
        if (!cVar.f14366H) {
            p234l1.a.b("visitAncestors called on an unattached node");
        }
        O0.i.c cVar2 = this.f14367a;
        p291o1.E eG = C5571k.g(this);
        while (eG != null) {
            if ((eG.f66494i0.f66680f.f14370d & 5120) != 0) {
                while (cVar2 != null) {
                    int i10 = cVar2.f14369c;
                    if ((i10 & 5120) != 0) {
                        if (cVar2 != cVar && (i10 & 1024) != 0) {
                            return;
                        }
                        if ((i10 & 4096) != 0) {
                            ?? B10 = cVar2;
                            ?? cVar3 = 0;
                            while (B10 != 0) {
                                if (B10 instanceof InterfaceC2342j) {
                                    InterfaceC2342j interfaceC2342j = (InterfaceC2342j) B10;
                                    if (jF == focusOwner.f()) {
                                        interfaceC2342j.d(h10);
                                    }
                                } else if ((B10.f14369c & 4096) != 0 && (B10 instanceof AbstractC5575m)) {
                                    O0.i.c cVar4 = ((AbstractC5575m) B10).f66782M;
                                    int i11 = 0;
                                    B10 = B10;
                                    cVar3 = cVar3;
                                    while (cVar4 != null) {
                                        if ((cVar4.f14369c & 4096) != 0) {
                                            i11++;
                                            cVar3 = cVar3;
                                            if (i11 == 1) {
                                                B10 = cVar4;
                                            } else {
                                                if (cVar3 == 0) {
                                                    cVar3 = new B0.c(0, new O0.i.c[16]);
                                                }
                                                if (B10 != 0) {
                                                    cVar3.e(B10);
                                                    B10 = 0;
                                                }
                                                cVar3.e(cVar4);
                                            }
                                        }
                                        cVar4 = cVar4.f14372f;
                                        B10 = B10;
                                        cVar3 = cVar3;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                B10 = C5571k.b(cVar3);
                            }
                        }
                    }
                    cVar2 = cVar2.f14371e;
                }
            }
            eG = eG.H();
            cVar2 = (eG == null || (c5554b0 = eG.f66494i0) == null) ? null : c5554b0.f66679e;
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
    public final y t2() {
        boolean z10;
        C5554b0 c5554b0;
        y yVar = new y();
        yVar.f20746a = true;
        A a10 = A.f20678b;
        yVar.f20747b = a10;
        yVar.f20748c = a10;
        yVar.f20749d = a10;
        yVar.f20750e = a10;
        yVar.f20751f = a10;
        yVar.f20752g = a10;
        yVar.f20753h = a10;
        yVar.f20754i = a10;
        yVar.f20755j = w.f20744a;
        yVar.f20756k = x.f20745a;
        yVar.l = v.a.f20743a;
        int i10 = this.f20689U;
        if (i10 == 1) {
            z10 = true;
        } else if (i10 == 0) {
            z10 = !(((p091e1.b) C5567i.a(this, C5675o0.f67970m)).a() == 1);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("Unknown Focusability");
            }
            z10 = false;
        }
        yVar.f20746a = z10;
        O0.i.c cVar = this.f14367a;
        if (!cVar.f14366H) {
            p234l1.a.b("visitAncestors called on an unattached node");
        }
        O0.i.c cVar2 = this.f14367a;
        p291o1.E eG = C5571k.g(this);
        loop0: while (eG != null) {
            if ((eG.f66494i0.f66680f.f14370d & 3072) != 0) {
                while (cVar2 != null) {
                    int i11 = cVar2.f14369c;
                    if ((i11 & 3072) != 0) {
                        if (cVar2 != cVar && (i11 & 1024) != 0) {
                            break loop0;
                        }
                        if ((i11 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                            ?? B10 = cVar2;
                            ?? cVar3 = 0;
                            while (B10 != 0) {
                                if (B10 instanceof z) {
                                    ((z) B10).x1(yVar);
                                } else if ((B10.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 && (B10 instanceof AbstractC5575m)) {
                                    O0.i.c cVar4 = ((AbstractC5575m) B10).f66782M;
                                    int i12 = 0;
                                    B10 = B10;
                                    cVar3 = cVar3;
                                    while (cVar4 != null) {
                                        if ((cVar4.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                                            i12++;
                                            cVar3 = cVar3;
                                            if (i12 == 1) {
                                                B10 = cVar4;
                                            } else {
                                                if (cVar3 == 0) {
                                                    cVar3 = new B0.c(0, new O0.i.c[16]);
                                                }
                                                if (B10 != 0) {
                                                    cVar3.e(B10);
                                                    B10 = 0;
                                                }
                                                cVar3.e(cVar4);
                                            }
                                        }
                                        cVar4 = cVar4.f14372f;
                                        B10 = B10;
                                        cVar3 = cVar3;
                                    }
                                    if (i12 == 1) {
                                    }
                                }
                                B10 = C5571k.b(cVar3);
                            }
                        }
                    }
                    cVar2 = cVar2.f14371e;
                }
            }
            eG = eG.H();
            cVar2 = (eG == null || (c5554b0 = eG.f66494i0) == null) ? null : c5554b0.f66679e;
        }
        return yVar;
    }

    @Override // p291o1.InterfaceC5572k0
    public final void u0() {
        x2();
    }

    public final U0.d u2(p252m1.A a10) {
        U0.d dVar = t2().l;
        if (dVar != v.a.f20743a) {
            return a10 == null ? dVar : dVar.k(a10.H(C5571k.f(this), 0L));
        }
        return a10 != null ? a10.N(C5571k.f(this), false) : L0.a.e(0L, O1.m.c(C5571k.f(this).f65021c));
    }

    @Override // T0.I
    public final boolean v(int i10) {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            return t2().f20746a ? r2(i10) : Q.e(this, i10, new d(i10));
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
    public final InterfaceC5445g v2() {
        C5554b0 c5554b0;
        ?? r10;
        if (!this.f14367a.f14366H) {
            p234l1.a.b("visitAncestors called on an unattached node");
        }
        O0.i.c cVar = this.f14367a.f14371e;
        p291o1.E eG = C5571k.g(this);
        loop0: while (eG != null) {
            ?? r11 = cVar;
            if ((eG.f66494i0.f66680f.f14370d & 8388640) != 0) {
                while (r11 != 0) {
                    int i10 = r11.f14369c;
                    if ((i10 & 8388640) != 0) {
                        if ((8388608 & i10) != 0) {
                            if (!(r11 instanceof InterfaceC5449i)) {
                                if (r11 instanceof AbstractC5575m) {
                                    O0.i.c cVar2 = ((AbstractC5575m) r11).f66782M;
                                    r11 = 0;
                                    while (cVar2 != null) {
                                        if (cVar2 instanceof InterfaceC5449i) {
                                            r11 = cVar2;
                                        }
                                        cVar2 = cVar2.f14372f;
                                        r11 = r11;
                                    }
                                } else {
                                    r11 = 0;
                                }
                            }
                            InterfaceC5449i interfaceC5449i = (InterfaceC5449i) r11;
                            if (interfaceC5449i == null) {
                                break loop0;
                            }
                            return interfaceC5449i.I1();
                        }
                        if ((i10 & 32) == 0) {
                            continue;
                        } else {
                            if (r11 instanceof p271n1.f) {
                                r10 = r11;
                            } else if (r11 instanceof AbstractC5575m) {
                                O0.i.c cVar3 = ((AbstractC5575m) r11).f66782M;
                                r10 = 0;
                                while (cVar3 != null) {
                                    if (cVar3 instanceof p271n1.f) {
                                        r10 = cVar3;
                                    }
                                    cVar3 = cVar3.f14372f;
                                    r10 = r10;
                                }
                            } else {
                                r10 = 0;
                            }
                            p271n1.f fVar = (p271n1.f) r10;
                            if (fVar != null) {
                                AbstractC4927f abstractC4927fE0 = fVar.e0();
                                p271n1.h<InterfaceC5445g> hVar = C5447h.f64974a;
                                if (abstractC4927fE0.H0(hVar)) {
                                    return (InterfaceC5445g) fVar.e0().O0(hVar);
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    r11 = r11.f14371e;
                }
            }
            eG = eG.H();
            cVar = (eG == null || (c5554b0 = eG.f66494i0) == null) ? null : c5554b0.f66679e;
        }
        return null;
    }

    @Override // T0.I
    /* JADX INFO: renamed from: w2, reason: merged with bridge method [inline-methods] */
    public final H H() {
        C5554b0 c5554b0;
        if (!this.f14366H) {
            return H.Inactive;
        }
        r focusOwner = C5571k.h(this).getFocusOwner();
        J jF = focusOwner.f();
        if (jF == null) {
            return H.Inactive;
        }
        if (this == jF) {
            return focusOwner.k() ? H.Captured : H.Active;
        }
        if (jF.f14366H) {
            if (!jF.f14367a.f14366H) {
                p234l1.a.b("visitAncestors called on an unattached node");
            }
            O0.i.c cVar = jF.f14367a.f14371e;
            p291o1.E eG = C5571k.g(jF);
            while (eG != null) {
                if ((eG.f66494i0.f66680f.f14370d & 1024) != 0) {
                    while (cVar != null) {
                        if ((cVar.f14369c & 1024) != 0) {
                            O0.i.c cVarB = cVar;
                            B0.c cVar2 = null;
                            while (cVarB != null) {
                                if (cVarB instanceof J) {
                                    if (this == ((J) cVarB)) {
                                        return H.ActiveParent;
                                    }
                                } else if ((cVarB.f14369c & 1024) != 0 && (cVarB instanceof AbstractC5575m)) {
                                    int i10 = 0;
                                    for (O0.i.c cVar3 = ((AbstractC5575m) cVarB).f66782M; cVar3 != null; cVar3 = cVar3.f14372f) {
                                        if ((cVar3.f14369c & 1024) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                cVarB = cVar3;
                                            } else {
                                                if (cVar2 == null) {
                                                    cVar2 = new B0.c(0, new O0.i.c[16]);
                                                }
                                                if (cVarB != null) {
                                                    cVar2.e(cVarB);
                                                    cVarB = null;
                                                }
                                                cVar2.e(cVar3);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                cVarB = C5571k.b(cVar2);
                            }
                        }
                        cVar = cVar.f14371e;
                    }
                }
                eG = eG.H();
                cVar = (eG == null || (c5554b0 = eG.f66494i0) == null) ? null : c5554b0.f66679e;
            }
        }
        return H.Inactive;
    }

    public final void x2() {
        int i10 = b.f20692b[H().ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3 && i10 != 4) {
                throw new p020ai.n();
            }
            return;
        }
        kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
        C5574l0.a(this, new c(f10, this));
        T t9 = f10.f62969a;
        if (t9 == 0) {
            kotlin.jvm.internal.l.m("focusProperties");
            throw null;
        }
        if (((v) t9).d()) {
            return;
        }
        C5571k.h(this).getFocusOwner().x(true);
    }

    @Override // p291o1.A
    public final void j(p252m1.A a10) {
    }
}
