package com.apple.android.music.p586ui.modal;

import ai.C8541r;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11156j;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.modal.AnthemBottomSheetKt$AnthemBottomSheetContent$4$1", m24904f = "AnthemBottomSheet.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15436i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistEditViewModel f52291a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f52292b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<String> f52293c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15436i(PlaylistEditViewModel playlistEditViewModel, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, Continuation continuation) {
        super(2, continuation);
        this.f52291a = playlistEditViewModel;
        this.f52292b = interfaceC25623t0;
        this.f52293c = interfaceC25623t1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15436i(this.f52291a, this.f52292b, this.f52293c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15436i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        if (((EnumC11156j) this.f52292b.getValue()) != EnumC11156j.GENERATED_TRACKS_LOADED) {
            String value = this.f52291a.getLoadingText().getValue();
            if (value == null) {
                value = "";
            }
            this.f52293c.setValue(value);
        }
        return Unit.f64582a;
    }
}
