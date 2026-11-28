package com.apple.android.music.library3;

import android.content.Context;
import android.view.View;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.actionsheet.C11663e;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library2.C12863m;
import com.apple.android.music.library3.librarypin.C13014l;
import com.apple.android.music.library3.librarypin.LibraryPinKt;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.C13606L0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p670h9.C18886a;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.library3.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13032s implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaEntity f46002a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f46003b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ LibraryComposeContentFragment f46004c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f46005d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ List<MediaEntity> f46006e;

    /* JADX WARN: Multi-variable type inference failed */
    public C13032s(MediaEntity mediaEntity, boolean z10, LibraryComposeContentFragment libraryComposeContentFragment, int i10, List<? extends MediaEntity> list) {
        this.f46002a = mediaEntity;
        this.f46003b = z10;
        this.f46004c = libraryComposeContentFragment;
        this.f46005d = i10;
        this.f46006e = list;
    }

    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        int i10 = LibraryComposeContentFragment.f45610U;
        MediaEntity mediaEntity = this.f46002a;
        mediaEntity.getTitle();
        mediaEntity.getId();
        mediaEntity.getPersistentId();
        LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
        if (libraryAttributes != null) {
            libraryAttributes.getPinAction();
        }
        if (!this.f46003b) {
            float f10 = C13014l.f45942a;
            LibraryComposeContentFragment libraryComposeContentFragment = this.f46004c;
            libraryComposeContentFragment.setPlayActivityFeatureName("library / pins");
            if (libraryComposeContentFragment.getCurrentLibraryState() != LibraryState.LIBRARY_EDIT_PINS) {
                Context contextRequireContext = libraryComposeContentFragment.requireContext();
                C19981l.m26524f(contextRequireContext, "requireContext(...)");
                C11950t0 c11950t0Mo16655z1 = libraryComposeContentFragment.mo16655z1(true);
                int contentType = mediaEntity.getContentType();
                List<MediaEntity> list = this.f46006e;
                int i11 = this.f46005d;
                if (contentType == 1 || mediaEntity.getContentType() == 36 || mediaEntity.getContentType() == 2) {
                    LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
                    Integer numValueOf = libraryAttributes2 != null ? Integer.valueOf(libraryAttributes2.getPinAction()) : null;
                    if (numValueOf != null && numValueOf.intValue() == 1) {
                        View viewRequireView = libraryComposeContentFragment.requireView();
                        C19981l.m26524f(viewRequireView, "requireView(...)");
                        ((C12863m) c11950t0Mo16655z1).mo2719j(mediaEntity, viewRequireView, 0, null);
                        EnumC13331b.m16922u(contextRequireContext, ClickEvent.ClickTargetType.pin, ClickEvent.ClickActionType.PLAY, mediaEntity.getId(), null, LibraryPinKt.m16715e(mediaEntity, i11, list), C11663e.m15923x0(mediaEntity.getContentType()), null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                    } else if (numValueOf != null && numValueOf.intValue() == 3) {
                        LibraryPinKt.m16714d(mediaEntity, c11950t0Mo16655z1, contextRequireContext, i11, list);
                    }
                } else {
                    LibraryAttributes libraryAttributes3 = mediaEntity.getLibraryAttributes();
                    Integer numValueOf2 = libraryAttributes3 != null ? Integer.valueOf(libraryAttributes3.getPinAction()) : null;
                    if (numValueOf2 != null && numValueOf2.intValue() == 1) {
                        if (LibraryPinKt.m16717g(mediaEntity)) {
                            CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null, true);
                            LibraryState currentLibraryState = libraryComposeContentFragment.getLibraryViewModel().getCurrentLibraryState();
                            if (collectionItemView instanceof ArtistCollectionItem) {
                                LibraryPinKt.m16718h(collectionItemView, false, contextRequireContext, currentLibraryState);
                            } else {
                                C13606L0.m17219N(collectionItemView, LibraryPinKt.m16713c(currentLibraryState), contextRequireContext, true, "library / pins");
                            }
                            EnumC13331b.m16922u(contextRequireContext, ClickEvent.ClickTargetType.pin, ClickEvent.ClickActionType.PLAY, mediaEntity.getId(), null, LibraryPinKt.m16715e(mediaEntity, i11, list), C11663e.m15923x0(mediaEntity.getContentType()), null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        } else {
                            libraryComposeContentFragment.m16649D1();
                        }
                    } else if (numValueOf2 != null && numValueOf2.intValue() == 2) {
                        if (LibraryPinKt.m16717g(mediaEntity)) {
                            CollectionItemView collectionItemView2 = mediaEntity.toCollectionItemView(null, true);
                            LibraryState currentLibraryState2 = libraryComposeContentFragment.getLibraryViewModel().getCurrentLibraryState();
                            if (collectionItemView2 instanceof ArtistCollectionItem) {
                                LibraryPinKt.m16718h(collectionItemView2, true, contextRequireContext, currentLibraryState2);
                            } else {
                                C13606L0.m17216K(mediaEntity.toCollectionItemView(null), LibraryPinKt.m16713c(currentLibraryState2), contextRequireContext, true, "library / pins");
                            }
                            EnumC13331b.m16922u(contextRequireContext, ClickEvent.ClickTargetType.pin, ClickEvent.ClickActionType.PLAY, mediaEntity.getId(), null, LibraryPinKt.m16715e(mediaEntity, i11, list), C11663e.m15923x0(mediaEntity.getContentType()), null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        } else {
                            libraryComposeContentFragment.m16649D1();
                        }
                    } else if (numValueOf2 != null && numValueOf2.intValue() == 3) {
                        C18886a c18886a = libraryComposeContentFragment.f45615T;
                        if (c18886a != null) {
                            c18886a.f60650W = libraryComposeContentFragment.isDownloadedMusicMode();
                        }
                        C18886a c18886a2 = libraryComposeContentFragment.f45615T;
                        if (c18886a2 != null) {
                            c18886a2.f60653Z = libraryComposeContentFragment.isDownloadedMusicMode();
                        }
                        C18886a c18886a3 = libraryComposeContentFragment.f45615T;
                        if (c18886a3 != null) {
                            c18886a3.f60655b0 = LibrarySections.ARTISTS;
                        }
                        if (c18886a3 != null) {
                            c18886a3.m16077a0(MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null), libraryComposeContentFragment.requireView(), 0, null);
                        }
                        EnumC13331b.m16922u(contextRequireContext, ClickEvent.ClickTargetType.pin, ClickEvent.ClickActionType.NAVIGATE, mediaEntity.getId(), null, LibraryPinKt.m16715e(mediaEntity, i11, list), C11663e.m15923x0(mediaEntity.getContentType()), null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                    }
                }
            }
        }
        return Unit.f64582a;
    }
}
