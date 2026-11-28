package com.apple.android.music.library.fragments;

import android.content.Context;
import androidx.lifecycle.AbstractC9187u;
import com.apple.android.music.common.actionsheet.C11663e;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.model.LibrarySections;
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
import p118F9.C1355a;
import p670h9.C18886a;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12726O implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LibraryPinsFragment f45178a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f45179b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f45180c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0<List<MediaEntity>> f45181d;

    public C12726O(LibraryPinsFragment libraryPinsFragment, MediaEntity mediaEntity, int i10, InterfaceC25623t0<List<MediaEntity>> interfaceC25623t0) {
        this.f45178a = libraryPinsFragment;
        this.f45179b = mediaEntity;
        this.f45180c = i10;
        this.f45181d = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        Context context;
        int i10 = LibraryPinsFragment.f45101Q;
        List<MediaEntity> value = this.f45181d.getValue();
        LibraryPinsFragment libraryPinsFragment = this.f45178a;
        if (!libraryPinsFragment.m16518z1().isEditMode() && (context = libraryPinsFragment.getContext()) != null && libraryPinsFragment.getViewLifecycleOwner().getLifecycle().mo12770b().m12827a(AbstractC9187u.b.STARTED)) {
            MediaEntity mediaEntity = this.f45179b;
            int contentType = mediaEntity.getContentType();
            int i11 = this.f45180c;
            if (contentType == 1 || mediaEntity.getContentType() == 36 || mediaEntity.getContentType() == 2) {
                LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
                Integer numValueOf = libraryAttributes != null ? Integer.valueOf(libraryAttributes.getPinAction()) : null;
                if (numValueOf != null && numValueOf.intValue() == 1) {
                    C12731U c12731u = libraryPinsFragment.f45105x;
                    if (c12731u != null) {
                        c12731u.m16077a0(MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null), libraryPinsFragment.requireView(), 0, null);
                    }
                    EnumC13331b.m16922u(context, ClickEvent.ClickTargetType.pin, ClickEvent.ClickActionType.PLAY, mediaEntity.getId(), null, LibraryPinKt.m16715e(mediaEntity, i11, value), C11663e.m15923x0(mediaEntity.getContentType()), null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                } else if (numValueOf != null && numValueOf.intValue() == 3) {
                    LibraryPinKt.m16714d(mediaEntity, libraryPinsFragment.f45105x, context, i11, value);
                }
            } else {
                LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
                Integer numValueOf2 = libraryAttributes2 != null ? Integer.valueOf(libraryAttributes2.getPinAction()) : null;
                if (numValueOf2 != null && numValueOf2.intValue() == 1) {
                    CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null, true);
                    if (LibraryPinKt.m16717g(mediaEntity)) {
                        if (collectionItemView instanceof ArtistCollectionItem) {
                            LibraryPinKt.m16718h(collectionItemView, false, context, libraryPinsFragment.getLibraryViewModel().getCurrentLibraryState());
                        } else {
                            C1355a c1355aM16713c = LibraryPinKt.m16713c(libraryPinsFragment.getLibraryViewModel().getCurrentLibraryState());
                            float f10 = C13014l.f45942a;
                            C13606L0.m17219N(collectionItemView, c1355aM16713c, context, true, "library / pins");
                        }
                        EnumC13331b.m16922u(context, ClickEvent.ClickTargetType.pin, ClickEvent.ClickActionType.PLAY, mediaEntity.getId(), null, LibraryPinKt.m16715e(mediaEntity, i11, value), C11663e.m15923x0(mediaEntity.getContentType()), null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                    } else {
                        libraryPinsFragment.m16514B1();
                    }
                } else if (numValueOf2 != null && numValueOf2.intValue() == 2) {
                    CollectionItemView collectionItemView2 = mediaEntity.toCollectionItemView(null, true);
                    if (LibraryPinKt.m16717g(mediaEntity)) {
                        if (collectionItemView2 instanceof ArtistCollectionItem) {
                            LibraryPinKt.m16718h(collectionItemView2, true, context, libraryPinsFragment.getLibraryViewModel().getCurrentLibraryState());
                        } else {
                            CollectionItemView collectionItemView3 = mediaEntity.toCollectionItemView(null);
                            C1355a c1355aM16713c2 = LibraryPinKt.m16713c(libraryPinsFragment.getLibraryViewModel().getCurrentLibraryState());
                            float f11 = C13014l.f45942a;
                            C13606L0.m17216K(collectionItemView3, c1355aM16713c2, context, true, "library / pins");
                        }
                        EnumC13331b.m16922u(context, ClickEvent.ClickTargetType.pin, ClickEvent.ClickActionType.PLAY, mediaEntity.getId(), null, LibraryPinKt.m16715e(mediaEntity, i11, value), C11663e.m15923x0(mediaEntity.getContentType()), null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                    } else {
                        libraryPinsFragment.m16514B1();
                    }
                } else if (numValueOf2 != null && numValueOf2.intValue() == 3) {
                    C18886a c18886a = libraryPinsFragment.f45106y;
                    if (c18886a != null) {
                        c18886a.f60650W = libraryPinsFragment.isDownloadedMusicMode();
                    }
                    C18886a c18886a2 = libraryPinsFragment.f45106y;
                    if (c18886a2 != null) {
                        c18886a2.f60653Z = libraryPinsFragment.isDownloadedMusicMode();
                    }
                    C18886a c18886a3 = libraryPinsFragment.f45106y;
                    if (c18886a3 != null) {
                        c18886a3.f60655b0 = LibrarySections.ARTISTS;
                    }
                    if (c18886a3 != null) {
                        c18886a3.m16077a0(MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null), libraryPinsFragment.requireView(), 0, null);
                    }
                    EnumC13331b.m16922u(context, ClickEvent.ClickTargetType.pin, ClickEvent.ClickActionType.NAVIGATE, mediaEntity.getId(), null, LibraryPinKt.m16715e(mediaEntity, i11, value), C11663e.m15923x0(mediaEntity.getContentType()), null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                }
            }
        }
        return Unit.f64582a;
    }
}
