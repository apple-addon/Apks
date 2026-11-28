package com.apple.android.music.p586ui.modal;

import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p048C4.C0558f;
import p292Nj.InterfaceC4052G;
import p298O4.C4393z;
import p355Qj.C4877m0;
import p803oi.InterfaceC21237p;
import p958xh.C25151Q;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.modal.CustomBottomSheetKt$rememberCustomBottomSheetState$4$1", m24904f = "CustomBottomSheet.kt", m24905l = {C13449BR.hideEllipse}, m24906m = "invokeSuspend")
public final class C15443k0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f52310a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25151Q<EnumC15469u0> f52311b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<EnumC15469u0> f52312c;

    /* JADX INFO: renamed from: com.apple.android.music.ui.modal.k0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.ui.modal.CustomBottomSheetKt$rememberCustomBottomSheetState$4$1$2", m24904f = "CustomBottomSheet.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<EnumC15469u0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f52313a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0<EnumC15469u0> f52314b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC25623t0<EnumC15469u0> interfaceC25623t0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f52314b = interfaceC25623t0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f52314b, continuation);
            aVar.f52313a = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(EnumC15469u0 enumC15469u0, Continuation<? super Unit> continuation) {
            return ((a) create(enumC15469u0, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            EnumC15469u0 enumC15469u0 = (EnumC15469u0) this.f52313a;
            float f10 = C15458p0.f52370a;
            this.f52314b.setValue(enumC15469u0);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15443k0(C25151Q<EnumC15469u0> c25151q, InterfaceC25623t0<EnumC15469u0> interfaceC25623t0, Continuation<? super C15443k0> continuation) {
        super(2, continuation);
        this.f52311b = c25151q;
        this.f52312c = interfaceC25623t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15443k0(this.f52311b, this.f52312c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15443k0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f52310a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4877m0 c4877m0M1097l = C0558f.m1097l(new C4393z(this.f52311b, 5));
            a aVar = new a(this.f52312c, null);
            this.f52310a = 1;
            if (C12947Q0.m16681k(c4877m0M1097l, aVar, this) == enumC18475a) {
                return enumC18475a;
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
