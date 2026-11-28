package com.apple.android.music.library2;

import Nj.C1699g;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.model.BaseShow;
import com.apple.android.music.model.CollectionItemView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.library2.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C3655m extends C3492t0 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ int f44269b0 = 0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final androidx.lifecycle.C f44270Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final LibraryViewModel f44271a0;

    /* JADX INFO: renamed from: com.apple.android.music.library2.m$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryMediaEntityViewController$onItemLongClicked$1", f = "LibraryMediaEntityViewController.kt", l = {85}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44272a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f44274c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ View f44275d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f44276e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Bundle f44277f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MediaEntity mediaEntity, View view, int i10, Bundle bundle, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f44274c = mediaEntity;
            this.f44275d = view;
            this.f44276e = i10;
            this.f44277f = bundle;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C3655m.this.new a(this.f44274c, this.f44275d, this.f44276e, this.f44277f, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Exception {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f44272a;
            MediaEntity mediaEntity = this.f44274c;
            C3655m c3655m = C3655m.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f44272a = 1;
                obj = c3655m.f44271a0.queryRepresentativeAlbumContent$app_fuseRelease((Album) mediaEntity, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            int i11 = this.f44276e;
            View view = this.f44275d;
            if (collectionItemView != null) {
                c3655m.s(i11, view, collectionItemView);
            } else {
                C3655m.super.q(mediaEntity, view, i11, this.f44277f);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3655m(Context ctx, androidx.lifecycle.C viewLifecycleOwner, LibraryViewModel viewModel) {
        super(ctx, null);
        kotlin.jvm.internal.l.g(ctx, "ctx");
        kotlin.jvm.internal.l.g(viewLifecycleOwner, "viewLifecycleOwner");
        kotlin.jvm.internal.l.g(viewModel, "viewModel");
        this.f44270Z = viewLifecycleOwner;
        this.f44271a0 = viewModel;
    }

    public static Unit F0(C3655m c3655m, MediaEntity mediaEntity, View view, int i10, Bundle bundle, boolean z10) {
        if (!z10) {
            super.j(mediaEntity, view, i10, bundle);
        }
        return Unit.f62964a;
    }

    @Override // com.apple.android.music.common.C3492t0, com.apple.android.music.common.S0
    public final void j(MediaEntity item, View view, int i10, Bundle bundle) {
        kotlin.jvm.internal.l.g(item, "item");
        kotlin.jvm.internal.l.g(view, "view");
        CollectionItemView collectionItemView = item.toCollectionItemView(bundle);
        if (item.getContentType() == 26 && (collectionItemView instanceof BaseShow)) {
            f0((BaseShow) collectionItemView, K(), view);
            return;
        }
        if (item.getContentType() == 33) {
            g0(collectionItemView, K(), false, view);
            return;
        }
        if (!(item instanceof Album)) {
            super.j(item, view, i10, bundle);
            return;
        }
        LibraryAttributes libraryAttributes = item.getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
        int albumMediaType = albumLibraryAttributes != null ? albumLibraryAttributes.getAlbumMediaType() : 0;
        LibraryAttributes libraryAttributes2 = item.getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes2 = libraryAttributes2 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes2 : null;
        long representativeItemPersistentId = albumLibraryAttributes2 != null ? albumLibraryAttributes2.getRepresentativeItemPersistentId() : 0L;
        if (LibraryStateInterpretor.generateState(this.f44271a0.getCurrentLibraryState()).isAddMusicMode()) {
            super.j(item, view, i10, bundle);
            return;
        }
        if (representativeItemPersistentId <= 0 || !(albumMediaType == 4 || albumMediaType == 1)) {
            super.j(item, view, i10, bundle);
            return;
        }
        BaseActivity baseActivityK = K();
        kotlin.jvm.internal.l.f(baseActivityK, "getContext(...)");
        C1699g.c(E.a.g(this.f44270Z), null, null, new C3656n(this, (Album) item, new C3654l(this, item, view, i10, bundle), baseActivityK, null), 3);
    }

    @Override // com.apple.android.music.common.C3492t0, com.apple.android.music.common.S0
    public final boolean q(MediaEntity item, View view, int i10, Bundle bundle) {
        kotlin.jvm.internal.l.g(item, "item");
        kotlin.jvm.internal.l.g(view, "view");
        if (!(item instanceof Album)) {
            return super.q(item, view, i10, bundle);
        }
        LibraryAttributes libraryAttributes = item.getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
        int albumMediaType = albumLibraryAttributes != null ? albumLibraryAttributes.getAlbumMediaType() : 0;
        LibraryAttributes libraryAttributes2 = item.getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes2 = libraryAttributes2 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes2 : null;
        if ((albumLibraryAttributes2 != null ? albumLibraryAttributes2.getRepresentativeItemPersistentId() : 0L) <= 0 || (albumMediaType == 0 && !kotlin.jvm.internal.l.c(item.getId(), "0"))) {
            return super.q(item, view, i10, bundle);
        }
        C1699g.c(E.a.g(this.f44270Z), null, null, new a(item, view, i10, bundle, null), 3);
        return true;
    }
}
