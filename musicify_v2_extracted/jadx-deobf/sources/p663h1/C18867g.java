package p663h1;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p295O1.C4305s;
import p358R1.C4939r;
import p363R6.C5033b;
import p419U0.C6543c;
import p741l1.C20115a;
import p786o1.AbstractC21012m;
import p786o1.C20956E;
import p786o1.C20991b0;
import p786o1.C21008k;
import p786o1.InterfaceC20971L0;

/* JADX INFO: renamed from: h1.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18867g extends InterfaceC4280i.c implements InterfaceC20971L0, InterfaceC18861a {

    /* JADX INFO: renamed from: L */
    public InterfaceC18861a f60580L;

    /* JADX INFO: renamed from: M */
    public C18862b f60581M;

    /* JADX INFO: renamed from: Q */
    public C18867g f60582Q;

    /* JADX INFO: renamed from: T */
    public final String f60583T;

    /* JADX INFO: renamed from: h1.g$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.ui.input.nestedscroll.NestedScrollNode", m24904f = "NestedScrollNode.kt", m24905l = {113, C13449BR.drawableResId}, m24906m = "onPostFling-RZ2iAVY", m24907v = 1)
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public long f60584a;

        /* JADX INFO: renamed from: b */
        public long f60585b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f60586c;

        /* JADX INFO: renamed from: e */
        public int f60588e;

        public a(AbstractC18775c abstractC18775c) {
            super(abstractC18775c);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f60586c = obj;
            this.f60588e |= Integer.MIN_VALUE;
            return C18867g.this.mo6357z(0L, 0L, this);
        }
    }

    /* JADX INFO: renamed from: h1.g$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.ui.input.nestedscroll.NestedScrollNode", m24904f = "NestedScrollNode.kt", m24905l = {106, 107}, m24906m = "onPreFling-QWom1Mo", m24907v = 1)
    public static final class b extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public long f60589a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f60590b;

        /* JADX INFO: renamed from: d */
        public int f60592d;

        public b(AbstractC18775c abstractC18775c) {
            super(abstractC18775c);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f60590b = obj;
            this.f60592d |= Integer.MIN_VALUE;
            return C18867g.this.mo25098F1(0L, this);
        }
    }

    public C18867g(InterfaceC18861a interfaceC18861a, C18862b c18862b) {
        this.f60580L = interfaceC18861a;
        this.f60581M = c18862b == null ? new C18862b() : c18862b;
        this.f60583T = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0110  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00f5, code lost:
    
        if (r3 == r5) goto L76;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v7 */
    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: F1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo25098F1(long j10, Continuation<? super C4305s> continuation) {
        b bVar;
        C18867g c18867g;
        long j11;
        InterfaceC20971L0 interfaceC20971L0;
        C20991b0 c20991b0;
        long j12;
        long j13 = j10;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f60592d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f60592d = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b((AbstractC18775c) continuation);
            }
        } else {
            bVar = new b((AbstractC18775c) continuation);
        }
        Object objMo25098F1 = bVar.f60590b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = bVar.f60592d;
        if (i11 != 0) {
            if (i11 == 1) {
                j13 = bVar.f60589a;
                C8541r.m11034b(objMo25098F1);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j12 = bVar.f60589a;
                C8541r.m11034b(objMo25098F1);
            }
            return new C4305s(C4305s.m6529e(j12, ((C4305s) objMo25098F1).f14596a));
        }
        C8541r.m11034b(objMo25098F1);
        boolean z10 = this.f14548H;
        if (z10 && z10) {
            if (!this.f14549a.f14548H) {
                C20115a.m26657b("visitAncestors called on an unattached node");
            }
            InterfaceC4280i.c cVar = this.f14549a.f14553e;
            C20956E c20956eM27770g = C21008k.m27770g(this);
            loop0: while (true) {
                if (c20956eM27770g == null) {
                    interfaceC20971L0 = null;
                    break;
                }
                if ((c20956eM27770g.f68163i0.f68354f.f14552d & 262144) != 0) {
                    while (cVar != null) {
                        if ((cVar.f14551c & 262144) != 0) {
                            ?? M27765b = cVar;
                            ?? c0212c = 0;
                            while (M27765b != 0) {
                                if (M27765b instanceof InterfaceC20971L0) {
                                    InterfaceC20971L0 interfaceC20971L1 = (InterfaceC20971L0) M27765b;
                                    if (C19981l.m26521c(mo4831x(), interfaceC20971L1.mo4831x()) && C18867g.class == interfaceC20971L1.getClass()) {
                                        interfaceC20971L0 = interfaceC20971L1;
                                        break loop0;
                                    }
                                } else if ((M27765b.f14551c & 262144) != 0 && (M27765b instanceof AbstractC21012m)) {
                                    InterfaceC4280i.c cVar2 = ((AbstractC21012m) M27765b).f68456M;
                                    int i12 = 0;
                                    M27765b = M27765b;
                                    c0212c = c0212c;
                                    while (cVar2 != null) {
                                        if ((cVar2.f14551c & 262144) != 0) {
                                            i12++;
                                            c0212c = c0212c;
                                            if (i12 == 1) {
                                                M27765b = cVar2;
                                            } else {
                                                if (c0212c == 0) {
                                                    c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (M27765b != 0) {
                                                    c0212c.m403e(M27765b);
                                                    M27765b = 0;
                                                }
                                                c0212c.m403e(cVar2);
                                            }
                                        }
                                        cVar2 = cVar2.f14554f;
                                        M27765b = M27765b;
                                        c0212c = c0212c;
                                    }
                                    if (i12 == 1) {
                                    }
                                }
                                M27765b = C21008k.m27765b(c0212c);
                            }
                        }
                        cVar = cVar.f14553e;
                    }
                }
                c20956eM27770g = c20956eM27770g.m27563H();
                cVar = (c20956eM27770g == null || (c20991b0 = c20956eM27770g.f68163i0) == null) ? null : c20991b0.f68353e;
            }
            c18867g = (C18867g) interfaceC20971L0;
        } else {
            c18867g = null;
        }
        if (c18867g != null) {
            bVar.f60589a = j13;
            bVar.f60592d = 1;
            objMo25098F1 = c18867g.mo25098F1(j13, bVar);
        } else {
            j11 = 0;
            InterfaceC18861a interfaceC18861a = this.f60580L;
            long jM6528d = C4305s.m6528d(j13, j11);
            bVar.f60589a = j11;
            bVar.f60592d = 2;
            objMo25098F1 = interfaceC18861a.mo25098F1(jM6528d, bVar);
            if (objMo25098F1 != enumC18475a) {
                j12 = j11;
                return new C4305s(C4305s.m6529e(j12, ((C4305s) objMo25098F1).f14596a));
            }
        }
        return enumC18475a;
        j11 = ((C4305s) objMo25098F1).f14596a;
        InterfaceC18861a interfaceC18861a2 = this.f60580L;
        long jM6528d2 = C4305s.m6528d(j13, j11);
        bVar.f60589a = j11;
        bVar.f60592d = 2;
        objMo25098F1 = interfaceC18861a2.mo25098F1(jM6528d2, bVar);
        if (objMo25098F1 != enumC18475a) {
            j12 = j11;
            return new C4305s(C4305s.m6529e(j12, ((C4305s) objMo25098F1).f14596a));
        }
        return enumC18475a;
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
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: V */
    public final long mo9995V(int i10, long j10) {
        C20991b0 c20991b0;
        boolean z10 = this.f14548H;
        C18867g c18867g = null;
        InterfaceC20971L0 interfaceC20971L0 = null;
        c18867g = null;
        if (z10 && z10) {
            if (!this.f14549a.f14548H) {
                C20115a.m26657b("visitAncestors called on an unattached node");
            }
            InterfaceC4280i.c cVar = this.f14549a.f14553e;
            C20956E c20956eM27770g = C21008k.m27770g(this);
            loop0: while (c20956eM27770g != null) {
                if ((c20956eM27770g.f68163i0.f68354f.f14552d & 262144) != 0) {
                    while (cVar != null) {
                        if ((cVar.f14551c & 262144) != 0) {
                            ?? M27765b = cVar;
                            ?? c0212c = 0;
                            while (M27765b != 0) {
                                if (M27765b instanceof InterfaceC20971L0) {
                                    InterfaceC20971L0 interfaceC20971L1 = (InterfaceC20971L0) M27765b;
                                    if (C19981l.m26521c(mo4831x(), interfaceC20971L1.mo4831x()) && C18867g.class == interfaceC20971L1.getClass()) {
                                        interfaceC20971L0 = interfaceC20971L1;
                                        break loop0;
                                    }
                                } else if ((M27765b.f14551c & 262144) != 0 && (M27765b instanceof AbstractC21012m)) {
                                    InterfaceC4280i.c cVar2 = ((AbstractC21012m) M27765b).f68456M;
                                    int i11 = 0;
                                    M27765b = M27765b;
                                    c0212c = c0212c;
                                    while (cVar2 != null) {
                                        if ((cVar2.f14551c & 262144) != 0) {
                                            i11++;
                                            c0212c = c0212c;
                                            if (i11 == 1) {
                                                M27765b = cVar2;
                                            } else {
                                                if (c0212c == 0) {
                                                    c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (M27765b != 0) {
                                                    c0212c.m403e(M27765b);
                                                    M27765b = 0;
                                                }
                                                c0212c.m403e(cVar2);
                                            }
                                        }
                                        cVar2 = cVar2.f14554f;
                                        M27765b = M27765b;
                                        c0212c = c0212c;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                M27765b = C21008k.m27765b(c0212c);
                            }
                        }
                        cVar = cVar.f14553e;
                    }
                }
                c20956eM27770g = c20956eM27770g.m27563H();
                cVar = (c20956eM27770g == null || (c20991b0 = c20956eM27770g.f68163i0) == null) ? null : c20991b0.f68353e;
            }
            c18867g = (C18867g) interfaceC20971L0;
        }
        long jMo9995V = c18867g != null ? c18867g.mo9995V(i10, j10) : 0L;
        return C6543c.m8816f(jMo9995V, this.f60580L.mo9995V(i10, C6543c.m8815e(j10, jMo9995V)));
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: j2 */
    public final void mo2987j2() {
        C18862b c18862b = this.f60581M;
        c18862b.f60567a = this;
        c18862b.f60568b = null;
        this.f60582Q = null;
        c18862b.f60569c = new C4939r(this, 1);
        this.f60581M.f60570d = m6437f2();
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: k2 */
    public final void mo4791k2() {
        C19964F c19964f = new C19964F();
        C5033b.m7334j(this, new C18868h(c19964f));
        C18867g c18867g = (C18867g) ((InterfaceC20971L0) c19964f.f64587a);
        this.f60582Q = c18867g;
        C18862b c18862b = this.f60581M;
        c18862b.f60568b = c18867g;
        if (c18862b.f60567a == this) {
            c18862b.f60567a = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX INFO: renamed from: r2 */
    public final InterfaceC4052G m25103r2() {
        C18867g c18867g;
        InterfaceC20971L0 interfaceC20971L0;
        C20991b0 c20991b0;
        if (this.f14548H) {
            if (!this.f14549a.f14548H) {
                C20115a.m26657b("visitAncestors called on an unattached node");
            }
            InterfaceC4280i.c cVar = this.f14549a.f14553e;
            C20956E c20956eM27770g = C21008k.m27770g(this);
            loop0: while (true) {
                if (c20956eM27770g == null) {
                    interfaceC20971L0 = null;
                    break;
                }
                if ((c20956eM27770g.f68163i0.f68354f.f14552d & 262144) != 0) {
                    while (cVar != null) {
                        if ((cVar.f14551c & 262144) != 0) {
                            ?? M27765b = cVar;
                            ?? c0212c = 0;
                            while (M27765b != 0) {
                                if (M27765b instanceof InterfaceC20971L0) {
                                    interfaceC20971L0 = (InterfaceC20971L0) M27765b;
                                    if (C19981l.m26521c(mo4831x(), interfaceC20971L0.mo4831x()) && C18867g.class == interfaceC20971L0.getClass()) {
                                        break loop0;
                                    }
                                } else if ((M27765b.f14551c & 262144) != 0 && (M27765b instanceof AbstractC21012m)) {
                                    InterfaceC4280i.c cVar2 = ((AbstractC21012m) M27765b).f68456M;
                                    int i10 = 0;
                                    M27765b = M27765b;
                                    c0212c = c0212c;
                                    while (cVar2 != null) {
                                        if ((cVar2.f14551c & 262144) != 0) {
                                            i10++;
                                            c0212c = c0212c;
                                            if (i10 == 1) {
                                                M27765b = cVar2;
                                            } else {
                                                if (c0212c == 0) {
                                                    c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (M27765b != 0) {
                                                    c0212c.m403e(M27765b);
                                                    M27765b = 0;
                                                }
                                                c0212c.m403e(cVar2);
                                            }
                                        }
                                        cVar2 = cVar2.f14554f;
                                        M27765b = M27765b;
                                        c0212c = c0212c;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                M27765b = C21008k.m27765b(c0212c);
                            }
                        }
                        cVar = cVar.f14553e;
                    }
                }
                c20956eM27770g = c20956eM27770g.m27563H();
                cVar = (c20956eM27770g == null || (c20991b0 = c20956eM27770g.f68163i0) == null) ? null : c20991b0.f68353e;
            }
            c18867g = (C18867g) interfaceC20971L0;
        } else {
            c18867g = null;
        }
        InterfaceC4052G interfaceC4052GM25103r2 = c18867g != null ? c18867g.m25103r2() : null;
        if (interfaceC4052GM25103r2 != null && C4054H.m6148g(interfaceC4052GM25103r2)) {
            return interfaceC4052GM25103r2;
        }
        InterfaceC4052G interfaceC4052G = this.f60581M.f60570d;
        if (interfaceC4052G != null) {
            return interfaceC4052G;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [h1.g] */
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
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: w0 */
    public final long mo6356w0(int i10, long j10, long j11) {
        C20991b0 c20991b0;
        long jMo6356w0 = this.f60580L.mo6356w0(i10, j10, j11);
        boolean z10 = this.f14548H;
        InterfaceC20971L0 interfaceC20971L0 = null;
        if (z10 && z10) {
            if (!this.f14549a.f14548H) {
                C20115a.m26657b("visitAncestors called on an unattached node");
            }
            InterfaceC4280i.c cVar = this.f14549a.f14553e;
            C20956E c20956eM27770g = C21008k.m27770g(this);
            loop0: while (c20956eM27770g != null) {
                if ((c20956eM27770g.f68163i0.f68354f.f14552d & 262144) != 0) {
                    while (cVar != null) {
                        if ((cVar.f14551c & 262144) != 0) {
                            ?? M27765b = cVar;
                            ?? c0212c = 0;
                            while (M27765b != 0) {
                                if (M27765b instanceof InterfaceC20971L0) {
                                    InterfaceC20971L0 interfaceC20971L1 = (InterfaceC20971L0) M27765b;
                                    if (C19981l.m26521c(mo4831x(), interfaceC20971L1.mo4831x()) && C18867g.class == interfaceC20971L1.getClass()) {
                                        interfaceC20971L0 = interfaceC20971L1;
                                        break loop0;
                                    }
                                } else if ((M27765b.f14551c & 262144) != 0 && (M27765b instanceof AbstractC21012m)) {
                                    InterfaceC4280i.c cVar2 = ((AbstractC21012m) M27765b).f68456M;
                                    int i11 = 0;
                                    M27765b = M27765b;
                                    c0212c = c0212c;
                                    while (cVar2 != null) {
                                        if ((cVar2.f14551c & 262144) != 0) {
                                            i11++;
                                            c0212c = c0212c;
                                            if (i11 == 1) {
                                                M27765b = cVar2;
                                            } else {
                                                if (c0212c == 0) {
                                                    c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (M27765b != 0) {
                                                    c0212c.m403e(M27765b);
                                                    M27765b = 0;
                                                }
                                                c0212c.m403e(cVar2);
                                            }
                                        }
                                        cVar2 = cVar2.f14554f;
                                        M27765b = M27765b;
                                        c0212c = c0212c;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                M27765b = C21008k.m27765b(c0212c);
                            }
                        }
                        cVar = cVar.f14553e;
                    }
                }
                c20956eM27770g = c20956eM27770g.m27563H();
                cVar = (c20956eM27770g == null || (c20991b0 = c20956eM27770g.f68163i0) == null) ? null : c20991b0.f68353e;
            }
            interfaceC20971L0 = (C18867g) interfaceC20971L0;
        }
        ?? r10 = interfaceC20971L0;
        return C6543c.m8816f(jMo6356w0, r10 != 0 ? r10.mo6356w0(i10, C6543c.m8816f(j10, jMo6356w0), C6543c.m8815e(j11, jMo6356w0)) : 0L);
    }

    @Override // p786o1.InterfaceC20971L0
    /* JADX INFO: renamed from: x */
    public final Object mo4831x() {
        return this.f60583T;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r7v12 */
    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: z */
    public final Object mo6357z(long j10, long j11, Continuation<? super C4305s> continuation) {
        a aVar;
        long j12;
        long j13;
        long j14;
        C18867g c18867g;
        long j15;
        long j16;
        InterfaceC20971L0 interfaceC20971L0;
        C20991b0 c20991b0;
        int i10;
        ?? r16;
        ?? M27765b;
        int i11;
        C20956E c20956e;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i12 = aVar.f60588e;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                aVar.f60588e = i12 - Integer.MIN_VALUE;
            } else {
                aVar = new a((AbstractC18775c) continuation);
            }
        } else {
            aVar = new a((AbstractC18775c) continuation);
        }
        a aVar2 = aVar;
        Object objMo6357z = aVar2.f60586c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i13 = aVar2.f60588e;
        int i14 = 1;
        if (i13 == 0) {
            C8541r.m11034b(objMo6357z);
            InterfaceC18861a interfaceC18861a = this.f60580L;
            aVar2.f60584a = j10;
            aVar2.f60585b = j11;
            aVar2.f60588e = 1;
            objMo6357z = interfaceC18861a.mo6357z(j10, j11, aVar2);
            if (objMo6357z != enumC18475a) {
                j12 = j10;
                j13 = j11;
            }
            return enumC18475a;
        }
        if (i13 == 1) {
            j13 = aVar2.f60585b;
            j12 = aVar2.f60584a;
            C8541r.m11034b(objMo6357z);
        } else {
            if (i13 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j16 = aVar2.f60584a;
            C8541r.m11034b(objMo6357z);
        }
        j15 = ((C4305s) objMo6357z).f14596a;
        j14 = j16;
        return new C4305s(C4305s.m6529e(j14, j15));
        j14 = ((C4305s) objMo6357z).f14596a;
        boolean z10 = this.f14548H;
        if (!z10) {
            c18867g = this.f60582Q;
        } else if (z10 && z10) {
            if (!this.f14549a.f14548H) {
                C20115a.m26657b("visitAncestors called on an unattached node");
            }
            InterfaceC4280i.c cVar = this.f14549a.f14553e;
            C20956E c20956eM27770g = C21008k.m27770g(this);
            loop0: while (true) {
                if (c20956eM27770g == null) {
                    interfaceC20971L0 = null;
                    break;
                }
                int i15 = 262144;
                if ((c20956eM27770g.f68163i0.f68354f.f14552d & 262144) != 0) {
                    while (cVar != null) {
                        if ((cVar.f14551c & i15) != 0) {
                            ?? r14 = cVar;
                            ?? r17 = 0;
                            while (r14 != 0) {
                                if (r14 instanceof InterfaceC20971L0) {
                                    InterfaceC20971L0 interfaceC20971L1 = (InterfaceC20971L0) r14;
                                    i10 = i15;
                                    if (C19981l.m26521c(mo4831x(), interfaceC20971L1.mo4831x()) && C18867g.class == interfaceC20971L1.getClass()) {
                                        interfaceC20971L0 = interfaceC20971L1;
                                        break loop0;
                                    }
                                } else {
                                    i10 = i15;
                                    if ((r14.f14551c & i10) != 0 && (r14 instanceof AbstractC21012m)) {
                                        InterfaceC4280i.c cVar2 = ((AbstractC21012m) r14).f68456M;
                                        int i16 = 0;
                                        M27765b = r14;
                                        r16 = r17;
                                        while (cVar2 != null) {
                                            M27765b = M27765b;
                                            if ((cVar2.f14551c & i10) == 0) {
                                                c20956eM27770g = c20956eM27770g;
                                            } else {
                                                i16++;
                                                if (i16 == i14) {
                                                    M27765b = cVar2;
                                                    c20956eM27770g = c20956eM27770g;
                                                } else {
                                                    ?? c0212c = r16 == 0 ? new C0212c(0, new InterfaceC4280i.c[16]) : r16;
                                                    if (M27765b != 0) {
                                                        c0212c.m403e(M27765b);
                                                        M27765b = 0;
                                                    }
                                                    c0212c.m403e(cVar2);
                                                    r16 = c0212c;
                                                }
                                            }
                                            cVar2 = cVar2.f14554f;
                                            c20956eM27770g = c20956eM27770g;
                                            i14 = 1;
                                            M27765b = M27765b;
                                            r16 = r16;
                                        }
                                        i11 = i14;
                                        c20956e = c20956eM27770g;
                                        r16 = r16;
                                        if (i16 == i11) {
                                        }
                                        i15 = i10;
                                        c20956eM27770g = c20956e;
                                        i14 = i11;
                                        r14 = M27765b;
                                        r17 = r16;
                                    }
                                    M27765b = C21008k.m27765b(r16);
                                    i15 = i10;
                                    c20956eM27770g = c20956e;
                                    i14 = i11;
                                    r14 = M27765b;
                                    r17 = r16;
                                }
                                i11 = i14;
                                c20956e = c20956eM27770g;
                                r16 = r17;
                                M27765b = C21008k.m27765b(r16);
                                i15 = i10;
                                c20956eM27770g = c20956e;
                                i14 = i11;
                                r14 = M27765b;
                                r17 = r16;
                            }
                        }
                        cVar = cVar.f14553e;
                        i15 = i15;
                        c20956eM27770g = c20956eM27770g;
                        i14 = i14;
                    }
                }
                int i17 = i14;
                c20956eM27770g = c20956eM27770g.m27563H();
                cVar = (c20956eM27770g == null || (c20991b0 = c20956eM27770g.f68163i0) == null) ? null : c20991b0.f68353e;
                i14 = i17;
            }
            c18867g = (C18867g) interfaceC20971L0;
        } else {
            c18867g = null;
        }
        if (c18867g != null) {
            long jM6529e = C4305s.m6529e(j12, j14);
            long jM6528d = C4305s.m6528d(j13, j14);
            aVar2.f60584a = j14;
            aVar2.f60588e = 2;
            objMo6357z = c18867g.mo6357z(jM6529e, jM6528d, aVar2);
            if (objMo6357z != enumC18475a) {
                j16 = j14;
                j15 = ((C4305s) objMo6357z).f14596a;
                j14 = j16;
            }
            return enumC18475a;
        }
        j15 = 0;
        return new C4305s(C4305s.m6529e(j14, j15));
    }
}
