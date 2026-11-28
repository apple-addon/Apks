package com.apple.android.music.p586ui.modal;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p958xh.C25151Q;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.modal.CustomBottomSheetKt$rememberPlaylistEditBottomSheetState$5$1", m24904f = "CustomBottomSheet.kt", m24905l = {C13449BR.negativeOptionDrawable}, m24906m = "invokeSuspend")
public final class C15455o0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f52364a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f52365b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0 f52366c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15455o0(boolean z10, InterfaceC25623t0 interfaceC25623t0, Continuation continuation) {
        super(2, continuation);
        this.f52365b = z10;
        this.f52366c = interfaceC25623t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15455o0(this.f52365b, this.f52366c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15455o0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    /* JADX WARN: Code duplicated, block: B:14:0x0040 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C25151Q c25151q;
        EnumC15469u0 enumC15469u0;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f52364a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC25623t0 interfaceC25623t0 = this.f52366c;
            if (this.f52365b) {
                float f10 = C15458p0.f52370a;
                c25151q = (C25151Q) interfaceC25623t0.getValue();
                enumC15469u0 = EnumC15469u0.COLLAPSED;
                this.f52364a = 1;
                if (C25151Q.m31287a(c25151q, enumC15469u0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                float f11 = C15458p0.f52370a;
                if (((C25151Q) interfaceC25623t0.getValue()).m31288b() == EnumC15469u0.COLLAPSED) {
                    float f12 = C15458p0.f52370a;
                    c25151q = (C25151Q) interfaceC25623t0.getValue();
                    enumC15469u0 = EnumC15469u0.COLLAPSED;
                    this.f52364a = 1;
                    if (C25151Q.m31287a(c25151q, enumC15469u0, this) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
