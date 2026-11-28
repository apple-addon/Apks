package com.apple.android.music.library2;

import ai.C8541r;
import android.util.Pair;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.C13606L0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.library2.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryMediaEntityViewController$playRepresentativeAlbumContent$1", m24904f = "LibraryMediaEntityViewController.kt", m24905l = {113}, m24906m = "invokeSuspend")
public final class C12864n extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f45507a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12863m f45508b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Album f45509c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C12862l f45510d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ BaseActivity f45511e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12864n(C12863m c12863m, Album album, C12862l c12862l, BaseActivity baseActivity, Continuation continuation) {
        super(2, continuation);
        this.f45508b = c12863m;
        this.f45509c = album;
        this.f45510d = c12862l;
        this.f45511e = baseActivity;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C12864n(this.f45508b, this.f45509c, this.f45510d, this.f45511e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C12864n) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Exception {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f45507a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            LibraryViewModel libraryViewModel = this.f45508b.f45500a0;
            this.f45507a = 1;
            obj = libraryViewModel.queryRepresentativeAlbumContent$app_fuseRelease(this.f45509c, this);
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
        C12862l c12862l = this.f45510d;
        if (collectionItemView == null) {
            c12862l.invoke(Boolean.FALSE);
        } else {
            C11931r.m16058h0(collectionItemView);
            C13606L0.m17245t(collectionItemView, this.f45511e, false, null, new Pair[0]);
            c12862l.invoke(Boolean.TRUE);
        }
        return Unit.f64582a;
    }
}
