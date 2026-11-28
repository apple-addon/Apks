package R1;

import J3.C1336f;
import Nj.K;
import T0.J;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.C;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p291o1.M0;
import p291o1.q0;
import p312p1.C5675o0;
import p506z0.AbstractC7007x;
import p506z0.C6994q;
import p506z0.G;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f16370a = h.f16388a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<Context, T> f16371a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ O0.i f16372b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<T, Unit> f16373c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f16374d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f16375e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(p308oi.l<? super Context, ? extends T> lVar, O0.i iVar, p308oi.l<? super T, Unit> lVar2, int i10, int i11) {
            super(2);
            this.f16371a = lVar;
            this.f16372b = iVar;
            this.f16373c = lVar2;
            this.f16374d = i10;
            this.f16375e = i11;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            num.intValue();
            int iM = com.apple.android.music.library3.librarypin.o.m(this.f16374d | 1);
            p308oi.l<Context, T> lVar = this.f16371a;
            e.b(lVar, this.f16372b, this.f16373c, interfaceC6988n, iM, this.f16375e);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends kotlin.jvm.internal.n implements p308oi.p<E, p308oi.l<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f16376a = new b(2);

        @Override // p308oi.p
        public final Unit invoke(E e10, Object obj) {
            e.c(e10).setResetBlock((p308oi.l) obj);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends kotlin.jvm.internal.n implements p308oi.p<E, p308oi.l<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f16377a = new c(2);

        @Override // p308oi.p
        public final Unit invoke(E e10, Object obj) {
            e.c(e10).setUpdateBlock((p308oi.l) obj);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> extends kotlin.jvm.internal.n implements p308oi.p<E, p308oi.l<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f16378a = new d(2);

        @Override // p308oi.p
        public final Unit invoke(E e10, Object obj) {
            e.c(e10).setReleaseBlock((p308oi.l) obj);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: R1.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0183e<T> extends kotlin.jvm.internal.n implements p308oi.p<E, p308oi.l<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0183e f16379a = new C0183e(2);

        @Override // p308oi.p
        public final Unit invoke(E e10, Object obj) {
            e.c(e10).setUpdateBlock((p308oi.l) obj);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f<T> extends kotlin.jvm.internal.n implements p308oi.p<E, p308oi.l<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f16380a = new f(2);

        @Override // p308oi.p
        public final Unit invoke(E e10, Object obj) {
            e.c(e10).setReleaseBlock((p308oi.l) obj);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<Context, T> f16381a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ O0.i f16382b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<T, Unit> f16383c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<T, Unit> f16384d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<T, Unit> f16385e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f16386f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ int f16387g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(p308oi.l<? super Context, ? extends T> lVar, O0.i iVar, p308oi.l<? super T, Unit> lVar2, p308oi.l<? super T, Unit> lVar3, p308oi.l<? super T, Unit> lVar4, int i10, int i11) {
            super(2);
            this.f16381a = lVar;
            this.f16382b = iVar;
            this.f16383c = lVar2;
            this.f16384d = lVar3;
            this.f16385e = lVar4;
            this.f16386f = i10;
            this.f16387g = i11;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            num.intValue();
            int iM = com.apple.android.music.library3.librarypin.o.m(this.f16386f | 1);
            p308oi.l<T, Unit> lVar = this.f16383c;
            e.a(this.f16381a, this.f16382b, lVar, this.f16384d, this.f16385e, interfaceC6988n, iM, this.f16387g);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.l<View, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f16388a = new h(1);

        @Override // p308oi.l
        public final /* bridge */ /* synthetic */ Unit invoke(View view) {
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f16389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<Context, T> f16390b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AbstractC7007x f16391c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ L0.n f16392d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f16393e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ View f16394f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(Context context, p308oi.l<? super Context, ? extends T> lVar, AbstractC7007x abstractC7007x, L0.n nVar, int i10, View view) {
            super(0);
            this.f16389a = context;
            this.f16390b = lVar;
            this.f16391c = abstractC7007x;
            this.f16392d = nVar;
            this.f16393e = i10;
            this.f16394f = view;
        }

        @Override // p308oi.a
        public final E invoke() {
            KeyEvent.Callback callback = this.f16394f;
            kotlin.jvm.internal.l.e(callback, "null cannot be cast to non-null type androidx.compose.ui.node.Owner");
            q0 q0Var = (q0) callback;
            return new s(this.f16389a, this.f16390b, this.f16391c, this.f16392d, this.f16393e, q0Var).getLayoutNode();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.p<E, O0.i, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f16395a = new j(2);

        @Override // p308oi.p
        public final Unit invoke(E e10, O0.i iVar) {
            e.c(e10).setModifier(iVar);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.p<E, O1.c, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f16396a = new k(2);

        @Override // p308oi.p
        public final Unit invoke(E e10, O1.c cVar) {
            e.c(e10).setDensity(cVar);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.p<E, C, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f16397a = new l(2);

        @Override // p308oi.p
        public final Unit invoke(E e10, C c10) {
            e.c(e10).setLifecycleOwner(c10);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.p<E, p218k5.e, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m f16398a = new m(2);

        @Override // p308oi.p
        public final Unit invoke(E e10, p218k5.e eVar) {
            e.c(e10).setSavedStateRegistryOwner(eVar);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.p<E, O1.n, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final n f16399a = new n(2);

        /* JADX INFO: compiled from: MusicApp */
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f16400a;

            static {
                int[] iArr = new int[O1.n.values().length];
                try {
                    iArr[O1.n.Ltr.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[O1.n.Rtl.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f16400a = iArr;
            }
        }

        @Override // p308oi.p
        public final Unit invoke(E e10, O1.n nVar) {
            s sVarC = e.c(e10);
            int i10 = a.f16400a[nVar.ordinal()];
            int i11 = 1;
            if (i10 == 1) {
                i11 = 0;
            } else if (i10 != 2) {
                throw new p020ai.n();
            }
            sVarC.setLayoutDirection(i11);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0053  */
    /* JADX WARN: Code duplicated, block: B:34:0x0057  */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:41:0x0069  */
    /* JADX WARN: Code duplicated, block: B:43:0x006e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0072  */
    /* JADX WARN: Code duplicated, block: B:47:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x0088  */
    /* JADX WARN: Code duplicated, block: B:56:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x0093  */
    /* JADX WARN: Code duplicated, block: B:60:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x009a  */
    /* JADX WARN: Code duplicated, block: B:64:0x009e  */
    /* JADX WARN: Code duplicated, block: B:67:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:71:0x0104  */
    /* JADX WARN: Code duplicated, block: B:73:0x010c  */
    /* JADX WARN: Code duplicated, block: B:75:0x012a  */
    /* JADX WARN: Code duplicated, block: B:77:0x012e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0145  */
    /* JADX WARN: Code duplicated, block: B:81:0x014c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0150  */
    /* JADX WARN: Code duplicated, block: B:85:0x016f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0173  */
    /* JADX WARN: Code duplicated, block: B:90:0x017f  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    public static final <T extends View> void a(p308oi.l<? super Context, ? extends T> lVar, O0.i iVar, p308oi.l<? super T, Unit> lVar2, p308oi.l<? super T, Unit> lVar3, p308oi.l<? super T, Unit> lVar4, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        int i12;
        p308oi.l<? super T, Unit> lVar5;
        int i13;
        p308oi.l<? super T, Unit> lVar6;
        int i14;
        int i15;
        p308oi.l<? super T, Unit> lVar7;
        int i16;
        boolean z10;
        p308oi.l<? super T, Unit> lVar8;
        p308oi.l<? super T, Unit> lVar9;
        p308oi.l<? super T, Unit> lVar10;
        S0 s0A0;
        p308oi.l<? super T, Unit> lVar11;
        p308oi.l<? super T, Unit> lVar12;
        int iHashCode;
        O0.i iVarC;
        O1.c cVar;
        O1.n nVar;
        J0 j0T;
        C c10;
        p218k5.e eVar;
        p310p.b bVar;
        p308oi.a<E> aVarD;
        p308oi.a<E> aVarD2;
        C6994q c6994qI = interfaceC6988n.i(-180024211);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(lVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(iVar) ? 32 : 16;
        }
        int i17 = i11 & 4;
        if (i17 == 0) {
            if ((i10 & BR.showDescription) == 0) {
                lVar5 = lVar2;
                i12 |= c6994qI.C(lVar5) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    lVar6 = lVar3;
                    if (c6994qI.C(lVar6)) {
                        i14 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i14 = 1024;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 16;
                if (i15 != 0) {
                    if ((i10 & 24576) == 0) {
                        lVar7 = lVar4;
                        if (c6994qI.C(lVar7)) {
                            i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i12 |= i16;
                    }
                    if ((i12 & 9363) != 9362) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c6994qI.s(i12 & 1, z10)) {
                        if (i17 != 0) {
                            lVar5 = null;
                        }
                        lVar11 = f16370a;
                        if (i13 != 0) {
                            lVar12 = lVar11;
                        } else {
                            lVar12 = lVar6;
                        }
                        if (i15 == 0) {
                            lVar11 = lVar7;
                        }
                        iHashCode = Long.hashCode(c6994qI.f86140T);
                        iVarC = O0.h.c(iVar.d1(R1.k.f16409a).d1(J.a.f20690a).d1(p.f16421a).d1(R1.m.f16416a), c6994qI);
                        cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
                        nVar = (O1.n) c6994qI.y(C5675o0.f67971n);
                        j0T = c6994qI.T();
                        c10 = (C) c6994qI.y(p333q3.c.f69365a);
                        eVar = (p218k5.e) c6994qI.y(l5.a.f63429a);
                        bVar = c6994qI.f86142a;
                        if (lVar5 != null) {
                            c6994qI.P(1313917368);
                            aVarD2 = d(lVar, c6994qI, i12 & 14);
                            if (bVar instanceof M0) {
                                K.g();
                                throw null;
                            }
                            c6994qI.G();
                            if (c6994qI.f86139S) {
                                c6994qI.H(aVarD2);
                            } else {
                                c6994qI.r();
                            }
                            e(c6994qI, iVarC, iHashCode, cVar, c10, eVar, nVar, j0T);
                            H1.c(lVar5, b.f16376a, c6994qI);
                            H1.c(lVar11, c.f16377a, c6994qI);
                            H1.c(lVar12, d.f16378a, c6994qI);
                            c6994qI.Y(true);
                            c6994qI.Y(false);
                        } else {
                            c6994qI.P(1314774735);
                            aVarD = d(lVar, c6994qI, i12 & 14);
                            if (bVar instanceof M0) {
                                K.g();
                                throw null;
                            }
                            c6994qI.l();
                            if (c6994qI.f86139S) {
                                c6994qI.H(aVarD);
                            } else {
                                c6994qI.r();
                            }
                            e(c6994qI, iVarC, iHashCode, cVar, c10, eVar, nVar, j0T);
                            H1.c(lVar11, C0183e.f16379a, c6994qI);
                            H1.c(lVar12, f.f16380a, c6994qI);
                            c6994qI.Y(true);
                            c6994qI.Y(false);
                        }
                        p308oi.l<? super T, Unit> lVar13 = lVar12;
                        lVar10 = lVar11;
                        lVar8 = lVar5;
                        lVar9 = lVar13;
                    } else {
                        c6994qI.I();
                        lVar8 = lVar5;
                        lVar9 = lVar6;
                        lVar10 = lVar7;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new g(lVar, iVar, lVar8, lVar9, lVar10, i10, i11);
                    }
                }
                i12 |= 24576;
                lVar7 = lVar4;
                if ((i12 & 9363) != 9362) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i12 & 1, z10)) {
                    if (i17 != 0) {
                        lVar5 = null;
                    }
                    lVar11 = f16370a;
                    if (i13 != 0) {
                        lVar12 = lVar11;
                    } else {
                        lVar12 = lVar6;
                    }
                    if (i15 == 0) {
                        lVar11 = lVar7;
                    }
                    iHashCode = Long.hashCode(c6994qI.f86140T);
                    iVarC = O0.h.c(iVar.d1(R1.k.f16409a).d1(J.a.f20690a).d1(p.f16421a).d1(R1.m.f16416a), c6994qI);
                    cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
                    nVar = (O1.n) c6994qI.y(C5675o0.f67971n);
                    j0T = c6994qI.T();
                    c10 = (C) c6994qI.y(p333q3.c.f69365a);
                    eVar = (p218k5.e) c6994qI.y(l5.a.f63429a);
                    bVar = c6994qI.f86142a;
                    if (lVar5 != null) {
                        c6994qI.P(1313917368);
                        aVarD2 = d(lVar, c6994qI, i12 & 14);
                        if (bVar instanceof M0) {
                            K.g();
                            throw null;
                        }
                        c6994qI.G();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVarD2);
                        } else {
                            c6994qI.r();
                        }
                        e(c6994qI, iVarC, iHashCode, cVar, c10, eVar, nVar, j0T);
                        H1.c(lVar5, b.f16376a, c6994qI);
                        H1.c(lVar11, c.f16377a, c6994qI);
                        H1.c(lVar12, d.f16378a, c6994qI);
                        c6994qI.Y(true);
                        c6994qI.Y(false);
                    } else {
                        c6994qI.P(1314774735);
                        aVarD = d(lVar, c6994qI, i12 & 14);
                        if (bVar instanceof M0) {
                            K.g();
                            throw null;
                        }
                        c6994qI.l();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVarD);
                        } else {
                            c6994qI.r();
                        }
                        e(c6994qI, iVarC, iHashCode, cVar, c10, eVar, nVar, j0T);
                        H1.c(lVar11, C0183e.f16379a, c6994qI);
                        H1.c(lVar12, f.f16380a, c6994qI);
                        c6994qI.Y(true);
                        c6994qI.Y(false);
                    }
                    p308oi.l<? super T, Unit> lVar14 = lVar12;
                    lVar10 = lVar11;
                    lVar8 = lVar5;
                    lVar9 = lVar14;
                } else {
                    c6994qI.I();
                    lVar8 = lVar5;
                    lVar9 = lVar6;
                    lVar10 = lVar7;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new g(lVar, iVar, lVar8, lVar9, lVar10, i10, i11);
                }
            }
            i12 |= 3072;
            lVar6 = lVar3;
            i15 = i11 & 16;
            if (i15 != 0) {
                if ((i10 & 24576) == 0) {
                    lVar7 = lVar4;
                    if (c6994qI.C(lVar7)) {
                        i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i16;
                }
                if ((i12 & 9363) != 9362) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i12 & 1, z10)) {
                    if (i17 != 0) {
                        lVar5 = null;
                    }
                    lVar11 = f16370a;
                    if (i13 != 0) {
                        lVar12 = lVar11;
                    } else {
                        lVar12 = lVar6;
                    }
                    if (i15 == 0) {
                        lVar11 = lVar7;
                    }
                    iHashCode = Long.hashCode(c6994qI.f86140T);
                    iVarC = O0.h.c(iVar.d1(R1.k.f16409a).d1(J.a.f20690a).d1(p.f16421a).d1(R1.m.f16416a), c6994qI);
                    cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
                    nVar = (O1.n) c6994qI.y(C5675o0.f67971n);
                    j0T = c6994qI.T();
                    c10 = (C) c6994qI.y(p333q3.c.f69365a);
                    eVar = (p218k5.e) c6994qI.y(l5.a.f63429a);
                    bVar = c6994qI.f86142a;
                    if (lVar5 != null) {
                        c6994qI.P(1313917368);
                        aVarD2 = d(lVar, c6994qI, i12 & 14);
                        if (bVar instanceof M0) {
                            K.g();
                            throw null;
                        }
                        c6994qI.G();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVarD2);
                        } else {
                            c6994qI.r();
                        }
                        e(c6994qI, iVarC, iHashCode, cVar, c10, eVar, nVar, j0T);
                        H1.c(lVar5, b.f16376a, c6994qI);
                        H1.c(lVar11, c.f16377a, c6994qI);
                        H1.c(lVar12, d.f16378a, c6994qI);
                        c6994qI.Y(true);
                        c6994qI.Y(false);
                    } else {
                        c6994qI.P(1314774735);
                        aVarD = d(lVar, c6994qI, i12 & 14);
                        if (bVar instanceof M0) {
                            K.g();
                            throw null;
                        }
                        c6994qI.l();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVarD);
                        } else {
                            c6994qI.r();
                        }
                        e(c6994qI, iVarC, iHashCode, cVar, c10, eVar, nVar, j0T);
                        H1.c(lVar11, C0183e.f16379a, c6994qI);
                        H1.c(lVar12, f.f16380a, c6994qI);
                        c6994qI.Y(true);
                        c6994qI.Y(false);
                    }
                    p308oi.l<? super T, Unit> lVar15 = lVar12;
                    lVar10 = lVar11;
                    lVar8 = lVar5;
                    lVar9 = lVar15;
                } else {
                    c6994qI.I();
                    lVar8 = lVar5;
                    lVar9 = lVar6;
                    lVar10 = lVar7;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new g(lVar, iVar, lVar8, lVar9, lVar10, i10, i11);
                }
            }
            i12 |= 24576;
            lVar7 = lVar4;
            if ((i12 & 9363) != 9362) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i12 & 1, z10)) {
                if (i17 != 0) {
                    lVar5 = null;
                }
                lVar11 = f16370a;
                if (i13 != 0) {
                    lVar12 = lVar11;
                } else {
                    lVar12 = lVar6;
                }
                if (i15 == 0) {
                    lVar11 = lVar7;
                }
                iHashCode = Long.hashCode(c6994qI.f86140T);
                iVarC = O0.h.c(iVar.d1(R1.k.f16409a).d1(J.a.f20690a).d1(p.f16421a).d1(R1.m.f16416a), c6994qI);
                cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
                nVar = (O1.n) c6994qI.y(C5675o0.f67971n);
                j0T = c6994qI.T();
                c10 = (C) c6994qI.y(p333q3.c.f69365a);
                eVar = (p218k5.e) c6994qI.y(l5.a.f63429a);
                bVar = c6994qI.f86142a;
                if (lVar5 != null) {
                    c6994qI.P(1313917368);
                    aVarD2 = d(lVar, c6994qI, i12 & 14);
                    if (bVar instanceof M0) {
                        K.g();
                        throw null;
                    }
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVarD2);
                    } else {
                        c6994qI.r();
                    }
                    e(c6994qI, iVarC, iHashCode, cVar, c10, eVar, nVar, j0T);
                    H1.c(lVar5, b.f16376a, c6994qI);
                    H1.c(lVar11, c.f16377a, c6994qI);
                    H1.c(lVar12, d.f16378a, c6994qI);
                    c6994qI.Y(true);
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(1314774735);
                    aVarD = d(lVar, c6994qI, i12 & 14);
                    if (bVar instanceof M0) {
                        K.g();
                        throw null;
                    }
                    c6994qI.l();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVarD);
                    } else {
                        c6994qI.r();
                    }
                    e(c6994qI, iVarC, iHashCode, cVar, c10, eVar, nVar, j0T);
                    H1.c(lVar11, C0183e.f16379a, c6994qI);
                    H1.c(lVar12, f.f16380a, c6994qI);
                    c6994qI.Y(true);
                    c6994qI.Y(false);
                }
                p308oi.l<? super T, Unit> lVar16 = lVar12;
                lVar10 = lVar11;
                lVar8 = lVar5;
                lVar9 = lVar16;
            } else {
                c6994qI.I();
                lVar8 = lVar5;
                lVar9 = lVar6;
                lVar10 = lVar7;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new g(lVar, iVar, lVar8, lVar9, lVar10, i10, i11);
            }
        }
        i12 |= BR.showDescription;
        lVar5 = lVar2;
        i13 = i11 & 8;
        if (i13 != 0) {
            if ((i10 & 3072) == 0) {
                lVar6 = lVar3;
                if (c6994qI.C(lVar6)) {
                    i14 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i14 = 1024;
                }
                i12 |= i14;
            }
            i15 = i11 & 16;
            if (i15 != 0) {
                if ((i10 & 24576) == 0) {
                    lVar7 = lVar4;
                    if (c6994qI.C(lVar7)) {
                        i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i16;
                }
                if ((i12 & 9363) != 9362) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i12 & 1, z10)) {
                    if (i17 != 0) {
                        lVar5 = null;
                    }
                    lVar11 = f16370a;
                    if (i13 != 0) {
                        lVar12 = lVar11;
                    } else {
                        lVar12 = lVar6;
                    }
                    if (i15 == 0) {
                        lVar11 = lVar7;
                    }
                    iHashCode = Long.hashCode(c6994qI.f86140T);
                    iVarC = O0.h.c(iVar.d1(R1.k.f16409a).d1(J.a.f20690a).d1(p.f16421a).d1(R1.m.f16416a), c6994qI);
                    cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
                    nVar = (O1.n) c6994qI.y(C5675o0.f67971n);
                    j0T = c6994qI.T();
                    c10 = (C) c6994qI.y(p333q3.c.f69365a);
                    eVar = (p218k5.e) c6994qI.y(l5.a.f63429a);
                    bVar = c6994qI.f86142a;
                    if (lVar5 != null) {
                        c6994qI.P(1313917368);
                        aVarD2 = d(lVar, c6994qI, i12 & 14);
                        if (bVar instanceof M0) {
                            K.g();
                            throw null;
                        }
                        c6994qI.G();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVarD2);
                        } else {
                            c6994qI.r();
                        }
                        e(c6994qI, iVarC, iHashCode, cVar, c10, eVar, nVar, j0T);
                        H1.c(lVar5, b.f16376a, c6994qI);
                        H1.c(lVar11, c.f16377a, c6994qI);
                        H1.c(lVar12, d.f16378a, c6994qI);
                        c6994qI.Y(true);
                        c6994qI.Y(false);
                    } else {
                        c6994qI.P(1314774735);
                        aVarD = d(lVar, c6994qI, i12 & 14);
                        if (bVar instanceof M0) {
                            K.g();
                            throw null;
                        }
                        c6994qI.l();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVarD);
                        } else {
                            c6994qI.r();
                        }
                        e(c6994qI, iVarC, iHashCode, cVar, c10, eVar, nVar, j0T);
                        H1.c(lVar11, C0183e.f16379a, c6994qI);
                        H1.c(lVar12, f.f16380a, c6994qI);
                        c6994qI.Y(true);
                        c6994qI.Y(false);
                    }
                    p308oi.l<? super T, Unit> lVar17 = lVar12;
                    lVar10 = lVar11;
                    lVar8 = lVar5;
                    lVar9 = lVar17;
                } else {
                    c6994qI.I();
                    lVar8 = lVar5;
                    lVar9 = lVar6;
                    lVar10 = lVar7;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new g(lVar, iVar, lVar8, lVar9, lVar10, i10, i11);
                }
            }
            i12 |= 24576;
            lVar7 = lVar4;
            if ((i12 & 9363) != 9362) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i12 & 1, z10)) {
                if (i17 != 0) {
                    lVar5 = null;
                }
                lVar11 = f16370a;
                if (i13 != 0) {
                    lVar12 = lVar11;
                } else {
                    lVar12 = lVar6;
                }
                if (i15 == 0) {
                    lVar11 = lVar7;
                }
                iHashCode = Long.hashCode(c6994qI.f86140T);
                iVarC = O0.h.c(iVar.d1(R1.k.f16409a).d1(J.a.f20690a).d1(p.f16421a).d1(R1.m.f16416a), c6994qI);
                cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
                nVar = (O1.n) c6994qI.y(C5675o0.f67971n);
                j0T = c6994qI.T();
                c10 = (C) c6994qI.y(p333q3.c.f69365a);
                eVar = (p218k5.e) c6994qI.y(l5.a.f63429a);
                bVar = c6994qI.f86142a;
                if (lVar5 != null) {
                    c6994qI.P(1313917368);
                    aVarD2 = d(lVar, c6994qI, i12 & 14);
                    if (bVar instanceof M0) {
                        K.g();
                        throw null;
                    }
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVarD2);
                    } else {
                        c6994qI.r();
                    }
                    e(c6994qI, iVarC, iHashCode, cVar, c10, eVar, nVar, j0T);
                    H1.c(lVar5, b.f16376a, c6994qI);
                    H1.c(lVar11, c.f16377a, c6994qI);
                    H1.c(lVar12, d.f16378a, c6994qI);
                    c6994qI.Y(true);
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(1314774735);
                    aVarD = d(lVar, c6994qI, i12 & 14);
                    if (bVar instanceof M0) {
                        K.g();
                        throw null;
                    }
                    c6994qI.l();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVarD);
                    } else {
                        c6994qI.r();
                    }
                    e(c6994qI, iVarC, iHashCode, cVar, c10, eVar, nVar, j0T);
                    H1.c(lVar11, C0183e.f16379a, c6994qI);
                    H1.c(lVar12, f.f16380a, c6994qI);
                    c6994qI.Y(true);
                    c6994qI.Y(false);
                }
                p308oi.l<? super T, Unit> lVar18 = lVar12;
                lVar10 = lVar11;
                lVar8 = lVar5;
                lVar9 = lVar18;
            } else {
                c6994qI.I();
                lVar8 = lVar5;
                lVar9 = lVar6;
                lVar10 = lVar7;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new g(lVar, iVar, lVar8, lVar9, lVar10, i10, i11);
            }
        }
        i12 |= 3072;
        lVar6 = lVar3;
        i15 = i11 & 16;
        if (i15 != 0) {
            if ((i10 & 24576) == 0) {
                lVar7 = lVar4;
                if (c6994qI.C(lVar7)) {
                    i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i16;
            }
            if ((i12 & 9363) != 9362) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i12 & 1, z10)) {
                if (i17 != 0) {
                    lVar5 = null;
                }
                lVar11 = f16370a;
                if (i13 != 0) {
                    lVar12 = lVar11;
                } else {
                    lVar12 = lVar6;
                }
                if (i15 == 0) {
                    lVar11 = lVar7;
                }
                iHashCode = Long.hashCode(c6994qI.f86140T);
                iVarC = O0.h.c(iVar.d1(R1.k.f16409a).d1(J.a.f20690a).d1(p.f16421a).d1(R1.m.f16416a), c6994qI);
                cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
                nVar = (O1.n) c6994qI.y(C5675o0.f67971n);
                j0T = c6994qI.T();
                c10 = (C) c6994qI.y(p333q3.c.f69365a);
                eVar = (p218k5.e) c6994qI.y(l5.a.f63429a);
                bVar = c6994qI.f86142a;
                if (lVar5 != null) {
                    c6994qI.P(1313917368);
                    aVarD2 = d(lVar, c6994qI, i12 & 14);
                    if (bVar instanceof M0) {
                        K.g();
                        throw null;
                    }
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVarD2);
                    } else {
                        c6994qI.r();
                    }
                    e(c6994qI, iVarC, iHashCode, cVar, c10, eVar, nVar, j0T);
                    H1.c(lVar5, b.f16376a, c6994qI);
                    H1.c(lVar11, c.f16377a, c6994qI);
                    H1.c(lVar12, d.f16378a, c6994qI);
                    c6994qI.Y(true);
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(1314774735);
                    aVarD = d(lVar, c6994qI, i12 & 14);
                    if (bVar instanceof M0) {
                        K.g();
                        throw null;
                    }
                    c6994qI.l();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVarD);
                    } else {
                        c6994qI.r();
                    }
                    e(c6994qI, iVarC, iHashCode, cVar, c10, eVar, nVar, j0T);
                    H1.c(lVar11, C0183e.f16379a, c6994qI);
                    H1.c(lVar12, f.f16380a, c6994qI);
                    c6994qI.Y(true);
                    c6994qI.Y(false);
                }
                p308oi.l<? super T, Unit> lVar19 = lVar12;
                lVar10 = lVar11;
                lVar8 = lVar5;
                lVar9 = lVar19;
            } else {
                c6994qI.I();
                lVar8 = lVar5;
                lVar9 = lVar6;
                lVar10 = lVar7;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new g(lVar, iVar, lVar8, lVar9, lVar10, i10, i11);
            }
        }
        i12 |= 24576;
        lVar7 = lVar4;
        if ((i12 & 9363) != 9362) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c6994qI.s(i12 & 1, z10)) {
            if (i17 != 0) {
                lVar5 = null;
            }
            lVar11 = f16370a;
            if (i13 != 0) {
                lVar12 = lVar11;
            } else {
                lVar12 = lVar6;
            }
            if (i15 == 0) {
                lVar11 = lVar7;
            }
            iHashCode = Long.hashCode(c6994qI.f86140T);
            iVarC = O0.h.c(iVar.d1(R1.k.f16409a).d1(J.a.f20690a).d1(p.f16421a).d1(R1.m.f16416a), c6994qI);
            cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
            nVar = (O1.n) c6994qI.y(C5675o0.f67971n);
            j0T = c6994qI.T();
            c10 = (C) c6994qI.y(p333q3.c.f69365a);
            eVar = (p218k5.e) c6994qI.y(l5.a.f63429a);
            bVar = c6994qI.f86142a;
            if (lVar5 != null) {
                c6994qI.P(1313917368);
                aVarD2 = d(lVar, c6994qI, i12 & 14);
                if (bVar instanceof M0) {
                    K.g();
                    throw null;
                }
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVarD2);
                } else {
                    c6994qI.r();
                }
                e(c6994qI, iVarC, iHashCode, cVar, c10, eVar, nVar, j0T);
                H1.c(lVar5, b.f16376a, c6994qI);
                H1.c(lVar11, c.f16377a, c6994qI);
                H1.c(lVar12, d.f16378a, c6994qI);
                c6994qI.Y(true);
                c6994qI.Y(false);
            } else {
                c6994qI.P(1314774735);
                aVarD = d(lVar, c6994qI, i12 & 14);
                if (bVar instanceof M0) {
                    K.g();
                    throw null;
                }
                c6994qI.l();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVarD);
                } else {
                    c6994qI.r();
                }
                e(c6994qI, iVarC, iHashCode, cVar, c10, eVar, nVar, j0T);
                H1.c(lVar11, C0183e.f16379a, c6994qI);
                H1.c(lVar12, f.f16380a, c6994qI);
                c6994qI.Y(true);
                c6994qI.Y(false);
            }
            p308oi.l<? super T, Unit> lVar110 = lVar12;
            lVar10 = lVar11;
            lVar8 = lVar5;
            lVar9 = lVar110;
        } else {
            c6994qI.I();
            lVar8 = lVar5;
            lVar9 = lVar6;
            lVar10 = lVar7;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new g(lVar, iVar, lVar8, lVar9, lVar10, i10, i11);
        }
    }

    public static final <T extends View> void b(p308oi.l<? super Context, ? extends T> lVar, O0.i iVar, p308oi.l<? super T, Unit> lVar2, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        int i12;
        p308oi.l<? super Context, ? extends T> lVar3;
        p308oi.l<? super T, Unit> lVar4;
        O0.i iVar2;
        C6994q c6994qI = interfaceC6988n.i(-1783766393);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(lVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(iVar) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 != 0) {
            i12 |= BR.showDescription;
        } else if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(lVar2) ? 256 : 128;
        }
        if (c6994qI.s(i12 & 1, (i12 & BR.forceLyricsButtonEnabled) != 146)) {
            if (i13 != 0) {
                iVar = O0.i.a.f14365a;
            }
            O0.i iVar3 = iVar;
            h hVar = f16370a;
            p308oi.l<? super T, Unit> lVar5 = i14 != 0 ? hVar : lVar2;
            lVar3 = lVar;
            a(lVar3, iVar3, null, hVar, lVar5, c6994qI, (i12 & 14) | 3072 | (i12 & 112) | (57344 & (i12 << 6)), 4);
            iVar2 = iVar3;
            lVar4 = lVar5;
        } else {
            lVar3 = lVar;
            c6994qI.I();
            lVar4 = lVar2;
            iVar2 = iVar;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new a(lVar3, iVar2, lVar4, i10, i11);
        }
    }

    public static final s c(E e10) {
        s sVar = e10.f66469M;
        if (sVar != null) {
            return sVar;
        }
        throw C1336f.a("Required value was null.");
    }

    public static final <T extends View> p308oi.a<E> d(p308oi.l<? super Context, ? extends T> lVar, InterfaceC6988n interfaceC6988n, int i10) {
        int iHashCode = Long.hashCode(interfaceC6988n.m());
        Context context = (Context) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29972b);
        C6994q.b bVarL = interfaceC6988n.L();
        L0.n nVar = (L0.n) interfaceC6988n.y(L0.q.f11351a);
        View view = (View) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29976f);
        boolean zC = ((((i10 & 14) ^ 6) > 4 && interfaceC6988n.O(lVar)) || (i10 & 6) == 4) | interfaceC6988n.C(context) | interfaceC6988n.C(bVarL) | interfaceC6988n.C(nVar) | interfaceC6988n.e(iHashCode) | interfaceC6988n.C(view);
        Object objA = interfaceC6988n.A();
        if (zC || objA == InterfaceC6988n.a.f86081a) {
            Object iVar = new i(context, lVar, bVarL, nVar, iHashCode, view);
            interfaceC6988n.t(iVar);
            objA = iVar;
        }
        return (p308oi.a) objA;
    }

    public static final <T extends View> void e(InterfaceC6988n interfaceC6988n, O0.i iVar, int i10, O1.c cVar, C c10, p218k5.e eVar, O1.n nVar, G g10) {
        InterfaceC5563g.f66765I.getClass();
        H1.c(g10, InterfaceC5563g.a.f66770e, interfaceC6988n);
        H1.c(iVar, j.f16395a, interfaceC6988n);
        H1.c(cVar, k.f16396a, interfaceC6988n);
        H1.c(c10, l.f16397a, interfaceC6988n);
        H1.c(eVar, m.f16398a, interfaceC6988n);
        H1.c(nVar, n.f16399a, interfaceC6988n);
        H1.a(interfaceC6988n, Integer.valueOf(i10), InterfaceC5563g.a.f66772g);
    }
}
