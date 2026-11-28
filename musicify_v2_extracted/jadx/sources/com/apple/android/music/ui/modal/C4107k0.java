package com.apple.android.music.ui.modal;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.CustomBottomSheetKt$rememberCustomBottomSheetState$4$1", f = "CustomBottomSheet.kt", l = {BR.hideEllipse}, m = "invokeSuspend")
public final class C4107k0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p482xh.Q<EnumC4126u0> f50935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<EnumC4126u0> f50936c;

    /* JADX INFO: renamed from: com.apple.android.music.ui.modal.k0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.modal.CustomBottomSheetKt$rememberCustomBottomSheetState$4$1$2", f = "CustomBottomSheet.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<EnumC4126u0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f50937a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<EnumC4126u0> f50938b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC7000t0<EnumC4126u0> interfaceC7000t0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f50938b = interfaceC7000t0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f50938b, continuation);
            aVar.f50937a = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(EnumC4126u0 enumC4126u0, Continuation<? super Unit> continuation) {
            return ((a) create(enumC4126u0, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            EnumC4126u0 enumC4126u0 = (EnumC4126u0) this.f50937a;
            float f10 = C4117p0.f50993a;
            this.f50938b.setValue(enumC4126u0);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4107k0(p482xh.Q<EnumC4126u0> q2, InterfaceC7000t0<EnumC4126u0> interfaceC7000t0, Continuation<? super C4107k0> continuation) {
        super(2, continuation);
        this.f50935b = q2;
        this.f50936c = interfaceC7000t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4107k0(this.f50935b, this.f50936c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C4107k0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f50934a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Qj.m0 m0VarL = C4.f.l(new O4.z(this.f50935b, 5));
            a aVar2 = new a(this.f50936c, null);
            this.f50934a = 1;
            if (com.apple.android.music.library3.Q0.k(m0VarL, aVar2, this) == aVar) {
                return aVar;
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
