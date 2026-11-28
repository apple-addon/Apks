package p927w7;

import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11156j;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.p586ui.modal.AnthemBottomSheetKt;
import com.apple.android.music.p586ui.modal.EnumC15469u0;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0308c0;
import p048C4.C0558f;
import p212K.C3037p;
import p212K.C3040q;
import p294O0.InterfaceC4280i;
import p389Sb.C5890J4;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p828q7.C21866j;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p958xh.C25151Q;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: w7.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24362i {
    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Code duplicated, block: B:43:0x008b  */
    /* JADX WARN: Code duplicated, block: B:45:0x009a  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:54:0x00df A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fe A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:59:0x0100  */
    /* JADX WARN: Code duplicated, block: B:62:0x011f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x0121  */
    /* JADX WARN: Code duplicated, block: B:67:0x0153  */
    /* JADX WARN: Code duplicated, block: B:69:0x0164  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m30552a(final InterfaceC4280i interfaceC4280i, final InterfaceC21233l<? super Boolean, Unit> interfaceC21233l, final C25151Q<EnumC15469u0> bottomSheetState, final C21866j playlistAudioPreviewState, InterfaceC21233l<? super Integer, Unit> interfaceC21233l2, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        final InterfaceC21233l<? super Integer, Unit> interfaceC21233l3;
        Object obj;
        InterfaceC21233l<? super Integer, Unit> interfaceC21233l4;
        InterfaceC9169g0 interfaceC9169g0M29555a;
        AbstractC23015a defaultViewModelCreationExtras;
        PlaylistEditViewModel playlistEditViewModel;
        InterfaceC25623t0 interfaceC25623t0M1089c;
        boolean zIsEmptyState;
        boolean zMo31809O;
        Object objMo31795A;
        boolean zMo31797C;
        Object objMo31795A2;
        boolean zMo31797C2;
        Object objMo31795A3;
        Object objMo31795A4;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(bottomSheetState, "bottomSheetState");
        C19981l.m26525g(playlistAudioPreviewState, "playlistAudioPreviewState");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1276997998);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i12 | (c25613qMo31819i.mo31797C(interfaceC21233l) ? 32 : 16) | (c25613qMo31819i.mo31809O(bottomSheetState) ? 256 : 128) | (c25613qMo31819i.mo31797C(playlistAudioPreviewState) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        int i14 = i11 & 16;
        if (i14 == 0) {
            if ((i10 & 24576) == 0) {
                interfaceC21233l3 = interfaceC21233l2;
                i13 |= c25613qMo31819i.mo31797C(interfaceC21233l3) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            if ((i13 & 9363) == 9362 || !c25613qMo31819i.mo31820j()) {
                obj = InterfaceC25604n.a.f87992a;
                if (i14 != 0) {
                    c25613qMo31819i.mo31810P(-1248723604);
                    objMo31795A4 = c25613qMo31819i.mo31795A();
                    if (objMo31795A4 == obj) {
                        objMo31795A4 = new C3037p(5);
                        c25613qMo31819i.mo31830t(objMo31795A4);
                    }
                    interfaceC21233l4 = (InterfaceC21233l) objMo31795A4;
                    c25613qMo31819i.m31917Y(false);
                } else {
                    interfaceC21233l4 = interfaceC21233l3;
                }
                interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
                if (interfaceC9169g0M29555a == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                if (interfaceC9169g0M29555a instanceof InterfaceC9183q) {
                    defaultViewModelCreationExtras = ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras();
                } else {
                    defaultViewModelCreationExtras = AbstractC23015a.a.f76903b;
                }
                playlistEditViewModel = (PlaylistEditViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(PlaylistEditViewModel.class), interfaceC9169g0M29555a, defaultViewModelCreationExtras, c25613qMo31819i);
                interfaceC25623t0M1089c = C0558f.m1089c(playlistEditViewModel.getEditState(), c25613qMo31819i);
                zIsEmptyState = playlistEditViewModel.isEmptyState(c25613qMo31819i, 0);
                Object obj2 = (EnumC11156j) interfaceC25623t0M1089c.getValue();
                c25613qMo31819i.mo31810P(-1248716363);
                zMo31809O = c25613qMo31819i.mo31809O(obj2);
                objMo31795A = c25613qMo31819i.mo31795A();
                if (zMo31809O || objMo31795A == obj) {
                    objMo31795A = new C3040q(zIsEmptyState, playlistEditViewModel, interfaceC25623t0M1089c);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                InterfaceC21233l interfaceC21233l5 = (InterfaceC21233l) objMo31795A;
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(-1248698251);
                zMo31797C = c25613qMo31819i.mo31797C(playlistEditViewModel);
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (zMo31797C || objMo31795A2 == obj) {
                    objMo31795A2 = new C0308c0(playlistEditViewModel, 11);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                InterfaceC21233l interfaceC21233l6 = (InterfaceC21233l) objMo31795A2;
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(-1248692528);
                zMo31797C2 = c25613qMo31819i.mo31797C(playlistEditViewModel);
                objMo31795A3 = c25613qMo31819i.mo31795A();
                if (zMo31797C2 || objMo31795A3 == obj) {
                    objMo31795A3 = new C5890J4(playlistEditViewModel, 5);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                c25613qMo31819i.m31917Y(false);
                int i15 = i13 & 7182;
                int i16 = i13 << 9;
                InterfaceC21233l<? super Integer, Unit> interfaceC21233l7 = interfaceC21233l4;
                AnthemBottomSheetKt.m19243a(interfaceC4280i, interfaceC21233l5, interfaceC21233l6, playlistAudioPreviewState, interfaceC21233l, bottomSheetState, (InterfaceC21233l) objMo31795A3, interfaceC21233l7, c25613qMo31819i, i15 | (57344 & i16) | (458752 & i16) | (i16 & 29360128));
                interfaceC21233l3 = interfaceC21233l7;
            } else {
                c25613qMo31819i.mo31803I();
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w7.h
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj3, Object obj4) {
                        ((Integer) obj4).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        InterfaceC21233l interfaceC21233l8 = interfaceC21233l3;
                        C24362i.m30552a(interfaceC4280i, interfaceC21233l, bottomSheetState, playlistAudioPreviewState, interfaceC21233l8, (InterfaceC25604n) obj3, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i13 |= 24576;
        interfaceC21233l3 = interfaceC21233l2;
        if ((i13 & 9363) == 9362) {
            obj = InterfaceC25604n.a.f87992a;
            if (i14 != 0) {
                c25613qMo31819i.mo31810P(-1248723604);
                objMo31795A4 = c25613qMo31819i.mo31795A();
                if (objMo31795A4 == obj) {
                    objMo31795A4 = new C3037p(5);
                    c25613qMo31819i.mo31830t(objMo31795A4);
                }
                interfaceC21233l4 = (InterfaceC21233l) objMo31795A4;
                c25613qMo31819i.m31917Y(false);
            } else {
                interfaceC21233l4 = interfaceC21233l3;
            }
            interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            if (interfaceC9169g0M29555a instanceof InterfaceC9183q) {
                defaultViewModelCreationExtras = ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras();
            } else {
                defaultViewModelCreationExtras = AbstractC23015a.a.f76903b;
            }
            playlistEditViewModel = (PlaylistEditViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(PlaylistEditViewModel.class), interfaceC9169g0M29555a, defaultViewModelCreationExtras, c25613qMo31819i);
            interfaceC25623t0M1089c = C0558f.m1089c(playlistEditViewModel.getEditState(), c25613qMo31819i);
            zIsEmptyState = playlistEditViewModel.isEmptyState(c25613qMo31819i, 0);
            Object obj3 = (EnumC11156j) interfaceC25623t0M1089c.getValue();
            c25613qMo31819i.mo31810P(-1248716363);
            zMo31809O = c25613qMo31819i.mo31809O(obj3);
            objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O) {
                objMo31795A = new C3040q(zIsEmptyState, playlistEditViewModel, interfaceC25623t0M1089c);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C3040q(zIsEmptyState, playlistEditViewModel, interfaceC25623t0M1089c);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21233l interfaceC21233l8 = (InterfaceC21233l) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1248698251);
            zMo31797C = c25613qMo31819i.mo31797C(playlistEditViewModel);
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C) {
                objMo31795A2 = new C0308c0(playlistEditViewModel, 11);
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = new C0308c0(playlistEditViewModel, 11);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC21233l interfaceC21233l9 = (InterfaceC21233l) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1248692528);
            zMo31797C2 = c25613qMo31819i.mo31797C(playlistEditViewModel);
            objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C2) {
                objMo31795A3 = new C5890J4(playlistEditViewModel, 5);
                c25613qMo31819i.mo31830t(objMo31795A3);
            } else {
                objMo31795A3 = new C5890J4(playlistEditViewModel, 5);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            int i17 = i13 & 7182;
            int i18 = i13 << 9;
            InterfaceC21233l<? super Integer, Unit> interfaceC21233l10 = interfaceC21233l4;
            AnthemBottomSheetKt.m19243a(interfaceC4280i, interfaceC21233l8, interfaceC21233l9, playlistAudioPreviewState, interfaceC21233l, bottomSheetState, (InterfaceC21233l) objMo31795A3, interfaceC21233l10, c25613qMo31819i, i17 | (57344 & i18) | (458752 & i18) | (i18 & 29360128));
            interfaceC21233l3 = interfaceC21233l10;
        } else {
            obj = InterfaceC25604n.a.f87992a;
            if (i14 != 0) {
                c25613qMo31819i.mo31810P(-1248723604);
                objMo31795A4 = c25613qMo31819i.mo31795A();
                if (objMo31795A4 == obj) {
                    objMo31795A4 = new C3037p(5);
                    c25613qMo31819i.mo31830t(objMo31795A4);
                }
                interfaceC21233l4 = (InterfaceC21233l) objMo31795A4;
                c25613qMo31819i.m31917Y(false);
            } else {
                interfaceC21233l4 = interfaceC21233l3;
            }
            interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            if (interfaceC9169g0M29555a instanceof InterfaceC9183q) {
                defaultViewModelCreationExtras = ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras();
            } else {
                defaultViewModelCreationExtras = AbstractC23015a.a.f76903b;
            }
            playlistEditViewModel = (PlaylistEditViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(PlaylistEditViewModel.class), interfaceC9169g0M29555a, defaultViewModelCreationExtras, c25613qMo31819i);
            interfaceC25623t0M1089c = C0558f.m1089c(playlistEditViewModel.getEditState(), c25613qMo31819i);
            zIsEmptyState = playlistEditViewModel.isEmptyState(c25613qMo31819i, 0);
            Object obj4 = (EnumC11156j) interfaceC25623t0M1089c.getValue();
            c25613qMo31819i.mo31810P(-1248716363);
            zMo31809O = c25613qMo31819i.mo31809O(obj4);
            objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O) {
                objMo31795A = new C3040q(zIsEmptyState, playlistEditViewModel, interfaceC25623t0M1089c);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C3040q(zIsEmptyState, playlistEditViewModel, interfaceC25623t0M1089c);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21233l interfaceC21233l11 = (InterfaceC21233l) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1248698251);
            zMo31797C = c25613qMo31819i.mo31797C(playlistEditViewModel);
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C) {
                objMo31795A2 = new C0308c0(playlistEditViewModel, 11);
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = new C0308c0(playlistEditViewModel, 11);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC21233l interfaceC21233l12 = (InterfaceC21233l) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1248692528);
            zMo31797C2 = c25613qMo31819i.mo31797C(playlistEditViewModel);
            objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C2) {
                objMo31795A3 = new C5890J4(playlistEditViewModel, 5);
                c25613qMo31819i.mo31830t(objMo31795A3);
            } else {
                objMo31795A3 = new C5890J4(playlistEditViewModel, 5);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            int i19 = i13 & 7182;
            int i110 = i13 << 9;
            InterfaceC21233l<? super Integer, Unit> interfaceC21233l13 = interfaceC21233l4;
            AnthemBottomSheetKt.m19243a(interfaceC4280i, interfaceC21233l11, interfaceC21233l12, playlistAudioPreviewState, interfaceC21233l, bottomSheetState, (InterfaceC21233l) objMo31795A3, interfaceC21233l13, c25613qMo31819i, i19 | (57344 & i110) | (458752 & i110) | (i110 & 29360128));
            interfaceC21233l3 = interfaceC21233l13;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w7.h
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj5, Object obj6) {
                    ((Integer) obj6).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC21233l interfaceC21233l14 = interfaceC21233l3;
                    C24362i.m30552a(interfaceC4280i, interfaceC21233l, bottomSheetState, playlistAudioPreviewState, interfaceC21233l14, (InterfaceC25604n) obj5, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }
}
