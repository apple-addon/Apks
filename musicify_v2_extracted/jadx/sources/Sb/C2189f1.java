package Sb;

import J3.C1366x;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2103z;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import java.util.List;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2189f1 {

    /* JADX INFO: renamed from: Sb.f1$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20152a;

        static {
            int[] iArr = new int[EnumC2203h1.values().length];
            try {
                iArr[EnumC2203h1.FAIL_RETRY_SUGGESTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2203h1.NETWORK_FAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f20152a = iArr;
        }
    }

    public static final void a(O0.i iVar, String str, String str2, p308oi.a aVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        O0.i.a aVar2;
        int i12;
        boolean z10;
        O0.i.a aVar3;
        C6994q c6994qI = interfaceC6988n.i(1097148585);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(str) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(str2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(aVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i iVarE = C2062f1.e(iVar, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            p506z0.H1.c(interfaceC5434a0D, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            p506z0.H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            p506z0.H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            p506z0.H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            p506z0.H1.c(iVarC, dVar, c6994qI);
            O0.e.a aVar5 = O0.c.a.f14351n;
            int i13 = i11;
            O0.i.a aVar6 = O0.i.a.f14365a;
            C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar5, c6994qI, 48);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(aVar6, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2103zA, cVar, c6994qI);
            p506z0.H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            p506z0.H1.c(iVarC2, dVar, c6994qI);
            c6994qI.P(581938935);
            if (str != null) {
                float f10 = C2196g1.f20169a;
                i12 = i13;
                aVar2 = aVar6;
                z10 = false;
                p446w0.S5.b(str, S.O0.j(C2062f1.e(aVar6, 0.7f), 0.0f, 0.0f, 0.0f, C2196g1.f20169a, 7), ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35703f.d(c6994qI), c6994qI, ((i13 >> 3) & 14) | 48, 0, 130040);
                c6994qI = c6994qI;
            } else {
                aVar2 = aVar6;
                i12 = i13;
                z10 = false;
            }
            c6994qI.Y(z10);
            c6994qI.P(581955106);
            if (str2 != null) {
                float f11 = C2196g1.f20169a;
                O0.i.a aVar7 = aVar2;
                C6994q c6994q = c6994qI;
                aVar3 = aVar7;
                p446w0.S5.b(str2, C2062f1.e(aVar7, 0.7f), ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35614A, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35716t.d(c6994qI), c6994q, ((i12 >> 6) & 14) | 48, 0, 130040);
                c6994qI = c6994q;
            } else {
                aVar3 = aVar2;
            }
            c6994qI.Y(z10);
            c6994qI.P(581969984);
            if (aVar != null) {
                O0.i iVarJ = S.O0.j(aVar3, 0.0f, C2196g1.f20170b, 0.0f, 0.0f, 13);
                p003a0.g gVar = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35683h;
                S.T0 t9 = p446w0.C.f78010a;
                C6994q c6994q2 = c6994qI;
                c6994qI = c6994q2;
                p446w0.L.a(aVar, iVarJ, false, gVar, p446w0.C.a(p411u1.a.a(c6994qI, R.color.tertiary_fill_color), 0L, 0L, 0L, c6994q2, 14), null, null, null, null, C2188f0.f20150a, c6994qI, ((i12 >> 9) & 14) | 805306416, 484);
            }
            F9.k.g(c6994qI, z10, true, true);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2175d1(iVar, str, str2, aVar, i10, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x0104  */
    /* JADX WARN: Code duplicated, block: B:88:0x0177  */
    public static final void b(O0.i iVar, final List list, final p308oi.a aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        EnumC2203h1 enumC2203h1;
        String strC;
        String strC2;
        final O0.i iVar2;
        boolean z10;
        int i12;
        int i13;
        boolean z11;
        int i14;
        int i15;
        C6994q c6994qI = interfaceC6988n.i(2064695471);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(list) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(aVar) ? 256 : 128;
        }
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
        } else {
            Error error = list != null ? (Error) p042bi.v.d0(list) : null;
            Integer status = error != null ? error.getStatus() : null;
            if ((status != null && status.intValue() == 500) || ((status != null && status.intValue() == 408) || (status != null && status.intValue() == 504))) {
                enumC2203h1 = EnumC2203h1.FAIL_RETRY_SUGGESTED;
            } else {
                p144gc.d dVarD = p144gc.d.d();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                Context contextA = AppleMusicApplication.a.a();
                dVarD.getClass();
                boolean zF = p144gc.d.f(contextA);
                boolean useCellularData = MediaPlaybackPreferences.getInstance().getUseCellularData(AppleMusicApplication.a.a());
                if (zF) {
                    if (!useCellularData) {
                        p144gc.d.d().getClass();
                        if (!p144gc.d.g()) {
                            enumC2203h1 = EnumC2203h1.NETWORK_FAIL;
                        }
                    }
                    enumC2203h1 = EnumC2203h1.FAIL_RETRY_SUGGESTED;
                } else {
                    enumC2203h1 = EnumC2203h1.NETWORK_FAIL;
                }
            }
            boolean z12 = enumC2203h1 == EnumC2203h1.FAIL_RETRY_SUGGESTED;
            c6994qI.P(-2001705800);
            int[] iArr = a.f20152a;
            int i16 = iArr[enumC2203h1.ordinal()];
            if (i16 == 1) {
                strC = I.W.c(c6994qI, -200299961, R.string.network_error_title, c6994qI, false);
            } else {
                if (i16 != 2) {
                    throw J3.A.a(-200301836, c6994qI, false);
                }
                c6994qI.P(-1914242771);
                c6994qI.P(-200296733);
                MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
                p506z0.E1 e10 = AndroidCompositionLocals_androidKt.f29972b;
                if (mediaPlaybackPreferences.getUseCellularData((Context) c6994qI.y(e10))) {
                    z11 = false;
                } else {
                    p144gc.d dVarD2 = p144gc.d.d();
                    Context context = (Context) c6994qI.y(e10);
                    dVarD2.getClass();
                    if (p144gc.d.e(context)) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                }
                c6994qI.Y(false);
                if (z11) {
                    i14 = -1914065048;
                    i15 = R.string.celullar_data_turned_off_warning_title;
                } else {
                    i14 = -1913965383;
                    i15 = R.string.connection_loss_title;
                }
                strC = I.W.c(c6994qI, i14, i15, c6994qI, false);
                c6994qI.Y(false);
            }
            c6994qI.Y(false);
            c6994qI.P(675742358);
            int i17 = iArr[enumC2203h1.ordinal()];
            if (i17 == 1) {
                strC2 = I.W.c(c6994qI, 1658312007, R.string.network_error_description, c6994qI, false);
            } else {
                if (i17 != 2) {
                    throw J3.A.a(1658310139, c6994qI, false);
                }
                c6994qI.P(-131840628);
                c6994qI.P(1658315421);
                MediaPlaybackPreferences mediaPlaybackPreferences2 = MediaPlaybackPreferences.getInstance();
                p506z0.E1 e11 = AndroidCompositionLocals_androidKt.f29972b;
                if (!mediaPlaybackPreferences2.getUseCellularData((Context) c6994qI.y(e11))) {
                    p144gc.d dVarD3 = p144gc.d.d();
                    Context context2 = (Context) c6994qI.y(e11);
                    dVarD3.getClass();
                    z10 = p144gc.d.e(context2);
                }
                c6994qI.Y(false);
                if (z10) {
                    i12 = -131663060;
                    i13 = R.string.celullar_data_turned_off_warning_message;
                } else {
                    i12 = -131561287;
                    i13 = R.string.connection_loss_description;
                }
                strC2 = I.W.c(c6994qI, i12, i13, c6994qI, false);
                c6994qI.Y(false);
            }
            c6994qI.Y(false);
            iVar2 = iVar;
            a(iVar2, strC, strC2, z12 ? aVar : null, c6994qI, i11 & 14);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.e1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    List list2 = list;
                    p308oi.a aVar2 = aVar;
                    C2189f1.b(iVar2, list2, aVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(String str, String str2, p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        int i13;
        int i14;
        final String str3;
        final String str4;
        final p308oi.a<Unit> aVar2;
        C6994q c6994qI = interfaceC6988n.i(-802999557);
        int i15 = i11 & 1;
        if (i15 != 0) {
            i12 = i10 | 6;
        } else {
            i12 = (c6994qI.O(str) ? 4 : 2) | i10;
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
            i13 = i12 | 48;
        } else {
            i13 = i12 | (c6994qI.O(str2) ? 32 : 16);
        }
        int i17 = i11 & 4;
        if (i17 != 0) {
            i14 = i13 | BR.showDescription;
        } else {
            i14 = i13 | (c6994qI.C(aVar) ? 256 : 128);
        }
        if ((i14 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = aVar;
            str4 = str2;
            str3 = str;
        } else {
            if (i15 != 0) {
                str = null;
            }
            if (i16 != 0) {
                str2 = null;
            }
            p308oi.a<Unit> aVar3 = i17 != 0 ? null : aVar;
            int i18 = i14 << 3;
            String str5 = str;
            String str6 = str2;
            a(C2062f1.d(O0.i.a.f14365a, 1.0f), str5, str6, aVar3, c6994qI, (i18 & 112) | 6 | (i18 & 896) | (i18 & 7168));
            str3 = str5;
            str4 = str6;
            aVar2 = aVar3;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(str3, str4, aVar2, i10, i11) { // from class: Sb.c1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f20072a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f20073b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f20074c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f20075d;

                {
                    this.f20075d = i11;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    p308oi.a aVar4 = this.f20074c;
                    int i19 = this.f20075d;
                    C2189f1.c(this.f20072a, this.f20073b, aVar4, (InterfaceC6988n) obj, iM, i19);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(final List<Error> list, final p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        C6994q c6994qI = interfaceC6988n.i(519598621);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(list) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(aVar) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            if (i13 != 0) {
                aVar = null;
            }
            int i14 = i12 << 3;
            b(C2062f1.d(O0.i.a.f14365a, 1.0f), list, aVar, c6994qI, (i14 & 896) | (i14 & 112) | 6);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.b1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    p308oi.a aVar2 = aVar;
                    int i15 = i11;
                    C2189f1.d(list, aVar2, (InterfaceC6988n) obj, iM, i15);
                    return Unit.f62964a;
                }
            };
        }
    }
}
