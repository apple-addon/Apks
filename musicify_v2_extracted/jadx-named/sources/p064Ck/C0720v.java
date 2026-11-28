package p064Ck;

import android.app.Activity;
import android.content.Intent;
import bi.C10085x;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.library2.InterfaceC12784J;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl;
import com.apple.android.music.p586ui.modal.C15401U0;
import com.apple.android.music.settings.fragment.GiftCardRedeemDialog;
import dk.C18173a;
import fk.C18536Z;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1369o;
import p419U0.C6543c;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21233l;
import p807p0.C21353p0;
import p808p1.InterfaceC21430a1;
import p920w0.C23894E1;
import p920w0.InterfaceC23960N4;
import p984z0.C25549S;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ck.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0720v implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2425a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2426b;

    public /* synthetic */ C0720v(Object obj, int i10) {
        this.f2425a = i10;
        this.f2426b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00ed  */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        MediaLibrary.MediaLibraryState mediaLibraryState;
        Activity activity;
        Object obj2 = this.f2426b;
        switch (this.f2425a) {
            case 0:
                InterfaceC20458A it = (InterfaceC20458A) obj;
                C19981l.m26525g(it, "it");
                ((InterfaceC25623t0) obj2).setValue(new C6543c(it.mo26995I(0L)));
                return Unit.f64582a;
            case 1:
                ((C21353p0) obj2).m28125r();
                return Unit.f64582a;
            case 2:
                if (((Throwable) obj) != null) {
                    PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                }
                PlaylistFragment playlistFragment = (PlaylistFragment) obj2;
                PlaylistPageController playlistPageController = playlistFragment.f40112g;
                if (playlistPageController == null) {
                    C19981l.m26531m("playlistPageController");
                    throw null;
                }
                playlistPageController.onDragOverScrollEnded();
                playlistFragment.f40092Q = null;
                return Unit.f64582a;
            case 3:
                UpdateLibraryEvent event = (UpdateLibraryEvent) obj;
                InterfaceC12784J.a aVar = InterfaceC12784J.f45292t;
                C19981l.m26525g(event, "event");
                int i10 = event.f38354a;
                InterfaceC12784J interfaceC12784J = (InterfaceC12784J) obj2;
                if (i10 == 0 || i10 == 31 || i10 == 3) {
                    if (C1369o.m2323t()) {
                        interfaceC12784J.mo16542F();
                    }
                    if (i10 == 31) {
                        interfaceC12784J.showLoader(false);
                        interfaceC12784J.mo16579g0();
                        interfaceC12784J.m16544H(event);
                    }
                    return Unit.f64582a;
                }
                if (i10 != 50) {
                    interfaceC12784J.mo16558S(event);
                }
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 == null || (mediaLibraryState = ((C10503a) mediaLibraryM15114d0).f38372h) == null) {
                    interfaceC12784J.getClass();
                    return Unit.f64582a;
                }
                interfaceC12784J.getClass();
                interfaceC12784J.m16547I0(mediaLibraryState);
                mediaLibraryState.toString();
                if (interfaceC12784J.m16547I0(mediaLibraryState)) {
                    if (i10 == 50) {
                        MediaLibrary mediaLibraryM15114d1 = C10503a.m15114d0();
                        if (mediaLibraryM15114d1 != null && ((C10503a) mediaLibraryM15114d1).mo2670E()) {
                            interfaceC12784J.removeErrorPage();
                            interfaceC12784J.m16544H(event);
                            return Unit.f64582a;
                        }
                    } else if (i10 == 61) {
                        interfaceC12784J.mo16542F();
                    }
                    if (mediaLibraryState == MediaLibrary.MediaLibraryState.ERROR) {
                        interfaceC12784J.mo16582k(null, null, null, true);
                        return Unit.f64582a;
                    }
                    interfaceC12784J.m16578f0(event);
                } else {
                    if (mediaLibraryState == MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS) {
                        if (i10 != 5) {
                            if (i10 == 23) {
                                interfaceC12784J.showLoader(false);
                            } else if (i10 != 19 && i10 != 20) {
                                switch (i10) {
                                    case 12:
                                        interfaceC12784J.showLoader(false);
                                }
                            }
                            break;
                        }
                        interfaceC12784J.mo16585n(event);
                        return Unit.f64582a;
                    }
                    if (i10 == 30) {
                        interfaceC12784J.mo16542F();
                    } else if (i10 == 31) {
                        interfaceC12784J.showLoader(false);
                        interfaceC12784J.mo16542F();
                        interfaceC12784J.mo16579g0();
                    } else if (i10 == 50 || i10 == 51) {
                        interfaceC12784J.mo16579g0();
                    } else if (i10 == 60) {
                        interfaceC12784J.mo16542F();
                    }
                }
                if (i10 == 30 && (activity = interfaceC12784J.getActivity()) != null) {
                    activity.invalidateOptionsMenu();
                }
                interfaceC12784J.m16544H(event);
                return Unit.f64582a;
            case 4:
                return MediaApiRepositoryImpl.queryLibraryEntityMetadata$lambda$3((MediaApiRepositoryImpl) obj2, (Throwable) obj);
            case 5:
                GiftCardRedeemDialog giftCardRedeemDialog = (GiftCardRedeemDialog) obj2;
                giftCardRedeemDialog.m18963d1().getFlowInterrupted();
                Objects.toString((Intent) obj);
                if (giftCardRedeemDialog.m18963d1().getFlowInterrupted()) {
                    giftCardRedeemDialog.m18963d1().resumeRedeemFlow();
                }
                return Unit.f64582a;
            case 6:
                C25549S DisposableEffect = (C25549S) obj;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                return new C15401U0((InterfaceC21430a1) obj2, 0);
            case 7:
                C18173a buildSerialDescriptor = (C18173a) obj;
                C19981l.m26525g(buildSerialDescriptor, "$this$buildSerialDescriptor");
                ((C18536Z) obj2).getClass();
                buildSerialDescriptor.f58452b = C10085x.f36819a;
                return Unit.f64582a;
            default:
                return Boolean.valueOf(C19981l.m26521c(((C23894E1) obj).f79865a, (InterfaceC23960N4) obj2));
        }
    }
}
