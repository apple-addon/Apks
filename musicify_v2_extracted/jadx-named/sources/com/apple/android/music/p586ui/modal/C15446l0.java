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
import p355Qj.C4877m0;
import p398T0.InterfaceC6251o;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.modal.CustomBottomSheetKt$rememberPlaylistEditBottomSheetState$2$1", m24904f = "CustomBottomSheet.kt", m24905l = {C13449BR.isFloatingSearchBarHidden}, m24906m = "invokeSuspend")
public final class C15446l0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f52328a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f52329b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC6251o f52330c;

    /* JADX INFO: renamed from: com.apple.android.music.ui.modal.l0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.ui.modal.CustomBottomSheetKt$rememberPlaylistEditBottomSheetState$2$1$2", m24904f = "CustomBottomSheet.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<Boolean, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ boolean f52331a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC6251o f52332b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC6251o interfaceC6251o, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f52332b = interfaceC6251o;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f52332b, continuation);
            aVar.f52331a = ((Boolean) obj).booleanValue();
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
            Boolean bool2 = bool;
            bool2.booleanValue();
            return ((a) create(bool2, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            if (!this.f52331a) {
                this.f52332b.mo8556x(false);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15446l0(boolean z10, InterfaceC6251o interfaceC6251o, Continuation<? super C15446l0> continuation) {
        super(2, continuation);
        this.f52329b = z10;
        this.f52330c = interfaceC6251o;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15446l0(this.f52329b, this.f52330c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15446l0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f52328a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4877m0 c4877m0M1097l = C0558f.m1097l(new C15425e0(this.f52329b));
            a aVar = new a(this.f52330c, null);
            this.f52328a = 1;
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
