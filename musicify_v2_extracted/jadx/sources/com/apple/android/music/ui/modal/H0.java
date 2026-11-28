package com.apple.android.music.ui.modal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.ModalBottomSheetDialogKt$ModalBottomSheetDialog$2$1", f = "ModalBottomSheetDialog.kt", l = {}, m = "invokeSuspend")
public final class H0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p482xh.Q<EnumC4126u0> f50694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f50695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f50696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f50697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f50698e;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50699a;

        static {
            int[] iArr = new int[EnumC4126u0.values().length];
            try {
                iArr[EnumC4126u0.EXPANDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4126u0.COLLAPSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC4126u0.HALF_EXPANDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f50699a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H0(p482xh.Q<EnumC4126u0> q2, InterfaceC7000t0<Boolean> interfaceC7000t0, p308oi.a<Unit> aVar, p308oi.a<Unit> aVar2, InterfaceC7000t0<Boolean> interfaceC7000t1, Continuation<? super H0> continuation) {
        super(2, continuation);
        this.f50694a = q2;
        this.f50695b = interfaceC7000t0;
        this.f50696c = aVar;
        this.f50697d = aVar2;
        this.f50698e = interfaceC7000t1;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new H0(this.f50694a, this.f50695b, this.f50696c, this.f50697d, this.f50698e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((H0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        int i10 = a.f50699a[this.f50694a.b().ordinal()];
        InterfaceC7000t0<Boolean> interfaceC7000t0 = this.f50695b;
        if (i10 == 1) {
            interfaceC7000t0.setValue(Boolean.TRUE);
        } else if (i10 != 2) {
            if (i10 != 3) {
                throw new p020ai.n();
            }
        } else if (interfaceC7000t0.getValue().booleanValue()) {
            InterfaceC7000t0<Boolean> interfaceC7000t1 = this.f50698e;
            if (!interfaceC7000t1.getValue().booleanValue()) {
                interfaceC7000t1.setValue(Boolean.TRUE);
                this.f50696c.invoke();
                this.f50697d.invoke();
            }
        }
        return Unit.f62964a;
    }
}
