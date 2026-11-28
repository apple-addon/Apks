package Y5;

import V0.C2559z;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.android.exoplayer2.C;
import java.util.List;
import kotlin.Unit;
import p042bi.y;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.InterfaceC5453k;
import p252m1.Z;
import p252m1.y0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: Y5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0287a extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f26687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f26688b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ O0.i f26689c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<Y5.b.AbstractC0289b, Y5.b.AbstractC0289b> f26690d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<Y5.b.AbstractC0289b, Unit> f26691e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ O0.c f26692f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ InterfaceC5453k f26693g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ float f26694h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ C2559z f26695j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ int f26696k;
        public final /* synthetic */ boolean l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ int f26697x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final /* synthetic */ int f26698y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0287a(g gVar, String str, O0.i iVar, p308oi.l<? super Y5.b.AbstractC0289b, ? extends Y5.b.AbstractC0289b> lVar, p308oi.l<? super Y5.b.AbstractC0289b, Unit> lVar2, O0.c cVar, InterfaceC5453k interfaceC5453k, float f10, C2559z c2559z, int i10, boolean z10, int i11, int i12) {
            super(2);
            this.f26687a = gVar;
            this.f26688b = str;
            this.f26689c = iVar;
            this.f26690d = lVar;
            this.f26691e = lVar2;
            this.f26692f = cVar;
            this.f26693g = interfaceC5453k;
            this.f26694h = f10;
            this.f26695j = c2559z;
            this.f26696k = i10;
            this.l = z10;
            this.f26697x = i11;
            this.f26698y = i12;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            num.intValue();
            int iM = com.apple.android.music.library3.librarypin.o.m(this.f26697x | 1);
            int iM2 = com.apple.android.music.library3.librarypin.o.m(this.f26698y);
            int i10 = this.f26696k;
            boolean z10 = this.l;
            a.a(this.f26687a, this.f26688b, this.f26689c, this.f26690d, this.f26691e, this.f26692f, this.f26693g, this.f26694h, this.f26695j, i10, z10, interfaceC6988n, iM, iM2);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<InterfaceC5563g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ E.a f26699a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(E.a aVar) {
            super(0);
            this.f26699a = aVar;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, o1.g] */
        @Override // p308oi.a
        public final InterfaceC5563g invoke() {
            return this.f26699a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC5434a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f26700a = new c();

        /* JADX INFO: renamed from: Y5.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0288a extends kotlin.jvm.internal.n implements p308oi.l<y0.a, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0288a f26701a = new C0288a(1);

            @Override // p308oi.l
            public final /* bridge */ /* synthetic */ Unit invoke(y0.a aVar) {
                return Unit.f62964a;
            }
        }

        @Override // p252m1.InterfaceC5434a0
        public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends Z> list, long j10) {
            return interfaceC5440d0.G0(O1.a.j(j10), O1.a.i(j10), y.f36259a, C0288a.f26701a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ O0.i f26702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y5.b f26703b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f26704c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ O0.c f26705d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ InterfaceC5453k f26706e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f26707f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ C2559z f26708g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ boolean f26709h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ int f26710j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(O0.i iVar, Y5.b bVar, String str, O0.c cVar, InterfaceC5453k interfaceC5453k, float f10, C2559z c2559z, boolean z10, int i10) {
            super(2);
            this.f26702a = iVar;
            this.f26703b = bVar;
            this.f26704c = str;
            this.f26705d = cVar;
            this.f26706e = interfaceC5453k;
            this.f26707f = f10;
            this.f26708g = c2559z;
            this.f26709h = z10;
            this.f26710j = i10;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            num.intValue();
            int iM = com.apple.android.music.library3.librarypin.o.m(this.f26710j | 1);
            C2559z c2559z = this.f26708g;
            boolean z10 = this.f26709h;
            a.c(this.f26702a, this.f26703b, this.f26704c, this.f26705d, this.f26706e, this.f26707f, c2559z, z10, interfaceC6988n, iM);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0208  */
    /* JADX WARN: Code duplicated, block: B:122:0x020f  */
    public static final void a(g gVar, String str, O0.i iVar, p308oi.l<? super Y5.b.AbstractC0289b, ? extends Y5.b.AbstractC0289b> lVar, p308oi.l<? super Y5.b.AbstractC0289b, Unit> lVar2, O0.c cVar, InterfaceC5453k interfaceC5453k, float f10, C2559z c2559z, int i10, boolean z10, InterfaceC6988n interfaceC6988n, int i11, int i12) {
        int i13;
        p308oi.l<? super Y5.b.AbstractC0289b, Unit> lVar3;
        O0.c cVar2;
        C2559z c2559z2;
        boolean z11;
        int i14;
        int i15;
        boolean z12;
        p198j6.h hVar;
        p178i6.g gVar2;
        p198j6.h hVar2;
        O0.i iVarD1;
        C6994q c6994qI = interfaceC6988n.i(-421592773);
        if ((i11 & 14) == 0) {
            i13 = (c6994qI.O(gVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 112) == 0) {
            i13 |= c6994qI.O(str) ? 32 : 16;
        }
        if ((i11 & 896) == 0) {
            i13 |= c6994qI.O(iVar) ? 256 : 128;
        }
        if ((i11 & 7168) == 0) {
            i13 |= c6994qI.C(lVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 57344) == 0) {
            lVar3 = lVar2;
            i13 |= c6994qI.C(lVar3) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        } else {
            lVar3 = lVar2;
        }
        if ((i11 & 458752) == 0) {
            cVar2 = cVar;
            i13 |= c6994qI.O(cVar2) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            cVar2 = cVar;
        }
        if ((i11 & 3670016) == 0) {
            i13 |= c6994qI.O(interfaceC5453k) ? 1048576 : 524288;
        }
        if ((i11 & 29360128) == 0) {
            i13 |= c6994qI.d(f10) ? 8388608 : 4194304;
        }
        if ((i11 & 234881024) == 0) {
            c2559z2 = c2559z;
            i13 |= c6994qI.O(c2559z2) ? 67108864 : 33554432;
        } else {
            c2559z2 = c2559z;
        }
        if ((i11 & 1879048192) == 0) {
            i13 |= c6994qI.e(i10) ? 536870912 : 268435456;
        }
        if ((i12 & 14) == 0) {
            z11 = z10;
            i14 = i12 | (c6994qI.c(z11) ? 4 : 2);
        } else {
            z11 = z10;
            i14 = i12;
        }
        if ((i13 & 1533916891) == 306783378 && (i14 & 11) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            p198j6.d dVar = w.f26788b;
            c6994qI.z(1677680258);
            Object obj = gVar.f26748a;
            boolean z13 = obj instanceof p178i6.g;
            if (z13) {
                gVar2 = (p178i6.g) obj;
                i15 = i13;
                if (gVar2.f59588D.f59575a != null) {
                    c6994qI.Y(false);
                }
                p178i6.g gVar3 = gVar2;
                int i16 = i15 >> 6;
                int i17 = i16 & 57344;
                Y5.b bVarA = f.a(gVar3, gVar.f26750c, lVar, lVar3, interfaceC5453k, i10, c6994qI);
                hVar2 = gVar3.w;
                if (hVar2 instanceof h) {
                    iVarD1 = iVar.d1((O0.i) hVar2);
                } else {
                    iVarD1 = iVar;
                }
                C2559z c2559z3 = c2559z2;
                c(iVarD1, bVarA, str, cVar2, interfaceC5453k, f10, c2559z3, z11, c6994qI, (i16 & 3670016) | i17 | ((i15 << 3) & 896) | (i16 & 7168) | (i16 & 458752) | ((i14 << 21) & 29360128));
                c6994qI = c6994qI;
            } else {
                i15 = i13;
            }
            c6994qI.z(-679565543);
            boolean zC = kotlin.jvm.internal.l.c(interfaceC5453k, InterfaceC5453k.a.f64984f);
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC) {
                hVar = w.f26788b;
                z12 = false;
            } else {
                c6994qI.z(-679565452);
                Object objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = new h();
                    c6994qI.t(objA);
                }
                h hVar3 = (h) objA;
                z12 = false;
                c6994qI.Y(false);
                hVar = hVar3;
            }
            c6994qI.Y(z12);
            if (z13) {
                c6994qI.z(-679565365);
                c6994qI.z(-679565358);
                boolean zO = c6994qI.O(obj) | c6994qI.O(hVar);
                Object objA2 = c6994qI.A();
                if (zO || objA2 == c0912a) {
                    i6.g.a aVarA = p178i6.g.a((p178i6.g) obj);
                    aVarA.f59631s = hVar;
                    aVarA.c();
                    objA2 = aVarA.a();
                    c6994qI.t(objA2);
                }
                gVar2 = (p178i6.g) objA2;
                F9.k.g(c6994qI, false, false, false);
            } else {
                c6994qI.z(-679565199);
                Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
                c6994qI.z(-679565153);
                boolean zO2 = c6994qI.O(context) | c6994qI.O(obj) | c6994qI.O(hVar);
                Object objA3 = c6994qI.A();
                if (zO2 || objA3 == c0912a) {
                    i6.g.a aVar = new i6.g.a(context);
                    aVar.f59616c = obj;
                    aVar.f59631s = hVar;
                    aVar.c();
                    objA3 = aVar.a();
                    c6994qI.t(objA3);
                }
                gVar2 = (p178i6.g) objA3;
                F9.k.g(c6994qI, false, false, false);
            }
            p178i6.g gVar4 = gVar2;
            int i18 = i15 >> 6;
            int i19 = i18 & 57344;
            Y5.b bVarA2 = f.a(gVar4, gVar.f26750c, lVar, lVar3, interfaceC5453k, i10, c6994qI);
            hVar2 = gVar4.w;
            if (hVar2 instanceof h) {
                iVarD1 = iVar.d1((O0.i) hVar2);
            } else {
                iVarD1 = iVar;
            }
            C2559z c2559z4 = c2559z2;
            c(iVarD1, bVarA2, str, cVar2, interfaceC5453k, f10, c2559z4, z11, c6994qI, (i18 & 3670016) | i19 | ((i15 << 3) & 896) | (i18 & 7168) | (i18 & 458752) | ((i14 << 21) & 29360128));
            c6994qI = c6994qI;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C0287a(gVar, str, iVar, lVar, lVar2, cVar, interfaceC5453k, f10, c2559z, i10, z10, i11, i12);
        }
    }

    public static final void b(Object obj, String str, X5.g gVar, O0.i iVar, Y5.b.a aVar, p308oi.l lVar, InterfaceC5453k interfaceC5453k, C2559z c2559z, InterfaceC6988n interfaceC6988n, int i10, int i11, int i12) {
        n.a aVar2 = n.f26778a;
        O0.e eVar = O0.c.a.f14343e;
        interfaceC6988n.z(2032051394);
        Y5.b.a aVar3 = (i12 & 16) != 0 ? Y5.b.f26711W : aVar;
        p308oi.l lVar2 = (i12 & 32) != 0 ? null : lVar;
        InterfaceC5453k interfaceC5453k2 = (i12 & 128) != 0 ? InterfaceC5453k.a.f64980b : interfaceC5453k;
        C2559z c2559z2 = (i12 & 512) != 0 ? null : c2559z;
        g gVar2 = new g(obj, aVar2, gVar);
        int i13 = i10 >> 3;
        a(gVar2, str, iVar, aVar3, lVar2, eVar, interfaceC5453k2, 1.0f, c2559z2, 1, true, interfaceC6988n, (i10 & 112) | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (458752 & i13) | (3670016 & i13) | (29360128 & i13) | (i13 & 234881024) | ((i11 << 27) & 1879048192), (i11 >> 3) & 14);
        interfaceC6988n.N();
    }

    public static final void c(O0.i iVar, Y5.b bVar, String str, O0.c cVar, InterfaceC5453k interfaceC5453k, float f10, C2559z c2559z, boolean z10, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(777774312);
        if ((i10 & 14) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 112) == 0) {
            i11 |= c6994qI.O(bVar) ? 32 : 16;
        }
        if ((i10 & 896) == 0) {
            i11 |= c6994qI.O(str) ? 256 : 128;
        }
        if ((i10 & 7168) == 0) {
            i11 |= c6994qI.O(cVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((57344 & i10) == 0) {
            i11 |= c6994qI.O(interfaceC5453k) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((458752 & i10) == 0) {
            i11 |= c6994qI.d(f10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((3670016 & i10) == 0) {
            i11 |= c6994qI.O(c2559z) ? 1048576 : 524288;
        }
        if ((29360128 & i10) == 0) {
            i11 |= c6994qI.c(z10) ? 8388608 : 4194304;
        }
        if ((i11 & 23967451) == 4793490 && c6994qI.j()) {
            c6994qI.I();
        } else {
            p198j6.d dVar = w.f26788b;
            O0.i iVarB = str != null ? p447w1.v.b(iVar, false, new t(str, 0)) : iVar;
            if (z10) {
                iVarB = Kf.f.g(iVarB);
            }
            O0.i iVarD1 = iVarB.d1(new j(bVar, cVar, interfaceC5453k, f10, c2559z));
            c cVar2 = c.f26700a;
            c6994qI.z(544976794);
            int iK = c6994qI.K();
            O0.i iVarC = O0.h.c(iVarD1, c6994qI);
            J0 j0T = c6994qI.T();
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.z(1405779621);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(new b(aVar));
            } else {
                c6994qI.r();
            }
            H1.c(cVar2, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            InterfaceC5563g.a.b bVar2 = InterfaceC5563g.a.f66772g;
            if (c6994qI.f86139S || !kotlin.jvm.internal.l.c(c6994qI.A(), Integer.valueOf(iK))) {
                F9.b.b(iK, c6994qI, iK, bVar2);
            }
            F9.k.g(c6994qI, true, false, false);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new d(iVar, bVar, str, cVar, interfaceC5453k, f10, c2559z, z10, i10);
        }
    }
}
