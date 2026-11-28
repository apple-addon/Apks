package com.apple.android.music.ui.modal;

import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.AnthemBottomSheetKt$AnthemBottomSheetContent$4$1", f = "AnthemBottomSheet.kt", l = {}, m = "invokeSuspend")
public final class C4102i extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditViewModel f50915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f50916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f50917c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4102i(PlaylistEditViewModel playlistEditViewModel, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, Continuation continuation) {
        super(2, continuation);
        this.f50915a = playlistEditViewModel;
        this.f50916b = interfaceC7000t0;
        this.f50917c = interfaceC7000t1;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4102i(this.f50915a, this.f50916b, this.f50917c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C4102i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        if (((com.apple.android.music.collection.mediaapi.viewmodel.j) this.f50916b.getValue()) != com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATED_TRACKS_LOADED) {
            String value = this.f50915a.getLoadingText().getValue();
            if (value == null) {
                value = "";
            }
            this.f50917c.setValue(value);
        }
        return Unit.f62964a;
    }
}
