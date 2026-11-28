package Ck;

import android.app.Activity;
import android.content.Intent;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl;
import com.apple.android.music.settings.fragment.GiftCardRedeemDialog;
import com.apple.android.music.ui.modal.U0;
import java.util.Objects;
import kotlin.Unit;
import p312p1.InterfaceC5645a1;
import p446w0.E1;
import p446w0.N4;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Ck.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1036v implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2427b;

    public /* synthetic */ C1036v(Object obj, int i10) {
        this.f2426a = i10;
        this.f2427b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00ed  */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        MediaLibrary.MediaLibraryState mediaLibraryState;
        Activity activity;
        Object obj2 = this.f2427b;
        switch (this.f2426a) {
            case 0:
                p252m1.A it = (p252m1.A) obj;
                kotlin.jvm.internal.l.g(it, "it");
                ((InterfaceC7000t0) obj2).setValue(new U0.c(it.I(0L)));
                return Unit.f62964a;
            case 1:
                ((p311p0.p0) obj2).r();
                return Unit.f62964a;
            case 2:
                if (((Throwable) obj) != null) {
                    PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                }
                PlaylistFragment playlistFragment = (PlaylistFragment) obj2;
                PlaylistPageController playlistPageController = playlistFragment.f38940g;
                if (playlistPageController == null) {
                    kotlin.jvm.internal.l.m("playlistPageController");
                    throw null;
                }
                playlistPageController.onDragOverScrollEnded();
                playlistFragment.f38920Q = null;
                return Unit.f62964a;
            case 3:
                UpdateLibraryEvent event = (UpdateLibraryEvent) obj;
                com.apple.android.music.library2.J.a aVar2 = com.apple.android.music.library2.J.f44065t;
                kotlin.jvm.internal.l.g(event, "event");
                int i10 = event.f37761a;
                com.apple.android.music.library2.J j10 = (com.apple.android.music.library2.J) obj2;
                if (i10 == 0 || i10 == 31 || i10 == 3) {
                    if (F9.o.t()) {
                        j10.F();
                    }
                    if (i10 == 31) {
                        j10.showLoader(false);
                        j10.g0();
                        j10.H(event);
                    }
                    return Unit.f62964a;
                }
                if (i10 != 50) {
                    j10.S(event);
                }
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 == null || (mediaLibraryState = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37779h) == null) {
                    j10.getClass();
                    return Unit.f62964a;
                }
                j10.getClass();
                j10.I0(mediaLibraryState);
                mediaLibraryState.toString();
                if (j10.I0(mediaLibraryState)) {
                    if (i10 == 50) {
                        MediaLibrary mediaLibraryD1 = com.apple.android.medialibrary.library.a.d0();
                        if (mediaLibraryD1 != null && ((com.apple.android.medialibrary.library.a) mediaLibraryD1).E()) {
                            j10.removeErrorPage();
                            j10.H(event);
                            return Unit.f62964a;
                        }
                    } else if (i10 == 61) {
                        j10.F();
                    }
                    if (mediaLibraryState == MediaLibrary.MediaLibraryState.ERROR) {
                        j10.k(null, null, null, true);
                        return Unit.f62964a;
                    }
                    j10.f0(event);
                } else {
                    if (mediaLibraryState == MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS) {
                        if (i10 != 5) {
                            if (i10 == 23) {
                                j10.showLoader(false);
                            } else if (i10 != 19 && i10 != 20) {
                                switch (i10) {
                                    case 12:
                                        j10.showLoader(false);
                                }
                            }
                            break;
                        }
                        j10.n(event);
                        return Unit.f62964a;
                    }
                    if (i10 == 30) {
                        j10.F();
                    } else if (i10 == 31) {
                        j10.showLoader(false);
                        j10.F();
                        j10.g0();
                    } else if (i10 == 50 || i10 == 51) {
                        j10.g0();
                    } else if (i10 == 60) {
                        j10.F();
                    }
                }
                if (i10 == 30 && (activity = j10.getActivity()) != null) {
                    activity.invalidateOptionsMenu();
                }
                j10.H(event);
                return Unit.f62964a;
            case 4:
                return MediaApiRepositoryImpl.queryLibraryEntityMetadata$lambda$3((MediaApiRepositoryImpl) obj2, (Throwable) obj);
            case 5:
                GiftCardRedeemDialog giftCardRedeemDialog = (GiftCardRedeemDialog) obj2;
                giftCardRedeemDialog.d1().getFlowInterrupted();
                Objects.toString((Intent) obj);
                if (giftCardRedeemDialog.d1().getFlowInterrupted()) {
                    giftCardRedeemDialog.d1().resumeRedeemFlow();
                }
                return Unit.f62964a;
            case 6:
                p506z0.S DisposableEffect = (p506z0.S) obj;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                return new U0((InterfaceC5645a1) obj2, 0);
            case 7:
                p088dk.a buildSerialDescriptor = (p088dk.a) obj;
                kotlin.jvm.internal.l.g(buildSerialDescriptor, "$this$buildSerialDescriptor");
                ((fk.Z) obj2).getClass();
                buildSerialDescriptor.f56941b = p042bi.x.f36258a;
                return Unit.f62964a;
            default:
                return Boolean.valueOf(kotlin.jvm.internal.l.c(((E1) obj).f78096a, (N4) obj2));
        }
    }
}
