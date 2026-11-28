package com.apple.android.music.library2;

import ai.C8541r;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.model.BaseShow;
import com.apple.android.music.model.CollectionItemView;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.library2.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C12863m extends C11950t0 {

    /* JADX INFO: renamed from: b0 */
    public static final /* synthetic */ int f45498b0 = 0;

    /* JADX INFO: renamed from: Z */
    public final InterfaceC9131C f45499Z;

    /* JADX INFO: renamed from: a0 */
    public final LibraryViewModel f45500a0;

    /* JADX INFO: renamed from: com.apple.android.music.library2.m$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryMediaEntityViewController$onItemLongClicked$1", m24904f = "LibraryMediaEntityViewController.kt", m24905l = {85}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f45501a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaEntity f45503c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ View f45504d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f45505e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Bundle f45506f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MediaEntity mediaEntity, View view, int i10, Bundle bundle, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f45503c = mediaEntity;
            this.f45504d = view;
            this.f45505e = i10;
            this.f45506f = bundle;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C12863m.this.new a(this.f45503c, this.f45504d, this.f45505e, this.f45506f, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Exception {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f45501a;
            MediaEntity mediaEntity = this.f45503c;
            C12863m c12863m = C12863m.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f45501a = 1;
                obj = c12863m.f45500a0.queryRepresentativeAlbumContent$app_fuseRelease((Album) mediaEntity, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            int i11 = this.f45505e;
            View view = this.f45504d;
            if (collectionItemView != null) {
                c12863m.mo15846s(i11, view, collectionItemView);
            } else {
                C12863m.super.mo2721q(mediaEntity, view, i11, this.f45506f);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12863m(Context ctx, InterfaceC9131C viewLifecycleOwner, LibraryViewModel viewModel) {
        super(ctx, null);
        C19981l.m26525g(ctx, "ctx");
        C19981l.m26525g(viewLifecycleOwner, "viewLifecycleOwner");
        C19981l.m26525g(viewModel, "viewModel");
        this.f45499Z = viewLifecycleOwner;
        this.f45500a0 = viewModel;
    }

    /* JADX INFO: renamed from: F0 */
    public static Unit m16642F0(C12863m c12863m, MediaEntity mediaEntity, View view, int i10, Bundle bundle, boolean z10) {
        if (!z10) {
            super.mo2719j(mediaEntity, view, i10, bundle);
        }
        return Unit.f64582a;
    }

    @Override // com.apple.android.music.common.C11950t0, com.apple.android.music.common.InterfaceC11585S0
    /* JADX INFO: renamed from: j */
    public final void mo2719j(MediaEntity item, View view, int i10, Bundle bundle) {
        C19981l.m26525g(item, "item");
        C19981l.m26525g(view, "view");
        CollectionItemView collectionItemView = item.toCollectionItemView(bundle);
        if (item.getContentType() == 26 && (collectionItemView instanceof BaseShow)) {
            m16083f0((BaseShow) collectionItemView, m16067K(), view);
            return;
        }
        if (item.getContentType() == 33) {
            m16084g0(collectionItemView, m16067K(), false, view);
            return;
        }
        if (!(item instanceof Album)) {
            super.mo2719j(item, view, i10, bundle);
            return;
        }
        LibraryAttributes libraryAttributes = item.getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
        int albumMediaType = albumLibraryAttributes != null ? albumLibraryAttributes.getAlbumMediaType() : 0;
        LibraryAttributes libraryAttributes2 = item.getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes2 = libraryAttributes2 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes2 : null;
        long representativeItemPersistentId = albumLibraryAttributes2 != null ? albumLibraryAttributes2.getRepresentativeItemPersistentId() : 0L;
        if (LibraryStateInterpretor.generateState(this.f45500a0.getCurrentLibraryState()).isAddMusicMode()) {
            super.mo2719j(item, view, i10, bundle);
            return;
        }
        if (representativeItemPersistentId <= 0 || !(albumMediaType == 4 || albumMediaType == 1)) {
            super.mo2719j(item, view, i10, bundle);
            return;
        }
        BaseActivity baseActivityM16067K = m16067K();
        C19981l.m26524f(baseActivityM16067K, "getContext(...)");
        C4101g.m6221c(C0911a.m1575g(this.f45499Z), null, null, new C12864n(this, (Album) item, new C12862l(this, item, view, i10, bundle), baseActivityM16067K, null), 3);
    }

    @Override // com.apple.android.music.common.C11950t0, com.apple.android.music.common.InterfaceC11585S0
    /* JADX INFO: renamed from: q */
    public final boolean mo2721q(MediaEntity item, View view, int i10, Bundle bundle) {
        C19981l.m26525g(item, "item");
        C19981l.m26525g(view, "view");
        if (!(item instanceof Album)) {
            return super.mo2721q(item, view, i10, bundle);
        }
        LibraryAttributes libraryAttributes = item.getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
        int albumMediaType = albumLibraryAttributes != null ? albumLibraryAttributes.getAlbumMediaType() : 0;
        LibraryAttributes libraryAttributes2 = item.getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes2 = libraryAttributes2 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes2 : null;
        if ((albumLibraryAttributes2 != null ? albumLibraryAttributes2.getRepresentativeItemPersistentId() : 0L) <= 0 || (albumMediaType == 0 && !C19981l.m26521c(item.getId(), "0"))) {
            return super.mo2721q(item, view, i10, bundle);
        }
        C4101g.m6221c(C0911a.m1575g(this.f45499Z), null, null, new a(item, view, i10, bundle, null), 3);
        return true;
    }
}
