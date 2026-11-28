package com.apple.android.music.ui.modal;

import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.AnthemBottomSheetKt$AnthemBottomSheet$2$1", f = "AnthemBottomSheet.kt", l = {}, m = "invokeSuspend")
public final class C4094e extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditViewModel f50881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.C f50882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ M0.q<p453w7.p0> f50883c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4094e(PlaylistEditViewModel playlistEditViewModel, androidx.lifecycle.C c10, M0.q<p453w7.p0> qVar, Continuation<? super C4094e> continuation) {
        super(2, continuation);
        this.f50881a = playlistEditViewModel;
        this.f50882b = c10;
        this.f50883c = qVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4094e(this.f50881a, this.f50882b, this.f50883c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C4094e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        this.f50881a.getSuggestedSongs(false).observe(this.f50882b, new AnthemBottomSheetKt$sam$androidx_lifecycle_Observer$0(new R4.j(this.f50883c, 7)));
        return Unit.f62964a;
    }
}
