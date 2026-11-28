package com.apple.android.music.ui.modal;

import H.C1155c;
import H.C1182p0;
import I.C1239g;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2103z;
import Sa.C2131e;
import Sa.C2133g;
import T0.InterfaceC2347o;
import Ta.AbstractC2383h;
import Ua.C2452c;
import V0.C2558y;
import android.content.Context;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC2919q;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p312p1.C5675o0;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class AnthemBottomSheetKt {
    /* JADX WARN: Code duplicated, block: B:95:0x01e8  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final O0.i iVar, final p308oi.l onQueryUpdate, final p308oi.l onAnthemQuery, final p337q7.j playlistAudioPreviewState, final p308oi.l onEditFieldFocused, final p482xh.Q bottomSheetState, final p308oi.l onSpeedChanged, final p308oi.l lVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        p308oi.l lVar2;
        boolean z10;
        kotlin.jvm.internal.l.g(onQueryUpdate, "onQueryUpdate");
        kotlin.jvm.internal.l.g(onAnthemQuery, "onAnthemQuery");
        kotlin.jvm.internal.l.g(playlistAudioPreviewState, "playlistAudioPreviewState");
        kotlin.jvm.internal.l.g(onEditFieldFocused, "onEditFieldFocused");
        kotlin.jvm.internal.l.g(bottomSheetState, "bottomSheetState");
        kotlin.jvm.internal.l.g(onSpeedChanged, "onSpeedChanged");
        C6994q c6994qI = interfaceC6988n.i(1104342790);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(onQueryUpdate) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(onAnthemQuery) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(playlistAudioPreviewState) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(onEditFieldFocused) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.O(bottomSheetState) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.C(onSpeedChanged) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            lVar2 = lVar;
            i11 |= c6994qI.C(lVar2) ? 8388608 : 4194304;
        } else {
            lVar2 = lVar;
        }
        if ((4793491 & i11) == 4793490 && c6994qI.j()) {
            c6994qI.I();
        } else {
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            c6994qI.P(-1301088691);
            Object objA = c6994qI.A();
            if (objA == c0912a) {
                objA = new M0.q();
                c6994qI.t(objA);
            }
            M0.q qVar = (M0.q) objA;
            c6994qI.Y(false);
            androidx.lifecycle.C c10 = (androidx.lifecycle.C) c6994qI.y(p333q3.c.f69365a);
            androidx.lifecycle.g0 g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            PlaylistEditViewModel playlistEditViewModel = (PlaylistEditViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(PlaylistEditViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            InterfaceC7000t0 interfaceC7000t0C = C4.f.c(playlistEditViewModel.getShaderState(), c6994qI);
            InterfaceC7000t0 interfaceC7000t0C2 = C4.f.c(playlistEditViewModel.getEditState(), c6994qI);
            Unit unit = Unit.f62964a;
            c6994qI.P(-1301078158);
            boolean zC = c6994qI.C(playlistEditViewModel) | c6994qI.C(c10);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                objA2 = new C4094e(playlistEditViewModel, c10, qVar, null);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            p506z0.V.g(unit, (p308oi.p) objA2, c6994qI);
            c6994qI.P(-1301060744);
            Object objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                objA3 = C4.f.h("");
                c6994qI.t(objA3);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA3;
            c6994qI.Y(false);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(-1060359818);
            E1 e10 = Rb.n.f17008c;
            if (((p036bc.l) c6994qI.y(e10)).f35837x) {
                z10 = false;
            } else {
                com.apple.android.music.collection.mediaapi.viewmodel.j jVar = (com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0C2.getValue();
                kotlin.jvm.internal.l.g(jVar, "<this>");
                if ((jVar == com.apple.android.music.collection.mediaapi.viewmodel.j.LOADED || jVar == com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING || jVar == com.apple.android.music.collection.mediaapi.viewmodel.j.ERROR) && !kotlin.jvm.internal.l.c((Ta.n0) interfaceC7000t0C.getValue(), Ta.n0.c.f21363a)) {
                    z10 = false;
                    b(c6994qI, 0);
                } else {
                    z10 = false;
                }
            }
            c6994qI.Y(z10);
            int i12 = i11 << 3;
            c(onEditFieldFocused, interfaceC7000t0, onQueryUpdate, onAnthemQuery, qVar, onSpeedChanged, bottomSheetState, playlistAudioPreviewState, lVar2, c6994qI, ((i11 >> 12) & 14) | 24624 | (i12 & 896) | (i12 & 7168) | (458752 & (i11 >> 3)) | (3670016 & i12) | ((i11 << 12) & 29360128) | (234881024 & i12));
            c6994qI = c6994qI;
            c6994qI.P(-1060337283);
            if (!((p036bc.l) c6994qI.y(e10)).f35837x) {
                O0.i.a aVar2 = O0.i.a.f14365a;
                float f10 = L.l;
                C4117p0.b(6, 2, 0L, C2062f1.f(S.D0.c(aVar2, 0.0f, -f10, 1), f10), c6994qI);
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.ui.modal.b
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    p308oi.l lVar3 = onSpeedChanged;
                    p308oi.l lVar4 = lVar;
                    AnthemBottomSheetKt.a(iVar, onQueryUpdate, onAnthemQuery, playlistAudioPreviewState, onEditFieldFocused, bottomSheetState, lVar3, lVar4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(420631978);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            c6994qI.P(-811234918);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new Aa.g(4);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarA = V0.L.a(aVar, (p308oi.l) objA);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarA, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            p506z0.T t9 = Ua.X.f22387a;
            Ua.X.c(((C2452c) c6994qI.y(t9)).f22420b, ((C2452c) c6994qI.y(t9)).f22421c, false, c6994qI, BR.showDescription, 0);
            c6994qI.P(1154818766);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = new C2133g(4);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            Ta.a0.a((p308oi.a) objA2, new AbstractC2383h.b(C2558y.f23304b), 16, c6994qI, 6);
            c6994qI.Y(true);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C4092d(i10, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(final p308oi.l lVar, final InterfaceC7000t0 interfaceC7000t0, final p308oi.l lVar2, final p308oi.l lVar3, final M0.q qVar, final p308oi.l lVar4, final p482xh.Q q2, final p337q7.j jVar, final p308oi.l lVar5, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        p308oi.l lVar6;
        M0.q qVar2;
        p482xh.Q q10;
        Object obj;
        C6994q c6994qI = interfaceC6988n.i(-1619312524);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(lVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(interfaceC7000t0) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(lVar2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            lVar6 = lVar3;
            i11 |= c6994qI.C(lVar6) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            lVar6 = lVar3;
        }
        if ((i10 & 24576) == 0) {
            qVar2 = qVar;
            i11 |= c6994qI.O(qVar2) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        } else {
            qVar2 = qVar;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(lVar4) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            q10 = q2;
            i11 |= c6994qI.O(q10) ? 1048576 : 524288;
        } else {
            q10 = q2;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c6994qI.C(jVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= c6994qI.C(lVar5) ? 67108864 : 33554432;
        }
        if ((38347923 & i11) == 38347922 && c6994qI.j()) {
            c6994qI.I();
        } else {
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            InterfaceC2347o interfaceC2347o = (InterfaceC2347o) c6994qI.y(C5675o0.f67967i);
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            androidx.lifecycle.g0 g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            int i12 = i11;
            PlaylistEditViewModel playlistEditViewModel = (PlaylistEditViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(PlaylistEditViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            InterfaceC7000t0 interfaceC7000t0C = C4.f.c(playlistEditViewModel.getEditState(), c6994qI);
            InterfaceC7000t0 interfaceC7000t0C2 = C4.f.c(playlistEditViewModel.getMotionEnabled(), c6994qI);
            c6994qI.P(-1676129901);
            Object objA = c6994qI.A();
            if (objA == c0912a) {
                objA = new M0.q();
                c6994qI.t(objA);
            }
            M0.q qVar3 = (M0.q) objA;
            Object objD = J3.C.d(-1676127777, c6994qI, false);
            if (objD == c0912a) {
                objD = C4.f.h("");
                c6994qI.t(objD);
            }
            InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objD;
            c6994qI.Y(false);
            T value = interfaceC7000t1.getValue();
            c6994qI.P(-1676125506);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = new C4096f(qVar3, null);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            p506z0.V.g(value, (p308oi.p) objA2, c6994qI);
            com.apple.android.music.collection.mediaapi.viewmodel.j jVar2 = (com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0C.getValue();
            c6994qI.P(-1676121557);
            boolean zO = c6994qI.O(interfaceC7000t0C) | ((i12 & 458752) == 131072);
            Object objA3 = c6994qI.A();
            if (zO || objA3 == c0912a) {
                obj = null;
                objA3 = new C4100h(qVar3, lVar4, interfaceC7000t0C, null);
                c6994qI.t(objA3);
            } else {
                obj = null;
            }
            c6994qI.Y(false);
            p506z0.V.g(jVar2, (p308oi.p) objA3, c6994qI);
            K.p1 p1VarB = K.i1.b(c6994qI);
            c6994qI.P(-1676102954);
            Object objA4 = c6994qI.A();
            if (objA4 == c0912a) {
                objA4 = C4.f.f(new K.k1(p1VarB, 6));
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            D1 d1B = C1239g.b(((Boolean) ((D1) objA4).getValue()).booleanValue() ? 0.0f : p1VarB.f9759a.p() + ((O1.c) c6994qI.y(C5675o0.f67966h)).A1(L.f50712a), null, "topFadeHeight", c6994qI, 3072, 22);
            String value2 = playlistEditViewModel.getLoadingText().getValue();
            com.apple.android.music.collection.mediaapi.viewmodel.j jVar3 = (com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0C.getValue();
            c6994qI.P(-1676087736);
            boolean zO2 = c6994qI.O(value2) | c6994qI.O(jVar3);
            Object objA5 = c6994qI.A();
            if (zO2 || objA5 == c0912a) {
                objA5 = C4.f.f(new F7.z(playlistEditViewModel, 3, interfaceC7000t0C));
                c6994qI.t(objA5);
            }
            D1 d10 = (D1) objA5;
            c6994qI.Y(false);
            Object[] objArr = new Object[0];
            c6994qI.P(-1676075850);
            Object objA6 = c6994qI.A();
            if (objA6 == c0912a) {
                objA6 = new C2131e(4);
                c6994qI.t(objA6);
            }
            c6994qI.Y(false);
            InterfaceC7000t0 interfaceC7000t2 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA6, c6994qI, 48);
            String value3 = playlistEditViewModel.getLoadingText().getValue();
            com.apple.android.music.collection.mediaapi.viewmodel.j jVar4 = (com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0C.getValue();
            c6994qI.P(-1676072688);
            boolean zO3 = c6994qI.O(interfaceC7000t0C) | c6994qI.O(interfaceC7000t2) | c6994qI.C(playlistEditViewModel);
            Object objA7 = c6994qI.A();
            if (zO3 || objA7 == c0912a) {
                objA7 = new C4102i(playlistEditViewModel, interfaceC7000t0C, interfaceC7000t2, null);
                c6994qI.t(objA7);
            }
            c6994qI.Y(false);
            p506z0.V.f(value3, jVar4, (p308oi.p) objA7, c6994qI);
            c6994qI.P(-1676054239);
            Object objA8 = c6994qI.A();
            if (objA8 == c0912a) {
                objA8 = new p506z0.A0(0);
                c6994qI.t(objA8);
            }
            InterfaceC6996r0 interfaceC6996r0 = (InterfaceC6996r0) objA8;
            c6994qI.Y(false);
            O0.i iVarC = C2062f1.c(C2062f1.e(O0.i.a.f14365a, 1.0f), 1.0f);
            Unit unit = Unit.f62964a;
            c6994qI.P(-1676048909);
            boolean zC = c6994qI.C(interfaceC2347o);
            Object objA9 = c6994qI.A();
            if (zC || objA9 == c0912a) {
                objA9 = new C4104j(interfaceC2347o);
                c6994qI.t(objA9);
            }
            c6994qI.Y(false);
            O0.i iVarH = S.O0.h(p173i1.M.b(iVarC, unit, (PointerInputEventHandler) objA9), L.f50721j, 0.0f, 2);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarH, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
            Boolean bool = (Boolean) d10.getValue();
            bool.getClass();
            C1155c.b(bool, null, null, null, null, null, H0.i.c(-695551333, true, new C4108l(lVar, lVar5, interfaceC7000t0, lVar2, lVar6, interfaceC6996r0, interfaceC7000t1, playlistEditViewModel, context, q10, interfaceC7000t2, interfaceC7000t0C2, interfaceC7000t0C), c6994qI), c6994qI, 1572864, 62);
            c6994qI.P(1552560325);
            boolean z10 = q2.b() != EnumC4126u0.COLLAPSED || ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35837x;
            c6994qI.Y(false);
            H.S.f(z10, null, C1182p0.e(null, 3), C1182p0.f(null, 3), null, H0.i.c(-1544344730, true, new C4110m(playlistEditViewModel, p1VarB, d1B, jVar, qVar2, interfaceC7000t0C), c6994qI), c6994qI, 1600518, 18);
            c6994qI = c6994qI;
            c6994qI.Y(true);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.ui.modal.c
                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    p337q7.j jVar5 = jVar;
                    p308oi.l lVar7 = lVar5;
                    AnthemBottomSheetKt.c(lVar, interfaceC7000t0, lVar2, lVar3, qVar, lVar4, q2, jVar5, lVar7, (InterfaceC6988n) obj2, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
