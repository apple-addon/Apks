package com.apple.android.music.p586ui.modal;

import ai.C8541r;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p253M0.C3584q;
import p292Nj.InterfaceC4052G;
import p361R4.C5013j;
import p803oi.InterfaceC21237p;
import p927w7.C24377p0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.modal.AnthemBottomSheetKt$AnthemBottomSheet$2$1", m24904f = "AnthemBottomSheet.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15424e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistEditViewModel f52257a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC9131C f52258b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3584q<C24377p0> f52259c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15424e(PlaylistEditViewModel playlistEditViewModel, InterfaceC9131C interfaceC9131C, C3584q<C24377p0> c3584q, Continuation<? super C15424e> continuation) {
        super(2, continuation);
        this.f52257a = playlistEditViewModel;
        this.f52258b = interfaceC9131C;
        this.f52259c = c3584q;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15424e(this.f52257a, this.f52258b, this.f52259c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15424e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        this.f52257a.getSuggestedSongs(false).observe(this.f52258b, new AnthemBottomSheetKt$sam$androidx_lifecycle_Observer$0(new C5013j(this.f52259c, 7)));
        return Unit.f64582a;
    }
}
