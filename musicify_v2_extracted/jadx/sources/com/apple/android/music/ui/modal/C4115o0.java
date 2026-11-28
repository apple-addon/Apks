package com.apple.android.music.ui.modal;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.CustomBottomSheetKt$rememberPlaylistEditBottomSheetState$5$1", f = "CustomBottomSheet.kt", l = {BR.negativeOptionDrawable}, m = "invokeSuspend")
public final class C4115o0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f50988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f50989c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4115o0(boolean z10, InterfaceC7000t0 interfaceC7000t0, Continuation continuation) {
        super(2, continuation);
        this.f50988b = z10;
        this.f50989c = interfaceC7000t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4115o0(this.f50988b, this.f50989c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C4115o0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    /* JADX WARN: Code duplicated, block: B:14:0x0040 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p482xh.Q q2;
        EnumC4126u0 enumC4126u0;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f50987a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            InterfaceC7000t0 interfaceC7000t0 = this.f50989c;
            if (this.f50988b) {
                float f10 = C4117p0.f50993a;
                q2 = (p482xh.Q) interfaceC7000t0.getValue();
                enumC4126u0 = EnumC4126u0.COLLAPSED;
                this.f50987a = 1;
                if (p482xh.Q.a(q2, enumC4126u0, this) == aVar) {
                    return aVar;
                }
            } else {
                float f11 = C4117p0.f50993a;
                if (((p482xh.Q) interfaceC7000t0.getValue()).b() == EnumC4126u0.COLLAPSED) {
                    float f12 = C4117p0.f50993a;
                    q2 = (p482xh.Q) interfaceC7000t0.getValue();
                    enumC4126u0 = EnumC4126u0.COLLAPSED;
                    this.f50987a = 1;
                    if (p482xh.Q.a(q2, enumC4126u0, this) == aVar) {
                        return aVar;
                    }
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
