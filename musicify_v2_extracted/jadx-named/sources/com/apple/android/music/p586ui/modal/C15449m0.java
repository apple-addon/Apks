package com.apple.android.music.p586ui.modal;

import ai.C8541r;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11156j;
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

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.modal.CustomBottomSheetKt$rememberPlaylistEditBottomSheetState$3$1", m24904f = "CustomBottomSheet.kt", m24905l = {C13449BR.live}, m24906m = "invokeSuspend")
public final class C15449m0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f52342a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25151Q<EnumC15469u0> f52343b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f52344c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0 f52345d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15449m0(C25151Q c25151q, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, Continuation continuation) {
        super(2, continuation);
        this.f52343b = c25151q;
        this.f52344c = interfaceC25623t0;
        this.f52345d = interfaceC25623t1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15449m0(this.f52343b, this.f52344c, this.f52345d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15449m0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f52342a;
        InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f52344c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            float f10 = C15458p0.f52370a;
            InterfaceC25623t0 interfaceC25623t1 = this.f52345d;
            if (((EnumC11156j) interfaceC25623t1.getValue()) == EnumC11156j.GENERATING || ((EnumC11156j) interfaceC25623t1.getValue()) == EnumC11156j.REFINING) {
                C25151Q<EnumC15469u0> c25151q = this.f52343b;
                EnumC15469u0 enumC15469u0M31288b = c25151q.m31288b();
                EnumC15469u0 enumC15469u0 = EnumC15469u0.COLLAPSED;
                if (enumC15469u0M31288b != enumC15469u0) {
                    interfaceC25623t0.setValue(Boolean.TRUE);
                    this.f52342a = 1;
                    if (C25151Q.m31287a(c25151q, enumC15469u0, this) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            }
            return Unit.f64582a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        interfaceC25623t0.setValue(Boolean.FALSE);
        return Unit.f64582a;
    }
}
