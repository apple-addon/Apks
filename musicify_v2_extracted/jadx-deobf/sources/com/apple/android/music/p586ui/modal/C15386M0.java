package com.apple.android.music.p586ui.modal;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p958xh.C25151Q;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.modal.ModalBottomSheetDialogKt$ModalBottomSheetDialog$animateAndDismiss$1$1$1", m24904f = "ModalBottomSheetDialog.kt", m24905l = {115}, m24906m = "invokeSuspend")
public final class C15386M0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f52109a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25151Q<EnumC15469u0> f52110b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f52111c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21222a<Unit> f52112d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21222a<Unit> f52113e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f52114f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15386M0(C25151Q<EnumC15469u0> c25151q, boolean z10, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC21222a<Unit> interfaceC21222a2, InterfaceC25623t0<Boolean> interfaceC25623t0, Continuation<? super C15386M0> continuation) {
        super(2, continuation);
        this.f52110b = c25151q;
        this.f52111c = z10;
        this.f52112d = interfaceC21222a;
        this.f52113e = interfaceC21222a2;
        this.f52114f = interfaceC25623t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15386M0(this.f52110b, this.f52111c, this.f52112d, this.f52113e, this.f52114f, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15386M0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f52109a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            EnumC15469u0 enumC15469u0 = EnumC15469u0.COLLAPSED;
            this.f52109a = 1;
            if (C25151Q.m31287a(this.f52110b, enumC15469u0, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f52114f;
        if (!interfaceC25623t0.getValue().booleanValue()) {
            interfaceC25623t0.setValue(Boolean.TRUE);
            this.f52112d.invoke();
            if (this.f52111c) {
                this.f52113e.invoke();
            }
        }
        return Unit.f64582a;
    }
}
