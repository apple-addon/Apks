package com.apple.android.music.p586ui.modal;

import android.content.Context;
import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11156j;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0101g;
import p048C4.C0558f;
import p116F7.C1343z;
import p150H.C1771S;
import p150H.C1793c;
import p150H.C1824p0;
import p151H0.C1853i;
import p170I.C2110g;
import p195J3.C2448C;
import p212K.C3018i1;
import p212K.C3024k1;
import p212K.C3039p1;
import p234L0.C3411d;
import p253M0.C3584q;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.InterfaceC4289c;
import p368Rb.C5068n;
import p377S.C5522D0;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5647z;
import p388Sa.C5797e;
import p388Sa.C5801g;
import p398T0.InterfaceC6251o;
import p408Ta.AbstractC6411h;
import p408Ta.AbstractC6424n0;
import p408Ta.C6398a0;
import p429Ua.C6698X;
import p429Ua.C6705c;
import p438V0.C6966L;
import p438V0.C7017y;
import p568bc.C9927l;
import p683i1.C19051M;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p824q3.C21845c;
import p828q7.C21866j;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p958xh.C25151Q;
import p984z0.C25506A0;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25551T;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class AnthemBottomSheetKt {
    /* JADX WARN: Code duplicated, block: B:95:0x01e8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m19243a(final InterfaceC4280i interfaceC4280i, final InterfaceC21233l onQueryUpdate, final InterfaceC21233l onAnthemQuery, final C21866j playlistAudioPreviewState, final InterfaceC21233l onEditFieldFocused, final C25151Q bottomSheetState, final InterfaceC21233l onSpeedChanged, final InterfaceC21233l interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        InterfaceC21233l interfaceC21233l2;
        boolean z10;
        C19981l.m26525g(onQueryUpdate, "onQueryUpdate");
        C19981l.m26525g(onAnthemQuery, "onAnthemQuery");
        C19981l.m26525g(playlistAudioPreviewState, "playlistAudioPreviewState");
        C19981l.m26525g(onEditFieldFocused, "onEditFieldFocused");
        C19981l.m26525g(bottomSheetState, "bottomSheetState");
        C19981l.m26525g(onSpeedChanged, "onSpeedChanged");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1104342790);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onQueryUpdate) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onAnthemQuery) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(playlistAudioPreviewState) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onEditFieldFocused) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(bottomSheetState) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onSpeedChanged) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            interfaceC21233l2 = interfaceC21233l;
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l2) ? 8388608 : 4194304;
        } else {
            interfaceC21233l2 = interfaceC21233l;
        }
        if ((4793491 & i11) == 4793490 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            c25613qMo31819i.mo31810P(-1301088691);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == c26305a) {
                objMo31795A = new C3584q();
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C3584q c3584q = (C3584q) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            InterfaceC9131C interfaceC9131C = (InterfaceC9131C) c25613qMo31819i.mo31835y(C21845c.f71070a);
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            PlaylistEditViewModel playlistEditViewModel = (PlaylistEditViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(PlaylistEditViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(playlistEditViewModel.getShaderState(), c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c2 = C0558f.m1089c(playlistEditViewModel.getEditState(), c25613qMo31819i);
            Unit unit = Unit.f64582a;
            c25613qMo31819i.mo31810P(-1301078158);
            boolean zMo31797C = c25613qMo31819i.mo31797C(playlistEditViewModel) | c25613qMo31819i.mo31797C(interfaceC9131C);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new C15424e(playlistEditViewModel, interfaceC9131C, c3584q, null);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1301060744);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = C0558f.m1093h("");
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A3;
            c25613qMo31819i.m31917Y(false);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1060359818);
            C25519E1 c25519e1 = C5068n.f17224c;
            if (((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36392x) {
                z10 = false;
            } else {
                EnumC11156j enumC11156j = (EnumC11156j) interfaceC25623t0M1089c2.getValue();
                C19981l.m26525g(enumC11156j, "<this>");
                if ((enumC11156j == EnumC11156j.LOADED || enumC11156j == EnumC11156j.REFINING || enumC11156j == EnumC11156j.ERROR) && !C19981l.m26521c((AbstractC6424n0) interfaceC25623t0M1089c.getValue(), AbstractC6424n0.c.f21629a)) {
                    z10 = false;
                    m19244b(c25613qMo31819i, 0);
                } else {
                    z10 = false;
                }
            }
            c25613qMo31819i.m31917Y(z10);
            int i12 = i11 << 3;
            m19245c(onEditFieldFocused, interfaceC25623t0, onQueryUpdate, onAnthemQuery, c3584q, onSpeedChanged, bottomSheetState, playlistAudioPreviewState, interfaceC21233l2, c25613qMo31819i, ((i11 >> 12) & 14) | 24624 | (i12 & 896) | (i12 & 7168) | (458752 & (i11 >> 3)) | (3670016 & i12) | ((i11 << 12) & 29360128) | (234881024 & i12));
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.mo31810P(-1060337283);
            if (!((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36392x) {
                InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
                float f10 = C15383L.f52097l;
                C15458p0.m19262b(6, 2, 0L, C5589f1.m8195f(C5522D0.m8129c(aVar2, 0.0f, -f10, 1), f10), c25613qMo31819i);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.ui.modal.b
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC21233l interfaceC21233l3 = onSpeedChanged;
                    InterfaceC21233l interfaceC21233l4 = interfaceC21233l;
                    AnthemBottomSheetKt.m19243a(interfaceC4280i, onQueryUpdate, onAnthemQuery, playlistAudioPreviewState, onEditFieldFocused, bottomSheetState, interfaceC21233l3, interfaceC21233l4, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m19244b(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(420631978);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            c25613qMo31819i.mo31810P(-811234918);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C0101g(4);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(aVar, (InterfaceC21233l) objMo31795A);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM9336a, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C25551T c25551t = C6698X.f22675a;
            C6698X.m9048c(((C6705c) c25613qMo31819i.mo31835y(c25551t)).f22708b, ((C6705c) c25613qMo31819i.mo31835y(c25551t)).f22709c, false, c25613qMo31819i, C13449BR.showDescription, 0);
            c25613qMo31819i.mo31810P(1154818766);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C5801g(4);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C6398a0.m8654a((InterfaceC21222a) objMo31795A2, new AbstractC6411h.b(C7017y.f23605b), 16, c25613qMo31819i, 6);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C15421d(i10, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static final void m19245c(final InterfaceC21233l interfaceC21233l, final InterfaceC25623t0 interfaceC25623t0, final InterfaceC21233l interfaceC21233l2, final InterfaceC21233l interfaceC21233l3, final C3584q c3584q, final InterfaceC21233l interfaceC21233l4, final C25151Q c25151q, final C21866j c21866j, final InterfaceC21233l interfaceC21233l5, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        InterfaceC21233l interfaceC21233l6;
        C3584q c3584q2;
        C25151Q c25151q2;
        Object obj;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1619312524);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(interfaceC21233l) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC25623t0) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            interfaceC21233l6 = interfaceC21233l3;
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l6) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            interfaceC21233l6 = interfaceC21233l3;
        }
        if ((i10 & 24576) == 0) {
            c3584q2 = c3584q;
            i11 |= c25613qMo31819i.mo31809O(c3584q2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        } else {
            c3584q2 = c3584q;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l4) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            c25151q2 = c25151q;
            i11 |= c25613qMo31819i.mo31809O(c25151q2) ? 1048576 : 524288;
        } else {
            c25151q2 = c25151q;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c21866j) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l5) ? 67108864 : 33554432;
        }
        if ((38347923 & i11) == 38347922 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            InterfaceC6251o interfaceC6251o = (InterfaceC6251o) c25613qMo31819i.mo31835y(C21471o0.f69652i);
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            int i12 = i11;
            PlaylistEditViewModel playlistEditViewModel = (PlaylistEditViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(PlaylistEditViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(playlistEditViewModel.getEditState(), c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c2 = C0558f.m1089c(playlistEditViewModel.getMotionEnabled(), c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1676129901);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == c26305a) {
                objMo31795A = new C3584q();
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C3584q c3584q3 = (C3584q) objMo31795A;
            Object objM3855d = C2448C.m3855d(-1676127777, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = C0558f.m1093h("");
                c25613qMo31819i.mo31830t(objM3855d);
            }
            InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objM3855d;
            c25613qMo31819i.m31917Y(false);
            T value = interfaceC25623t1.getValue();
            c25613qMo31819i.mo31810P(-1676125506);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C15427f(c3584q3, null);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(value, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            EnumC11156j enumC11156j = (EnumC11156j) interfaceC25623t0M1089c.getValue();
            c25613qMo31819i.mo31810P(-1676121557);
            boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC25623t0M1089c) | ((i12 & 458752) == 131072);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A3 == c26305a) {
                obj = null;
                objMo31795A3 = new C15433h(c3584q3, interfaceC21233l4, interfaceC25623t0M1089c, null);
                c25613qMo31819i.mo31830t(objMo31795A3);
            } else {
                obj = null;
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(enumC11156j, (InterfaceC21237p) objMo31795A3, c25613qMo31819i);
            C3039p1 c3039p1M4849b = C3018i1.m4849b(c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1676102954);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (objMo31795A4 == c26305a) {
                objMo31795A4 = C0558f.m1091f(new C3024k1(c3039p1M4849b, 6));
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC25516D1 interfaceC25516D1M3487b = C2110g.m3487b(((Boolean) ((InterfaceC25516D1) objMo31795A4).getValue()).booleanValue() ? 0.0f : c3039p1M4849b.f9871a.mo31950p() + ((InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h)).mo6312A1(C15383L.f52086a), null, "topFadeHeight", c25613qMo31819i, 3072, 22);
            String value2 = playlistEditViewModel.getLoadingText().getValue();
            EnumC11156j enumC11156j2 = (EnumC11156j) interfaceC25623t0M1089c.getValue();
            c25613qMo31819i.mo31810P(-1676087736);
            boolean zMo31809O2 = c25613qMo31819i.mo31809O(value2) | c25613qMo31819i.mo31809O(enumC11156j2);
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (zMo31809O2 || objMo31795A5 == c26305a) {
                objMo31795A5 = C0558f.m1091f(new C1343z(playlistEditViewModel, 3, interfaceC25623t0M1089c));
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            InterfaceC25516D1 interfaceC25516D1 = (InterfaceC25516D1) objMo31795A5;
            c25613qMo31819i.m31917Y(false);
            Object[] objArr = new Object[0];
            c25613qMo31819i.mo31810P(-1676075850);
            Object objMo31795A6 = c25613qMo31819i.mo31795A();
            if (objMo31795A6 == c26305a) {
                objMo31795A6 = new C5797e(4);
                c25613qMo31819i.mo31830t(objMo31795A6);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC25623t0 interfaceC25623t2 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A6, c25613qMo31819i, 48);
            String value3 = playlistEditViewModel.getLoadingText().getValue();
            EnumC11156j enumC11156j3 = (EnumC11156j) interfaceC25623t0M1089c.getValue();
            c25613qMo31819i.mo31810P(-1676072688);
            boolean zMo31809O3 = c25613qMo31819i.mo31809O(interfaceC25623t0M1089c) | c25613qMo31819i.mo31809O(interfaceC25623t2) | c25613qMo31819i.mo31797C(playlistEditViewModel);
            Object objMo31795A7 = c25613qMo31819i.mo31795A();
            if (zMo31809O3 || objMo31795A7 == c26305a) {
                objMo31795A7 = new C15436i(playlistEditViewModel, interfaceC25623t0M1089c, interfaceC25623t2, null);
                c25613qMo31819i.mo31830t(objMo31795A7);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31753f(value3, enumC11156j3, (InterfaceC21237p) objMo31795A7, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1676054239);
            Object objMo31795A8 = c25613qMo31819i.mo31795A();
            if (objMo31795A8 == c26305a) {
                objMo31795A8 = new C25506A0(0);
                c25613qMo31819i.mo31830t(objMo31795A8);
            }
            InterfaceC25617r0 interfaceC25617r0 = (InterfaceC25617r0) objMo31795A8;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8192c = C5589f1.m8192c(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), 1.0f);
            Unit unit = Unit.f64582a;
            c25613qMo31819i.mo31810P(-1676048909);
            boolean zMo31797C = c25613qMo31819i.mo31797C(interfaceC6251o);
            Object objMo31795A9 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A9 == c26305a) {
                objMo31795A9 = new C15439j(interfaceC6251o);
                c25613qMo31819i.mo31830t(objMo31795A9);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C19051M.m25265b(interfaceC4280iM8192c, unit, (PointerInputEventHandler) objMo31795A9), C15383L.f52095j, 0.0f, 2);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            Boolean bool = (Boolean) interfaceC25516D1.getValue();
            bool.getClass();
            C1793c.m3028b(bool, null, null, null, null, null, C1853i.m3073c(-695551333, true, new C15445l(interfaceC21233l, interfaceC21233l5, interfaceC25623t0, interfaceC21233l2, interfaceC21233l6, interfaceC25617r0, interfaceC25623t1, playlistEditViewModel, context, c25151q2, interfaceC25623t2, interfaceC25623t0M1089c2, interfaceC25623t0M1089c), c25613qMo31819i), c25613qMo31819i, 1572864, 62);
            c25613qMo31819i.mo31810P(1552560325);
            boolean z10 = c25151q.m31288b() != EnumC15469u0.COLLAPSED || ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36392x;
            c25613qMo31819i.m31917Y(false);
            C1771S.m3001f(z10, null, C1824p0.m3042e(null, 3), C1824p0.m3043f(null, 3), null, C1853i.m3073c(-1544344730, true, new C15448m(playlistEditViewModel, c3039p1M4849b, interfaceC25516D1M3487b, c21866j, c3584q2, interfaceC25623t0M1089c), c25613qMo31819i), c25613qMo31819i, 1600518, 18);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.ui.modal.c
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C21866j c21866j2 = c21866j;
                    InterfaceC21233l interfaceC21233l7 = interfaceC21233l5;
                    AnthemBottomSheetKt.m19245c(interfaceC21233l, interfaceC25623t0, interfaceC21233l2, interfaceC21233l3, c3584q, interfaceC21233l4, c25151q, c21866j2, interfaceC21233l7, (InterfaceC25604n) obj2, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
