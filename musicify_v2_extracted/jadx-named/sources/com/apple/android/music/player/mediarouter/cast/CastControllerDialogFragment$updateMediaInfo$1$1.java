package com.apple.android.music.player.mediarouter.cast;

import ai.C8541r;
import android.net.Uri;
import android.widget.ImageView;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p689i7.C19120e;
import p803oi.InterfaceC21237p;
import p987z3.C25746y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$updateMediaInfo$1$1", m24904f = "CastControllerDialogFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class CastControllerDialogFragment$updateMediaInfo$1$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
    final /* synthetic */ ImageView $albumArtImageView;
    final /* synthetic */ C25746y $metadata;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CastControllerDialogFragment$updateMediaInfo$1$1(C25746y c25746y, ImageView imageView, Continuation<? super CastControllerDialogFragment$updateMediaInfo$1$1> continuation) {
        super(2, continuation);
        this.$metadata = c25746y;
        this.$albumArtImageView = imageView;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CastControllerDialogFragment$updateMediaInfo$1$1(this.$metadata, this.$albumArtImageView, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((CastControllerDialogFragment$updateMediaInfo$1$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        Uri uri = this.$metadata.f89123n;
        if (uri != null) {
            C19120e.m25345f(new C19120e.c(uri.toString(), this.$albumArtImageView, null));
        }
        return Unit.f64582a;
    }
}
