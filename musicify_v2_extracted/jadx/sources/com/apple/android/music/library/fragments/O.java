package com.apple.android.music.library.fragments;

import android.content.Context;
import androidx.lifecycle.AbstractC2922u;
import com.apple.android.music.common.actionsheet.C3413e;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library3.librarypin.LibraryPinKt;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.L0;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O implements p308oi.a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LibraryPinsFragment f43952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f43953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f43954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<List<MediaEntity>> f43955d;

    public O(LibraryPinsFragment libraryPinsFragment, MediaEntity mediaEntity, int i10, InterfaceC7000t0<List<MediaEntity>> interfaceC7000t0) {
        this.f43952a = libraryPinsFragment;
        this.f43953b = mediaEntity;
        this.f43954c = i10;
        this.f43955d = interfaceC7000t0;
    }

    @Override // p308oi.a
    public final Unit invoke() {
        Context context;
        int i10 = LibraryPinsFragment.f43875Q;
        List<MediaEntity> value = this.f43955d.getValue();
        LibraryPinsFragment libraryPinsFragment = this.f43952a;
        if (!libraryPinsFragment.z1().isEditMode() && (context = libraryPinsFragment.getContext()) != null && libraryPinsFragment.getViewLifecycleOwner().getLifecycle().b().a(AbstractC2922u.b.STARTED)) {
            MediaEntity mediaEntity = this.f43953b;
            int contentType = mediaEntity.getContentType();
            int i11 = this.f43954c;
            if (contentType == 1 || mediaEntity.getContentType() == 36 || mediaEntity.getContentType() == 2) {
                LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
                Integer numValueOf = libraryAttributes != null ? Integer.valueOf(libraryAttributes.getPinAction()) : null;
                if (numValueOf != null && numValueOf.intValue() == 1) {
                    U u9 = libraryPinsFragment.f43879x;
                    if (u9 != null) {
                        u9.a0(MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null), libraryPinsFragment.requireView(), 0, null);
                    }
                    com.apple.android.music.metrics.b.u(context, ClickEvent.ClickTargetType.pin, ClickEvent.ClickActionType.PLAY, mediaEntity.getId(), null, LibraryPinKt.e(mediaEntity, i11, value), C3413e.x0(mediaEntity.getContentType()), null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                } else if (numValueOf != null && numValueOf.intValue() == 3) {
                    LibraryPinKt.d(mediaEntity, libraryPinsFragment.f43879x, context, i11, value);
                }
            } else {
                LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
                Integer numValueOf2 = libraryAttributes2 != null ? Integer.valueOf(libraryAttributes2.getPinAction()) : null;
                if (numValueOf2 != null && numValueOf2.intValue() == 1) {
                    CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null, true);
                    if (LibraryPinKt.g(mediaEntity)) {
                        if (collectionItemView instanceof ArtistCollectionItem) {
                            LibraryPinKt.h(collectionItemView, false, context, libraryPinsFragment.getLibraryViewModel().getCurrentLibraryState());
                        } else {
                            F9.a aVarC = LibraryPinKt.c(libraryPinsFragment.getLibraryViewModel().getCurrentLibraryState());
                            float f10 = com.apple.android.music.library3.librarypin.l.f44711a;
                            L0.N(collectionItemView, aVarC, context, true, "library / pins");
                        }
                        com.apple.android.music.metrics.b.u(context, ClickEvent.ClickTargetType.pin, ClickEvent.ClickActionType.PLAY, mediaEntity.getId(), null, LibraryPinKt.e(mediaEntity, i11, value), C3413e.x0(mediaEntity.getContentType()), null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                    } else {
                        libraryPinsFragment.B1();
                    }
                } else if (numValueOf2 != null && numValueOf2.intValue() == 2) {
                    CollectionItemView collectionItemView2 = mediaEntity.toCollectionItemView(null, true);
                    if (LibraryPinKt.g(mediaEntity)) {
                        if (collectionItemView2 instanceof ArtistCollectionItem) {
                            LibraryPinKt.h(collectionItemView2, true, context, libraryPinsFragment.getLibraryViewModel().getCurrentLibraryState());
                        } else {
                            CollectionItemView collectionItemView3 = mediaEntity.toCollectionItemView(null);
                            F9.a aVarC2 = LibraryPinKt.c(libraryPinsFragment.getLibraryViewModel().getCurrentLibraryState());
                            float f11 = com.apple.android.music.library3.librarypin.l.f44711a;
                            L0.K(collectionItemView3, aVarC2, context, true, "library / pins");
                        }
                        com.apple.android.music.metrics.b.u(context, ClickEvent.ClickTargetType.pin, ClickEvent.ClickActionType.PLAY, mediaEntity.getId(), null, LibraryPinKt.e(mediaEntity, i11, value), C3413e.x0(mediaEntity.getContentType()), null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                    } else {
                        libraryPinsFragment.B1();
                    }
                } else if (numValueOf2 != null && numValueOf2.intValue() == 3) {
                    h9.a aVar = libraryPinsFragment.f43880y;
                    if (aVar != null) {
                        aVar.f59090W = libraryPinsFragment.isDownloadedMusicMode();
                    }
                    h9.a aVar2 = libraryPinsFragment.f43880y;
                    if (aVar2 != null) {
                        aVar2.f59093Z = libraryPinsFragment.isDownloadedMusicMode();
                    }
                    h9.a aVar3 = libraryPinsFragment.f43880y;
                    if (aVar3 != null) {
                        aVar3.f59095b0 = LibrarySections.ARTISTS;
                    }
                    if (aVar3 != null) {
                        aVar3.a0(MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null), libraryPinsFragment.requireView(), 0, null);
                    }
                    com.apple.android.music.metrics.b.u(context, ClickEvent.ClickTargetType.pin, ClickEvent.ClickActionType.NAVIGATE, mediaEntity.getId(), null, LibraryPinKt.e(mediaEntity, i11, value), C3413e.x0(mediaEntity.getContentType()), null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                }
            }
        }
        return Unit.f62964a;
    }
}
