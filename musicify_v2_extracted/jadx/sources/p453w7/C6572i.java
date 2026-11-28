package p453w7;

import Ba.c0;
import C4.f;
import K.C1552p;
import K.C1554q;
import O0.i;
import Sb.J4;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.g0;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.ui.modal.AnthemBottomSheetKt;
import com.apple.android.music.ui.modal.EnumC4126u0;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p308oi.l;
import p308oi.p;
import p337q7.j;
import p374s3.a;
import p393t3.b;
import p482xh.Q;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: renamed from: w7.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6572i {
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
    public static final void a(final i iVar, final l<? super Boolean, Unit> lVar, final Q<EnumC4126u0> bottomSheetState, final j playlistAudioPreviewState, l<? super Integer, Unit> lVar2, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        final l<? super Integer, Unit> lVar3;
        Object obj;
        l<? super Integer, Unit> lVar4;
        g0 g0VarA;
        a defaultViewModelCreationExtras;
        PlaylistEditViewModel playlistEditViewModel;
        InterfaceC7000t0 interfaceC7000t0C;
        boolean zIsEmptyState;
        boolean zO;
        Object objA;
        boolean zC;
        Object objA2;
        boolean zC2;
        Object objA3;
        Object objA4;
        S0 s0A0;
        kotlin.jvm.internal.l.g(bottomSheetState, "bottomSheetState");
        kotlin.jvm.internal.l.g(playlistAudioPreviewState, "playlistAudioPreviewState");
        C6994q c6994qI = interfaceC6988n.i(-1276997998);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i12 | (c6994qI.C(lVar) ? 32 : 16) | (c6994qI.O(bottomSheetState) ? 256 : 128) | (c6994qI.C(playlistAudioPreviewState) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        int i14 = i11 & 16;
        if (i14 == 0) {
            if ((i10 & 24576) == 0) {
                lVar3 = lVar2;
                i13 |= c6994qI.C(lVar3) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
            }
            if ((i13 & 9363) == 9362 || !c6994qI.j()) {
                obj = InterfaceC6988n.a.f86081a;
                if (i14 != 0) {
                    c6994qI.P(-1248723604);
                    objA4 = c6994qI.A();
                    if (objA4 == obj) {
                        objA4 = new C1552p(5);
                        c6994qI.t(objA4);
                    }
                    lVar4 = (l) objA4;
                    c6994qI.Y(false);
                } else {
                    lVar4 = lVar3;
                }
                g0VarA = p393t3.a.a(c6994qI);
                if (g0VarA == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                if (g0VarA instanceof InterfaceC2919q) {
                    defaultViewModelCreationExtras = ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras();
                } else {
                    defaultViewModelCreationExtras = a.C0822a.f75177b;
                }
                playlistEditViewModel = (PlaylistEditViewModel) b.a(G.f62970a.b(PlaylistEditViewModel.class), g0VarA, defaultViewModelCreationExtras, c6994qI);
                interfaceC7000t0C = f.c(playlistEditViewModel.getEditState(), c6994qI);
                zIsEmptyState = playlistEditViewModel.isEmptyState(c6994qI, 0);
                Object obj2 = (com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0C.getValue();
                c6994qI.P(-1248716363);
                zO = c6994qI.O(obj2);
                objA = c6994qI.A();
                if (zO || objA == obj) {
                    objA = new C1554q(zIsEmptyState, playlistEditViewModel, interfaceC7000t0C);
                    c6994qI.t(objA);
                }
                l lVar5 = (l) objA;
                c6994qI.Y(false);
                c6994qI.P(-1248698251);
                zC = c6994qI.C(playlistEditViewModel);
                objA2 = c6994qI.A();
                if (zC || objA2 == obj) {
                    objA2 = new c0(playlistEditViewModel, 11);
                    c6994qI.t(objA2);
                }
                l lVar6 = (l) objA2;
                c6994qI.Y(false);
                c6994qI.P(-1248692528);
                zC2 = c6994qI.C(playlistEditViewModel);
                objA3 = c6994qI.A();
                if (zC2 || objA3 == obj) {
                    objA3 = new J4(playlistEditViewModel, 5);
                    c6994qI.t(objA3);
                }
                c6994qI.Y(false);
                int i15 = i13 & 7182;
                int i16 = i13 << 9;
                l<? super Integer, Unit> lVar7 = lVar4;
                AnthemBottomSheetKt.a(iVar, lVar5, lVar6, playlistAudioPreviewState, lVar, bottomSheetState, (l) objA3, lVar7, c6994qI, i15 | (57344 & i16) | (458752 & i16) | (i16 & 29360128));
                lVar3 = lVar7;
            } else {
                c6994qI.I();
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w7.h
                    @Override // p308oi.p
                    public final Object invoke(Object obj3, Object obj4) {
                        ((Integer) obj4).getClass();
                        int iM = o.m(i10 | 1);
                        l lVar8 = lVar3;
                        C6572i.a(iVar, lVar, bottomSheetState, playlistAudioPreviewState, lVar8, (InterfaceC6988n) obj3, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i13 |= 24576;
        lVar3 = lVar2;
        if ((i13 & 9363) == 9362) {
            obj = InterfaceC6988n.a.f86081a;
            if (i14 != 0) {
                c6994qI.P(-1248723604);
                objA4 = c6994qI.A();
                if (objA4 == obj) {
                    objA4 = new C1552p(5);
                    c6994qI.t(objA4);
                }
                lVar4 = (l) objA4;
                c6994qI.Y(false);
            } else {
                lVar4 = lVar3;
            }
            g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            if (g0VarA instanceof InterfaceC2919q) {
                defaultViewModelCreationExtras = ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras();
            } else {
                defaultViewModelCreationExtras = a.C0822a.f75177b;
            }
            playlistEditViewModel = (PlaylistEditViewModel) b.a(G.f62970a.b(PlaylistEditViewModel.class), g0VarA, defaultViewModelCreationExtras, c6994qI);
            interfaceC7000t0C = f.c(playlistEditViewModel.getEditState(), c6994qI);
            zIsEmptyState = playlistEditViewModel.isEmptyState(c6994qI, 0);
            Object obj3 = (com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0C.getValue();
            c6994qI.P(-1248716363);
            zO = c6994qI.O(obj3);
            objA = c6994qI.A();
            if (zO) {
                objA = new C1554q(zIsEmptyState, playlistEditViewModel, interfaceC7000t0C);
                c6994qI.t(objA);
            } else {
                objA = new C1554q(zIsEmptyState, playlistEditViewModel, interfaceC7000t0C);
                c6994qI.t(objA);
            }
            l lVar8 = (l) objA;
            c6994qI.Y(false);
            c6994qI.P(-1248698251);
            zC = c6994qI.C(playlistEditViewModel);
            objA2 = c6994qI.A();
            if (zC) {
                objA2 = new c0(playlistEditViewModel, 11);
                c6994qI.t(objA2);
            } else {
                objA2 = new c0(playlistEditViewModel, 11);
                c6994qI.t(objA2);
            }
            l lVar9 = (l) objA2;
            c6994qI.Y(false);
            c6994qI.P(-1248692528);
            zC2 = c6994qI.C(playlistEditViewModel);
            objA3 = c6994qI.A();
            if (zC2) {
                objA3 = new J4(playlistEditViewModel, 5);
                c6994qI.t(objA3);
            } else {
                objA3 = new J4(playlistEditViewModel, 5);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            int i17 = i13 & 7182;
            int i18 = i13 << 9;
            l<? super Integer, Unit> lVar10 = lVar4;
            AnthemBottomSheetKt.a(iVar, lVar8, lVar9, playlistAudioPreviewState, lVar, bottomSheetState, (l) objA3, lVar10, c6994qI, i17 | (57344 & i18) | (458752 & i18) | (i18 & 29360128));
            lVar3 = lVar10;
        } else {
            obj = InterfaceC6988n.a.f86081a;
            if (i14 != 0) {
                c6994qI.P(-1248723604);
                objA4 = c6994qI.A();
                if (objA4 == obj) {
                    objA4 = new C1552p(5);
                    c6994qI.t(objA4);
                }
                lVar4 = (l) objA4;
                c6994qI.Y(false);
            } else {
                lVar4 = lVar3;
            }
            g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            if (g0VarA instanceof InterfaceC2919q) {
                defaultViewModelCreationExtras = ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras();
            } else {
                defaultViewModelCreationExtras = a.C0822a.f75177b;
            }
            playlistEditViewModel = (PlaylistEditViewModel) b.a(G.f62970a.b(PlaylistEditViewModel.class), g0VarA, defaultViewModelCreationExtras, c6994qI);
            interfaceC7000t0C = f.c(playlistEditViewModel.getEditState(), c6994qI);
            zIsEmptyState = playlistEditViewModel.isEmptyState(c6994qI, 0);
            Object obj4 = (com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0C.getValue();
            c6994qI.P(-1248716363);
            zO = c6994qI.O(obj4);
            objA = c6994qI.A();
            if (zO) {
                objA = new C1554q(zIsEmptyState, playlistEditViewModel, interfaceC7000t0C);
                c6994qI.t(objA);
            } else {
                objA = new C1554q(zIsEmptyState, playlistEditViewModel, interfaceC7000t0C);
                c6994qI.t(objA);
            }
            l lVar11 = (l) objA;
            c6994qI.Y(false);
            c6994qI.P(-1248698251);
            zC = c6994qI.C(playlistEditViewModel);
            objA2 = c6994qI.A();
            if (zC) {
                objA2 = new c0(playlistEditViewModel, 11);
                c6994qI.t(objA2);
            } else {
                objA2 = new c0(playlistEditViewModel, 11);
                c6994qI.t(objA2);
            }
            l lVar12 = (l) objA2;
            c6994qI.Y(false);
            c6994qI.P(-1248692528);
            zC2 = c6994qI.C(playlistEditViewModel);
            objA3 = c6994qI.A();
            if (zC2) {
                objA3 = new J4(playlistEditViewModel, 5);
                c6994qI.t(objA3);
            } else {
                objA3 = new J4(playlistEditViewModel, 5);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            int i19 = i13 & 7182;
            int i110 = i13 << 9;
            l<? super Integer, Unit> lVar13 = lVar4;
            AnthemBottomSheetKt.a(iVar, lVar11, lVar12, playlistAudioPreviewState, lVar, bottomSheetState, (l) objA3, lVar13, c6994qI, i19 | (57344 & i110) | (458752 & i110) | (i110 & 29360128));
            lVar3 = lVar13;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w7.h
                @Override // p308oi.p
                public final Object invoke(Object obj5, Object obj6) {
                    ((Integer) obj6).getClass();
                    int iM = o.m(i10 | 1);
                    l lVar14 = lVar3;
                    C6572i.a(iVar, lVar, bottomSheetState, playlistAudioPreviewState, lVar14, (InterfaceC6988n) obj5, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
