package p446w0;

import C4.f;
import H.W0;
import H1.n;
import I.C1239g;
import O0.c;
import O0.i;
import S.C2062f1;
import S.O0;
import V0.C2558y;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p299o9.b;
import p308oi.l;
import p308oi.p;
import p486y0.A;
import p486y0.H;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: w0.z3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6543z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f80031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f80032b = 12;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f80033c;

    static {
        float f10 = 2;
        f80031a = f10;
        f80033c = f10;
    }

    public static final void a(final boolean z10, i iVar, boolean z11, final C6529x3 c6529x3, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        int i13;
        final boolean z12;
        boolean z13;
        long j10;
        Object objJ;
        C6994q c6994qI = interfaceC6988n.i(408580840);
        int i14 = i10 | (c6994qI.c(z10) ? 4 : 2);
        int i15 = i11 & 4;
        if (i15 != 0) {
            i12 = i14 | BR.showDescription;
        } else {
            i12 = i14 | (c6994qI.O(iVar) ? 256 : 128);
        }
        int i16 = i11 & 8;
        if (i16 != 0) {
            i13 = i12 | 3072;
        } else {
            i13 = i12 | (c6994qI.c(z11) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        }
        int i17 = i13 | (c6994qI.O(c6529x3) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | 196608;
        if (c6994qI.s(i17 & 1, (74899 & i17) != 74898)) {
            c6994qI.z0();
            int i18 = i10 & 1;
            i.a aVar = i.a.f14365a;
            if (i18 == 0 || c6994qI.g0()) {
                if (i15 != 0) {
                    iVar = aVar;
                }
                z13 = i16 == 0 ? z11 : true;
            } else {
                c6994qI.I();
                z13 = z11;
            }
            c6994qI.Z();
            D1 d1A = C1239g.a(z10 ? f80032b / 2 : 0, U2.b(A.FastSpatial, c6994qI), null, c6994qI, 0, 12);
            if (z13 && z10) {
                j10 = c6529x3.f79963a;
            } else if (!z13 || z10) {
                j10 = (z13 || !z10) ? c6529x3.f79966d : c6529x3.f79965c;
            } else {
                j10 = c6529x3.f79964b;
            }
            if (z13) {
                c6994qI.P(1194696477);
                objJ = W0.a(j10, U2.b(A.DefaultEffects, c6994qI), c6994qI);
                c6994qI.Y(false);
            } else {
                c6994qI.P(1194874138);
                objJ = f.j(new C2558y(j10), c6994qI);
                c6994qI.Y(false);
            }
            i iVarK = C2062f1.k(O0.f(C2062f1.w(iVar.d1(aVar).d1(aVar), c.a.f14343e, 2), f80031a), H.f84268a);
            boolean zO = c6994qI.O(objJ) | c6994qI.O(d1A);
            Object objA = c6994qI.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new b(objJ, 1, d1A);
                c6994qI.t(objA);
            }
            n.c(iVarK, (l) objA, c6994qI, 0);
            z12 = z13;
        } else {
            c6994qI.I();
            z12 = z11;
        }
        final i iVar2 = iVar;
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(z10, iVar2, z12, c6529x3, i10, i11) { // from class: w0.y3

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f79994a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ i f79995b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f79996c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ C6529x3 f79997d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ int f79998e;

                {
                    this.f79998e = i11;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(49);
                    C6529x3 c6529x4 = this.f79997d;
                    int i19 = this.f79998e;
                    C6543z3.a(this.f79994a, this.f79995b, this.f79996c, c6529x4, (InterfaceC6988n) obj, iM, i19);
                    return Unit.f62964a;
                }
            };
        }
    }
}
