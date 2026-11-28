package com.apple.android.music.library3;

import android.content.Context;
import android.view.View;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.actionsheet.C3413e;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library2.C3655m;
import com.apple.android.music.library3.librarypin.LibraryPinKt;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.CollectionItemView;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.library3.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3709s implements p308oi.a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f44771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f44772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LibraryComposeContentFragment f44773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f44774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List<MediaEntity> f44775e;

    /* JADX WARN: Multi-variable type inference failed */
    public C3709s(MediaEntity mediaEntity, boolean z10, LibraryComposeContentFragment libraryComposeContentFragment, int i10, List<? extends MediaEntity> list) {
        this.f44771a = mediaEntity;
        this.f44772b = z10;
        this.f44773c = libraryComposeContentFragment;
        this.f44774d = i10;
        this.f44775e = list;
    }

    @Override // p308oi.a
    public final Unit invoke() {
        int i10 = LibraryComposeContentFragment.f44381U;
        MediaEntity mediaEntity = this.f44771a;
        mediaEntity.getTitle();
        mediaEntity.getId();
        mediaEntity.getPersistentId();
        LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
        if (libraryAttributes != null) {
            libraryAttributes.getPinAction();
        }
        if (!this.f44772b) {
            float f10 = com.apple.android.music.library3.librarypin.l.f44711a;
            LibraryComposeContentFragment libraryComposeContentFragment = this.f44773c;
            libraryComposeContentFragment.setPlayActivityFeatureName("library / pins");
            if (libraryComposeContentFragment.getCurrentLibraryState() != LibraryState.LIBRARY_EDIT_PINS) {
                Context contextRequireContext = libraryComposeContentFragment.requireContext();
                kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
                C3492t0 c3492t0Z1 = libraryComposeContentFragment.z1(true);
                int contentType = mediaEntity.getContentType();
                List<MediaEntity> list = this.f44775e;
                int i11 = this.f44774d;
                if (contentType == 1 || mediaEntity.getContentType() == 36 || mediaEntity.getContentType() == 2) {
                    LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
                    Integer numValueOf = libraryAttributes2 != null ? Integer.valueOf(libraryAttributes2.getPinAction()) : null;
                    if (numValueOf != null && numValueOf.intValue() == 1) {
                        View viewRequireView = libraryComposeContentFragment.requireView();
                        kotlin.jvm.internal.l.f(viewRequireView, "requireView(...)");
                        ((C3655m) c3492t0Z1).j(mediaEntity, viewRequireView, 0, null);
                        com.apple.android.music.metrics.b.u(contextRequireContext, ClickEvent.ClickTargetType.pin, ClickEvent.ClickActionType.PLAY, mediaEntity.getId(), null, LibraryPinKt.e(mediaEntity, i11, list), C3413e.x0(mediaEntity.getContentType()), null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                    } else if (numValueOf != null && numValueOf.intValue() == 3) {
                        LibraryPinKt.d(mediaEntity, c3492t0Z1, contextRequireContext, i11, list);
                    }
                } else {
                    LibraryAttributes libraryAttributes3 = mediaEntity.getLibraryAttributes();
                    Integer numValueOf2 = libraryAttributes3 != null ? Integer.valueOf(libraryAttributes3.getPinAction()) : null;
                    if (numValueOf2 != null && numValueOf2.intValue() == 1) {
                        if (LibraryPinKt.g(mediaEntity)) {
                            CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null, true);
                            LibraryState currentLibraryState = libraryComposeContentFragment.getLibraryViewModel().getCurrentLibraryState();
                            if (collectionItemView instanceof ArtistCollectionItem) {
                                LibraryPinKt.h(collectionItemView, false, contextRequireContext, currentLibraryState);
                            } else {
                                com.apple.android.music.player.L0.N(collectionItemView, LibraryPinKt.c(currentLibraryState), contextRequireContext, true, "library / pins");
                            }
                            com.apple.android.music.metrics.b.u(contextRequireContext, ClickEvent.ClickTargetType.pin, ClickEvent.ClickActionType.PLAY, mediaEntity.getId(), null, LibraryPinKt.e(mediaEntity, i11, list), C3413e.x0(mediaEntity.getContentType()), null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        } else {
                            libraryComposeContentFragment.D1();
                        }
                    } else if (numValueOf2 != null && numValueOf2.intValue() == 2) {
                        if (LibraryPinKt.g(mediaEntity)) {
                            CollectionItemView collectionItemView2 = mediaEntity.toCollectionItemView(null, true);
                            LibraryState currentLibraryState2 = libraryComposeContentFragment.getLibraryViewModel().getCurrentLibraryState();
                            if (collectionItemView2 instanceof ArtistCollectionItem) {
                                LibraryPinKt.h(collectionItemView2, true, contextRequireContext, currentLibraryState2);
                            } else {
                                com.apple.android.music.player.L0.K(mediaEntity.toCollectionItemView(null), LibraryPinKt.c(currentLibraryState2), contextRequireContext, true, "library / pins");
                            }
                            com.apple.android.music.metrics.b.u(contextRequireContext, ClickEvent.ClickTargetType.pin, ClickEvent.ClickActionType.PLAY, mediaEntity.getId(), null, LibraryPinKt.e(mediaEntity, i11, list), C3413e.x0(mediaEntity.getContentType()), null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        } else {
                            libraryComposeContentFragment.D1();
                        }
                    } else if (numValueOf2 != null && numValueOf2.intValue() == 3) {
                        h9.a aVar = libraryComposeContentFragment.f44386T;
                        if (aVar != null) {
                            aVar.f59090W = libraryComposeContentFragment.isDownloadedMusicMode();
                        }
                        h9.a aVar2 = libraryComposeContentFragment.f44386T;
                        if (aVar2 != null) {
                            aVar2.f59093Z = libraryComposeContentFragment.isDownloadedMusicMode();
                        }
                        h9.a aVar3 = libraryComposeContentFragment.f44386T;
                        if (aVar3 != null) {
                            aVar3.f59095b0 = LibrarySections.ARTISTS;
                        }
                        if (aVar3 != null) {
                            aVar3.a0(MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null), libraryComposeContentFragment.requireView(), 0, null);
                        }
                        com.apple.android.music.metrics.b.u(contextRequireContext, ClickEvent.ClickTargetType.pin, ClickEvent.ClickActionType.NAVIGATE, mediaEntity.getId(), null, LibraryPinKt.e(mediaEntity, i11, list), C3413e.x0(mediaEntity.getContentType()), null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                    }
                }
            }
        }
        return Unit.f62964a;
    }
}
