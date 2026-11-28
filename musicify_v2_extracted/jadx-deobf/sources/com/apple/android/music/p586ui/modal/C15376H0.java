package com.apple.android.music.p586ui.modal;

import ai.C8537n;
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

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.H0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.modal.ModalBottomSheetDialogKt$ModalBottomSheetDialog$2$1", m24904f = "ModalBottomSheetDialog.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15376H0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C25151Q<EnumC15469u0> f52068a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f52069b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a<Unit> f52070c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21222a<Unit> f52071d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f52072e;

    /* JADX INFO: renamed from: com.apple.android.music.ui.modal.H0$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f52073a;

        static {
            int[] iArr = new int[EnumC15469u0.values().length];
            try {
                iArr[EnumC15469u0.EXPANDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC15469u0.COLLAPSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC15469u0.HALF_EXPANDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f52073a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15376H0(C25151Q<EnumC15469u0> c25151q, InterfaceC25623t0<Boolean> interfaceC25623t0, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC21222a<Unit> interfaceC21222a2, InterfaceC25623t0<Boolean> interfaceC25623t1, Continuation<? super C15376H0> continuation) {
        super(2, continuation);
        this.f52068a = c25151q;
        this.f52069b = interfaceC25623t0;
        this.f52070c = interfaceC21222a;
        this.f52071d = interfaceC21222a2;
        this.f52072e = interfaceC25623t1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15376H0(this.f52068a, this.f52069b, this.f52070c, this.f52071d, this.f52072e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15376H0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        int i10 = a.f52073a[this.f52068a.m31288b().ordinal()];
        InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f52069b;
        if (i10 == 1) {
            interfaceC25623t0.setValue(Boolean.TRUE);
        } else if (i10 != 2) {
            if (i10 != 3) {
                throw new C8537n();
            }
        } else if (interfaceC25623t0.getValue().booleanValue()) {
            InterfaceC25623t0<Boolean> interfaceC25623t1 = this.f52072e;
            if (!interfaceC25623t1.getValue().booleanValue()) {
                interfaceC25623t1.setValue(Boolean.TRUE);
                this.f52070c.invoke();
                this.f52071d.invoke();
            }
        }
        return Unit.f64582a;
    }
}
