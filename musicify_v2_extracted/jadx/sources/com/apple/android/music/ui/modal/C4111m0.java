package com.apple.android.music.ui.modal;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.CustomBottomSheetKt$rememberPlaylistEditBottomSheetState$3$1", f = "CustomBottomSheet.kt", l = {BR.live}, m = "invokeSuspend")
public final class C4111m0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p482xh.Q<EnumC4126u0> f50966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f50967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f50968d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4111m0(p482xh.Q q2, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, Continuation continuation) {
        super(2, continuation);
        this.f50966b = q2;
        this.f50967c = interfaceC7000t0;
        this.f50968d = interfaceC7000t1;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4111m0(this.f50966b, this.f50967c, this.f50968d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C4111m0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f50965a;
        InterfaceC7000t0<Boolean> interfaceC7000t0 = this.f50967c;
        if (i10 == 0) {
            p020ai.r.b(obj);
            float f10 = C4117p0.f50993a;
            InterfaceC7000t0 interfaceC7000t1 = this.f50968d;
            if (((com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t1.getValue()) == com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATING || ((com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t1.getValue()) == com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING) {
                p482xh.Q<EnumC4126u0> q2 = this.f50966b;
                EnumC4126u0 enumC4126u0B = q2.b();
                EnumC4126u0 enumC4126u0 = EnumC4126u0.COLLAPSED;
                if (enumC4126u0B != enumC4126u0) {
                    interfaceC7000t0.setValue(Boolean.TRUE);
                    this.f50965a = 1;
                    if (p482xh.Q.a(q2, enumC4126u0, this) == aVar) {
                        return aVar;
                    }
                }
            }
            return Unit.f62964a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p020ai.r.b(obj);
        interfaceC7000t0.setValue(Boolean.FALSE);
        return Unit.f62964a;
    }
}
